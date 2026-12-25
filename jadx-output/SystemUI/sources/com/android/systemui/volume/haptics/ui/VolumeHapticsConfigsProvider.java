package com.android.systemui.volume.haptics.ui;

import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackFilter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeHapticsConfigsProvider {
    public static final VolumeHapticsConfigsProvider INSTANCE = new VolumeHapticsConfigsProvider();

    public static VolumeHapticsConfigs provideConfigs(float f, SliderHapticFeedbackFilter sliderHapticFeedbackFilter) {
        SeekableSliderTrackerConfig seekableSliderTrackerConfig;
        SliderHapticFeedbackConfig sliderHapticFeedbackConfig;
        if (f == 0.0f) {
            sliderHapticFeedbackConfig = new SliderHapticFeedbackConfig(0.0f, 0.0f, 0.1f, 0.02f, 4, 0.5f, 0.0f, 0.0f, sliderHapticFeedbackFilter, 15919);
            seekableSliderTrackerConfig = new SeekableSliderTrackerConfig(0.01f, 0.99f, 3);
        } else {
            SliderHapticFeedbackConfig sliderHapticFeedbackConfig2 = new SliderHapticFeedbackConfig(0.2f, 0.5f, 0.2f, 0.0f, 0, 0.1f, 0.2f, f, sliderHapticFeedbackFilter, 5795);
            seekableSliderTrackerConfig = new SeekableSliderTrackerConfig(0.0f, 1.0f, 3);
            sliderHapticFeedbackConfig = sliderHapticFeedbackConfig2;
        }
        return new VolumeHapticsConfigs(sliderHapticFeedbackConfig, seekableSliderTrackerConfig);
    }

    public final VolumeHapticsConfigs continuousConfigs(SliderHapticFeedbackFilter sliderHapticFeedbackFilter) {
        return provideConfigs(0.0f, sliderHapticFeedbackFilter);
    }

    public final VolumeHapticsConfigs discreteConfigs(float f, SliderHapticFeedbackFilter sliderHapticFeedbackFilter) {
        return provideConfigs(f, sliderHapticFeedbackFilter);
    }
}
