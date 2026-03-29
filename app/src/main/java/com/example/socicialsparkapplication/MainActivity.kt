package com.example.socicialsparkapplication

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)// This links kotlin file to the XML layout

        val inputTime = findViewById<EditText>(R.id.inputTime)
        val resetButton = findViewById<Button>(R.id.resetButton)
        val suggestButton = findViewById<Button>(R.id.suggestButton)
        val textResult = findViewById<TextView>(R.id.textResult)

        suggestButton.setOnClickListener {

            val time = inputTime.text.toString().lowercase()

            if (time.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please enter a time of day to SPARK up a suggestion",
                    Toast.LENGTH_LONG
                ).show()

            } else if (time == "morning") {

                textResult.text =
                    "Send a 'Good morning' text to a family member."

            } else if (time == "mid-morning") {
                textResult.text =
                    "Reach out to a colleague with a quick 'Thank you.'"

            } else if (time == "afternoon") {
                textResult.text =
                    "Share a funny meme or interesting link with a friend."

            } else if (time == "afternoon snack time") {
                textResult.text =
                    "Send a quick 'Thinking of you' message."

            } else if (time == "dinner") {
                textResult.text =
                    "Call a friend or relative for a 5-minute catch up."

            } else if (time == "night" || time == "after dinner") {
                textResult.text =
                    "Leave a thoughtful message on a friend's post."

            } else {
                textResult.text =
                    "Invalid Input. Try morning, mid-morning, afternoon, afternoon snack time , dinner, or night"
            }
        }
        resetButton.setOnClickListener {

            inputTime.text.clear()
            textResult.text =""


        }
    }
}