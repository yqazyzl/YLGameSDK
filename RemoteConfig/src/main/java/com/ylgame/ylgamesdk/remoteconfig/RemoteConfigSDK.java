package com.ylgame.ylgamesdk.remoteconfig;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;

public class RemoteConfigSDK {
    private static final String TAG = "RemoteConfigSDK";
    private static final String DEFAULT_XML_NAME = "remote_config_defaults";

    @SuppressLint("StaticFieldLeak")
    private static volatile FirebaseRemoteConfig mFirebaseRemoteConfig;

    public static void Init() {
        // 如果当前已经是主线程，直接执行；否则抛到主线程执行
        if (Looper.myLooper() == Looper.getMainLooper()) {
            initInternal();
        } else {
            new Handler(Looper.getMainLooper()).post(RemoteConfigSDK::initInternal);
        }
    }

    private static void initInternal() {
        try {
            Context appContext = FirebaseApp.getInstance().getApplicationContext();
            FirebaseRemoteConfig instance = FirebaseRemoteConfig.getInstance();

            FirebaseRemoteConfigSettings configSettings = new FirebaseRemoteConfigSettings.Builder()
                    .setMinimumFetchIntervalInSeconds(3600)
                    .build();
            instance.setConfigSettingsAsync(configSettings);

            // 动态查找宿主工程中的 res/xml/remote_config_defaults.xml
            int defaultResId = appContext.getResources().getIdentifier(
                    DEFAULT_XML_NAME,
                    "xml",
                    appContext.getPackageName()
            );

            if (defaultResId != 0) {
                instance.setDefaultsAsync(defaultResId);
                Log.d(TAG, "Loaded default config from " + DEFAULT_XML_NAME + ".xml");
            } else {
                Log.w(TAG, "No " + DEFAULT_XML_NAME + ".xml found in host app.");
            }

            // 拉取并激活云端配置
            instance.fetchAndActivate();

            // 全部配置完成后再赋值给 volatile 变量，保证多线程读取安全
            mFirebaseRemoteConfig = instance;

        } catch (IllegalStateException e) {
            Log.e(TAG, "FirebaseApp is not initialized. Check google-services.json.", e);
        }
    }

    public static boolean GetBool(String key) {
        return mFirebaseRemoteConfig != null && mFirebaseRemoteConfig.getBoolean(key);
    }

    public static long GetLong(String key) {
        return mFirebaseRemoteConfig != null ? mFirebaseRemoteConfig.getLong(key) : 0L;
    }

    public static int GetInt(String key) {
        return (int) GetLong(key);
    }

    public static double GetDouble(String key) {
        return mFirebaseRemoteConfig != null ? mFirebaseRemoteConfig.getDouble(key) : 0.0;
    }

    public static float GetFloat(String key) {
        return (float) GetDouble(key);
    }

    public static String GetString(String key) {
        return mFirebaseRemoteConfig != null ? mFirebaseRemoteConfig.getString(key) : "";
    }
}

