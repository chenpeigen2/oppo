package com.android.systemui.volume.panel.dagger.factory;

import com.android.systemui.volume.panel.dagger.VolumePanelComponent;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface VolumePanelComponentFactory {
    VolumePanelComponent create(VolumePanelViewModel volumePanelViewModel, CoroutineScope coroutineScope);
}
