package com.android.systemui.keyguard;

import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.android.wm.shell.shared.compat.SurfaceTransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda9 implements Runnable {
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ AnimatedSurface[] f$1;
    public /* synthetic */ AnimatedSurface[] f$2;
    public /* synthetic */ AnimatedSurface[] f$3;
    public /* synthetic */ SurfaceTransition.Params f$4;
    public /* synthetic */ KeyguardViewMediator.OplusStartKeyguardExitAnimParams f$5;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        ((KeyguardUnlockAnimationController) keyguardViewMediator.mKeyguardUnlockAnimationControllerLazy.get()).notifyStartSurfaceBehindRemoteAnimation(this.f$1, this.f$2, this.f$3, this.f$4.startTime, this.f$5.mNonApps, keyguardViewMediator.mSurfaceBehindRemoteAnimationRequested);
    }
}
