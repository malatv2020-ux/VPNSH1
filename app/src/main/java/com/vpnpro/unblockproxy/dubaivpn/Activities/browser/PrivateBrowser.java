package com.vpnpro.unblockproxy.dubaivpn.Activities.browser;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewFeature;

import com.google.android.gms.ads.AdView;
import com.vpnpro.unblockproxy.dubaivpn.R;


public class PrivateBrowser extends AppCompatActivity {

    EditText urlsEdt;
    WebView webView;
    TextView errorMsg;
    Button errorReloadBtn;
    LinearLayout errorLayout;

    ProgressBar chikuai_progress;
    private AdView mAdView;
    SwipeRefreshLayout pullfresh;
    boolean isReload = true;
    String baseUrl = "https://duckduckgo.com/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_private_browser);
       // Initbanner();

        /*if (DataManager.ADMOB_ENABLE) {
            if (MainApplication.mInterstitialAd != null) {
                MainApplication.mInterstitialAd.show(PrivateBrowser.this);
            } else {
                MainApplication.load_rinterstitial_Ad();
                if (Cache_Adds.nnativeAd_ != null) {
                    Intent intent = new Intent(PrivateBrowser.this, Ad.class);
                    startActivity(intent);
                }
            }
        }*/

        urlsEdt = findViewById(R.id.web_search);
        pullfresh = findViewById(R.id.swipes_refresh);
        webView = findViewById(R.id.webViews);
        errorLayout = findViewById(R.id.error_layout);
        errorMsg = findViewById(R.id.error_message);
        errorReloadBtn = findViewById(R.id.error_reload);
        chikuai_progress = findViewById(R.id.webView_loader);


        setWebView();

        errorReloadBtn.setOnClickListener(v -> {
            if (isReload) {
                isReload = false;
                loadWebView();
                chikuai_progress.setVisibility(View.VISIBLE);
            }
        });


        urlsEdt.setOnEditorActionListener((textView, actionId, keyEvent) -> {
            if (actionId == EditorInfo.IME_ACTION_GO) {
                String urlTxt = urlsEdt.getText().toString();
                if (!urlTxt.isEmpty()) {
                    chikuai_progress.setVisibility(View.VISIBLE);
                    setData(urlTxt);
                } else {
                    Toast.makeText(PrivateBrowser.this, "Please Enter Url..", Toast.LENGTH_SHORT).show();
                }
            }
            try {
                InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
            } catch (Exception ignored) {
            }
            return false;
        });


        setData("https://duckduckgo.com/");

        ImageView back = findViewById(R.id.tool_back);
        back.setOnClickListener(v -> {
            exitBox();
        });

    }


    private void setData(String url) {

        if (url.contains("www.") || url.contains("http://") || url.contains("https://")) {

        } else {
            url = "https://duckduckgo.com/?q=" + url;
        }

        baseUrl = url;

        urlsEdt.setText(baseUrl);
        webView.setVisibility(View.VISIBLE);
        errorLayout.setVisibility(View.GONE);

        loadWebView();

    }

    private void setWebView() {

        pullfresh.setOnRefreshListener(() -> {
            webView.reload();
            chikuai_progress.setVisibility(View.VISIBLE);
            pullfresh.setRefreshing(false);
        });
        webView.getViewTreeObserver().addOnScrollChangedListener(() -> {
            if (webView.getScrollY() == 0) {
                pullfresh.setEnabled(true);
            } else {
                pullfresh.setEnabled(false);
            }
        });

        WebSettings webSettings = webView.getSettings();
        webSettings.setSupportZoom(true);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setSupportZoom(true);
        webView.setVerticalScrollBarEnabled(false);

//        =====Private====

        CookieManager.getInstance().setAcceptCookie(false);
//Make sure no caching is done
//        webView.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
        webView.getSettings().setSavePassword(false);
        webView.getSettings().setSaveFormData(false);

        if (WebViewFeature.isFeatureSupported(WebViewFeature.FORCE_DARK)) {
            WebSettingsCompat.setForceDark(webView.getSettings(), WebSettingsCompat.FORCE_DARK_ON);
        }

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                chikuai_progress.setVisibility(View.VISIBLE);
                baseUrl = url;
                urlsEdt.setText(baseUrl);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                chikuai_progress.setProgress(0);
                chikuai_progress.setVisibility(View.GONE);
                baseUrl = url;
                urlsEdt.setText(baseUrl);
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int p) {
                chikuai_progress.setProgress(p);
                if (p == 100) {
                    chikuai_progress.setProgress(0);
                    chikuai_progress.setVisibility(View.GONE);
                }
            }
        });
    }

    private void loadWebView() {
        webView.loadUrl(baseUrl);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            exitBox();
        }
    }

    private void exitBox() {
        AlertDialog.Builder builder = new AlertDialog.Builder(PrivateBrowser.this);
        builder.setTitle("Private Browser")
                .setIcon(R.drawable.splash)
                .setMessage("Are your sure want to exit from Private Browser")
                .setPositiveButton("Exit", (dialogInterface, i) -> {
                    clearHistory();
                    dialogInterface.dismiss();
                    finish();
                }).setNegativeButton("No", (dialogInterface, i) -> dialogInterface.dismiss()).show();
    }

    public void clearHistory() {
        webView.clearCache(true);
        webView.clearHistory();
        webView.clearFormData();
        webView.clearMatches();
        webView.clearSslPreferences();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        clearHistory();
    }

    @Override
    protected void onStop() {
        super.onStop();
        clearHistory();
    }


 /*   public void Initbanner() {

        if (DataManager.ADMOB_ENABLE) {
            View adContainer_admob = findViewById(R.id.bannerAd_browser);
            mAdView = new AdView(this);
            mAdView.setAdSize(AdSize.LARGE_BANNER);
            mAdView.setAdUnitId(DataManager.Banner_Ad_ID);
            ((RelativeLayout) adContainer_admob).addView(mAdView);
            AdRequest adRequest = new AdRequest.Builder().build();
            mAdView.loadAd(adRequest);
        }

    }*/

}