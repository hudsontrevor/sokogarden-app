package com.example.trevor_sokogardenapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ContactUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val smsUsBtn : Button = findViewById(R.id.textUsBtn)
        val whatsappBtn : Button = findViewById(R.id.WhatsappBtn)
        val callBtn : Button = findViewById(R.id.callBtn)
        callBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel: 0118051241"))
            startActivity(intent)
        }


        smsUsBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("smsto:0118051241")
                putExtra("sms_body","Hello this is a sent message")
            }
            startActivity(intent)
        }

        whatsappBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,Uri.parse("https://wa.me/254743097417"))
            startActivity(intent)
        }





    }
}