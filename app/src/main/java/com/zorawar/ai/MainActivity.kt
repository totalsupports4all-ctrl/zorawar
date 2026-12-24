package com.zorawar.ai

import android.app.Activity
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.widget.*
import android.content.Intent
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private lateinit var speech: TextToSpeech
    private lateinit var output: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        speech = TextToSpeech(this, this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 50, 30, 30)
        }

        val title = TextView(this).apply {
            text = "ZORAWAR AI"
            textSize = 30f
        }

        output = TextView(this).apply {
            text = "Hello! I am ZORAWAR AI."
            textSize = 18f
        }

        val input = EditText(this).apply {
            hint = "Type your command"
        }

        val send = Button(this).apply {
            text = "SEND"
            setOnClickListener {
                val command = input.text.toString()
                output.text = "You said: $command"
                speak(command)
            }
        }

        val voice = Button(this).apply {
            text = "🎤 VOICE"
            setOnClickListener {
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
                intent.putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                )
                startActivityForResult(intent, 100)
            }
        }

        layout.addView(title)
        layout.addView(output)
        layout.addView(input)
        layout.addView(send)
        layout.addView(voice)

        setContentView(layout)
    }

    private fun speak(text: String) {
        speech.speak(text, TextToSpeech.QUEUE_FLUSH, null, "zorawar")
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            speech.language = Locale.getDefault()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val result = data?.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
            )
            output.text = result?.firstOrNull() ?: "No speech detected"
        }
    }

    override fun onDestroy() {
        speech.shutdown()
        super.onDestroy()
    }
}