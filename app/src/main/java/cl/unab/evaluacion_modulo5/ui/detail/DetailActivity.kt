package cl.unab.evaluacion_modulo5.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import cl.unab.evaluacion_modulo5.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var b: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(b.root)

        title = "Detalle"

        val name = intent.getStringExtra(EXTRA_NAME).orEmpty()
        val date = intent.getStringExtra(EXTRA_DATE).orEmpty()
        val time = intent.getStringExtra(EXTRA_TIME).orEmpty()
        val desc = intent.getStringExtra(EXTRA_DESC).orEmpty()

        b.tvName.text = name
        b.tvDate.text = date
        b.tvTime.text = time
        b.tvDesc.text = desc
    }

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_DATE = "extra_date"
        const val EXTRA_TIME = "extra_time"
        const val EXTRA_DESC = "extra_desc"
    }

    override fun onStart() { super.onStart(); android.util.Log.d("DetailActivity", "onStart") }
    override fun onResume() { super.onResume(); android.util.Log.d("DetailActivity", "onResume") }
    override fun onPause() { super.onPause(); android.util.Log.d("DetailActivity", "onPause") }
    override fun onStop() { super.onStop(); android.util.Log.d("DetailActivity", "onStop") }
    override fun onDestroy() { super.onDestroy(); android.util.Log.d("DetailActivity", "onDestroy") }


}
