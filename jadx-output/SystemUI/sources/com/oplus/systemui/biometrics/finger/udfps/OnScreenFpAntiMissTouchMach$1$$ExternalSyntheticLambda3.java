package com.oplus.systemui.biometrics.finger.udfps;

import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpAntiMissTouchMach;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OnScreenFpAntiMissTouchMach$1$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ OnScreenFpAntiMissTouchMach.AnonymousClass1 f$0;
    public /* synthetic */ String f$1;

    @Override // java.lang.Runnable
    public final void run() {
        OnScreenFpAntiMissTouchMach.AnonymousClass1 anonymousClass1 = this.f$0;
        AodUploadStatistic.writeEventTrackingData(anonymousClass1.this$0.mContext, this.f$1, true);
    }
}
