package com.android.systemui.lowlight.domain.interactor;

import com.android.systemui.lowlight.data.repository.AmbientLightModeMonitorRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AmbientLowLightMonitorInteractor {
    private final Flow currentMonitor;

    public AmbientLowLightMonitorInteractor(AmbientLightModeMonitorRepository ambientLightModeMonitorRepository) {
        this.currentMonitor = ambientLightModeMonitorRepository.getCurrentMonitor();
    }

    public final Flow getCurrentMonitor() {
        return this.currentMonitor;
    }
}
