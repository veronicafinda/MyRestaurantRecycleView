package com.veronica.myrestaurantrecyclerview

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detail)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvDetailName = findViewById<TextView>(R.id.tv_detail_name)
        val tvDetailDescription = findViewById<TextView>(R.id.tv_detail_description)
        val imgDetailPhoto = findViewById<ImageView>(R.id.img_detail_photo)

        val name = intent.getStringExtra("extra_name")
        val description = intent.getStringExtra("extra_description")
        val photo = intent.getIntExtra("extra_photo", 0)

        tvDetailName.text = name
        tvDetailDescription.text = description
        if (photo != 0) {
            imgDetailPhoto.setImageResource(photo)
        }
    }
}