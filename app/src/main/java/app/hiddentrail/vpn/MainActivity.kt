package app.hiddentrail.vpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import app.hiddentrail.vpn.core.ProtocolParser

class MainActivity : Activity() {
    private val background = Color.rgb(5, 7, 6)
    private val panel = Color.rgb(20, 34, 29)
    private val mint = Color.rgb(80, 224, 176)
    private val muted = Color.rgb(156, 182, 170)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = background
        window.navigationBarColor = background
        window.decorView.systemUiVisibility = 0

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(this@MainActivity.background)
        }
        val brand = label("HiddenTrail", 30f, mint, true)
        root.addView(brand)
        root.addView(label("VPN  ·  SMART SERVER SELECTION", 11f, muted, true).withBottom(28))

        val status = card()
        status.addView(label("СОСТОЯНИЕ ПОДКЛЮЧЕНИЯ", 12f, muted, true))
        status.addView(label("Отключено", 26f, Color.WHITE, true).withTop(14))
        status.addView(label("Поиск и проверка серверов готовы к настройке", 13f, muted, false).withTop(6))
        root.addView(status)

        root.addView(label("АВТОМАТИЧЕСКИЙ ПОИСК", 13f, mint, true).withTop(28))
        val scan = Button(this).apply {
            text = "Найти лучший сервер"
            setTextColor(Color.rgb(4, 35, 26))
            setBackgroundColor(mint)
            textSize = 16f
            isAllCaps = false
            setOnClickListener {
                Toast.makeText(this@MainActivity, "Добавьте источники в следующем этапе настройки", Toast.LENGTH_LONG).show()
            }
        }
        root.addView(scan, LinearLayout.LayoutParams(-1, 58).apply { topMargin = 12 })

        root.addView(label("ПОДДЕРЖИВАЕМЫЕ ФОРМАТЫ", 13f, mint, true).withTop(28))
        root.addView(label("VLESS Reality  ·  VLESS TLS\nShadowsocks  ·  Hysteria2\nVMess  ·  Trojan  ·  TUIC", 15f, Color.WHITE, false).withTop(10))

        root.addView(label("ИСТОЧНИКИ", 13f, mint, true).withTop(28))
        root.addView(label("Top 100 · Проверенные · Быстрые\nМаксимальный возраст источника: 10 минут", 14f, muted, false).withTop(8))

        root.addView(View(this), LinearLayout.LayoutParams(1, 0, 1f))
        root.addView(label("HiddenTrail 1.0.0 · Первый этап разработки", 11f, muted, false).apply { gravity = Gravity.CENTER })
        setContentView(root)
    }

    private fun label(text: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
        }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(20, 22, 20, 22)
        setBackgroundColor(panel)
    }

    private fun TextView.withTop(value: Int): TextView = apply {
        setPadding(paddingLeft, value, paddingRight, paddingBottom)
    }

    private fun TextView.withBottom(value: Int): TextView = apply {
        setPadding(paddingLeft, paddingTop, paddingRight, value)
    }
}
