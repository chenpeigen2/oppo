package com.android.wifitrackerlib;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.UserManager;
import java.time.Clock;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WifiTrackerInjector {
    public volatile boolean mCachedWifiManagerVerboseLoggingValue;
    public volatile int mCachedWifiState;
    public Clock mClock;
    public ConnectivityManager mConnectivityManager;
    public Context mContext;
    public DevicePolicyManager mDevicePolicyManager;
    public boolean mIsAapmEnabled;
    public boolean mIsDemoMode;
    public volatile boolean mIsVerboseLoggingDisabledByClient;
    public volatile boolean mIsVerboseLoggingEnabledForUserdebug;
    public Set mNoAttributionAnnotationPackages;
    public UserManager mUserManager;

    public int getCachedWifiState() {
        return this.mCachedWifiState;
    }

    public Clock getClock() {
        return this.mClock;
    }

    public ConnectivityManager getConnectivityManager() {
        return this.mConnectivityManager;
    }

    public Context getContext() {
        return this.mContext;
    }

    public DevicePolicyManager getDevicePolicyManager() {
        return this.mDevicePolicyManager;
    }

    public Set<String> getNoAttributionAnnotationPackages() {
        return this.mNoAttributionAnnotationPackages;
    }

    public UserManager getUserManager() {
        return this.mUserManager;
    }

    public void setAapmEnabled(boolean z) {
        this.mIsAapmEnabled = z;
    }
}
