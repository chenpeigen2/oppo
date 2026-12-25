package com.android.systemui.statusbar.phone;

import android.view.IRemoteAnimationRunner;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.wm.shell.shared.compat.SurfaceTransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CentralSurfacesImpl$20$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CentralSurfacesImpl.AnonymousClass6 f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ CentralSurfacesImpl$20$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                CentralSurfacesImpl.AnonymousClass6 anonymousClass6 = this.f$0;
                IRemoteAnimationRunner iRemoteAnimationRunner = (IRemoteAnimationRunner) this.f$1;
                KeyguardViewMediator keyguardViewMediator = anonymousClass6.this$0.mKeyguardViewMediator;
                keyguardViewMediator.getClass();
                ActivityTransitionAnimator.Companion.getClass();
                SurfaceTransition surfaceTransitionFrom = iRemoteAnimationRunner != null ? SurfaceTransition.from(iRemoteAnimationRunner) : null;
                if (keyguardViewMediator.mKeyguardDonePendingForUser != -10000) {
                    keyguardViewMediator.mKeyguardExitTransition = surfaceTransitionFrom;
                    keyguardViewMediator.mViewMediatorCallback.readyForKeyguardDone();
                    break;
                }
                break;
            default:
                this.f$0.this$0.mKeyguardViewMediator.getClass();
                ActivityTransitionAnimator.Companion.getClass();
                break;
        }
    }
}
