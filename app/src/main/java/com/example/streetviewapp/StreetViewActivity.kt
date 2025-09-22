package com.example.streetviewapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.StreetViewPanorama
import com.google.android.gms.maps.StreetViewPanoramaOptions
import com.google.android.gms.maps.StreetViewPanoramaView
import com.google.android.gms.maps.model.LatLng
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.FetchPlaceRequest
import com.google.android.libraries.places.api.net.PlacesClient

class StreetViewActivity : AppCompatActivity() {

    private lateinit var streetViewPanoramaView: StreetViewPanoramaView
    private lateinit var placesClient: PlacesClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_street_view)

        // Inicializa Places
        if (!Places.isInitialized()) {
            Places.initialize(applicationContext, "AIzaSyAsRJ7saJHtt9ztHisvUvE8y71YD-Acrsk")
        }
        placesClient = Places.createClient(this)

        streetViewPanoramaView = findViewById(R.id.streetViewPanoramaView)
        streetViewPanoramaView.onCreate(savedInstanceState)

        val origemPlaceId = intent.getStringExtra("origemPlaceId")
        val destinoPlaceId = intent.getStringExtra("destinoPlaceId")

        // Exemplo: começa mostrando a origem
        origemPlaceId?.let { carregarStreetView(it) }
    }

    private fun carregarStreetView(placeId: String) {
        val request = FetchPlaceRequest.builder(placeId, listOf(com.google.android.libraries.places.api.model.Place.Field.LAT_LNG)).build()

        placesClient.fetchPlace(request).addOnSuccessListener { response ->
            val place = response.place
            val latLng = place.latLng
            if (latLng != null) {
                streetViewPanoramaView.getStreetViewPanoramaAsync { panorama: StreetViewPanorama ->
                    panorama.setPosition(latLng)
                }
            }
        }.addOnFailureListener {
            it.printStackTrace()
        }
    }

    override fun onResume() {
        super.onResume()
        streetViewPanoramaView.onResume()
    }

    override fun onPause() {
        super.onPause()
        streetViewPanoramaView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        streetViewPanoramaView.onDestroy()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        streetViewPanoramaView.onLowMemory()
    }
}
