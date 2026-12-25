package com.android.systemui.volume.panel.component.spatial.ui.viewmodel;

import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SpatialAudioButtonViewModel {
    private final ButtonViewModel button;
    private final SpatialAudioEnabledModel model;

    public SpatialAudioButtonViewModel(SpatialAudioEnabledModel spatialAudioEnabledModel, ButtonViewModel buttonViewModel) {
        this.model = spatialAudioEnabledModel;
        this.button = buttonViewModel;
    }

    public final SpatialAudioEnabledModel component1() {
        return this.model;
    }

    public final ButtonViewModel component2() {
        return this.button;
    }

    public final SpatialAudioButtonViewModel copy(SpatialAudioEnabledModel spatialAudioEnabledModel, ButtonViewModel buttonViewModel) {
        return new SpatialAudioButtonViewModel(spatialAudioEnabledModel, buttonViewModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpatialAudioButtonViewModel)) {
            return false;
        }
        SpatialAudioButtonViewModel spatialAudioButtonViewModel = (SpatialAudioButtonViewModel) obj;
        return Intrinsics.areEqual(this.model, spatialAudioButtonViewModel.model) && Intrinsics.areEqual(this.button, spatialAudioButtonViewModel.button);
    }

    public final ButtonViewModel getButton() {
        return this.button;
    }

    public final SpatialAudioEnabledModel getModel() {
        return this.model;
    }

    public final int hashCode() {
        return this.button.hashCode() + (this.model.hashCode() * 31);
    }

    public String toString() {
        return "SpatialAudioButtonViewModel(model=" + this.model + ", button=" + this.button + ")";
    }
}
