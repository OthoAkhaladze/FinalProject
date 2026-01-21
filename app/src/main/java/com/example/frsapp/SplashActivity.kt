package com.example.frsapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.animation.AnimationUtils
import com.example.frsapp.databinding.ActivitySplashBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    lateinit var binding: ActivitySplashBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val ttb = AnimationUtils.loadAnimation(this, R.anim.ttb)
        val btcourse = AnimationUtils.loadAnimation(this, R.anim.btcourse)


        binding.textView6.startAnimation(btcourse)
        binding.imageView2.startAnimation(ttb)
        binding.textView4.startAnimation(ttb)

        CoroutineScope(Dispatchers.Main).launch {
            delay(3200)
            startActivity(Intent(this@SplashActivity, MainActivity::class.java))
            finish()
        }
    }



}