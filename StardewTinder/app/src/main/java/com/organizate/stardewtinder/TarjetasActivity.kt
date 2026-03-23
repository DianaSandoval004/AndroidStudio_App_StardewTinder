package com.organizate.stardewtinder

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.lorentzos.flingswipe.SwipeFlingAdapterView

class TarjetasActivity : AppCompatActivity() {

    private lateinit var personas: ArrayList<Persona>
    private lateinit var adapter: PersonaAdapter
    private var i = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tarjetas2)

        personas = ArrayList()

        // Solteros de Stardew Valley
        personas.add(
            Persona(
                R.drawable.alex1,
                "Alex",
                23,
                "12/05/2001",
                "Hombre",
                "Fútbol americano, Desayuno inglés",
                "Veracruz, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.emily7,
                "Emily",
                26,
                "02/03/1998",
                "Mujer",
                "Modista, Hamburguesas",
                "Boca Del Río, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.sebastian2,
                "Sebastian",
                23,
                "02/03/2002",
                "Hombre",
                "Programación, Sashimi",
                "Tierra Blanca, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.harvey3,
                "Harvey",
                30,
                "02/03/1994",
                "Hombre",
                "Médico, Cafe caliente",
                "Orizaba, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.haley8,
                "Haley",
                24,
                "03/03/2002",
                "Mujer",
                "Fotografía, Cocos",
                "Alvarado, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.leah9,
                "Leah",
                28,
                "02/03/1998",
                "Mujer",
                "Artista, Ensalada",
                "Xalapa, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.shane4,
                "Shane",
                25,
                "02/03/1999",
                "Hombre",
                "Críar gallinas, Cerveza",
                "Tres Valles, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.maru10,
                "Maru",
                26,
                "02/03/1998",
                "Mujer",
                "Investigar y experimentar, fresas",
                "Tantoyuca, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.elliott5,
                "Elliott",
                29,
                "02/03/1997",
                "Hombre",
                "Escribir, Langostas",
                "Xalapa, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.sam6,
                "Sam",
                22,
                "02/04/2004",
                "Hombre",
                "Tocar la guitara, Pizza",
                "Cordoba, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.penny11,
                "Penny",
                32,
                "02/03/1994",
                "Mujer",
                "Enseñar, Melón",
                "Potrero viejo, Ver., Mex."
            )
        )

        personas.add(
            Persona(
                R.drawable.abigail12,
                "Abigail",
                28,
                "02/03/1998",
                "Mujer",
                "Paranormal, Calabaza",
                "Catemaco, Ver., Mex."
            )
        )

        adapter = PersonaAdapter(this, personas)

        val flingContainer = findViewById<SwipeFlingAdapterView>(R.id.frame)
        flingContainer.adapter = adapter

        flingContainer.setFlingListener(object : SwipeFlingAdapterView.onFlingListener {

            override fun removeFirstObjectInAdapter() {
                val primeraPersona = personas.removeAt(0)
                personas.add(primeraPersona)

                adapter.notifyDataSetChanged()
                //Con lo de abajo se eliminan, con lo de arriba se agregan al final de forma infinita
                //personas.removeAt(0)
                //adapter.notifyDataSetChanged()
            }

            override fun onLeftCardExit(dataObject: Any?) {
                Toast.makeText(this@TarjetasActivity, "No me gusta", Toast.LENGTH_SHORT).show()
            }

            override fun onRightCardExit(dataObject: Any?) {
                Toast.makeText(this@TarjetasActivity, "Me gusta", Toast.LENGTH_SHORT).show()
            }

            override fun onAdapterAboutToEmpty(itemsInAdapter: Int) {
                i++
            }

            override fun onScroll(scrollProgressPercent: Float) {}
        })

        flingContainer.setOnItemClickListener { _, _, _, _ ->
            Toast.makeText(this, "Tocaste la tarjeta", Toast.LENGTH_SHORT).show()
        }
    }
}
