package com.example.frsapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.frsapp.databinding.ActivityPasswordChangeBinding
import com.google.firebase.auth.FirebaseAuth

class PasswordChangeActivity : AppCompatActivity() {
    lateinit var binding: ActivityPasswordChangeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPasswordChangeBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.changePsBtn.setOnClickListener{
            val newPassword = binding.NewPasswordEditText.text.toString()
            val secPass = binding.SecondPasswordEditText.text.toString()

            if (newPassword.isEmpty() || newPassword.length<5) {
                Toast.makeText(this, "პაროლი უნდა შეიცავდეს მინიმუმ 6 სიმბოლოს", Toast.LENGTH_SHORT).show()
            } else if (newPassword == secPass){
                FirebaseAuth.getInstance().currentUser?.updatePassword(newPassword)
                    ?.addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this, "პაროლი წარმატებით შეიცვალა", Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this, ViewActivity::class.java))
                            finish()
                        }else{
                            Toast.makeText(this, "დაფიქსირდა შეცდომა", Toast.LENGTH_SHORT).show()
                        }
                    }
            }
            else{
                Toast.makeText(this, "პაროლები განსხვავებულია", Toast.LENGTH_SHORT).show()
            }

        }

    }
}