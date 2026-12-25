package com.android.settingslib.mobile;

import com.android.settingslib.mobile.MobileStatusTracker;
import com.android.systemui.statusbar.connectivity.MobileSignalController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MobileStatusTracker$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ MobileStatusTracker f$0;

    @Override // java.lang.Runnable
    public final void run() {
        MobileStatusTracker mobileStatusTracker = this.f$0;
        ((MobileSignalController.AnonymousClass1) mobileStatusTracker.mCallback).onMobileStatusChanged(false, new MobileStatusTracker.MobileStatus(mobileStatusTracker.mMobileStatus));
    }
}
