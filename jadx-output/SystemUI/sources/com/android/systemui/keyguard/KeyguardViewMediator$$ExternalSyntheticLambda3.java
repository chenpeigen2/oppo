package com.android.systemui.keyguard;

import android.os.RemoteException;
import android.util.Slog;
import android.view.SurfaceControl;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.wm.shell.shared.compat.SurfaceTransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda3 implements SurfaceTransition.ThrowingCallback {
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ SurfaceTransition.Params f$1;

    @Override // com.android.wm.shell.shared.compat.SurfaceTransition.ThrowingCallback
    public final void invoke(SurfaceControl.Transaction transaction) {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        SurfaceTransition.Params params = this.f$1;
        keyguardViewMediator.mOplusKeyguardViewMediator.onRunnerUnlockAnimationEnd();
        try {
            params.invokeCallback();
        } catch (RemoteException e) {
            Slog.w("KeyguardViewMediator", "Failed to call onAnimationFinished", e);
        }
        if (!keyguardViewMediator.mIsKeyguardExitAnimationCanceled) {
            keyguardViewMediator.onKeyguardExitFinished("onRemoteAnimationFinished");
            ((StatusBarKeyguardViewManager) ((KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get())).hide(0L, 0L);
        }
        keyguardViewMediator.mInteractionJankMonitor.end(29);
    }
}
