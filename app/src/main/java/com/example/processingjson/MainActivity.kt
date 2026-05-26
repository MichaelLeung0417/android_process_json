package com.example.processingjson

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.JsonRequest
import com.android.volley.toolbox.Volley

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
    }

    fun doExchange(view: View){
        // reference for UI widgets
        val apiURL = "https://api.exchangeratesapi.io/v1/latest?access_key=65b380f4a60784eae5f319fe1293cd60"
        var rate = 0.8
        val hkdET = findViewById<EditText>(R.id.hkdET)
        val hkdAmount = hkdET.text.toString().toDouble()

        // Create Volley request
        val queue = Volley.newRequestQueue(this)
        val jsonRequest = JsonObjectRequest(
            Request.Method.GET,
            apiURL,
            null,
            Response.Listener {
                apiResponse -> rate = apiResponse.getJSONObject("rates").getDouble("CNY")

                // getting API response & update UI widgets
                val cnyTV = findViewById<TextView>(R.id.cnyTV)
                val cnyAmount = hkdAmount * rate
                cnyTV.text = cnyAmount.toString()
            },
            Response.ErrorListener {
                error -> Toast.makeText(this, error.message, Toast.LENGTH_LONG).show()
            }
        )
        queue.add(jsonRequest)

    }
}