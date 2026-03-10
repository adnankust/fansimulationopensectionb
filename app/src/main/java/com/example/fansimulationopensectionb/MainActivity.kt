package com.example.fansimulationopensectionb

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var speedLevel = 0 // 0=OFF, 1=LOW, 2=MEDIUM, 3=HIGH




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val imgFan = findViewById<ImageView>(R.id.imgFan)
        val tvSpeed = findViewById<TextView>(R.id.tvSpeed)
        val btnChangeSpeed = findViewById<Button>(R.id.btnChangeSpeed)
        val mainLayout = findViewById<LinearLayout>(R.id.main)

        btnChangeSpeed.setOnClickListener {
            //Increase speed
            speedLevel++
            if(speedLevel > 3) {
                speedLevel = 0
            }

            when(speedLevel) {
                0 -> {
                    imgFan.setImageResource(R.drawable.fan_off)
                    tvSpeed.text = "Speed: Off"
                    mainLayout.setBackgroundColor(Color.WHITE)
                    Toast.makeText(this, "Fan is OFF", Toast.LENGTH_LONG).show()
                }

                1 -> {

                    imgFan.setImageResource(R.drawable.fan_low)
                    tvSpeed.text = "Speed Low"
                    mainLayout.setBackgroundColor(Color.parseColor("#BBDEFB"))
                    Toast.makeText(this, "Fan Speed: LOW", Toast.LENGTH_LONG).show()

                }

                2 -> {
                    imgFan.setImageResource(R.drawable.fan_medium)
                    tvSpeed.text = "Speed: MEDIUM"
                    mainLayout.setBackgroundColor(Color.parseColor("#64B5F6"))
                    Toast.makeText(this, "Fan Speed: MEDIUM", Toast.LENGTH_LONG).show()

                }

                3 -> {

                    imgFan.setImageResource(R.drawable.fan_high)
                    tvSpeed.text = "Speed: HIGH"
                    mainLayout.setBackgroundColor(Color.parseColor("#2196F3"))
                    Toast.makeText(this, "Fan Speed: HIGH", Toast.LENGTH_LONG).show()

                }
            }
        }


    }
}