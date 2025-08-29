package com.example.myksesion1

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast
import com.example.myksesion1.databinding.ActivityMainBinding
import android.view.View


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val txtn1: Int? get() {
        return binding.txtn1.text.toString().toIntOrNull()
    }
    private val txtn2: Int? get() {
        return binding.txtn2.text.toString().toIntOrNull()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.buttonSum.setOnClickListener { performOperation("+") }
        binding.buttonRes.setOnClickListener { performOperation("-") }
        binding.buttonMul.setOnClickListener { performOperation("*") }
        binding.buttonDiv.setOnClickListener { performOperation("/") }


        binding.txtn1.onFocusChangeListener = View.OnFocusChangeListener { v, hasFocus ->

            if (hasFocus) {
                binding.txtn1.text.clear()
            }
        }
        binding.txtn2.onFocusChangeListener = View.OnFocusChangeListener { v, hasFocus ->
            if (hasFocus) {
                binding.txtn2.text.clear()
            }
        }

    }

    private fun performOperation(operacion: String){
        val n1=txtn1
        val n2=txtn2

        if(n1!=null && n2!=null){
            val resultado= when (operacion){
                "+" -> n1+n2
                "-" -> n1-n2
                "*" -> n1*n2
                "/" -> if(n2!=0) n1.toDouble()/n2 else Double.NaN
                else -> 0.0
            }
            binding.txtResult.setText(resultado.toString())
        }else{
            Toast.makeText(this,"Invalid input",Toast.LENGTH_SHORT).show()
        }
    }
}