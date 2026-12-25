package com.oplus.systemui.keyguard;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceHelper$wakefulnessLifecycleObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        this.this$0.cancelSurfaceFadeOut();
        this.this$0.isLaunchingQuickAffordanceApp = false;
        boolean zIsRemoteAppOpenAnimRunning = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx().getOplusKgdTransitionAnimationController().isRemoteAppOpenAnimRunning();
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
        if (zIsRemoteAppOpenAnimRunning) {
            keyguardAffordanceHelper.pendingReleaseQuickAffordanceSurfaceOnAnimEnd = true;
            KgdLogUtil.i(KeyguardAffordanceHelper.TAG, "defer releaseQuickAffordanceSurface during RemoteAppOpen anim");
        } else {
            keyguardAffordanceHelper.isSeamlessAnim = false;
            this.this$0.releaseQuickAffordanceSurface(false);
            this.this$0.forceResetAffordanceButtonTranslation$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic();
        }
    }
}
