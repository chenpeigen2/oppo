package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.haptics.slider.SliderHapticFeedbackFilter;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SliderState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Empty implements SliderState {
        public static final Empty INSTANCE;
        private static final String a11yClickDescription = null;
        private static final String a11yContentDescription;
        private static final String a11yStateDescription = null;
        private static final String disabledMessage = null;
        private static final SliderHapticFeedbackFilter hapticFilter;
        private static final Icon.Loaded icon = null;
        public static final boolean isEnabled;
        private static final String label;
        private static final ClosedFloatingPointRange valueRange;

        static {
            Empty empty = new Empty();
            INSTANCE = empty;
            valueRange = RangesKt__RangesKt.rangeTo(0.0f, 1.0f);
            hapticFilter = new SliderHapticFeedbackFilter(false, 3);
            label = "";
            a11yContentDescription = empty.getLabel();
            isEnabled = true;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Empty);
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getA11yClickDescription() {
            return a11yClickDescription;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getA11yContentDescription() {
            return a11yContentDescription;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getA11yStateDescription() {
            return a11yStateDescription;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getDisabledMessage() {
            return disabledMessage;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public SliderHapticFeedbackFilter getHapticFilter() {
            return hapticFilter;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public Icon.Loaded getIcon() {
            return icon;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public String getLabel() {
            return label;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public float getStep() {
            return 0.0f;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public float getValue() {
            return 0.0f;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public ClosedFloatingPointRange getValueRange() {
            return valueRange;
        }

        public final int hashCode() {
            return -1291628716;
        }

        @Override // com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState
        public final boolean isEnabled() {
            return isEnabled;
        }

        public String toString() {
            return "Empty";
        }
    }

    String getA11yClickDescription();

    String getA11yContentDescription();

    String getA11yStateDescription();

    String getDisabledMessage();

    SliderHapticFeedbackFilter getHapticFilter();

    Icon.Loaded getIcon();

    String getLabel();

    float getStep();

    float getValue();

    ClosedFloatingPointRange getValueRange();

    boolean isEnabled();
}
