package com.organizate.stardewtinder

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.EditText
import android.widget.Toast
import android.media.MediaPlayer

class MainActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        mediaPlayer = MediaPlayer.create(this, R.raw.sv_overture)
        mediaPlayer?.isLooping = true
        mediaPlayer?.start()

        val tvGoRegister = findViewById<TextView>(R.id.tv_go_to_register)
        tvGoRegister.setOnClickListener {
            goToRegister()
        }

        //METODO PARA INICIAR SESION
        val etCorreo = findViewById<EditText>(R.id.et_correo)
        val etContra = findViewById<EditText>(R.id.et_contra)
        val btnGoTarjetas = findViewById<Button>(R.id.btn_go_to_tarjetas)

        val baseDeDatos = BaseDeDatos(this)

        btnGoTarjetas.setOnClickListener {

            val correo = etCorreo.text.toString()
            val contra = etContra.text.toString()

            if (correo.isEmpty() || contra.isEmpty()) {
                Toast.makeText(this, "Llena todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                val usuarioValido = baseDeDatos.verificarUsuario(correo, contra)

                if (usuarioValido) {
                    goToTarjetas()
                } else {
                    Toast.makeText(this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun goToRegister() {
        val i = Intent(this, RegisterActivity::class.java)
        startActivity(i)
    }

    private fun goToTarjetas() {
        val i = Intent(this, TarjetasActivity::class.java)
        startActivity(i)
    }
}