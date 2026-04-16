package com.example.trevor_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //views for variables
        val emailEditTxt : EditText = findViewById(R.id.email)
        val passwordEditTxt : EditText = findViewById(R.id.password)
        val loginBtn : Button = findViewById(R.id.loginBtn)
        //code comes here
        val signUpTxt : TextView = findViewById(R.id.signUpTxt)
        signUpTxt.setOnClickListener {
            startActivity(Intent(applicationContext, SignUpActivty ::class.java))
        }
        //end of sign up txt

        // handle login
        loginBtn.setOnClickListener {
            //api sign in end point
            val api = "https://kmuturi.alwaysdata.net/api/signin"
            //create user form data
            //retrieves text email d password from the views
            val email =  emailEditTxt.text.toString()
            val password = passwordEditTxt.text.toString()
            if (email!=""&&password!=""){
                val userData = RequestParams()
                userData.put("email",email)
                userData.put("password",password)


                //send dat ato server using api helper
                val helper = ApiHelper(applicationContext)
                helper.post_login(api, userData)
            }else{
                Toast.makeText(applicationContext,"Please fill out the form completely", Toast.LENGTH_SHORT).show()
            }


        }
    }
}