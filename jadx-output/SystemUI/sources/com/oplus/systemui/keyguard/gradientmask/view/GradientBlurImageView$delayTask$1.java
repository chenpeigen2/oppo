package com.oplus.systemui.keyguard.gradientmask.view;

import com.oplus.systemui.keyguard.gradientmask.view.GradientBlurImageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GradientBlurImageView$delayTask$1 implements Runnable {
    public float animaResponse;
    public boolean showBlurMask;
    public /* synthetic */ GradientBlurImageView this$0;
    public boolean withAnimation;

    public final float getAnimaResponse() {
        return this.animaResponse;
    }

    public final boolean getShowBlurMask() {
        return this.showBlurMask;
    }

    public final boolean getWithAnimation() {
        return this.withAnimation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.showBlurMask;
        GradientBlurImageView gradientBlurImageView = this.this$0;
        boolean z2 = this.withAnimation;
        if (!z) {
            GradientBlurImageView.hideBlurMask$default(gradientBlurImageView, z2, this.animaResponse, 2);
            return;
        }
        float f = this.animaResponse;
        GradientBlurImageView.Companion companion = GradientBlurImageView.Companion;
        gradientBlurImageView.showBlurMask(0L, f, z2);
    }

    public final void setAnimaResponse(float f) {
        this.animaResponse = f;
    }

    public final void setShowBlurMask(boolean z) {
        this.showBlurMask = z;
    }

    public final void setWithAnimation(boolean z) {
        this.withAnimation = z;
    }
}
