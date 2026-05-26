package com.himan.ytthumbnaildownloader

import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editText = findViewById<EditText>(R.id.editText)
        val btnPaste = findViewById<Button>(R.id.btnPaste)
        val btnOpen = findViewById<Button>(R.id.btnOpen)

        btnPaste.setOnClickListener {
            // Initialize ClipboardManager
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

            // 1. Check if clipboard has data
            if (clipboard.hasPrimaryClip()) {
                val clipData = clipboard.primaryClip

                // 2. Extract plain text from the first item in the clip
                val item = clipData?.getItemAt(0)
                val pasteText = item?.text.toString()

                if (pasteText.isNotEmpty()) {
                    // 3. Set text to EditText
                    editText.setText(pasteText)
                    Toast.makeText(this, "Link Pasted", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Clipboard is empty", Toast.LENGTH_SHORT).show()
            }
        }


        btnOpen.setOnClickListener {
            val ytVideoLink = editText.text.toString()

            val videoUrl = if (ytVideoLink.length >= 27) {
                ytVideoLink.substring(17..27)           // https://youtu.be/PRf0fmKIMWA?si=fj3IErelVHQSjE_b
            } else {
                Toast.makeText(this, "Something is wrong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val thumbnailUrl = "https://i.ytimg.com/vi/${videoUrl}/hq720.jpg"

            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            // Explicitly set Chrome as the handler
            customTabsIntent.intent.setPackage("com.android.chrome")
            customTabsIntent.launchUrl(this, thumbnailUrl.toUri())  // After, the Chrome's custom tab will open, this Activity will go into STOPPED state. (onStop() will be called.)

            /*supportFragmentManager.beginTransaction()
                .add(R.id.frameLayout, WebViewFragment.newInstance(url = thumbnailUrl))
                .addToBackStack(null)
                .commit()*/
        }
    }
}