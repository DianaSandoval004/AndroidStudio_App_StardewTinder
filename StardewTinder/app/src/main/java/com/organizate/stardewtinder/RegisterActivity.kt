package com.organizate.stardewtinder

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class RegisterActivity : AppCompatActivity() {

    lateinit var baseDeDatos: BaseDeDatos
    lateinit var entradaNombre: EditText
    lateinit var entradaCorreo: EditText
    lateinit var entradaContra: EditText
    lateinit var entradaConfir: EditText
    //lateinit var textoResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        //CAMBIAR DE INTERFAZ
        val tvGoLogin = findViewById<TextView>(R.id.tv_go_to_login)
        tvGoLogin.setOnClickListener{
            goToLogin()
        }

        //BASE DE DATOS - REGISTRO
        //Inicializar los elementos de la interfaz
        entradaNombre = findViewById(R.id.entradaNombre)
        entradaCorreo = findViewById(R.id.entradaCorreo)
        entradaContra = findViewById(R.id.entradaContra)
        entradaConfir = findViewById(R.id.entradaConfir)
        //textoResultado = findViewById(R.id.textoResultado)
        val botonRegistrar: Button = findViewById(R.id.botonRegistrar)

        //Inicializar la base de datos
        baseDeDatos = BaseDeDatos(this)

        //Acción al presionar el botón
        botonRegistrar.setOnClickListener {
            val nombre = entradaNombre.text.toString().trim()
            val correo = entradaCorreo.text.toString().trim()
            val contra = entradaContra.text.toString().trim()
            val confir = entradaConfir.text.toString().trim()

            //Validaciones
            if (nombre.isEmpty() || correo.isEmpty() || contra.isEmpty() || confir.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
                //mostrarDatos()
            }
            if (contra != confir) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (contra.length < 8) {
                Toast.makeText(this, "La contraseña debe tener mínimo 8 caracteres", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                Toast.makeText(this, "Ingresa un correo válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (baseDeDatos.correoExiste(correo)) {
                Toast.makeText(this, "Este correo ya esta registrado", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            //INSERTAR LUEGO DE VÁLIDAR
            val registrado = baseDeDatos.insertarUsuario(nombre, correo, contra)

            if (registrado) {
                Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()
                goToLogin()
            } else {
                Toast.makeText(this, "Error al registrar", Toast.LENGTH_SHORT).show()
            }
        }

        //mostrarDatos()

    }

    //Cambiar de interfaz
    private fun goToLogin(){
        val i = Intent(this, MainActivity::class.java)
        startActivity(i)
    }

    //BASE DE DATOS - REGISTRO

    /*
    private fun mostrarDatos() {
        val datos = baseDeDatos.obtenerDatos()
        textoResultado.text = datos.joinToString (separator = "\n")
    }
    */
}
