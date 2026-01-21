package com.example.frsapp.screens

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.frsapp.*
import com.example.frsapp.databinding.FragmentFirstBinding
import com.example.frsapp.databinding.FragmentSecondBinding

class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        val view = binding.root
        return view


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.pifagorTextView.setOnClickListener {
            startActivity(Intent(activity, PethagorActivity::class.java))
        }

        binding.squareTextView.setOnClickListener {
            startActivity(Intent(activity, SquareActivity::class.java))
        }

        binding.eqTextView.setOnClickListener {
            startActivity(Intent(activity, eqActivity::class.java))
        }
        binding.pointTextView.setOnClickListener {
            startActivity(Intent(activity, CalcActivity::class.java))
        }

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}