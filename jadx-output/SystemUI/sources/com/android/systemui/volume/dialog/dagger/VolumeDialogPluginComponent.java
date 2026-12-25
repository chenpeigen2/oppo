package com.android.systemui.volume.dialog.dagger;

import com.android.systemui.volume.dialog.dagger.factory.VolumeDialogPluginComponentFactory;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogPluginComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends VolumeDialogPluginComponentFactory {
        @Override // com.android.systemui.volume.dialog.dagger.factory.VolumeDialogPluginComponentFactory
        VolumeDialogPluginComponent create(CoroutineScope coroutineScope);
    }

    VolumeDialogPluginViewModel viewModel();
}
