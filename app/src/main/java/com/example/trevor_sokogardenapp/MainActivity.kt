package com.example.trevor_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    //initialize var for interstitial ad
    var myInterstitialAd : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // need to load interstitial ads
        loadInterstitialAd()
        MobileAds.initialize(applicationContext)
        val adRequest = AdRequest.Builder().build()
        val adView : AdView = findViewById(R.id.adView)
        adView.loadAd(adRequest)
        // sign in btn functionality
        val signInBtn : Button = findViewById(R.id.signin)
        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext , SignInActivity :: class.java)
            showInterstitialAd()
            startActivity(intent)
        }
        // sign up btn functionality

        val signUpBtn : Button = findViewById(R.id.signup)
        signUpBtn.setOnClickListener {
            val intent = Intent (applicationContext , SignUpActivty :: class.java)
            showInterstitialAd()
            startActivity(intent)
        }


        val contactUsBtn : Button = findViewById(R.id.contactus)
        contactUsBtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity :: class.java)
            startActivity(intent)
        }

//
        val prefs = getSharedPreferences("user_session",MODE_PRIVATE)
        val userName = prefs.getString("username",null)
        val userNameTxt : TextView = findViewById(R.id.userName_txt)
        val logOutBtn : Button = findViewById(R.id.logout)
        logOutBtn.setOnClickListener {
            getSharedPreferences("user_session",MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
        if (userName!=null){
            userNameTxt.text = "Welcome $userName"
            signInBtn.visibility = View.GONE
            signUpBtn.visibility = View.GONE
            logOutBtn.visibility = View.VISIBLE

        }else {
            userNameTxt.visibility = View.GONE
            signInBtn.visibility = View.VISIBLE
            signUpBtn.visibility = View.VISIBLE
            logOutBtn.visibility = View.GONE
        }
        //find views
        val recyclerView : RecyclerView = findViewById(R.id.recyclerView)
        val progressBar : ProgressBar = findViewById(R.id.progressBar)
        val api = "https://kmuturi.alwaysdata.net/api/get_products"
        val helper = ApiHelper(applicationContext)

        helper.loadProducts(api,recyclerView,progressBar)



        //CODE ENDS HERE
        }



    //   need to fun to load interstitial ad and fun to show ad
    fun loadInterstitialAd (){
        val adRequest : AdRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            this,
            "ca-app-pub-2564728430050123/1385686743",
            adRequest,
            object: InterstitialAdLoadCallback(){
                override fun onAdLoaded(ad: InterstitialAd) {
                    myInterstitialAd = ad

                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    myInterstitialAd = null

                }
            }
        )
    }

    fun showInterstitialAd(){
        if (myInterstitialAd!=null){
            myInterstitialAd?.show(this)

        }else{
            Toast.makeText(this , "Ad failed to load " , Toast.LENGTH_SHORT).show()

        }
    }

}