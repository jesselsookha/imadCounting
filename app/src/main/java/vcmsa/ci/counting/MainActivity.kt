package vcmsa.ci.counting

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var tvCounter : TextView
    private lateinit var btnIncrement : Button
    private lateinit var btnDecrement: Button
    private lateinit var btnLoop: Button
    private lateinit var tvResult : TextView
    private var intCount  = 0
    private var intAccumulatedTotal = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvCounter = findViewById(R.id.tvCounter)
        btnIncrement = findViewById(R.id.btnIncrement)
        btnDecrement = findViewById(R.id.btnDecrement)
        btnLoop = findViewById(R.id.btnLoop)
        tvResult = findViewById(R.id.tvResult)

        btnIncrement.setOnClickListener{
            intCount++ // intCount = intCount + 1

            // intCount += 2 // intCount = intCount + 2
            tvCounter.text = "Counter: $intCount"
        }

        btnDecrement.setOnClickListener{
            intCount--
            tvCounter.text = "Counter: $intCount"
        }

        btnLoop.setOnClickListener {
            val intLoopCount = 10

            // for (i in 1..10)
            for (i in 1 until intLoopCount){
                // intAccumulatedTotal = intAccumulatedTotal + i
                intAccumulatedTotal += i
            }
        }
    }
}




