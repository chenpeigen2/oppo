package com.oplus.systemui.statusbar.pipeline.mobile.data;

import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface OplusMobileConnectionRepository {
    StateFlow getCapabilityType();

    StateFlow getOplusFeatureChanged();

    StateFlow getS5GCellCount();

    StateFlow isVoNrEnabled();
}
