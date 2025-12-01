package com.cutiepicorp.jsonplayground

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory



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

        val retrofit = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(Service::class.java)

        val outputText = findViewById<TextView>(R.id.outputText)

        findViewById<Button>(R.id.getButton).setOnClickListener {
            lifecycleScope.launch {
                try {
                    outputText.text = """
                    userId = ${service.getResponse().userId}
                    id = ${service.getResponse().id}
                    title = ${service.getResponse().title}
                    body = ${service.getResponse().body}
                """.trimIndent()
                } catch (e: Exception) {
                    Toast.makeText(this@MainActivity, "sybau", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}