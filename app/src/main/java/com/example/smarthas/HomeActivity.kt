package com.example.smarthas

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Referenciando os campos
        val txtPressao = findViewById<TextView>(R.id.txtPressao)
        val txtBpm = findViewById<TextView>(R.id.txtBpm)
        val txtTemp = findViewById<TextView>(R.id.txtTemp)
        val txtSteps = findViewById<TextView>(R.id.txtSteps)
        val txtActivity = findViewById<TextView>(R.id.txtActivity)

        // Simulando dados recebidos de um sensor/API
        txtPressao.text = "118/79"
        txtBpm.text = "72 BPM"
        txtTemp.text = "36.4 °C"
        txtSteps.text = "6.124"
        txtActivity.text = "Ativo"
    }
}