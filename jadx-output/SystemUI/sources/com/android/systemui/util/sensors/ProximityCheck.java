package com.android.systemui.util.sensors;

import com.android.systemui.util.concurrency.DelayableExecutor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ProximityCheck implements Runnable {
    public final DelayableExecutor mDelayableExecutor;
    public final ProximityCheck$$ExternalSyntheticLambda1 mListener;
    public final ProximitySensor mSensor;
    public List mCallbacks = new ArrayList();
    public final AtomicBoolean mRegistered = new AtomicBoolean();

    public ProximityCheck(ProximitySensor proximitySensor, DelayableExecutor delayableExecutor) {
        this.mSensor = proximitySensor;
        proximitySensor.setTag("prox_check");
        this.mDelayableExecutor = delayableExecutor;
        ProximityCheck$$ExternalSyntheticLambda1 proximityCheck$$ExternalSyntheticLambda1 = new ProximityCheck$$ExternalSyntheticLambda1();
        proximityCheck$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mListener = proximityCheck$$ExternalSyntheticLambda1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.mSensor.unregister(this.mListener);
        this.mRegistered.set(false);
        List list = this.mCallbacks;
        this.mCallbacks = new ArrayList();
        this.mSensor.unregister(this.mListener);
        this.mRegistered.set(false);
        ProximityCheck$$ExternalSyntheticLambda0 proximityCheck$$ExternalSyntheticLambda0 = new ProximityCheck$$ExternalSyntheticLambda0();
        proximityCheck$$ExternalSyntheticLambda0.f$0 = null;
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(proximityCheck$$ExternalSyntheticLambda0);
    }

    public void setTag(String str) {
        this.mSensor.setTag(str);
    }
}
