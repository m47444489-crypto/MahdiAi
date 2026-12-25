package com.mahdi.ai

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var conversation: TextView
    private lateinit var command: EditText
    private var pendingCommand: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 24)
            layoutParams = ViewGroup.LayoutParams(-1, -1)
            setBackgroundColor(0xFFF5F7FB.toInt())
        }

        val title = TextView(this).apply {
            text = "Mahdi AI"
            textSize = 28f
            gravity = Gravity.CENTER
            setTextColor(0xFF18243A.toInt())
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "مساعدك الذكي — نسخة أولية"
            textSize = 15f
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 20)
        }
        root.addView(subtitle)

        val scroll = ScrollView(this)
        conversation = TextView(this).apply {
            text = "أهلاً! اكتب أمراً لتجربة واجهة Mahdi AI.\n\nتنبيه: الاتصال بنموذج ذكاء اصطناعي غير مضاف في هذه النسخة."
            textSize = 17f
            setTextColor(0xFF202938.toInt())
            setPadding(18, 18, 18, 18)
        }
        scroll.addView(conversation)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        command = EditText(this).apply {
            hint = "مثال: افتح الإعدادات"
            textSize = 16f
        }
        root.addView(command)

        val send = Button(this).apply {
            text = "تحليل الأمر"
            setOnClickListener {
                val value = command.text.toString().trim()
                if (value.isNotEmpty()) {
                    pendingCommand = value
                    conversation.text = "أنت: $value\n\nالمساعد: هذه نسخة تجريبية. لم يتم تنفيذ أي إجراء. راجع الأمر ثم اضغط «اسمح» إذا كنت تريد المتابعة إلى مرحلة الربط والتنفيذ."
                }
            }
        }
        root.addView(send)

        val approve = Button(this).apply {
            text = "اسمح (تجريبي)"
            setOnClickListener {
                val value = pendingCommand
                conversation.append("\n\nحالة الموافقة: ${if (value == null) "لا يوجد أمر معلّق" else "تم تسجيل موافقتك على: $value"}\nلم يُنفّذ إجراء على الهاتف في هذه النسخة.")
            }
        }
        root.addView(approve)

        val stop = Button(this).apply {
            text = "إيقاف / إلغاء الأمر"
            setOnClickListener {
                pendingCommand = null
                command.setText("")
                conversation.append("\n\nتم إلغاء الأمر المعلّق.")
            }
        }
        root.addView(stop)

        val accessibility = Button(this).apply {
            text = "إعدادات صلاحية التحكم"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        root.addView(accessibility)

        setContentView(root)
    }
}
