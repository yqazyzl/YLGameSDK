package com.ylgame.ylgamesdk.ads;

import android.app.Activity;

public class ApplovinAdsManager implements IAdsManager{
    @Override
    public void Init(Activity mainActivity, String adsAppId, String bannerAdsId, String fullAdsId, String rewardAdsId) {

    }

    @Override
    public void LoadBannerAds() {

    }

    @Override
    public boolean IsBannerAdsLoaded() {
        return false;
    }

    @Override
    public void SetBannerAdsVisible(boolean visible) {

    }

    @Override
    public boolean IsBannerAdsVisible() {
        return false;
    }

    @Override
    public void LoadInterstitialAds() {

    }

    @Override
    public boolean IsInterstitialAdsLoaded() {
        return false;
    }

    @Override
    public void ShowInterstitialAds() {

    }

    @Override
    public void LoadRewardAds() {

    }

    @Override
    public boolean IsRewardAdsLoaded() {
        return false;
    }

    @Override
    public void ShowRewardAds() {

    }
}
