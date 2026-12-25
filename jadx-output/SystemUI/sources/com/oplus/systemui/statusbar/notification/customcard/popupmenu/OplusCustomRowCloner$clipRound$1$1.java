package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.animation.ValueAnimator;
import android.util.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomRowCloner$clipRound$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $bottomCornerRadius;
    public /* synthetic */ int $clipBottomAmount;
    public /* synthetic */ int $clipTopAmount;
    public /* synthetic */ float $startBottomCornerRadius;
    public /* synthetic */ int $startClipBottomAmount;
    public /* synthetic */ int $startClipTopAmount;
    public /* synthetic */ float $startTopCornerRadius;
    public /* synthetic */ float $topCornerRadius;
    public /* synthetic */ OplusCustomViewRoundClipView $view;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.$view.setClipTopAmount((int) MathUtils.lerp(this.$startClipTopAmount, this.$clipTopAmount, valueAnimator.getAnimatedFraction()));
        this.$view.setClipBottomAmount((int) MathUtils.lerp(this.$startClipBottomAmount, this.$clipBottomAmount, valueAnimator.getAnimatedFraction()));
        this.$view.setTopCornerRadius(MathUtils.lerp(this.$startTopCornerRadius, this.$topCornerRadius, valueAnimator.getAnimatedFraction()));
        this.$view.setBottomCornerRadius(MathUtils.lerp(this.$startBottomCornerRadius, this.$bottomCornerRadius, valueAnimator.getAnimatedFraction()));
        this.$view.invalidateOutline();
    }
}
