package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BaseBackgroundDrawable$1$2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseBackgroundDrawable this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseBackgroundDrawable baseBackgroundDrawable = this.this$0;
                baseBackgroundDrawable.rotationAngle = (fFloatValue * 720.0f) + baseBackgroundDrawable.rotationStart;
                baseBackgroundDrawable.invalidateSelf();
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseBackgroundDrawable baseBackgroundDrawable2 = this.this$0;
                baseBackgroundDrawable2.innerGlowAlpha = (int) ((1.0f - fFloatValue2) * 255.0f);
                baseBackgroundDrawable2.invalidateSelf();
                break;
        }
    }
}
