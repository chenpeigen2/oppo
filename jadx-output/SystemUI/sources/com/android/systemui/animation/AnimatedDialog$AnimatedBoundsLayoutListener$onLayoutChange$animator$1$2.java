package com.android.systemui.animation;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.MathUtils;
import android.view.View;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AnimatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int $bottom;
    public /* synthetic */ Rect $bounds;
    public /* synthetic */ int $left;
    public /* synthetic */ int $right;
    public /* synthetic */ int $startBottom;
    public /* synthetic */ int $startLeft;
    public /* synthetic */ int $startRight;
    public /* synthetic */ int $startTop;
    public /* synthetic */ int $top;
    public /* synthetic */ View $view;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        this.$bounds.left = MathKt.roundToInt(MathUtils.lerp(this.$startLeft, this.$left, animatedFraction));
        this.$bounds.top = MathKt.roundToInt(MathUtils.lerp(this.$startTop, this.$top, animatedFraction));
        this.$bounds.right = MathKt.roundToInt(MathUtils.lerp(this.$startRight, this.$right, animatedFraction));
        this.$bounds.bottom = MathKt.roundToInt(MathUtils.lerp(this.$startBottom, this.$bottom, animatedFraction));
        this.$view.setLeft(this.$bounds.left);
        this.$view.setTop(this.$bounds.top);
        this.$view.setRight(this.$bounds.right);
        this.$view.setBottom(this.$bounds.bottom);
    }
}
