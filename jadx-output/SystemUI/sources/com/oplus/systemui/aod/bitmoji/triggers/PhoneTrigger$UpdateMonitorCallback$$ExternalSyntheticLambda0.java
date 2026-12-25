package com.oplus.systemui.aod.bitmoji.triggers;

import com.oplus.systemui.aod.bitmoji.triggers.PhoneTrigger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PhoneTrigger$UpdateMonitorCallback$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PhoneTrigger.UpdateMonitorCallback f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PhoneTrigger.UpdateMonitorCallback updateMonitorCallback = this.f$0;
        boolean z = this.f$1;
        PhoneTrigger phoneTrigger = PhoneTrigger.this;
        phoneTrigger.onTriggerChanged(phoneTrigger.getTriggerId(), z);
    }
}
