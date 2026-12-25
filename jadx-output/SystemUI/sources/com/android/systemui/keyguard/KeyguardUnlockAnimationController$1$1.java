package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardUnlockAnimationController$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUnlockAnimationController this$0;

    public /* synthetic */ KeyguardUnlockAnimationController$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.surfaceBehindAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                this.this$0.updateSurfaceBehindAppearAmount();
                break;
            case 1:
                this.this$0.setWallpaperAppearAmount(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.this$0.openingWallpapers);
                break;
            case 2:
                this.this$0.setWallpaperAppearAmount(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.this$0.closingWallpapers);
                break;
            default:
                this.this$0.surfaceBehindAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                KeyguardUnlockAnimationController.setSurfaceBehindAppearAmount$default(this.this$0, ((Float) valueAnimator.getAnimatedValue()).floatValue(), false, 2, null);
                ((OplusKeyguardUnlockAnimationControllerEx) this.this$0.oplusKeyguardUnlockAnimationController.get()).tryToDisableHighLightControl(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
