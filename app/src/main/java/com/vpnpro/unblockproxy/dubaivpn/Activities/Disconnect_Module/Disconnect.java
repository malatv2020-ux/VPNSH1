package com.vpnpro.unblockproxy.dubaivpn.Activities.Disconnect_Module;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdView;
import com.vpnpro.unblockproxy.dubaivpn.Activities.DataManager;
import com.vpnpro.unblockproxy.dubaivpn.Activities.MainApplication;
import com.vpnpro.unblockproxy.dubaivpn.PrefManager;
import com.vpnpro.unblockproxy.dubaivpn.R;



public class Disconnect extends AppCompatActivity {
    Toolbar toolbar_disconnected;

    ImageView ratingBar_2;
    ImageView toolbar_back_button;

    RatingBar ratingBar;
    LinearLayout dis_linear_value;
    SharedPreferences dis_sharedPreferences;
    private RelativeLayout layout;
    private AdView mAdView;
    private PrefManager prefManager;
    public static int SpinerIndex = 0;

    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.disconnect);
        if (DataManager.ADMOB_ENABLE) {

            if (MainApplication.mInterstitialAd != null) {
                MainApplication.mInterstitialAd.show(Disconnect.this);
            } else {
//                MainApplication.load_rinterstitial_Ad();
//                if (MainApplication.mInterstitialAd != null) {
//                    MainApplication.mInterstitialAd.show(Disconnect.this);
//                }

            }
        }
      /*  Initbanner();*/
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        //RelativeLayout nativeAdLayout = findViewById(R.id.disconnectnative);
      //  AdsUtility.loadNativeAd(Disconnect.this, nativeAdLayout, R.layout.native_ad_layout);

        ratingBar_2 = findViewById(R.id.ratingBar_2);
        dis_linear_value = findViewById(R.id.dis_linear_value);
        ratingBar = findViewById(R.id.ratingbar);
        toolbar_disconnected = findViewById(R.id.toolbar_disconnected);
        toolbar_disconnected.setTitleTextColor(Color.WHITE);
        toolbar_back_button = findViewById(R.id.toolbar_back_button);
        dis_linear_value.setVisibility(View.VISIBLE);
        toolbar_back_button.setOnClickListener(view -> onBackPressed());


        Glide.with(Disconnect.this).load(R.drawable.my_rating).into(ratingBar_2);
        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {

                if (ratingBar.getRating() >= 4) {
                    Disconnect.this.startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("http://play.google.com/store/apps/details?id=" + Disconnect.this.getPackageName())));
                }


            }
        });
    }



    @SuppressLint("SourceLockedOrientationActivity")
    @Override
    protected void onPause() {

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        }
        super.onPause();
    }


    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onRestart() {
        ratingBar.setRating(0);
        super.onRestart();
    }


    @Override
    public void onBackPressed() {
        Disconnect.this.finish();
        super.onBackPressed();
    }

/*
    public void Initbanner() {

        if (DataManager.ADMOB_ENABLE) {

            View adContainer_admob = findViewById(R.id.bannerAddisconnect);
            mAdView = new AdView(this);
            mAdView.setAdSize(AdSize.LARGE_BANNER);
            mAdView.setAdUnitId(DataManager.Banner_Ad_ID);
            ((RelativeLayout) adContainer_admob).addView(mAdView);
            AdRequest adRequest = new AdRequest.Builder().build();
            mAdView.loadAd(adRequest);

        }

    }
*/
}
