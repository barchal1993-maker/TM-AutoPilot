package pl.tmautopilot.android

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class TruckAutomationService : AccessibilityService() {
    private var lastClick = 0L

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (!Automation.enabled) return

        val now = System.currentTimeMillis()
        if (now - lastClick < 30000L) return

        val root = rootInActiveWindow ?: return
        try {
            val texts = mutableListOf<String>()
            collectTexts(root, texts)

            if (texts.none { it.trim().equals("Bezczynny", true) }) return

            val target = findButton(root) ?: return
            val clickable = findClickable(target)
            if (clickable != null) {
                if (clickable.performAction(AccessibilityNodeInfo.ACTION_CLICK)) {
                    lastClick = now
                }
                clickable.recycle()
            }
            target.recycle()
        } finally {
            root.recycle()
        }
    }

    private fun collectTexts(
        node: AccessibilityNodeInfo,
        result: MutableList<String>
    ) {
        node.text?.toString()?.let { result.add(it) }
        node.contentDescription?.toString()?.let { result.add(it) }

        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            collectTexts(child, result)
            child.recycle()
        }
    }

    private fun findButton(
        node: AccessibilityNodeInfo
    ): AccessibilityNodeInfo? {
        val label = node.text?.toString()?.trim()
        val description = node.contentDescription?.toString()?.trim()

        if (label.equals("Wyślij Wszystkie", true) ||
            description.equals("Wyślij Wszystkie", true)) {
            return AccessibilityNodeInfo.obtain(node)
        }

        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val found = findButton(child)
            child.recycle()
            if (found != null) return found
        }
        return null
    }

    private fun findClickable(
        node: AccessibilityNodeInfo
    ): AccessibilityNodeInfo? {
        var current = AccessibilityNodeInfo.obtain(node)
        repeat(8) {
            if (current.isClickable) return current
            val parent = current.parent ?: return current
            current.recycle()
            current = parent
        }
        return current
    }

    override fun onInterrupt() {}
}
