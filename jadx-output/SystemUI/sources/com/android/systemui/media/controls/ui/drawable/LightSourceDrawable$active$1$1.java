package com.android.systemui.media.controls.ui.drawable;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LightSourceDrawable$active$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LightSourceDrawable this$0;

    public /* synthetic */ LightSourceDrawable$active$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.rippleData.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.invalidateSelf();
                break;
            case 1:
                this.this$0.rippleData.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.invalidateSelf();
                break;
            default:
                this.this$0.rippleData.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.invalidateSelf();
                break;
        }
    }
}
