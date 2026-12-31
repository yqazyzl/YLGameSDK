package com.ylgame.ylgamesdk.ads;

public interface IAdsSDKCallback {
    void OnAdsInitComplete(String data);
    void OnBannerAdsLoaded(String data);
    void OnBannerAdsLoadFail(String data);
    void OnInterstitialAdsLoaded(String data);
    void OnInterstitialAdsLoadFail(String data);
    void OnInterstitialAdsShowed(String data);
    void OnInterstitialAdsShowFail(String data);
    void OnRewardAdsLoaded(String data);
    void OnRewardAdsLoadFail(String data);
    void OnRewardAdsShowed(String data);
    void OnRewardAdsEarned(String data);
    void OnRewardAdsShowFail(String data);
}
