package com.android.systemui.volume.dialog.sliders.dagger;

import com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType;
import com.android.systemui.volume.dialog.sliders.ui.VolumeDialogOverscrollViewBinder;
import com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSliderViewBinder;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogSliderComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        VolumeDialogSliderComponent create(VolumeDialogSliderType volumeDialogSliderType);
    }

    VolumeDialogOverscrollViewBinder overscrollViewBinder();

    VolumeDialogSliderViewBinder sliderViewBinder();

    VolumeDialogSliderViewModel sliderViewModel();
}
