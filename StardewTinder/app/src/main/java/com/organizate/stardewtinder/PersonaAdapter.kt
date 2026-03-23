package com.organizate.stardewtinder

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class PersonaAdapter(
    context: Context,
    private val personas: List<Persona>
) : ArrayAdapter<Persona>(context, 0, personas) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.tarjeta_model, parent, false)

        val persona = personas[position]

        val imgFoto = view.findViewById<ImageView>(R.id.imgFoto)
        val tvNombreEdad = view.findViewById<TextView>(R.id.tvNombreEdad)
        val tvInfo = view.findViewById<TextView>(R.id.tvInfo)

        imgFoto.setImageResource(persona.foto)
        tvNombreEdad.text = "${persona.nombre}, ${persona.edad}"
        tvInfo.text =
            "Fecha: ${persona.fechaNacimiento}\n" +
                    "Género: ${persona.genero}\n" +
                    "Gustos: ${persona.gustos}\n" +
                    "Reside: ${persona.residencia}"

        return view
    }
}