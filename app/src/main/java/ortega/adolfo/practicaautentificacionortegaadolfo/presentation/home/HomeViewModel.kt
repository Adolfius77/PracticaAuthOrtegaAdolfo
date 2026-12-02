package ortega.adolfo.practicaautentificacionortegaadolfo.presentation.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import ortega.adolfo.practicaautentificacionortegaadolfo.presentation.model.Artist

class HomeViewModel : ViewModel() {

    // La base de datos es una instancia de Firebase
    private val db: FirebaseFirestore = Firebase.firestore

    private val _artist = MutableStateFlow<List<Artist>>(emptyList())
    val artist: StateFlow<List<Artist>> = _artist

    init {
        repeat(20) {
            loadData()
        }
        getArtists()
    }


    private fun loadData() {
        val random = (1..10000).random()
        val artist = Artist(
            name = "Random $random",
            description = "Descripción random número $random",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTwyXeKDN29AmZgZPLS7n0Bepe8QmVappBwZCeA3XWEbWNdiDFB"
        )
        db.collection("artists")
            .add(artist)
            .addOnSuccessListener { Log.i("aris", "SUCCESS") }
            .addOnFailureListener { Log.i("aris", "FAILURE ${it.message}") }
    }

    // Leer de la Database
    private fun getArtists() {
        viewModelScope.launch {
            val result: List<Artist> = withContext(Dispatchers.IO) {
                getAllArtists()
            }
            _artist.value = result
        }
    }

    private suspend fun getAllArtists(): List<Artist> {
        return try {
            db.collection("artists").get().await().documents.mapNotNull { snapshot ->
                snapshot.toObject(Artist::class.java)
            }
        } catch (e: Exception) {
            Log.i("aris", e.toString())
            emptyList()
        }
    }
}
