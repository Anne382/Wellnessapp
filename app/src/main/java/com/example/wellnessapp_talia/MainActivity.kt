package com.example.wellnessapp_talia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback



class MainActivity : AppCompatActivity() {
//    local variables for interstitial ad
    private var mInterstitialAd: InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        initialize banner ad
        MobileAds.initialize(this)
        val adView = findViewById<AdView>(R.id.adView)
        val adRequest = AdRequest.Builder().build();
        adView.loadAd(adRequest)
//        call the interstitial ad function
        loadInterstitialAd()
//        find view by id
        val healthy_recipes = findViewById<Button>(R.id.healthy_recipes);
        healthy_recipes.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipes::class.java);
            startActivity(intent)
            showInterstitialAd()
        }
        val nutrition_advice = findViewById<Button>(R.id.nutrition_advice);
        nutrition_advice.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdvice::class.java);
            startActivity(intent)
        }
        val meditation = findViewById<Button>(R.id.meditation);
        meditation.setOnClickListener {
            val intent = Intent(applicationContext, Meditation::class.java);
            startActivity(intent)
        }
        val hydrationAlert = findViewById<Button>(R.id.hydration_alert);
        hydrationAlert.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlert::class.java);
            startActivity(intent)
        }
        val StartExercise = findViewById<Button>(R.id.start_exercise);
        StartExercise.setOnClickListener {
            val intent = Intent(applicationContext, StartExercise::class.java);
            startActivity(intent)
        }
        val DailyMotivation = findViewById<Button>(R.id.daily_motivation);
        DailyMotivation.setOnClickListener {
            val intent = Intent(applicationContext, DailyMotivation::class.java);
            startActivity(intent)
        }
    }

//    interstitial ad implementation
fun loadInterstitialAd(){
    val adRequest= AdRequest.Builder().build()
//    using the interstitial ad object
    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object  : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                super.onAdLoaded(ad)
                mInterstitialAd = ad;
            }

            override fun onAdFailedToLoad(ad: LoadAdError) {
                super.onAdFailedToLoad(ad)
                mInterstitialAd=null
            }

        }
    )


}

//  function to validate if ad was loaded
fun showInterstitialAd(){
    if(mInterstitialAd != null){
        mInterstitialAd?.show(this)
    }
}
}