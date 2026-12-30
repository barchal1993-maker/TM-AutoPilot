package pl.tmautopilot

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 48, 36, 36)
        }
        layout.addView(TextView(this).apply {
            text = "TM AutoPilot"
            textSize = 26f
        })
        layout.addView(TextView(this).apply {
            text = "\n1. Włącz usługę dostępności TM AutoPilot.\n" +
                "2. Otwórz Truck Manager 2026 i zostaw grę na ekranie.\n" +
                "3. Usługa sama szuka widocznego przycisku „Wyślij Wszystkie”.\n\n" +
                "Automat klika wyłącznie wtedy, gdy odnajdzie ten tekst w elementach dostępności. " +
                "Jeśli gra rysuje interfejs jako grafikę i nie udostępnia tekstu Androidowi, " +
                "ta wersja nie będzie mogła rozpoznać przycisku — wtedy potrzebny będzie wariant OCR."
            textSize = 16f
        })
        layout.addView(Button(this).apply {
            text = "Otwórz ustawienia dostępności"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        })
        layout.addView(Button(this).apply {
            text = "Otwórz ustawienia aplikacji"
            setOnClickListener { startActivity(Intent(Settings.ACTION_SETTINGS)) }
        })
        setContentView(layout)
    }
}
