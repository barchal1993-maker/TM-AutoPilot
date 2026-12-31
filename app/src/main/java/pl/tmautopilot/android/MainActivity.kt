package pl.tmautopilot.android

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
        }

        val title = TextView(this).apply {
            text = "TM AutoPilot"
            textSize = 28f
        }

        val info = TextView(this).apply {
            text = "Automatyzacja Truck Manager\\n\\nNajpierw włącz usługę dostępności. Automat jest domyślnie wyłączony."
            textSize = 17f
            setPadding(0, 25, 0, 25)
        }

        val settings = Button(this).apply {
            text = "Ustawienia dostępności"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        val toggle = Button(this).apply {
            text = if (Automation.enabled) "Zatrzymaj automat" else "Uruchom automat"
            setOnClickListener {
                Automation.enabled = !Automation.enabled
                text = if (Automation.enabled) "Zatrzymaj automat" else "Uruchom automat"
            }
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(settings)
        layout.addView(toggle)
        setContentView(layout)
    }
}

object Automation {
    @Volatile var enabled = false
}
