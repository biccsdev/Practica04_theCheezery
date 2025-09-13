package torres.victor.practica04_thecheezery

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import torres.victor.practica04_thecheezery.R
import torres.victor.practica04_thecheezery.RegisterActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val button: Button = findViewById(R.id.button_get_started);

        button.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}