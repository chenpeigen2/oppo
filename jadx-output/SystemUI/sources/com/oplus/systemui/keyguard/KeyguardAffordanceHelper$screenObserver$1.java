package com.oplus.systemui.keyguard;

import com.android.systemui.keyguard.ScreenLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceHelper$screenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
        KeyguardAffordanceStatistic.uploadAffordanceState(keyguardAffordanceHelper.context, keyguardAffordanceHelper.startAffordanceId, keyguardAffordanceHelper.endAffordanceId);
    }
}
