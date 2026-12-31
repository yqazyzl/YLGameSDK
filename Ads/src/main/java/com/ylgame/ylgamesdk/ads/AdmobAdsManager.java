package com.ylgame.ylgamesdk.ads;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.libraries.ads.mobile.sdk.MobileAds;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRefreshCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdValue;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import com.google.android.libraries.ads.mobile.sdk.common.PreloadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.PreloadConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdPreloader;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAd;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdPreloader;

public class AdmobAdsManager implements IAdsManager{
    private final String TAG = "AdmobAdsManager";
    private Activity activity;
    private FrameLayout frameLayout;
    private String adsAppId;
    private String bannerAdsId;
    private String interstitialAdsId;
    private String rewardAdsId;
    private AdView bannerAdView;
    private  boolean bannerAdsLoaded;
    private  boolean bannerAdsVisible;


    @SuppressLint("DefaultLocale")
    @Override
    public void Init(Activity activity, String adsAppId, String bannerAdsId, String interstitialAdsId, String rewardAdsId) {
        this.adsAppId = adsAppId;
        this.activity = activity;
        this.bannerAdsId = bannerAdsId;
        this.interstitialAdsId = interstitialAdsId;
        this.rewardAdsId = rewardAdsId;
        frameLayout = activity.findViewById(android.R.id.content);

        new Thread(() -> {
            MobileAds.initialize(activity,new InitializationConfig.Builder(adsAppId).build(),initializationStatus -> {
                // Adapter initialization is complete.
                AdsSDK.OnAdsInitComplete(String.format("%d|%s|%s",0, adsAppId, "Admob"));
            });
        }).start();

    }

    @Override
    public void LoadBannerAds() {
        if(bannerAdView == null){
            bannerAdView = new AdView(activity);
            // 1. 创建 FrameLayout 专属的布局参数
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.WRAP_CONTENT, // 宽度自适应（或用 MATCH_PARENT）
                    FrameLayout.LayoutParams.WRAP_CONTENT  // 高度自适应
            );
            // 2. 设置对齐方式为：底部 + 水平居中
            params.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
            // 3. 将布局参数随 View 一起添加到容器中
            frameLayout.addView(bannerAdView, params);
        }

