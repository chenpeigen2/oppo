package com.oplus.keyguard.utils;

import android.util.Log;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardRapidUnlockUtils$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ KeyguardRapidUnlockUtils this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        KgdLogUtil.i("KeyguardRapidUnlockUtils", "onFinishedGoingToSleep");
        this.this$0.hasFinishWakingUp = false;
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        KgdLogUtil.i("KeyguardRapidUnlockUtils", "onFinishedWakingUp");
        this.this$0.hasFinishWakingUp = true;
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardRapidUnlockUtils-->onStartedGoingToSleep");
        }
        this.this$0.hasFinishWakingUp = false;
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.this$0;
        keyguardRapidUnlockUtils.isPanoramicAodFpUnlock = false;
        keyguardRapidUnlockUtils.isPanoramicAodGestureUnlock = false;
    }
}
