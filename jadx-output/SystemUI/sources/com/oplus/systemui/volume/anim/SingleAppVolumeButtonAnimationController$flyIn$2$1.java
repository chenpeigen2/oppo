package com.oplus.systemui.volume.anim;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SingleAppVolumeButtonAnimationController$flyIn$2$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SingleAppVolumeButtonAnimationController this$0;

    public /* synthetic */ SingleAppVolumeButtonAnimationController$flyIn$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.view.setX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                this.this$0.view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                this.this$0.view.setX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
