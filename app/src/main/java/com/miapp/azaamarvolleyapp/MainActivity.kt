package com.miapp.azaamarvolleyapp

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class MainActivity : AppCompatActivity() {

    private val url = "https://azaamarvolley-production.up.railway.app/usuarios"
//

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEdad = findViewById<EditText>(R.id.etEdad)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val edad = etEdad.text.toString().trim()

            if (nombre.isEmpty() || edad.isEmpty()) {
                Toast.makeText(this, "Completa ambos campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            enviarUsuario(nombre, edad.toInt())
        }
    }

    private fun enviarUsuario(nombre: String, edad: Int) {
        val queue = Volley.newRequestQueue(this)

        // Construimos el cuerpo JSON
        val jsonBody = JSONObject()
        jsonBody.put("nombre", nombre)
        jsonBody.put("edad", edad)

        val request = JsonObjectRequest(
            Request.Method.POST,
            url,
            jsonBody,
            { response ->
                Toast.makeText(this, "Usuario agregado correctamente", Toast.LENGTH_SHORT).show()
                Log.d("API", "Respuesta: $response")
            },
            { error ->
                Log.e("API", "Error: ${error.message}")
                Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        )

        queue.add(request)
    }
}

