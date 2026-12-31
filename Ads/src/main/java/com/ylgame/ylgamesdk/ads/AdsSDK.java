package com.ylgame.ylgamesdk.ads;

import android.annotation.SuppressLint;
import android.app.Activity;

public class AdsSDK {
    public static final int Admob = 0;
    public static final int Applovin = 1;
    public static final int Unity = 2;
    static private IAdsManager adsManager;
    @SuppressLint("StaticFieldLeak")
    static private Activity activity;
    static private IAdsSDKCallback adsSDKCallback;

    static public void SetAdsSDKCallback(IAdsSDKCallback callback){
        if(adsSDKCallback == null){
            adsSDKCallback = callback != null ? callback : new NativeAdsSDKCallback();
        }
    }

    static public void Init(Activity mainActivity, int AdsPlatform, String adsAppId, String bannerAdsId, String fullAdsId, String rewardAdsId){
        activity = mainActivity;
        adsManager = new AdmobAdsManager();
        switch (AdsPlatform){
            case Applovin:  adsManager = new ApplovinAdsManager();  break;
            case Unity:     adsManager = new UnityAdsManager();     break;
            default:        adsManager = new AdmobAdsManager();     break;
        }
        adsManager.Init(mainActivity, adsAppId, bannerAdsId, fullAdsId, rewardAdsId);
    }

    static public void LoadBannerAds(){
        if(activity == null || adsManager == null) return;
        activity.runOnUiThread(()->{adsManager.LoadBannerAds();});
    }
    static public boolean IsBannerAdsLoaded(){
        if(activity == null || adsManager == null) return false;
        return adsManager.IsBannerAdsLoaded();
    }
    static public void SetBannerAdsVisible(boolean visible){
        if(activity == null || adsManager == null) return;
        activity.runOnUiThread(()->{adsManager.SetBannerAdsVisible(visible);});
    }
    static public boolean IsBannerAdsVisible(){
        if(activity == null || adsManager == null) return false;
        return adsManager.IsBannerAdsVisible();
    }
    static public void LoadInterstitialAds(){
        if(activity == null || adsManager == null) return;
        activity.runOnUiThread(()->{adsManager.LoadInterstitialAds();});
    }
    static public boolean IsInterstitialAdsLoaded(){
        if(activity == null || adsManager == null) return false;
        return adsManager.IsInterstitialAdsLoaded();
    }
    static public void ShowInterstitialAds(){
        if(activity == null || adsManager == null) return;
        activity.runOnUiThread(()->{adsManager.ShowInterstitialAds();});
    }
    static public void LoadRewardAds(){
        if(activity == null || adsManager == null) return;
        activity.runOnUiThread(()->{adsManager.LoadRewardAds();});
    }
    static public boolean IsRewardAdsLoaded(){
        if(activity == null || adsManager == null) return false;
        return adsManager.IsRewardAdsLoaded();
    }
    static public void ShowRewardAds(){
        if(activity == null || adsManager == null) return;
        activity.runOnUiThread(()->{adsManager.ShowRewardAds();});
    }

    static public void OnAdsInitComplete(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnAdsInitComplete(data);
    }
    static public void OnBannerAdsLoaded(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnBannerAdsLoaded(data);
    }
    static public void OnBannerAdsLoadFail(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnBannerAdsLoadFail(data);
    }
    static public void OnInterstitialAdsLoaded(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnInterstitialAdsLoaded(data);
    }
    static public void OnInterstitialAdsLoadFail(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnInterstitialAdsLoadFail(data);
    }
    static public void OnInterstitialAdsShowed(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnInterstitialAdsShowed(data);
    }
    static public void OnInterstitialAdsShowFail(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnInterstitialAdsShowFail(data);
    }
    static public void OnRewardAdsLoaded(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnRewardAdsLoaded(data);
    }
    static public void OnRewardAdsLoadFail(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnRewardAdsLoadFail(data);
    }
    static public void OnRewardAdsShowed(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnRewardAdsShowed(data);
    }
    static public void OnRewardAdsEarned(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnRewardAdsEarned(data);
    }
    static public void OnRewardAdsShowFail(String data){
        if(adsSDKCallback != null) adsSDKCallback.OnRewardAdsShowFail(data);
    }
}
