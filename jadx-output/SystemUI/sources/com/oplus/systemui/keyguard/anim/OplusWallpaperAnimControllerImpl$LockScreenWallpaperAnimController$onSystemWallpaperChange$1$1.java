package com.oplus.systemui.keyguard.anim;

import android.animation.ValueAnimator;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$onSystemWallpaperChange$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ String $reason;
    public /* synthetic */ OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize$default(this.this$0, ((Float) valueAnimator.getAnimatedValue()).floatValue(), this.$reason, false, false, 28);
    }
}
