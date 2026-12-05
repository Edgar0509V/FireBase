package com.example.firebase.network

import com.example.firebase.model.FirebaseResponse
import com.example.firebase.model.Persona
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface FirebaseApiService {

    // 1. INSERTAR (POST a la URL/personas.json)
    @POST("personas.json")
    suspend fun insertarPersona(@Body persona: Persona): Response<FirebaseResponse>

    // 2. LISTAR (GET a la URL/personas.json)
    @GET("personas.json")
    suspend fun obtenerPersonas(): Response<Map<String, Persona>?>

    // 3. ACTUALIZAR (PUT a la URL/personas/{id}.json)
    @PUT("personas/{id}.json")
    suspend fun actualizarPersona(
        @Path("id") id: String,
        @Body persona: Persona
    ): Response<Persona>

    // 4. ELIMINAR (DELETE a la URL/personas/{id}.json)
    @DELETE("personas/{id}.json")
    suspend fun eliminarPersona(@Path("id") id: String): Response<Void>
}
