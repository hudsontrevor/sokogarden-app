package com.example.trevor_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code comes here

        //create variables for our views
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescriptionTxt : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView  = findViewById(R.id.product_cost)
        val productImageView : ImageView = findViewById(R.id.product_photo)

        //retrieve product info passed with intent
        val productName = intent.getStringExtra("product_name")
        val productDescription = intent.getStringExtra("product_description")
        val productImage = intent.getStringExtra("product_image")
        val productCost = intent.getIntExtra("product_cost",0)
        val productId = intent.getIntExtra("product_id",0)


        //set data into co_responding views
        productNameTxt.text=productName
        productDescriptionTxt.text=productDescription
        productCostTxt.text="Ksh ${productCost}"

        val imageUrl = "https://kmuturi.alwaysdata.net/static/images/$productImage"
        //use Glide to load image
        Glide.with(applicationContext)
            .load(imageUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImageView)
        //handle mpesa payment
        //find views first
        val phoneTxt : EditText = findViewById(R.id.mpesaTxt)
        val payNowBtn : Button = findViewById(R.id.payBtn)

        payNowBtn.setOnClickListener {
            //define request params
            val data = RequestParams()
            //retrieve data from view
            val phone = phoneTxt.text.toString()
            if (phone.length < 10){
                Toast.makeText(applicationContext,"Enter a valid Number ", Toast.LENGTH_SHORT).show()
            }
            else{
                data.put("phone",phone)
                data.put("amount",productCost)


                val api = "https://kmuturi.alwaysdata.net/api/mpesa_payment"

                //helper
                val helper = ApiHelper(applicationContext)
                helper.post(api,data)


            }

        }


    }
}