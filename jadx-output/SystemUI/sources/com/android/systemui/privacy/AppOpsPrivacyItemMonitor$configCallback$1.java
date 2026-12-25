package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppOpsPrivacyItemMonitor$configCallback$1 implements PrivacyConfig.Callback {
    public /* synthetic */ AppOpsPrivacyItemMonitor this$0;

    public final void onFlagChanged() {
        Object obj = this.this$0.lock;
        AppOpsPrivacyItemMonitor appOpsPrivacyItemMonitor = this.this$0;
        synchronized (obj) {
            appOpsPrivacyItemMonitor.micCameraAvailable = appOpsPrivacyItemMonitor.privacyConfig.getMicCameraAvailable();
            appOpsPrivacyItemMonitor.locationAvailable = appOpsPrivacyItemMonitor.privacyConfig.getLocationAvailable();
            appOpsPrivacyItemMonitor.setListeningStateLocked();
        }
        this.this$0.dispatchOnPrivacyItemsChanged();
    }

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagLocationChanged(boolean z) {
        onFlagChanged();
    }

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagMicCameraChanged(boolean z) {
        onFlagChanged();
    }
}
