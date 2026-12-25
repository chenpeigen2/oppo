package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.foundation.gestures.Orientation;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.haptics.ui.VolumeHapticsConfigs;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface Haptics {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Disabled implements Haptics {
        public static final Disabled INSTANCE = new Disabled();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Disabled);
        }

        public final int hashCode() {
            return -141871110;
        }

        public String toString() {
            return "Disabled";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Enabled implements Haptics {
        private final VolumeHapticsConfigs hapticConfigs;
        private final SliderHapticsViewModel.Factory hapticsViewModelFactory;
        private final Orientation orientation;

        public Enabled(SliderHapticsViewModel.Factory factory, VolumeHapticsConfigs volumeHapticsConfigs, Orientation orientation) {
            this.hapticsViewModelFactory = factory;
            this.hapticConfigs = volumeHapticsConfigs;
            this.orientation = orientation;
        }

        public final SliderHapticsViewModel.Factory component1() {
            return this.hapticsViewModelFactory;
        }

        public final VolumeHapticsConfigs component2() {
            return this.hapticConfigs;
        }

        public final Orientation component3() {
            return this.orientation;
        }

        public final Enabled copy(SliderHapticsViewModel.Factory factory, VolumeHapticsConfigs volumeHapticsConfigs, Orientation orientation) {
            return new Enabled(factory, volumeHapticsConfigs, orientation);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Enabled)) {
                return false;
            }
            Enabled enabled = (Enabled) obj;
            return Intrinsics.areEqual(this.hapticsViewModelFactory, enabled.hapticsViewModelFactory) && Intrinsics.areEqual(this.hapticConfigs, enabled.hapticConfigs) && this.orientation == enabled.orientation;
        }

        public final VolumeHapticsConfigs getHapticConfigs() {
            return this.hapticConfigs;
        }

        public final SliderHapticsViewModel.Factory getHapticsViewModelFactory() {
            return this.hapticsViewModelFactory;
        }

        public final Orientation getOrientation() {
            return this.orientation;
        }

        public final int hashCode() {
            return this.orientation.hashCode() + ((this.hapticConfigs.hashCode() + (this.hapticsViewModelFactory.hashCode() * 31)) * 31);
        }

        public final boolean isDiscrete() {
            return !(this.hapticConfigs.getHapticFeedbackConfig().getSliderStepSize() == 0.0f);
        }

        public String toString() {
            return "Enabled(hapticsViewModelFactory=" + this.hapticsViewModelFactory + ", hapticConfigs=" + this.hapticConfigs + ", orientation=" + this.orientation + ")";
        }
    }
}
