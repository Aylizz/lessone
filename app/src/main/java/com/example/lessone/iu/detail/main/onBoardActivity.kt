package com.example.lessone.iu.detail.main

import com.example.lessone.iu.detail.main.on_boardd.onBoardingPreferences

class OnBoardActivity : AppCompatActivity() {

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_onboard)

            findViewById<Button>(R.id.btnStart).setOnClickListener {

                onBoardingPreferences.setOnboardShown(this)

                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
