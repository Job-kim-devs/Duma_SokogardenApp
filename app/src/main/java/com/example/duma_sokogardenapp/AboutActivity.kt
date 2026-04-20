package com.example.duma_sokogardenapp

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutActivity : AppCompatActivity() {
    //        Declaring a tts variable
    lateinit var tts: TextToSpeech
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetching the views by ids
        val textview = findViewById<TextView>(R.id.textView)
        val btnSpeak = findViewById<Button>(R.id.btnspeak)

//        creating a tts object
        tts = TextToSpeech(this){
//            checking if tts is available
            if(it == TextToSpeech.SUCCESS){
//                assigning tts a language
                tts.language = Locale.US
            }
        }

//        setting onclickListener
        btnSpeak.setOnClickListener {
//            accessing the text
            val text = textview.text.toString()
//            giving tts variable text to speak
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }
//    function to store the tts from speaking when we exit the app/activity
    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}