package com.android.systemui.volume.dialog.sliders.domain.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSlidersModel {
    private final List<VolumeDialogSliderType> floatingSliders;
    private final VolumeDialogSliderType slider;

    /* JADX WARN: Multi-variable type inference failed */
    public VolumeDialogSlidersModel(VolumeDialogSliderType volumeDialogSliderType, List<? extends VolumeDialogSliderType> list) {
        this.slider = volumeDialogSliderType;
        this.floatingSliders = list;
    }

    public final VolumeDialogSliderType component1() {
        return this.slider;
    }

    public final List<VolumeDialogSliderType> component2() {
        return this.floatingSliders;
    }

    public final VolumeDialogSlidersModel copy(VolumeDialogSliderType volumeDialogSliderType, List<? extends VolumeDialogSliderType> list) {
        return new VolumeDialogSlidersModel(volumeDialogSliderType, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogSlidersModel)) {
            return false;
        }
        VolumeDialogSlidersModel volumeDialogSlidersModel = (VolumeDialogSlidersModel) obj;
        return Intrinsics.areEqual(this.slider, volumeDialogSlidersModel.slider) && Intrinsics.areEqual(this.floatingSliders, volumeDialogSlidersModel.floatingSliders);
    }

    public final List<VolumeDialogSliderType> getFloatingSliders() {
        return this.floatingSliders;
    }

    public final VolumeDialogSliderType getSlider() {
        return this.slider;
    }

    public final int hashCode() {
        return this.floatingSliders.hashCode() + (this.slider.hashCode() * 31);
    }

    public String toString() {
        return "VolumeDialogSlidersModel(slider=" + this.slider + ", floatingSliders=" + this.floatingSliders + ")";
    }
}
