package com.android.systemui.volume.panel.dagger;

import com.android.systemui.volume.domain.startable.AudioModeLoggerStartable;
import com.android.systemui.volume.panel.dagger.factory.VolumePanelComponentFactory;
import com.android.systemui.volume.panel.domain.interactor.ComponentsInteractor;
import com.android.systemui.volume.panel.ui.composable.ComponentsFactory;
import com.android.systemui.volume.panel.ui.layout.ComponentsLayoutManager;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumePanelComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory extends VolumePanelComponentFactory {
        @Override // com.android.systemui.volume.panel.dagger.factory.VolumePanelComponentFactory
        VolumePanelComponent create(VolumePanelViewModel volumePanelViewModel, CoroutineScope coroutineScope);
    }

    ComponentsFactory componentsFactory();

    ComponentsInteractor componentsInteractor();

    ComponentsLayoutManager componentsLayoutManager();

    CoroutineScope coroutineScope();

    Set<AudioModeLoggerStartable> volumePanelStartables();
}
