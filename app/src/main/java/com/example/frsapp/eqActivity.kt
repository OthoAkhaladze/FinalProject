package com.example.frsapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.frsapp.databinding.ActivityEqBinding
import kotlin.math.pow
import kotlin.math.sqrt

class eqActivity : AppCompatActivity() {

    lateinit var binding: ActivityEqBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        binding = ActivityEqBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)



        binding.submitButton.setOnClickListener {

            if (binding.etA.text.isEmpty() || binding.etB.text.isEmpty() || binding.etC.text.isEmpty()) {
                Toast.makeText(this, "ცარიელი ველი!", Toast.LENGTH_SHORT).show()
            } else {
                var a = binding.etA.text.toString().toDouble()
                var b = binding.etB.text.toString().toDouble()
                var c = binding.etC.text.toString().toDouble()


                fun discriminant():Double {
                    return b.pow(2) - 4 * a * c
                }

                var resultDisc: Double = discriminant()
                fun quadraticRootProduct(): ArrayList<Double> {

                    val sd = sqrt(resultDisc)
                    val x1 = (-b + sd) / (2 * a)
                    val x2 = (-b - sd) / (2 * a)
                    var arrayRes = arrayListOf(x1, x2)
                    return arrayRes
                }

                var x1: Double = quadraticRootProduct()[0]
                var x2: Double = quadraticRootProduct()[1]


                binding.discTextView.text = "დისკრიმინანტი უდრის: $resultDisc"
                if (resultDisc<0) {
                    binding.resTextView.text = "ამონახსნი არ აქვს, D<0"
                }else {
                    binding.resTextView.text = "x1 = $x1, x2 = $x2"

                }



            }


        }
    }
}