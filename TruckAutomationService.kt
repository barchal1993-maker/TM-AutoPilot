package pl.tmautopilot

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class TruckAutomationService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var lastClickAt = 0L
    private var running = false

    private val scanTask = object : Runnable {
        override fun run() {
            if (!running) return
            tryClickSendAll()
            handler.postDelayed(this, SCAN_INTERVAL_MS)
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        running = true
        handler.post(scanTask)
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Periodic scan is intentional: the button may appear after a trip completes.
    }

    override fun onInterrupt() {
        running = false
        handler.removeCallbacks(scanTask)
    }

    override fun onDestroy() {
        running = false
        handler.removeCallbacks(scanTask)
        super.onDestroy()
    }

    private fun tryClickSendAll() {
        val now = System.currentTimeMillis()
        if (now - lastClickAt < CLICK_COOLDOWN_MS) return

        val root = rootInActiveWindow ?: return
        val candidates = try {
            root.findAccessibilityNodeInfosByText(BUTTON_TEXT)
        } catch (_: Exception) {
            emptyList<AccessibilityNodeInfo>()
        }

        for (node in candidates) {
            if (!node.isVisibleToUser || !node.isEnabled) continue
            val clickable = findClickableAncestor(node) ?: continue
            if (clickable.performAction(AccessibilityNodeInfo.ACTION_CLICK)) {
                lastClickAt = now
                return
            }
        }
    }

    private fun findClickableAncestor(start: AccessibilityNodeInfo): AccessibilityNodeInfo? {
        var current: AccessibilityNodeInfo? = AccessibilityNodeInfo.obtain(start)
        repeat(6) {
            val node = current ?: return null
            if (node.isClickable && node.isEnabled && node.isVisibleToUser) return node
            val parent = node.parent
            node.recycle()
            current = parent
        }
        current?.recycle()
        return null
    }

    companion object {
        private const val BUTTON_TEXT = "Wyślij Wszystkie"
        private const val SCAN_INTERVAL_MS = 3000L
        private const val CLICK_COOLDOWN_MS = 30000L
    }
}
