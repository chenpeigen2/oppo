package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.data.repository.PulseExpansionRepository;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PulseExpansionInteractor extends FlowDumperImpl {
    private final StateFlow isPulseExpanding;
    private final PulseExpansionRepository repository;

    public PulseExpansionInteractor(PulseExpansionRepository pulseExpansionRepository, DumpManager dumpManager) {
        super(dumpManager, null);
        this.repository = pulseExpansionRepository;
        this.isPulseExpanding = dumpValue(FlowKt.asStateFlow(pulseExpansionRepository.isPulseExpanding()), "isPulseExpanding");
    }

    public final StateFlow isPulseExpanding() {
        return this.isPulseExpanding;
    }

    public final void setPulseExpanding(boolean z) {
        this.repository.isPulseExpanding().setValue(Boolean.valueOf(z));
    }
}
