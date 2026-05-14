package android.rusue.pract4hramova

import android.annotation.SuppressLint
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private var imageClickCounter = 0
    private var isBackgroundChanged = false

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button: Button = findViewById(R.id.button)
        val buttonCounter: Button = findViewById(R.id.buttonCount)
        val textView: TextView = findViewById(R.id.textView)
        val imageView: ImageView = findViewById(R.id.imageView)
        val imageCounterText: TextView = findViewById(R.id.imageCounterText)
        val rootLayout: androidx.constraintlayout.widget.ConstraintLayout = findViewById(R.id.main)

        button.setOnClickListener {
            textView.text = getString(R.string.greeting)
        }

        var counter = 0
        buttonCounter.setOnClickListener {
            counter++
            textView.text = "Я нажал на кнопку $counter раз"
        }

        imageView.setOnClickListener {
            imageClickCounter++
            imageCounterText.text = "Нажатий на картинку: $imageClickCounter"

            if (isBackgroundChanged) {
                rootLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.background_default))
                isBackgroundChanged = false
            } else {
                rootLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.background_clicked))
                isBackgroundChanged = true
            }

            when (imageClickCounter % 3) {
                0 -> {
                    imageCounterText.textSize = 18f
                    imageCounterText.setTypeface(null, Typeface.NORMAL)
                    imageCounterText.setTextColor(ContextCompat.getColor(this, android.R.color.holo_blue_dark))
                }
                1 -> {
                    imageCounterText.textSize = 22f
                    imageCounterText.setTypeface(null, Typeface.BOLD)
                    imageCounterText.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))
                }
                2 -> {
                    imageCounterText.textSize = 26f
                    imageCounterText.setTypeface(null, Typeface.ITALIC)
                    imageCounterText.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))
                }
            }
        }
    }
}