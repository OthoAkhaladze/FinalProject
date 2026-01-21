package com.example.frsapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.frsapp.databinding.ActivityResetBinding
import com.google.firebase.auth.FirebaseAuth

class ResetActivity : AppCompatActivity() {
    lateinit var binding: ActivityResetBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityResetBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)



        binding.ResetBtn.setOnClickListener{
            val resetEmail = binding.ResetEditText.text.toString()
            if (resetEmail.isEmpty()) {

                Toast.makeText(this, "შეიყვანეთ ელექტრონული ფოსტა", Toast.LENGTH_SHORT).show()
            }else{
                FirebaseAuth.getInstance().sendPasswordResetEmail(resetEmail)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this, "მონაცემები გაიგზავნა თქვენს ფოსტაზე", Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this, MainActivity::class.java))
                            finish()
                        }else{
                            Toast.makeText(this, "დაფიქსირდა შეცდომა", Toast.LENGTH_SHORT).show()
                        }
                    }
            }
        }

    }

}