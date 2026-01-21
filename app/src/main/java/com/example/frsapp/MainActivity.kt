package com.example.frsapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.*
import com.example.frsapp.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth
import kotlin.math.log

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)


        if (FirebaseAuth.getInstance().currentUser != null) {
            startActivity(Intent(this, ViewActivity::class.java))
            finish()
        }

        setContentView(binding.root)

        val ttb = AnimationUtils.loadAnimation(this, R.anim.ttb)
        val stb = AnimationUtils.loadAnimation(this, R.anim.stb)
        val btcourse = AnimationUtils.loadAnimation(this, R.anim.btcourse)

        binding.logoImg.startAnimation(ttb)
        binding.helloTextView.startAnimation(ttb)
        binding.subTextView.startAnimation(ttb)
        binding.MailEditText.startAnimation(stb)
        binding.PasswordEditText.startAnimation(stb)
        binding.ResetTextView.startAnimation(stb)
        binding.LoginBtn.startAnimation(btcourse)
        binding.RegisterBtn.startAnimation(btcourse)
        binding.keyIV.startAnimation(stb)






        binding.LoginBtn.setOnClickListener {
            login()
        }


        binding.RegisterBtn.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        binding.ResetTextView.setOnClickListener {
            startActivity(Intent(this, ResetActivity::class.java))
        }


    }

    private fun login() {
        val email = binding.MailEditText.text.toString()
        val password = binding.PasswordEditText.text.toString()

        if (email.isEmpty() ) {
            Toast.makeText(this, "შეიყვანეთ ელექტრონული ფოსტა", Toast.LENGTH_SHORT).show()
        }
        if (password.isEmpty() ) {
            Toast.makeText(this, "შეიყვანეთ პაროლი", Toast.LENGTH_SHORT).show()
        }else{
            FirebaseAuth.getInstance().signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        startActivity(Intent(this, ViewActivity::class.java))
                        finish()
                    } else{
                        Toast.makeText(this, "დაგიქსირდა შეცდომა", Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }


}