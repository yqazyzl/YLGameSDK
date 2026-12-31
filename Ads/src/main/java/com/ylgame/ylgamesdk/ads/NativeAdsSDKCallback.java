package com.ylgame.ylgamesdk.ads;

public class NativeAdsSDKCallback implements  IAdsSDKCallback{
    private static native void OnNativeAdsInitComplete(String data);
    @Override
    public void OnAdsInitComplete(String data) { OnNativeAdsInitComplete(data);}
    private static native void OnNativeBannerAdsLoaded(String data);
    @Override
    public void OnBannerAdsLoaded(String data) {OnNativeBannerAdsLoaded(data);}
    private static native void OnNativeBannerAdsLoadFail(String data);
    @Override
    public void OnBannerAdsLoadFail(String data) {OnNativeBannerAdsLoadFail(data);}
    private static native void OnNativeInterstitialAdsLoaded(String data);
    @Override
    public void OnInterstitialAdsLoaded(String data) {OnNativeInterstitialAdsLoaded(data);}
    private static native void OnNativeInterstitialAdsLoadFail(String data);
    @Override
    public void OnInterstitialAdsLoadFail(String data) {OnNativeInterstitialAdsLoadFail(data);}
    private static native void OnNativeInterstitialAdsShowed(String data);
    @Override
    public void OnInterstitialAdsShowed(String data) {OnNativeInterstitialAdsShowed(data);}
    private static native void OnNativeInterstitialAdsShowFail(String data);
    @Override
    public void OnInterstitialAdsShowFail(String data) {OnNativeInterstitialAdsShowFail(data);}
    private static native void OnNativeRewardAdsLoaded(String data);
    @Override
    public void OnRewardAdsLoaded(String data) {OnNativeRewardAdsLoaded(data);}
    private static native void OnNativeRewardAdsLoadFail(String data);
    @Override
    public void OnRewardAdsLoadFail(String data) {OnNativeRewardAdsLoadFail(data);}
    private static native void OnNativeRewardAdsShowed(String data);
    @Override
    public void OnRewardAdsShowed(String data) {OnNativeRewardAdsShowed(data);}
    private static native void OnNativeRewardAdsEarned(String data);
    @Override
    public void OnRewardAdsEarned(String data) {OnNativeRewardAdsEarned(data);}
    private static native void OnNativeRewardAdsShowFail(String data);
    @Override
    public void OnRewardAdsShowFail(String data) {OnNativeRewardAdsShowFail(data);}
}
