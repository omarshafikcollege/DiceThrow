package edu.temple.dicethrow

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if(savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainerView,
                    DieFragment.newInstance(6))
                .replace(R.id.fragmentContainerView2,
                    DieFragment.newInstance(10))
                .commit()
        }

        val rollButton = findViewById<Button>(R.id.rollDiceButton)

        rollButton.setOnClickListener {
            val dieFragment1 = supportFragmentManager.findFragmentById(R.id.fragmentContainerView) as? DieFragment
            dieFragment1?.throwDie()

            val dieFragment2 = supportFragmentManager.findFragmentById(R.id.fragmentContainerView2) as? DieFragment
            dieFragment2?.throwDie()
        }
    }
}