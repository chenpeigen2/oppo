package com.android.systemui.statusbar;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ViewTransformationHelper$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewTransformationHelper f$0;
    public /* synthetic */ TransformableView f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.transformTo(this.f$1, valueAnimator.getAnimatedFraction());
                break;
            default:
                this.f$0.transformFrom(this.f$1, valueAnimator.getAnimatedFraction());
                break;
        }
    }
}
