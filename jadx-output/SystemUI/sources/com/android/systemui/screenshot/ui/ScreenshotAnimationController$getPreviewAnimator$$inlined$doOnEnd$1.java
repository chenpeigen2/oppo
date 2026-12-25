package com.android.systemui.screenshot.ui;

import android.animation.Animator;
import android.graphics.PointF;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ PointF $endPos$inlined;
    public /* synthetic */ ScreenshotAnimationController this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.this$0.screenshotPreview.setScaleX(1.0f);
        this.this$0.screenshotPreview.setScaleY(1.0f);
        this.this$0.screenshotPreview.setX(this.$endPos$inlined.x - (this.this$0.screenshotPreview.getWidth() / 2.0f));
        this.this$0.screenshotPreview.setY(this.$endPos$inlined.y - (this.this$0.screenshotPreview.getHeight() / 2.0f));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
