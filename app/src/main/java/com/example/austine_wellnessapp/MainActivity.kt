package com.example.austine_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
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
    private var myInterstitialAd: InterstitialAd?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // code comes here

//        Initialize mobile ads

        MobileAds.initialize(applicationContext)

        // call function to load Interstitial Ad
        loadInterstialAd()
        // Variable for the view to show ad
        val adView: AdView=findViewById(R.id.adview)


        // Variable to store ad received from admob servers
        val adRequest= AdRequest.Builder().build()

        // Show the ad in the UI

        adView.loadAd(adRequest)

        val healthy_recipes_btn : Button =findViewById(R.id.healthy_recipes)
        val nutrition_advice_btn : Button=findViewById(R.id.nutrition_advice)
        val contact_us_btn: Button=findViewById(R.id.contact_us)
        val medication_btn: Button=findViewById(R.id.medication)
        val about_us_btn : Button=findViewById(R.id.about)
        val check_progress_btn: Button=findViewById(R.id.check_progress)
        val daily_motivation_btn : Button=findViewById(R.id.daily_motivation)
        val hydration_alert_btn: Button=findViewById(R.id.hydration_alert)
        val our_services_btn: Button=findViewById(R.id.services)
        val sign_in_btn: Button=findViewById(R.id.signin)
        val sign_up_btn:Button=findViewById(R.id.signup)
        val start_exercise_btn: Button=findViewById(R.id.start_exercise)
        val weekly_goals_btn: Button=findViewById(R.id.weekly_goals)

        healthy_recipes_btn.setOnClickListener {
            val intent= Intent(applicationContext, HealthyRecipesActivity::class.java)
            startActivity(intent)

            // Show Interstitial Ad
            showInterstitialAd()
        }

//        end of healthy_recipes_btn

        nutrition_advice_btn.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdviceActivity::class.java)
            startActivity(intent)

            showInterstitialAd()
        }

//        end of nutrition_advice_btn

        contact_us_btn.setOnClickListener {
            val intent= Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }
//        end of contact_us_btn

        medication_btn.setOnClickListener {
            val intent=Intent(applicationContext, MedicationActivity::class.java)
            startActivity(intent)
        }
        about_us_btn.setOnClickListener {
            val intent= Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }

        check_progress_btn.setOnClickListener {
            val intent= Intent(applicationContext, CheckProgressActivity::class.java)
            startActivity(intent)
        }

        daily_motivation_btn.setOnClickListener {
            val intent= Intent(applicationContext, DailyMotivationActivity::class.java)
            startActivity(intent)
        }

        hydration_alert_btn.setOnClickListener {
            val intent= Intent(applicationContext, HydrationAlertActivity::class.java)
            startActivity(intent)
        }

        our_services_btn.setOnClickListener {
            val intent= Intent(applicationContext, OurServicesActivity::class.java)
            startActivity(intent)
        }

        sign_in_btn.setOnClickListener {
            val intent= Intent(applicationContext, SigninActivity::class.java)
            startActivity(intent)
        }

        sign_up_btn.setOnClickListener {
            val intent= Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }

        start_exercise_btn.setOnClickListener {
            val intent= Intent(applicationContext, StartExerciseActivity::class.java)
            startActivity(intent)
        }

        weekly_goals_btn.setOnClickListener {
            val intent= Intent(applicationContext, WeeklyGoalsActivity::class.java)
            startActivity(intent)
        }
    }

    // function to load interstitial ad
    fun loadInterstialAd() {
        // Request ad from admob servers

        val adRequest= AdRequest.Builder().build()

        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object: InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    myInterstitialAd= ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    myInterstitialAd=null
                }
            }
        )
    }

    // function to show the ad

    fun showInterstitialAd() {
        if (myInterstitialAd != null) {
            myInterstitialAd?.show(this)
        } else {
            Toast.makeText(this,"Ad not loaded", Toast.LENGTH_SHORT).show()
        }
    }

}