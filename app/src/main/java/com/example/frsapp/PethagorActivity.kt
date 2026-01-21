package com.example.frsapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.*
import com.example.frsapp.databinding.ActivityPethagorBinding
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sqrt

class PethagorActivity : AppCompatActivity() {


    private lateinit var binding: ActivityPethagorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPethagorBinding.inflate(layoutInflater)
        setContentView(binding.root)




        binding.submitButton.setOnClickListener {
            getResult()
        }

        binding.infoTextView.setOnClickListener {
            binding.scrollView3.visibility = View.VISIBLE
            binding.infoTextView.visibility = View.GONE
            binding.textView5.visibility = View.VISIBLE
        }

        binding.textView5.setOnClickListener {
            binding.scrollView3.visibility = View.INVISIBLE
            binding.textView5.visibility = View.GONE
            binding.infoTextView.visibility = View.VISIBLE
        }



    }

    private fun getResult() {
        if (binding.editTextA.text.isNullOrEmpty() || binding.editTextB.text.isNullOrEmpty()) {
            Toast.makeText(this@PethagorActivity, "შეიყვანეთ ყველა მონაცემი!", Toast.LENGTH_SHORT).show()
        }else {
            val a:Double = binding.editTextA.text.toString().toDouble()
            val b:Double = binding.editTextB.text.toString().toDouble()
            var result = sqrt(a.pow(2) + b.pow(2))
            var resultoff = (result*100.0).roundToInt() / 100.0
            binding.resultTextView.text = "ჰიპოტენუზა(C)  უდრის: $resultoff"
        }
    }


}