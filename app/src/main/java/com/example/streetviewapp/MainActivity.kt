package com.example.streetviewapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.widget.AutocompleteSupportFragment
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener

class MainActivity : AppCompatActivity() {

    private var origemSelecionada: String? = null
    private var destinoSelecionado: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar Places
        if (!Places.isInitialized()) {
            Places.initialize(applicationContext, "AIzaSyAsRJ7saJHtt9ztHisvUvE8y71YD-Acrsk")
        }

        // Origem
        val autocompleteOrigem = supportFragmentManager
            .findFragmentById(R.id.autocomplete_origem) as AutocompleteSupportFragment
        autocompleteOrigem.setPlaceFields(listOf(Place.Field.ID, Place.Field.NAME, Place.Field.ADDRESS))
        autocompleteOrigem.setHint("Origem")
        autocompleteOrigem.setOnPlaceSelectedListener(object : PlaceSelectionListener {
            override fun onPlaceSelected(place: Place) {
                origemSelecionada = place.address
            }

            override fun onError(status: com.google.android.gms.common.api.Status) {
                Toast.makeText(this@MainActivity, "Erro: $status", Toast.LENGTH_SHORT).show()
            }
        })

        // Destino
        val autocompleteDestino = supportFragmentManager
            .findFragmentById(R.id.autocomplete_destino) as AutocompleteSupportFragment
        autocompleteDestino.setPlaceFields(listOf(Place.Field.ID, Place.Field.NAME, Place.Field.ADDRESS))
        autocompleteDestino.setHint("Destino")
        autocompleteDestino.setOnPlaceSelectedListener(object : PlaceSelectionListener {
            override fun onPlaceSelected(place: Place) {
                destinoSelecionado = place.address
            }

            override fun onError(status: com.google.android.gms.common.api.Status) {
                Toast.makeText(this@MainActivity, "Erro: $status", Toast.LENGTH_SHORT).show()
            }
        })

        // Botão confirmar
        val btnConfirmar = findViewById<Button>(R.id.btnConfirmar)
        btnConfirmar.setOnClickListener {
            if (origemSelecionada.isNullOrEmpty() || destinoSelecionado.isNullOrEmpty()) {
                Toast.makeText(this, "Selecione origem e destino!", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, StreetViewActivity::class.java)
                intent.putExtra("origemPlaceId", origemPlaceId)   // vamos salvar também o ID
                intent.putExtra("destinoPlaceId", destinoPlaceId)
                startActivity(intent)
            }
        }
    }
}
