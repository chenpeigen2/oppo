package com.android.wifitrackerlib;

import android.net.wifi.WifiManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BaseWifiTracker$$ExternalSyntheticLambda0 implements WifiManager.WifiVerboseLoggingStatusChangedListener {
    public /* synthetic */ WifiPickerTracker f$0;

    public final void onWifiVerboseLoggingStatusChanged(boolean z) {
        this.f$0.mInjector.mCachedWifiManagerVerboseLoggingValue = z;
    }
}
