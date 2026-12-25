package com.oplus.systemui.aod.sensor;

import com.oplus.systemui.aod.sensor.AodSensorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodSensorManager$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodSensorManager.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AodSensorManager.AnonymousClass1 anonymousClass1 = this.f$0;
        switch (i) {
            case 0:
                anonymousClass1.this$0.notifyChanged(false, true);
                break;
            default:
                anonymousClass1.this$0.notifyChanged(true, false);
                break;
        }
    }
}
