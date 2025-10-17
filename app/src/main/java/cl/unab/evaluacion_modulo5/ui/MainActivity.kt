package cl.unab.evaluacion_modulo5.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import cl.unab.evaluacion_modulo5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.topAppBar)
    }

    override fun onStart() { super.onStart(); android.util.Log.d("MainActivity", "onStart") }
    override fun onResume() { super.onResume(); android.util.Log.d("MainActivity", "onResume") }
    override fun onPause() { super.onPause(); android.util.Log.d("MainActivity", "onPause") }
    override fun onStop() { super.onStop(); android.util.Log.d("MainActivity", "onStop") }
    override fun onDestroy() { super.onDestroy(); android.util.Log.d("MainActivity", "onDestroy") }
}

