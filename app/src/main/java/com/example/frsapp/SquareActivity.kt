package com.example.frsapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.*
import com.example.frsapp.databinding.ActivitySquareBinding
import kotlin.math.roundToInt
import kotlin.math.sqrt

class SquareActivity : AppCompatActivity() {

    lateinit var binding: ActivitySquareBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySquareBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.submitButton.setOnClickListener {
            getResult()
        }

        binding.infoTextView.setOnClickListener {
            binding.scrollView2.visibility = View.VISIBLE
            binding.infoTextView.visibility = View.GONE
            binding.textView5.visibility = View.VISIBLE
        }

        binding.textView5.setOnClickListener {
            binding.scrollView2.visibility = View.INVISIBLE
            binding.textView5.visibility = View.GONE
            binding.infoTextView.visibility = View.VISIBLE
        }



    }
    private fun getResult() {
        if (binding.etA.text.isNullOrEmpty() || binding.etB.text.isNullOrEmpty() || binding.etC.text.isNullOrEmpty()) {
            Toast.makeText(this@SquareActivity, "შეიყვანეთ ყველა მონაცემი! ", Toast.LENGTH_SHORT).show()
        } else{
            val a: Double = binding.etA.text.toString().toDouble()
            val b: Double = binding.etB.text.toString().toDouble()
            val c: Double = binding.etC.text.toString().toDouble()
            val p:Double = (a+b+c)/2
            val result: Double = sqrt(p*(p-a)*(p-b)*(p-c))

            val resultoff = (result*100.0).roundToInt() / 100.0
            binding.result2TextView.text = "სამკუთხედის ფართობი უდრის: $resultoff"
        }


    }

}