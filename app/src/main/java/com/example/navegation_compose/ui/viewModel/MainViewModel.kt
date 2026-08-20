package com.example.navegation_compose.ui.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.navegation_compose.model.Fruit
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    var mensaje by mutableStateOf(value = "Listo")
    
    val fruitList = mutableStateListOf<Fruit>()

    init {
        refreshFruits()
    }

    fun refreshFruits() {
        fruitList.clear()
        fruitList.addAll(
            listOf(
                Fruit("Manzana", "Chilena", "Rojo"),
                Fruit("Plátano", "Tropical", "Amarillo"),
                Fruit("Uva", "Baya", "Morado"),
                Fruit("Naranja", "Cítrico", "Naranja"),
                Fruit("Pera", "Pomácea", "Verde")
            )
        )
    }

    fun ejecuta(){
        viewModelScope.launch {
            mensaje = "Esperando..."

            delay(timeMillis = 3000)

            mensaje = "¡terminado!"
        }
    }
}
