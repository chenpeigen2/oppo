package com.oplus.systemui.keyguard;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardTipsViewController$wakeUpObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusKeyguardTipsViewController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardTipsViewController-->onFinishedGoingToSleep");
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
        oplusKeyguardTipsViewController.isFullyAwake = true;
        if (!((KeyguardUpdateMonitor) oplusKeyguardTipsViewController.keyguardUpdateMonitor.get()).isKeyguardVisible$1() || ((KeyguardUpdateMonitor) oplusKeyguardTipsViewController.keyguardUpdateMonitor.get()).mIsDreaming) {
            return;
        }
        oplusKeyguardTipsViewController.showTipsDelayMarqueue("finishedWakingUp");
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardTipsViewController-->onStartedGoingToSleep");
        }
        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
        oplusKeyguardTipsViewController.isFullyAwake = false;
        oplusKeyguardTipsViewController.hideTips("onStartedGoingToSleep");
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardTipsViewController-->onStartedWakingUp");
        }
    }
}
