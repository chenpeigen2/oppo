package com.oplus.systemui.keyguard.anim;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.oplus.app.OplusWindowInfo;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$createRemoteSurfaceScaleAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean $useSyncRt;
    public /* synthetic */ OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController this$0;
    public /* synthetic */ OplusWallpaperAnimControllerImpl this$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float curScale = this.this$0.getCurScale();
        this.this$0.setCurScale(((Float) valueAnimator.getAnimatedValue()).floatValue());
        if (!this.$useSyncRt) {
            OplusWallpaperAnimControllerImpl.Companion.setRemoteWindowScale$default(OplusWallpaperAnimControllerImpl.Companion, this.this$0.curLockScreenWallpaperWindow, this.this$0.getCurScale(), curScale, this.this$1.getWallpaperAnimScope(), null, null, "animatorUpdate", 96);
            return;
        }
        OplusWallpaperAnimControllerImpl.Companion companion = OplusWallpaperAnimControllerImpl.Companion;
        OplusWindowInfo oplusWindowInfo = this.this$0.curLockScreenWallpaperWindow;
        float curScale2 = this.this$0.getCurScale();
        CoroutineScope wallpaperAnimScope = this.this$1.getWallpaperAnimScope();
        OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController lockScreenWallpaperAnimController = this.this$0;
        OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0 oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0 = new OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0(1);
        oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0.f$0 = lockScreenWallpaperAnimController;
        VarHandle.storeStoreFence();
        companion.setRemoteWindowScale(oplusWindowInfo, curScale2, curScale, wallpaperAnimScope, true, oplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0, ((NotificationShadeWindowController) this.this$1.nswc.get()).getWindowRootView(), "animatorUpdate");
    }
}
