package com.example.thedreamteamlab2

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import android.graphics.Color

class Student5Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val frameLayout = FrameLayout(this)


        val gifBackground = ImageView(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
            scaleType = ImageView.ScaleType.CENTER_CROP  // Scales GIF to fill screen
        }
        frameLayout.addView(gifBackground)  // Add as background

        // Load the GIF using Glide
        Glide.with(this)
            .asGif()
            .load(R.drawable.student5bg)
            .into(gifBackground)


        val contentLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = android.view.Gravity.CENTER  // Centers the group horizontally and vertically
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                gravity = android.view.Gravity.CENTER  // Centers the entire content group
            }
            setPadding(32, 32, 32, 32)  // Padding around the content
        }


        val imageView = ImageView(this).apply {
            setImageResource(R.drawable.student5)  // Your photo
            layoutParams = LinearLayout.LayoutParams(300, 300)
            contentDescription = "Student 5 Photo"
        }
        contentLayout.addView(imageView)


        val nameText = TextView(this).apply {
            text = "Asuncion, John Drexel"
            textSize = 24f
            setTypeface(null, android.graphics.Typeface.BOLD)
            gravity = android.view.Gravity.CENTER
            setTextColor(Color.WHITE)  // White text for visibility
            setPadding(0, 16, 0, 8)
        }
        contentLayout.addView(nameText)


        val bioText = TextView(this).apply {
            text = "CLEAN AS YOU GO"
            textSize = 16f
            gravity = android.view.Gravity.CENTER
            setTextColor(Color.WHITE)  // White text for visibility
            setPadding(0, 0, 0, 16)
        }
        contentLayout.addView(bioText)


        val backButton = Button(this).apply {
            text = "Back to Main"
            setTextColor(Color.WHITE)  // White text
            setBackgroundColor(Color.parseColor("#80000000"))
            setOnClickListener {
                finish()
            }
        }
        contentLayout.addView(backButton)


        frameLayout.addView(contentLayout)


        setContentView(frameLayout)
    }
}