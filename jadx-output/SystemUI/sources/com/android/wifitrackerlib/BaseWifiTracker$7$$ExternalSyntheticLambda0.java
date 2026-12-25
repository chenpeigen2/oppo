package com.android.wifitrackerlib;

import android.security.advancedprotection.AdvancedProtectionManager;
import com.android.wifitrackerlib.BaseWifiTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BaseWifiTracker$7$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BaseWifiTracker.AnonymousClass7 f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BaseWifiTracker.AnonymousClass7 anonymousClass7 = this.f$0;
        boolean zIsAdvancedProtectionEnabled = this.f$1;
        AdvancedProtectionManager advancedProtectionManager = anonymousClass7.this$0.mAapmManager;
        if (advancedProtectionManager != null) {
            zIsAdvancedProtectionEnabled = advancedProtectionManager.isAdvancedProtectionEnabled();
        }
        anonymousClass7.this$0.mInjector.setAapmEnabled(zIsAdvancedProtectionEnabled);
        for (WifiEntry wifiEntry : anonymousClass7.this$0.getAllWifiEntries()) {
            synchronized (wifiEntry) {
                if (wifiEntry.mIsAapmEnabled != zIsAdvancedProtectionEnabled) {
                    wifiEntry.mIsAapmEnabled = zIsAdvancedProtectionEnabled;
                    wifiEntry.notifyOnUpdated();
                }
            }
        }
    }
}
