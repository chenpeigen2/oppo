package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderUiModel {
    private final List<VolumeDialogSliderComponent> floatingSliderComponent;
    private final VolumeDialogSliderComponent sliderComponent;

    /* JADX WARN: Multi-variable type inference failed */
    public VolumeDialogSliderUiModel(VolumeDialogSliderComponent volumeDialogSliderComponent, List<? extends VolumeDialogSliderComponent> list) {
        this.sliderComponent = volumeDialogSliderComponent;
        this.floatingSliderComponent = list;
    }

    public final VolumeDialogSliderComponent component1() {
        return this.sliderComponent;
    }

    public final List<VolumeDialogSliderComponent> component2() {
        return this.floatingSliderComponent;
    }

    public final VolumeDialogSliderUiModel copy(VolumeDialogSliderComponent volumeDialogSliderComponent, List<? extends VolumeDialogSliderComponent> list) {
        return new VolumeDialogSliderUiModel(volumeDialogSliderComponent, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogSliderUiModel)) {
            return false;
        }
        VolumeDialogSliderUiModel volumeDialogSliderUiModel = (VolumeDialogSliderUiModel) obj;
        return Intrinsics.areEqual(this.sliderComponent, volumeDialogSliderUiModel.sliderComponent) && Intrinsics.areEqual(this.floatingSliderComponent, volumeDialogSliderUiModel.floatingSliderComponent);
    }

    public final List<VolumeDialogSliderComponent> getFloatingSliderComponent() {
        return this.floatingSliderComponent;
    }

    public final VolumeDialogSliderComponent getSliderComponent() {
        return this.sliderComponent;
    }

    public final int hashCode() {
        return this.floatingSliderComponent.hashCode() + (this.sliderComponent.hashCode() * 31);
    }

    public String toString() {
        return "VolumeDialogSliderUiModel(sliderComponent=" + this.sliderComponent + ", floatingSliderComponent=" + this.floatingSliderComponent + ")";
    }
}
