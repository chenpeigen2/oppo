package com.android.systemui.haptics.slider;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SliderHapticFeedbackFilter {
    public boolean vibrateOnLowerBookend;
    public boolean vibrateOnUpperBookend;

    public /* synthetic */ SliderHapticFeedbackFilter(boolean z, int i) {
        this(true, (i & 2) != 0 ? true : z);
    }

    public final SliderHapticFeedbackFilter copy(boolean z, boolean z2) {
        return new SliderHapticFeedbackFilter(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SliderHapticFeedbackFilter)) {
            return false;
        }
        SliderHapticFeedbackFilter sliderHapticFeedbackFilter = (SliderHapticFeedbackFilter) obj;
        return this.vibrateOnUpperBookend == sliderHapticFeedbackFilter.vibrateOnUpperBookend && this.vibrateOnLowerBookend == sliderHapticFeedbackFilter.vibrateOnLowerBookend;
    }

    public final boolean getVibrateOnLowerBookend() {
        return this.vibrateOnLowerBookend;
    }

    public final boolean getVibrateOnUpperBookend() {
        return this.vibrateOnUpperBookend;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.vibrateOnLowerBookend) + (Boolean.hashCode(this.vibrateOnUpperBookend) * 31);
    }

    public final void setVibrateOnLowerBookend(boolean z) {
        this.vibrateOnLowerBookend = z;
    }

    public final void setVibrateOnUpperBookend(boolean z) {
        this.vibrateOnUpperBookend = z;
    }

    public String toString() {
        return IconProvider$$ExternalSyntheticOutline0.m("SliderHapticFeedbackFilter(vibrateOnUpperBookend=", ", vibrateOnLowerBookend=", ")", this.vibrateOnUpperBookend, this.vibrateOnLowerBookend);
    }

    public SliderHapticFeedbackFilter(boolean z, boolean z2) {
        this.vibrateOnUpperBookend = z;
        this.vibrateOnLowerBookend = z2;
    }
}
