package com.vpnpro.unblockproxy.dubaivpn.Activities;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.google.common.collect.ImmutableList;
import com.vpnpro.unblockproxy.dubaivpn.R;

import java.util.List;

public class Mysubcription extends AppCompatActivity implements View.OnClickListener, PurchasesUpdatedListener {


    LinearLayout mPremiumLowBtn;
    LinearLayout mPremiumMiddleBtn;
    LinearLayout mPremiumHighBtn;

    ImageView mCloseBtn;
    TextView restore;
    Button premium_subscribe, freetrial_subs;
    TextView third, thirdmonth, twelveemonth, twelveeemonth, fourthmonth, fourth;


    private BillingClient billingClient;

    private ProductDetails[] productDetails;
    private Purchase purchase;

    public int _wantSubcription;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mysubcription);
        mPremiumLowBtn = findViewById(R.id.premium_low);
        mPremiumMiddleBtn = findViewById(R.id.premium_mid);
        mPremiumHighBtn = findViewById(R.id.premium_high);
        mCloseBtn = findViewById(R.id.premium_close_btn);
        restore = findViewById(R.id.restore);
        premium_subscribe = findViewById(R.id.main_subscribe);
        freetrial_subs = findViewById(R.id.freetrial);
        third = findViewById(R.id.third);
        thirdmonth = findViewById(R.id.thirdmonth);
        twelveemonth = findViewById(R.id.twelveemonth);
        twelveeemonth = findViewById(R.id.twelveeemonth);
        fourthmonth = findViewById(R.id.fourthmonth);
        fourth = findViewById(R.id.fourth);

        // Set click listeners
        restore.setOnClickListener(this);
        mPremiumLowBtn.setOnClickListener(this);
        mPremiumMiddleBtn.setOnClickListener(this);
        mPremiumHighBtn.setOnClickListener(this);
        mCloseBtn.setOnClickListener(this);
        premium_subscribe.setOnClickListener(this);
        freetrial_subs.setOnClickListener(this);

        billingSetup();
        checkSubscription();


    }


    @Override
    public void onClick(View view) {

        switch (view.getId()) {
            case R.id.premium_low:
                mPremiumMiddleBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg_plain_disabled));
                mPremiumHighBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg_plain_disabled));
                mPremiumLowBtn.setBackground(ContextCompat.getDrawable(this,
                        R.drawable.card_bg));
                _wantSubcription = 0;
                break;
            case R.id.premium_high:
                mPremiumLowBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg_plain_disabled));
                mPremiumMiddleBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg_plain_disabled));
                mPremiumHighBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg));
                _wantSubcription = 1;
                break;

            case R.id.premium_mid:
                mPremiumLowBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg_plain_disabled));
                mPremiumHighBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg_plain_disabled));
                mPremiumMiddleBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.card_bg));
                _wantSubcription = 2;
                break;


            case R.id.premium_close_btn:
                // Handle the close button click
                Intent intent = new Intent(Mysubcription.this, MainActivity.class);
                startActivity(intent);
                break;

            case R.id.main_subscribe:

                mysubcription(_wantSubcription);

                break;
        }
    }

    void checkSubscription() {

        billingClient = BillingClient.newBuilder(this).enablePendingPurchases().setListener((billingResult, list) -> {
        }).build();
        final BillingClient finalBillingClient = billingClient;
        billingClient.startConnection(new BillingClientStateListener() {
            @Override
            public void onBillingServiceDisconnected() {

            }

            @Override
            public void onBillingSetupFinished(@NonNull BillingResult billingResult) {

                if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                    finalBillingClient.queryPurchasesAsync(
                            QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.SUBS).build(), (billingResult1, list) -> {
                                if (billingResult1.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                                    Log.d("testOffer", list.size() + " size");
                                    if (list.size() > 0) {
                                        DataManager.ADMOB_ENABLE = false;
                                        int i = 0;
                                        for (Purchase purchase : list) {
                                            //Here you can manage each product, if you have multiple subscription
                                            Log.d("testOffer", purchase.getOriginalJson()); // Get to see the order information
                                            Log.d("testOffer", " index" + i);
                                            i++;
                                        }
                                    } else {
                                        DataManager.ADMOB_ENABLE = true;
                                        // prefs.setPremium(0); // set 0 to de-activate premium feature
                                        // TextView subscriptionStatusTextView = findViewById(R.id.t);
                                        //  subscriptionStatusTextView.setText("NOPremier");
                                    }
                                }
                            });

                }

            }
        });
    }


    private final PurchasesUpdatedListener purchasesUpdatedListener = new PurchasesUpdatedListener() {
        @Override
        public void onPurchasesUpdated(BillingResult billingResult,
                                       List<Purchase> purchases) {

            if (billingResult.getResponseCode() ==
                    BillingClient.BillingResponseCode.OK
                    && purchases != null) {
                for (Purchase purchase : purchases) {
                    completePurchase(purchase);
                }
            } else if (billingResult.getResponseCode() ==
                    BillingClient.BillingResponseCode.USER_CANCELED) {
                Log.i(TAG, "onPurchasesUpdated: Purchase Canceled");
                // textshow("Purchase Canceled");
            } else {
                Log.i(TAG, "onPurchasesUpdated: Error");
                //  textshow("error");
            }
        }
    };


    private void completePurchase(Purchase item) {

        purchase = item;

        if (purchase.getPurchaseState() == Purchase.PurchaseState.PURCHASED) {
            runOnUiThread(() -> {
                //  textshow("Purchase Complete");
                // textshow("Please close the app and agin open");
                //textshow(item.getDeveloperPayload());
                //textshow(String.valueOf(item.getAccountIdentifiers()));
                // textshow(String.valueOf(item.getPurchaseTime()));


            });
        }

    }


    private void billingSetup() {


        billingClient = BillingClient.newBuilder(this)
                .setListener(purchasesUpdatedListener)
                .enablePendingPurchases()
                .setListener(
                        new PurchasesUpdatedListener() {
                            @Override
                            public void onPurchasesUpdated(@NonNull BillingResult billingResult, @Nullable List<Purchase> list) {
                                if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK && list != null) {
                                    for (Purchase purchase : list) {
                                        verifySubPurchase(purchase);
                                    }
                                }
                            }
                        }
                )
                .build();


        billingClient.startConnection(new BillingClientStateListener() {

            @Override
            public void onBillingSetupFinished(
                    @NonNull BillingResult billingResult) {

                if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                    Log.i(TAG, "OnBillingSetupFinish connected");
                    queryProduct();
                } else {
                    Log.i(TAG, "OnBillingSetupFinish failed");
                    faild();
                    // Toast.makeText(MainActivity.this,"OnBillingSetupFinish failed", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onBillingServiceDisconnected() {
                Log.i(TAG, "OnBillingSetupFinish connection lost");
            }
        });
    }


    public void faild() {
        billingSetup();
    }

    private void queryProduct() {

        productDetails = new ProductDetails[3];

        ImmutableList<QueryProductDetailsParams.Product> productList = ImmutableList.of(
                //Product 1
                QueryProductDetailsParams.Product.newBuilder()
                        .setProductId("buy_basic")
                        .setProductType(BillingClient.ProductType.SUBS)
                        .build(),

                //Product 2
                QueryProductDetailsParams.Product.newBuilder()
                        .setProductId("buy_premium_1month")
                        .setProductType(BillingClient.ProductType.SUBS)
                        .build(),
                //Product 2
                QueryProductDetailsParams.Product.newBuilder()
                        .setProductId("buy_premium_12months")
                        .setProductType(BillingClient.ProductType.SUBS)
                        .build()

        );

        QueryProductDetailsParams params = QueryProductDetailsParams.newBuilder()
                .setProductList(productList)
                .build();

        billingClient.queryProductDetailsAsync(
                params,
                new ProductDetailsResponseListener() {
                    public void onProductDetailsResponse(
                            @NonNull BillingResult billingResult,
                            @NonNull List<ProductDetails> productDetailsList) {

                        if (!productDetailsList.isEmpty()) {
                            productDetails[0] = productDetailsList.get(0);
                            productDetails[2] = productDetailsList.get(2);
                            productDetails[1] = productDetailsList.get(1);
                            runOnUiThread(() -> {
                                //  binding.buyButton.setEnabled(true);
                                // binding.statusText.setText(productDetails.getName());
                                //textshow("mmmm2"+productDetails[0].getName());
                                // TextView m1 =findViewById(R.id.textView5);
                                //  m1.setText("m2"+productDetails.getName());
                            });
                        } else {
                            Log.i(TAG, "onProductDetailsResponse: No products");
                            //  textshow("No products");
                        }
                    }
                }
        );


    }


    void verifySubPurchase(Purchase purchases) {

        AcknowledgePurchaseParams acknowledgePurchaseParams = AcknowledgePurchaseParams
                .newBuilder()
                .setPurchaseToken(purchases.getPurchaseToken())
                .build();

        billingClient.acknowledgePurchase(acknowledgePurchaseParams, billingResult -> {
            if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                //user prefs to set premium
                // Toast.makeText(Subscriptions.this, "Subscription activated, Enjoy!", Toast.LENGTH_SHORT).show();
                //Setting premium to 1
                // 1 - premium
                // 0 - no premium
                //  prefs.setPremium(1);
                // startActivity(new Intent(this,MainActivity.class));
                // finish();
            }
        });

        Log.d(TAG, "Purchase Token: " + purchases.getPurchaseToken());
        Log.d(TAG, "Purchase Time: " + purchases.getPurchaseTime());
        Log.d(TAG, "Purchase OrderID: " + purchases.getOrderId());
    }


    void mysubcription(int id) {

        //Toast.makeText(Mysubcription.this, "Please Select the Plan", Toast.LENGTH_SHORT).show();
        if (billingClient.isReady()) {
            try {
                BillingFlowParams billingFlowParams =
                        BillingFlowParams.newBuilder()
                                .setProductDetailsParamsList(
                                        ImmutableList.of(
                                                BillingFlowParams.ProductDetailsParams.newBuilder()
                                                        .setProductDetails(productDetails[id])
                                                        .setOfferToken(productDetails[id].getSubscriptionOfferDetails().get(0).getOfferToken())
                                                        .build()
                                        )
                                )
                                .build();
                billingClient.launchBillingFlow(this, billingFlowParams);
                //  t= productDetails.getSubscriptionOfferDetails().get(id).getOfferToken();
                //  textshow(t);

            } catch (Exception e) {
                //   textshow(e.toString());
                //              Toast.makeText(Mysubcription.this, "Please Select the Plan ", Toast.LENGTH_SHORT).show();
                billingSetup();

            }
        } else {
//            Toast.makeText(Mysubcription.this, "Please Select the Plan ", Toast.LENGTH_SHORT).show();
            billingSetup();

        }

    }


    @Override
    public void onPurchasesUpdated(@NonNull BillingResult billingResult, @Nullable List<Purchase> list) {

    }


    protected void onResume() {
        super.onResume();
        billingClient.queryPurchasesAsync(
                QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.SUBS).build(),
                (billingResult, list) -> {
                    if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                        for (Purchase purchase : list) {
                            if (purchase.getPurchaseState() == Purchase.PurchaseState.PURCHASED && !purchase.isAcknowledged()) {
                                verifySubPurchase(purchase);
                            }
                        }
                    }
                }
        );
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        billingClient.endConnection();

    }

}
