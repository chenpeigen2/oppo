package com.android.systemui.haptics.slider;

import android.view.VelocityTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HapticSliderPlugin$dragVelocityProvider$1 implements SliderDragVelocityProvider {
    public /* synthetic */ SliderHapticFeedbackConfig $sliderHapticFeedbackConfig;
    public /* synthetic */ HapticSliderPlugin this$0;

    @Override // com.android.systemui.haptics.slider.SliderDragVelocityProvider
    public final float getTrackedVelocity() {
        HapticSliderPlugin hapticSliderPlugin = this.this$0;
        VelocityTracker velocityTracker = hapticSliderPlugin.velocityTracker;
        SliderHapticFeedbackConfig sliderHapticFeedbackConfig = this.$sliderHapticFeedbackConfig;
        velocityTracker.computeCurrentVelocity(1000, sliderHapticFeedbackConfig.getMaxVelocityToScale());
        if (hapticSliderPlugin.velocityTracker.isAxisSupported(sliderHapticFeedbackConfig.getVelocityAxis())) {
            return hapticSliderPlugin.velocityTracker.getAxisVelocity(sliderHapticFeedbackConfig.getVelocityAxis());
        }
        return 0.0f;
    }
}