        AdSize adSize = AdSize.getLargeAnchoredAdaptiveBannerAdSize(activity, 360);
        BannerAdRequest adRequest = new BannerAdRequest.Builder(bannerAdsId, adSize).build();
        bannerAdView.loadAd(adRequest,new AdLoadCallback<BannerAd>() {

            @SuppressLint("DefaultLocale")
            @Override
            public void onAdLoaded(@NonNull BannerAd ad) {
                Log.d(TAG, "Banner ad loaded.");
                bannerAdsLoaded = true;
                AdsSDK.OnBannerAdsLoaded(String.format("%d|%s|%s",0, bannerAdsId,ad.getResponseInfo().getAdapterClassName()));

                ad.setAdEventCallback(new BannerAdEventCallback() {
                    @Override
                    public void onAdPaid(@NonNull AdValue value) {
                        BannerAdEventCallback.super.onAdPaid(value);
                    }
                });
                ad.setBannerAdRefreshCallback(new BannerAdRefreshCallback() {
                });
            }

            @SuppressLint("DefaultLocale")
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError adError) {
                Log.d(TAG, "Banner ad failed to load: " + adError);
                assert adError.getResponseInfo() != null;
                AdsSDK.OnBannerAdsLoadFail(String.format("%d|%s|%s",adError.getCode().getValue(), bannerAdsId,adError.getResponseInfo().getAdapterClassName()));
            }
        });
    }

    @Override
    public boolean IsBannerAdsLoaded() {
        return bannerAdsLoaded;
    }

    @Override
    public void SetBannerAdsVisible(boolean visible) {
        bannerAdsVisible = visible;
        if(bannerAdView != null){
            bannerAdView.setVisibility(bannerAdsVisible ? View.VISIBLE : View.GONE);
        }
    }

    @Override
    public boolean IsBannerAdsVisible() {
        return bannerAdsVisible;
    }

    @Override
    public void LoadInterstitialAds() {
        AdRequest adRequest = new AdRequest.Builder(interstitialAdsId).build();
        PreloadConfiguration preloadConfig = new PreloadConfiguration(adRequest, 2);
        InterstitialAdPreloader.start(interstitialAdsId, preloadConfig, new PreloadCallback() {
            @Override
            public void onAdsExhausted(@NonNull String preloadId) {
                PreloadCallback.super.onAdsExhausted(preloadId);
            }

            @SuppressLint("DefaultLocale")
            @Override
            public void onAdPreloaded(@NonNull String preloadId, @NonNull ResponseInfo responseInfo) {
                PreloadCallback.super.onAdPreloaded(preloadId, responseInfo);
                AdsSDK.OnInterstitialAdsLoaded(String.format("%d|%s|%s",0, preloadId,responseInfo.getAdapterClassName()));
            }

            @SuppressLint("DefaultLocale")
            @Override
            public void onAdFailedToPreload(@NonNull String preloadId, @NonNull LoadAdError adError) {
                PreloadCallback.super.onAdFailedToPreload(preloadId, adError);
                assert adError.getResponseInfo() != null;
                AdsSDK.OnInterstitialAdsLoaded(String.format("%d|%s|%s",adError.getCode().getValue(), bannerAdsId,adError.getResponseInfo().getAdapterClassName()));
            }
        });
    }

    @Override
    public boolean IsInterstitialAdsLoaded() {
        return InterstitialAdPreloader.isAdAvailable(interstitialAdsId);
    }

    @Override
    public void ShowInterstitialAds() {
        // Polling returns the next available ad and loads another ad in the background.
        final InterstitialAd ad = InterstitialAdPreloader.pollAd(interstitialAdsId);

        // Interact with the ad object as needed.
        if (ad == null) {
            Log.e(TAG, "Interstitial ad is not available.");
            return;
        }

        Log.d(TAG, "Interstitial ad response info: " + ad.getResponseInfo());
        ad.setAdEventCallback(new InterstitialAdEventCallback() {
            @Override
            public void onAdPaid(@NonNull AdValue value) {
                InterstitialAdEventCallback.super.onAdPaid(value);
            }

            @SuppressLint("DefaultLocale")
            @Override
            public void onAdFailedToShowFullScreenContent(@NonNull FullScreenContentError fullScreenContentError) {
                InterstitialAdEventCallback.super.onAdFailedToShowFullScreenContent(fullScreenContentError);
                AdsSDK.OnInterstitialAdsShowFail(String.format("%d|%s|%s",fullScreenContentError.getCode().getValue(), bannerAdsId, ad.getResponseInfo().getAdapterClassName()));
            }

            @SuppressLint("DefaultLocale")
            @Override
            public void onAdDismissedFullScreenContent() {
                InterstitialAdEventCallback.super.onAdDismissedFullScreenContent();
                AdsSDK.OnInterstitialAdsShowed(String.format("%d|%s|%s",0, bannerAdsId,ad.getResponseInfo().getAdapterClassName()));
            }
        });

        // Show the ad.
        ad.show(activity);
    }

    @Override
    public void LoadRewardAds() {
        AdRequest adRequest = new AdRequest.Builder(rewardAdsId).build();
        PreloadConfiguration preloadConfig = new PreloadConfiguration(adRequest);
        RewardedAdPreloader.start(rewardAdsId, preloadConfig, new PreloadCallback() {
            @Override
            public void onAdsExhausted(@NonNull String preloadId) {
                PreloadCallback.super.onAdsExhausted(preloadId);
            }

            @SuppressLint("DefaultLocale")
            @Override
            public void onAdPreloaded(@NonNull String preloadId, @NonNull ResponseInfo responseInfo) {
                PreloadCallback.super.onAdPreloaded(preloadId, responseInfo);
                AdsSDK.OnRewardAdsLoaded(String.format("%d|%s|%s",0, preloadId, responseInfo.getAdapterClassName()));
            }

            @SuppressLint("DefaultLocale")
            @Override
            public void onAdFailedToPreload(@NonNull String preloadId, @NonNull LoadAdError adError) {
                PreloadCallback.super.onAdFailedToPreload(preloadId, adError);
                assert adError.getResponseInfo() != null;
                AdsSDK.OnRewardAdsLoadFail(String.format("%d|%s|%s",adError.getCode().getValue(), preloadId, adError.getResponseInfo().getAdapterClassName()));
            }
        });
    }

    @Override
    public boolean IsRewardAdsLoaded() {
        return RewardedAdPreloader.isAdAvailable(rewardAdsId);
    }

    @SuppressLint("DefaultLocale")
    @Override
    public void ShowRewardAds() {
        final RewardedAd ad = RewardedAdPreloader.pollAd(rewardAdsId);

        // Interact with the ad object as needed.
        if (ad == null) {
            Log.e(TAG, "Rewarded ad is not available.");
            return;
        }

        Log.d(TAG, "Rewarded ad response info: " + ad.getResponseInfo());
        ad.setAdEventCallback(
                new RewardedAdEventCallback() {
                    @Override
                    public void onAdImpression() {
                        Log.d(TAG, "Rewarded ad recorded an impression.");
                    }

                    @SuppressLint("DefaultLocale")
                    @Override
                    public void onAdFailedToShowFullScreenContent(@NonNull FullScreenContentError fullScreenContentError) {
                        RewardedAdEventCallback.super.onAdFailedToShowFullScreenContent(fullScreenContentError);
                        AdsSDK.OnRewardAdsShowFail(String.format("%d|%s|%s",fullScreenContentError.getCode().getValue(), ad.getAdUnitId(), ad.getResponseInfo().getAdapterClassName()));
                    }

                    @SuppressLint("DefaultLocale")
                    @Override
                    public void onAdDismissedFullScreenContent() {
                        RewardedAdEventCallback.super.onAdDismissedFullScreenContent();
                        AdsSDK.OnRewardAdsLoadFail(String.format("%d|%s|%s",0, ad.getAdUnitId(), ad.getResponseInfo().getAdapterClassName()));
                    }
                });

        // Show the ad.
        ad.show(
                activity,
                rewardItem -> {
                    Log.d(TAG, "User earned reward: " + rewardItem.getAmount());
                    AdsSDK.OnRewardAdsEarned(String.format("%d|%s|%s",0, ad.getAdUnitId(), ad.getResponseInfo().getAdapterClassName()));
                });
    }
}
