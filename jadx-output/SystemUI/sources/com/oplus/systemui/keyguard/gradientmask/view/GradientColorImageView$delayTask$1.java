package com.oplus.systemui.keyguard.gradientmask.view;

import com.oplus.systemui.keyguard.gradientmask.view.GradientColorImageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GradientColorImageView$delayTask$1 implements Runnable {
    public float animaResponse;
    public boolean showColorMask;
    public /* synthetic */ GradientColorImageView this$0;
    public boolean withAnimation;

    public final float getAnimaResponse() {
        return this.animaResponse;
    }

    public final boolean getShowColorMask() {
        return this.showColorMask;
    }

    public final boolean getWithAnimation() {
        return this.withAnimation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.showColorMask;
        GradientColorImageView gradientColorImageView = this.this$0;
        boolean z2 = this.withAnimation;
        if (!z) {
            GradientColorImageView.hideColorMask$default(gradientColorImageView, z2, this.animaResponse, 2);
            return;
        }
        float f = this.animaResponse;
        GradientColorImageView.Companion companion = GradientColorImageView.Companion;
        gradientColorImageView.showColorMask(0L, f, z2);
    }

    public final void setAnimaResponse(float f) {
        this.animaResponse = f;
    }

    public final void setShowColorMask(boolean z) {
        this.showColorMask = z;
    }

    public final void setWithAnimation(boolean z) {
        this.withAnimation = z;
    }
}
