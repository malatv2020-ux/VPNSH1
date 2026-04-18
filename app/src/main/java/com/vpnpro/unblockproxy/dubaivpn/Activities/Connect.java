package com.vpnpro.unblockproxy.dubaivpn.Activities;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.vpnpro.unblockproxy.dubaivpn.Activities.browser.PrivateBrowser;
import com.vpnpro.unblockproxy.dubaivpn.R;

import java.util.ArrayList;
import java.util.List;


public class Connect extends AppCompatActivity {
    Toolbar toolbar_vpn_connected;

    ImageView toolbar_back_button;


    LinearLayout browserly;
    private LinearLayout pro_btns;


    @SuppressLint({"SourceLockedOrientationActivity", "SetTextI18n"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.vpn_connected_feature);
        browserly = findViewById(R.id.browser_layout);
        pro_btns = findViewById(R.id.pro_btn);
        if (DataManager.ADMOB_ENABLE) {

            if (MainApplication.mInterstitialAd != null) {
                MainApplication.mInterstitialAd.show(Connect.this);
            } else {
//                MainApplication.load_rinterstitial_Ad();
//                if (MainApplication.mInterstitialAd != null) {
//                    MainApplication.mInterstitialAd.show(Connect.this);
//                }

            }
        }



       /* if (DataManager.ADMOB_ENABLE) {

            if (MainApplication.mInterstitialAd != null) {
                MainApplication.mInterstitialAd.show(Connect.this);
            } else {
                MainApplication.load_rinterstitial_Ad();
                if (MainApplication.mInterstitialAd != null) {
                    MainApplication.mInterstitialAd.show(Connect.this);
                }

            }
        }*/
        //Initbanner();
      /*  RelativeLayout nativeAdLayout = findViewById(R.id.connectnative);
        AdsUtility.loadNativeAd(Connect.this, nativeAdLayout, R.layout.native_ad_layout);*/
        if (!DataManager.ADMOB_ENABLE) {

            pro_btns.setVisibility(View.GONE);
        } else {
            pro_btns.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    //Premium_dialog dialog = new Premium_dialog(Connect.this, R.style.AppTheme);
                  //  dialog.show();

                    Intent intent = new Intent(Connect.this, Mysubcription.class);
                    startActivity(intent);

                }
            });
        }



        toolbar_vpn_connected = findViewById(R.id.toolbar_vpn_connected);
        toolbar_vpn_connected.setTitleTextColor(Color.WHITE);
        toolbar_back_button = findViewById(R.id.tb_back_button);



        List<Animator> animList = new ArrayList<>();
        ObjectAnimator anim = ObjectAnimator.ofFloat(browserly, "scaleX", 0.92f);
        anim.setRepeatCount(ObjectAnimator.INFINITE);
        anim.setRepeatMode(ObjectAnimator.REVERSE);
        animList.add(anim);

        anim = ObjectAnimator.ofFloat(browserly, "scaleY", 0.92f);
        anim.setRepeatCount(ObjectAnimator.INFINITE);
        anim.setRepeatMode(ObjectAnimator.REVERSE);
        animList.add(anim);

        AnimatorSet animButton = new AnimatorSet();
        animButton.playTogether(animList);
        animButton.setDuration(400);
        animButton.start();
        browserly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Connect.this, PrivateBrowser.class);
                startActivity(intent);
            }
        });
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);




        toolbar_back_button.setOnClickListener(view -> {

            onBackPressed();
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
    }


    @Override
    protected void onResume() {

        super.onResume();
    }

    @Override
    public void onBackPressed() {

        Connect.this.finish();
        super.onBackPressed();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();

    }

}
