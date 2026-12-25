package com.android.systemui.volume.haptics.ui;

import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeHapticsConfigs {
    private final SliderHapticFeedbackConfig hapticFeedbackConfig;
    private final SeekableSliderTrackerConfig sliderTrackerConfig;

    public VolumeHapticsConfigs(SliderHapticFeedbackConfig sliderHapticFeedbackConfig, SeekableSliderTrackerConfig seekableSliderTrackerConfig) {
        this.hapticFeedbackConfig = sliderHapticFeedbackConfig;
        this.sliderTrackerConfig = seekableSliderTrackerConfig;
    }

    public final SliderHapticFeedbackConfig component1() {
        return this.hapticFeedbackConfig;
    }

    public final SeekableSliderTrackerConfig component2() {
        return this.sliderTrackerConfig;
    }

    public final VolumeHapticsConfigs copy(SliderHapticFeedbackConfig sliderHapticFeedbackConfig, SeekableSliderTrackerConfig seekableSliderTrackerConfig) {
        return new VolumeHapticsConfigs(sliderHapticFeedbackConfig, seekableSliderTrackerConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeHapticsConfigs)) {
            return false;
        }
        VolumeHapticsConfigs volumeHapticsConfigs = (VolumeHapticsConfigs) obj;
        return Intrinsics.areEqual(this.hapticFeedbackConfig, volumeHapticsConfigs.hapticFeedbackConfig) && Intrinsics.areEqual(this.sliderTrackerConfig, volumeHapticsConfigs.sliderTrackerConfig);
    }

    public final SliderHapticFeedbackConfig getHapticFeedbackConfig() {
        return this.hapticFeedbackConfig;
    }

    public final SeekableSliderTrackerConfig getSliderTrackerConfig() {
        return this.sliderTrackerConfig;
    }

    public final int hashCode() {
        return this.sliderTrackerConfig.hashCode() + (this.hapticFeedbackConfig.hashCode() * 31);
    }

    public String toString() {
        return "VolumeHapticsConfigs(hapticFeedbackConfig=" + this.hapticFeedbackConfig + ", sliderTrackerConfig=" + this.sliderTrackerConfig + ")";
    }
}
