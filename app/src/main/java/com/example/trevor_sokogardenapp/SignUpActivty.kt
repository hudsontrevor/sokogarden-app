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

class SignUpActivty : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up_activty)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code cones here
        //create variables for our views
        val signUpBtn : Button = findViewById(R.id.signUp_btn)
        val usernameEditText : EditText = findViewById(R.id.username)
        val passwordEditText : EditText = findViewById(R.id.password)
        val emailEditText : EditText = findViewById(R.id.email)
        val phoneEditText : EditText = findViewById(R.id.phone)
        val signInTxt : TextView = findViewById(R.id.signIN_txt)


        signInTxt.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity :: class.java)
            startActivity(intent)
        }
        //end of intent to signin activity


        //handle signup

        signUpBtn.setOnClickListener {
            //var to store data
            //individual values for email password and ect are defined in the method put
            val username = usernameEditText.text.toString()
            val password = passwordEditText.text.toString()
            val phone = phoneEditText.text.toString()
            val email = emailEditText.text.toString()

            if (username !=""&& email !=""&&password!=""&&phone!="" ){

                val userData = RequestParams()
                userData.put("username",username)
                userData.put("password",password)
                userData.put("phone",phone)
                userData.put("email",email)


                val api = "https://kmuturi.alwaysdata.net/api/signup"
                //use api helper to send data to server
                val helper = ApiHelper(applicationContext)
                helper.post(api,userData)

            }else{
                Toast.makeText(applicationContext,"Please fill out the form completely", Toast.LENGTH_SHORT).show()
            }

        }


    }
}