package com.android.systemui.dreams.homecontrols.system;

import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource;
import com.android.systemui.dreams.homecontrols.system.domain.interactor.HomeControlsComponentInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocalHomeControlsDataSourceDelegator implements HomeControlsDataSource {
    private final Flow componentInfo;

    public LocalHomeControlsDataSourceDelegator(HomeControlsComponentInteractor homeControlsComponentInteractor, ControlsSettingsRepository controlsSettingsRepository) {
        this.componentInfo = FlowKt.combine(homeControlsComponentInteractor.getPanelComponent(), controlsSettingsRepository.getAllowActionOnTrivialControlsInLockscreen(), new LocalHomeControlsDataSourceDelegator$componentInfo$1(3, null));
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource
    public Flow getComponentInfo() {
        return this.componentInfo;
    }
}
