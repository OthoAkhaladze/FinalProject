package com.example.frsapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.frsapp.databinding.ActivityCalcBinding
import kotlin.math.pow
import kotlin.math.sqrt


class CalcActivity : AppCompatActivity() {
    lateinit var binding: ActivityCalcBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {

        binding = ActivityCalcBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        var x1 = binding.etx1.text
        var x2 = binding.etx2.text
        var y1 = binding.ety1.text
        var y2 = binding.ety2.text

        binding.submitButton.setOnClickListener {

            if (x1.isNullOrEmpty() || x2.isNullOrEmpty() || y1.isNullOrEmpty() || y2.isNullOrEmpty()) {
                Toast.makeText(this, "შეავსეთ ყველა ველი! ", Toast.LENGTH_SHORT).show()
            }else {
                var x1: Double = x1.toString().toDouble()
                var x2: Double = x2.toString().toDouble()
                var y1: Double = y1.toString().toDouble()
                var y2: Double = y2.toString().toDouble()
                val result = getResult(x1, x2, y1, y2).toString()
                binding.resultTextView.text = "მანძილი უდრის: $result"
            }
        }

    }

    private fun getResult(a: Double, b: Double, c: Double, d: Double): Double {

        return sqrt((b - a).pow(2) + (d - c).pow(2))

    }
    

}