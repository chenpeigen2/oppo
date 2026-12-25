package com.android.systemui.util.sensors;

import com.android.systemui.util.sensors.ProximitySensorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ProximitySensorImpl$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ProximitySensorImpl.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ProximitySensorImpl proximitySensorImpl = this.f$0.this$0;
        proximitySensorImpl.mPrimaryThresholdSensor.pause();
        proximitySensorImpl.mSecondaryThresholdSensor.resume();
    }
}
