package com.android.systemui.keyguard.data.repository;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PulseExpansionRepository extends FlowDumperImpl {
    private final MutableStateFlow isPulseExpanding;

    public PulseExpansionRepository(DumpManager dumpManager) {
        super(dumpManager, null);
        this.isPulseExpanding = (MutableStateFlow) dumpValue(StateFlowKt.MutableStateFlow(Boolean.FALSE), "pulseExpanding");
    }

    public final MutableStateFlow isPulseExpanding() {
        return this.isPulseExpanding;
    }
}
