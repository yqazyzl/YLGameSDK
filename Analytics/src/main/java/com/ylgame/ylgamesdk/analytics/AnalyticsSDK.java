package com.ylgame.ylgamesdk.analytics;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;

public class AnalyticsSDK {
    private static final String TAG = "AnalyticsSDK";

    @SuppressLint("StaticFieldLeak")
    private static volatile FirebaseAnalytics mFirebaseAnalytics;

    // 推荐接入方在启动时调用，支持任意线程调用
    public static void Init() {
        if (mFirebaseAnalytics != null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            initInternal();
        } else {
            new Handler(Looper.getMainLooper()).post(AnalyticsSDK::initInternal);
        }
    }

    private static void initInternal() {
        if (mFirebaseAnalytics != null) {
            return;
        }
        try {
            Context appContext = FirebaseApp.getInstance().getApplicationContext();
            mFirebaseAnalytics = FirebaseAnalytics.getInstance(appContext);
        } catch (IllegalStateException e) {
            Log.e(TAG, "FirebaseApp is not initialized. Check google-services.json.", e);
        }
    }

    // 懒加载兜底：即使接入方忘记调 Init()，直接调 logEvent 也不会空指针崩溃
    private static FirebaseAnalytics getAnalyticsInstance() {
        if (mFirebaseAnalytics == null) {
            synchronized (AnalyticsSDK.class) {
                if (mFirebaseAnalytics == null) {
                    initInternal();
                }
            }
        }
        return mFirebaseAnalytics;
    }

    // logEvent 线程安全，游戏线程可直接调用，无需切主线程
    public static void logEvent(String name, Bundle bundle) {
        FirebaseAnalytics instance = getAnalyticsInstance();
        if (instance != null) {
            instance.logEvent(name, bundle);
        }
    }
}
