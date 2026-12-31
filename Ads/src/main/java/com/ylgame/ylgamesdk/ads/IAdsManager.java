package com.ylgame.ylgamesdk.ads;

import android.app.Activity;

public interface IAdsManager {
    void Init(Activity mainActivity, String adsAppId, String bannerAdsId, String fullAdsId, String rewardAdsId);
    void LoadBannerAds();
    boolean IsBannerAdsLoaded();
    void SetBannerAdsVisible(boolean visible);
    boolean IsBannerAdsVisible();
    void LoadInterstitialAds();
    boolean IsInterstitialAdsLoaded();
    void ShowInterstitialAds();
    void LoadRewardAds();
    boolean IsRewardAdsLoaded();
    void ShowRewardAds();

}
