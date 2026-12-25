package com.android.systemui.volume.dialog.dagger;

import com.android.systemui.volume.dialog.dagger.factory.VolumeDialogComponentFactory;
import com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent;
import com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends VolumeDialogComponentFactory {
        @Override // com.android.systemui.volume.dialog.dagger.factory.VolumeDialogComponentFactory
        VolumeDialogComponent create(CoroutineScope coroutineScope);
    }

    VolumeDialogSliderComponent.Factory sliderComponentFactory();

    VolumeDialogViewBinder volumeDialogViewBinder();
}
