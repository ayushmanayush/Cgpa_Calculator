package com.example.cgpa_calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cgpa_calculator.ui.theme.Cgpa_CalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)
        var v1 = findViewById<EditText>(R.id.ed1)
        var v2 =findViewById<EditText>(R.id.ed2)
        var v3 = findViewById<EditText>(R.id.ed3)
        var btn = findViewById<Button>(R.id.bt)
        btn.setOnClickListener {
            val num1 = v1.text.toString().toDoubleOrNull()
            val num2 = v2.text.toString().toDoubleOrNull()
            val num3 = v3.text.toString().toDoubleOrNull()
            if(num1 != null && num2 != null && num3 != null)
            {
                val cgp = (num1 + num2 +num3) / 30
                val formated = String.format("%.2f",cgp)
                Toast.makeText(this,"Your Cgpa is : "+formated.toString(),Toast.LENGTH_LONG).show()
            }
            else{

                Toast.makeText(this,"Please Enter all details: ", Toast.LENGTH_SHORT).show()
            }
        }
    }
}