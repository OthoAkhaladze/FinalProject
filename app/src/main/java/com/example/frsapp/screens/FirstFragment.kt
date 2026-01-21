package com.example.frsapp.screens

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.FragmentTransaction
import com.bumptech.glide.Glide
import com.example.frsapp.*
import com.example.frsapp.R
import com.example.frsapp.databinding.FragmentFirstBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: DatabaseReference


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)
        db = FirebaseDatabase.getInstance().getReference("UserInfo")


        binding.ChangePasswordBtn.setOnClickListener {
            startActivity(Intent(activity, PasswordChangeActivity::class.java))
        }


        binding.LogOutBtn.setOnClickListener {

            val builder = AlertDialog.Builder(requireActivity())
            builder.setTitle("გასვლა")
            builder.setMessage("ნამდვილად გსურთ გასვლა?")

            builder.setPositiveButton("დიახ") { dialog, i ->
                FirebaseAuth.getInstance().signOut()
                startActivity(Intent(activity, MainActivity::class.java))
                activity?.finish()
                dialog.dismiss()
            }

            builder.setNegativeButton("არა") { dialog, i ->
                dialog.dismiss()

            }

            builder.show()

        }


        binding.SaveBtn.setOnClickListener {
            val name = binding.NameEditText.text.toString()
            val url = binding.UrlEditText.text.toString()

            val personInfo = PersonInfo(name, url)

            if (binding.NameEditText.text.isNullOrEmpty()) {
                Toast.makeText(activity, "დაწყებისთვის შეიყვანეთ თქვენი სახელი", Toast.LENGTH_SHORT)
                    .show()
            } else {

                if (FirebaseAuth.getInstance().currentUser?.uid != null) {
                    db.child(FirebaseAuth.getInstance().currentUser?.uid!!).setValue(personInfo)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(activity, "Success!", Toast.LENGTH_SHORT).show()
                                binding.NameEditText.text = null
                                binding.UrlEditText.text = null
                            } else {
                                Toast.makeText(activity, "Error!", Toast.LENGTH_SHORT).show()
                            }

                        }

                }

            }


        }



        if (FirebaseAuth.getInstance().currentUser != null) {
            db.child(FirebaseAuth.getInstance().currentUser?.uid!!).addValueEventListener(object :
                ValueEventListener {
                @SuppressLint("SuspiciousIndentation")
                override fun onDataChange(snapshot: DataSnapshot) {
                    val p = snapshot.getValue(PersonInfo::class.java)

                    if (p != null) {
                        binding.HelloText.text = "${p.name},  გამარჯობა"

                        Glide.with(requireActivity())
                            .load(p.url)
                            .centerCrop()
                            .placeholder(R.drawable.ic_launcher_foreground)
                            .into(binding.avaImageView)
                    }
                }



                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(activity, "შეცდომა მოხდა!", Toast.LENGTH_SHORT).show()
                }

            })
        }


    }
    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }



}