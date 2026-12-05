package com.example.firebase.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firebase.model.Persona
import com.example.firebase.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PersonaViewModel : ViewModel() {
    private val api = RetrofitClient.apiService

    private val _listaPersonas = MutableStateFlow<List<Persona>>(emptyList())
    val listaPersonas: StateFlow<List<Persona>> = _listaPersonas

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando

    private val _mensajeError = MutableStateFlow<String?>(null)
    val mensajeError: StateFlow<String?> = _mensajeError

    init {
        cargarPersonas()
    }

    // LISTAR (Obtener datos desde Firebase URL)
    fun cargarPersonas() {
        viewModelScope.launch {
            _cargando.value = true
            _mensajeError.value = null
            try {
                val response = api.obtenerPersonas()
                if (response.isSuccessful) {
                    val map = response.body()
                    val lista = map?.map { (key, value) ->
                        value.copy(id = key)
                    } ?: emptyList()
                    _listaPersonas.value = lista
                } else {
                    _mensajeError.value = "Error al obtener datos: ${response.code()}"
                }
            } catch (e: Exception) {
                _mensajeError.value = "Error de conexión: ${e.localizedMessage}"
            } finally {
                _cargando.value = false
            }
        }
    }

    // INSERTAR (Enviar datos a Firebase URL)
    fun insertarPersona(nombre: String, edad: Int) {
        viewModelScope.launch {
            _cargando.value = true
            _mensajeError.value = null
            try {
                val nuevaPersona = Persona(nombre = nombre, edad = edad)
                val response = api.insertarPersona(nuevaPersona)
                if (response.isSuccessful) {
                    cargarPersonas()
                } else {
                    _mensajeError.value = "Error al guardar: ${response.code()}"
                }
            } catch (e: Exception) {
                _mensajeError.value = "Error de conexión: ${e.localizedMessage}"
            } finally {
                _cargando.value = false
            }
        }
    }

    // ELIMINAR (Eliminar registro de Firebase URL)
    fun eliminarPersona(id: String) {
        viewModelScope.launch {
            _cargando.value = true
            _mensajeError.value = null
            try {
                val response = api.eliminarPersona(id)
                if (response.isSuccessful) {
                    cargarPersonas()
                } else {
                    _mensajeError.value = "Error al eliminar: ${response.code()}"
                }
            } catch (e: Exception) {
                _mensajeError.value = "Error de conexión: ${e.localizedMessage}"
            } finally {
                _cargando.value = false
            }
        }
    }
}
