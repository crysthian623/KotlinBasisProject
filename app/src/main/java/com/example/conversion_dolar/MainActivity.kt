package com.example.conversion_dolar

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {


    private lateinit var dollarText: EditText
    private lateinit var resultTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        dollarText = findViewById(R.id.dollarText)
        resultTextView = findViewById(R.id.resultTextView)
    }


    fun convertCurrency(view: View) {

        if (dollarText.text.isNotEmpty()) {

            val dollarValue = dollarText.text.toString().toFloat()


            val euroValue = dollarValue * 0.85f


            resultTextView.text = String.format("%.2f euros", euroValue)
        } else {

            resultTextView.text = getString(R.string.no_value_string)
        }
    }
}