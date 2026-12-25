package com.android.systemui.shade;

import android.animation.ValueAnimator;
import android.util.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ QuickSettingsControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ boolean f$5;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        int i3 = this.f$3;
        int i4 = this.f$4;
        boolean z = this.f$5;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        quickSettingsControllerImpl.applyClippingImmediately((int) MathUtils.lerp(i, quickSettingsControllerImpl.mClippingAnimationEndBounds.left, animatedFraction), (int) MathUtils.lerp(i2, quickSettingsControllerImpl.mClippingAnimationEndBounds.top, animatedFraction), (int) MathUtils.lerp(i3, quickSettingsControllerImpl.mClippingAnimationEndBounds.right, animatedFraction), (int) MathUtils.lerp(i4, quickSettingsControllerImpl.mClippingAnimationEndBounds.bottom, animatedFraction), z);
    }
}
