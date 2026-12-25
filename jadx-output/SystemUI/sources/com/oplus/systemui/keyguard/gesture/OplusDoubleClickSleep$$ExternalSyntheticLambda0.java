package com.oplus.systemui.keyguard.gesture;

import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusDoubleClickSleep$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                AodUploadStatistic.writeEventTrackingData(((OplusDoubleClickSleep) obj).mContext, "key_panoramic_aod_wake_by_click_count", true);
                break;
            default:
                ((OplusDoubleClickSleep.AnonymousClass4) obj).this$0.unregisterProximitySensor();
                break;
        }
    }
}
