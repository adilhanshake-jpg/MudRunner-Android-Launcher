package com.mudrunner.kz

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private val black = Color.rgb(16, 16, 16)
    private val yellow = Color.rgb(255, 190, 0)
    private val white = Color.WHITE

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = black
        window.navigationBarColor = black

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(black)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(dp(20), dp(25), dp(20), dp(25))

        scroll.addView(layout)
        setContentView(scroll)

        val title = TextView(this)
        title.text = "MUDRUNNER KZ"
        title.textSize = 30f
        title.setTextColor(yellow)
        title.gravity = Gravity.CENTER
        title.setTypeface(null, 1)
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "ANDROID GAME LAUNCHER"
        subtitle.textSize = 12f
        subtitle.setTextColor(white)
        subtitle.gravity = Gravity.CENTER
        subtitle.setPadding(0, dp(8), 0, dp(25))
        layout.addView(subtitle)

        val line = TextView(this)
        line.text = "━━━━━━━━━━━━━━━━━━━━"
        line.gravity = Gravity.CENTER
        line.setTextColor(yellow)
        layout.addView(line)

        addButton(layout, "🎮  ОЙЫНДЫ ТАҢДАУ") {
            Toast.makeText(this, "Ойын таңдау бөлімі әзірленуде", Toast.LENGTH_SHORT).show()
        }

        addButton(layout, "📁  EXE ФАЙЛЫН ТАҢДАУ") {
            Toast.makeText(this, "EXE таңдау бөлімі әзірленуде", Toast.LENGTH_SHORT).show()
        }

        addButton(layout, "▶  ОЙЫНДЫ ІСКЕ ҚОСУ") {
            Toast.makeText(this, "Алдымен Windows runtime қажет", Toast.LENGTH_LONG).show()
        }

        addButton(layout, "⚙  БАПТАУЛАР") {
            Toast.makeText(this, "Баптаулар әзірленуде", Toast.LENGTH_SHORT).show()
        }

        val info = TextView(this)
        info.text = """
            ҚҰРЫЛҒЫ АҚПАРАТЫ

            Жүйе: Android
            Жоба: MudRunner KZ
            Нұсқа: 1.0

            Windows ойындарын іске қосу
            жүйесі әзірлену үстінде.
        """.trimIndent()

        info.textSize = 15f
        info.setTextColor(white)
        info.setPadding(dp(15), dp(25), dp(15), dp(15))
        layout.addView(info)
    }

    private fun addButton(
        parent: LinearLayout,
        text: String,
        action: () -> Unit
    ) {
        val button = Button(this)
        button.text = text
        button.textSize = 15f
        button.setTextColor(Color.BLACK)
        button.setBackgroundColor(yellow)

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            dp(58)
        )

        params.setMargins(0, dp(10), 0, dp(5))
        parent.addView(button, params)

        button.setOnClickListener {
            action()
        }
    }
}

