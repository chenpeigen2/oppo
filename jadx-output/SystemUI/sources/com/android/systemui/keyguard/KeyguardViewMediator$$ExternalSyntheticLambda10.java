package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.os.RemoteException;
import android.util.Slog;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.app.animation.Interpolators;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.android.wm.shell.shared.compat.SurfaceTransition;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.f$0;
                SurfaceTransition.Params params = (SurfaceTransition.Params) this.f$1;
                keyguardViewMediator.getClass();
                int i = 0;
                if (!params.hasFinishedCallback()) {
                    ((KeyguardUnlockAnimationController) keyguardViewMediator.mKeyguardUnlockAnimationControllerLazy.get()).notifyFinishedKeyguardExitAnimation(false);
                    return;
                }
                if (params.getApps() == null || params.getApps().length == 0) {
                    Slog.e("KeyguardViewMediator", "Keyguard exit without a corresponding app to show.");
                    try {
                        try {
                            params.invokeCallback(params.getStartTransaction());
                        } catch (RemoteException unused) {
                            Slog.e("KeyguardViewMediator", "RemoteException");
                        }
                        return;
                    } finally {
                        keyguardViewMediator.mInteractionJankMonitor.end(29);
                    }
                }
                SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(((KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView());
                AnimatedSurface animatedSurface = params.getApps()[0];
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(100L);
                valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
                KeyguardViewMediator$$ExternalSyntheticLambda22 keyguardViewMediator$$ExternalSyntheticLambda22 = new KeyguardViewMediator$$ExternalSyntheticLambda22(0);
                keyguardViewMediator$$ExternalSyntheticLambda22.f$0 = animatedSurface;
                keyguardViewMediator$$ExternalSyntheticLambda22.f$1 = syncRtSurfaceTransactionApplier;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(keyguardViewMediator$$ExternalSyntheticLambda22);
                valueAnimatorOfFloat.addListener(new KeyguardViewMediator.AnonymousClass16(i, keyguardViewMediator, params));
                valueAnimatorOfFloat.start();
                return;
            default:
                KeyguardViewMediator.AnonymousClass14 anonymousClass14 = (KeyguardViewMediator.AnonymousClass14) this.f$0;
                KeyguardViewMediator.OplusStartKeyguardExitAnimParams oplusStartKeyguardExitAnimParams = (KeyguardViewMediator.OplusStartKeyguardExitAnimParams) this.f$1;
                KeyguardViewMediator keyguardViewMediator2 = KeyguardViewMediator.this;
                keyguardViewMediator2.handleStartKeyguardExitAnimation(oplusStartKeyguardExitAnimParams);
                keyguardViewMediator2.mFalsingCollector.onSuccessfulUnlock();
                return;
        }
    }
}
