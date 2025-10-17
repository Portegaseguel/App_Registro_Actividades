package cl.unab.evaluacion_modulo5.vm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.unab.evaluacion_modulo5.data.ActivityItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _activities = MutableLiveData<List<ActivityItem>>(emptyList())
    val activities: LiveData<List<ActivityItem>> get() = _activities

    fun addActivity(item: ActivityItem) {
        // Simula carga en segundo plano antes de publicar
        viewModelScope.launch {
            delay(200) // procesando…
            val current = _activities.value.orEmpty().toMutableList()
            current.add(0, item)
            _activities.postValue(current)
        }
    }
}
