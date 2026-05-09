package com.example.mangalist.repository

import com.example.mangalist.model.Manga
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class MangaRepository(private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()) {

    fun getMangas(): Flow<List<Manga>> = callbackFlow {
        val subscription = firestore.collection("mangas")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val mangas = snapshot?.documents?.mapNotNull { it.toObject(Manga::class.java)?.copy(id = it.id) } ?: emptyList()
                trySend(mangas)
            }
        awaitClose { subscription.remove() }
    }

    suspend fun addManga(manga: Manga) {
        firestore.collection("mangas").add(manga).await()
    }

    suspend fun deleteManga(mangaId: String) {
        firestore.collection("mangas").document(mangaId).delete().await()
    }
}
