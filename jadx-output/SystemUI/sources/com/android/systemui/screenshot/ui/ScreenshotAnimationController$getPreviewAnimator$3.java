package com.android.systemui.screenshot.ui;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.util.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotAnimationController$getPreviewAnimator$3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ PointF $endPos;
    public /* synthetic */ PointF $startPos;
    public /* synthetic */ float $startXScale;
    public /* synthetic */ float $startYScale;
    public /* synthetic */ ScreenshotAnimationController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        this.this$0.screenshotPreview.setScaleX(MathUtils.lerp(this.$startXScale, 1.0f, animatedFraction));
        this.this$0.screenshotPreview.setScaleY(MathUtils.lerp(this.$startYScale, 1.0f, animatedFraction));
        this.this$0.screenshotPreview.setX(MathUtils.lerp(this.$startPos.x, this.$endPos.x, animatedFraction) - (this.this$0.screenshotPreview.getWidth() / 2.0f));
    }
}
