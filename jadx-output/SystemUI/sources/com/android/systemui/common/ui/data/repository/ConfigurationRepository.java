package com.android.systemui.common.ui.data.repository;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ConfigurationRepository {
    Flow getConfigurationValues();

    Flow getOnAnyConfigurationChange();

    Flow getOnConfigurationChange();

    StateFlow getOnMovedToDisplay();

    float getResolutionScale();

    StateFlow getScaleForResolution();
}
