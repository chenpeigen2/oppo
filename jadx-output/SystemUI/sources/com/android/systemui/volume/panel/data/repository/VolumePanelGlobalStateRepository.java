package com.android.systemui.volume.panel.data.repository;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.volume.panel.shared.VolumePanelLogger;
import com.android.systemui.volume.panel.shared.model.VolumePanelGlobalState;
import java.io.PrintWriter;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumePanelGlobalStateRepository implements Dumpable {
    private final StateFlow globalState;
    private final VolumePanelLogger logger;
    private final MutableStateFlow mutableGlobalState;

    public VolumePanelGlobalStateRepository(DumpManager dumpManager, VolumePanelLogger volumePanelLogger) {
        this.logger = volumePanelLogger;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new VolumePanelGlobalState(false));
        this.mutableGlobalState = MutableStateFlow;
        this.globalState = FlowKt.asStateFlow(MutableStateFlow);
        dumpManager.registerNormalDumpable("VolumePanelGlobalStateRepository", this);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isVisible: ", ((VolumePanelGlobalState) this.globalState.getValue()).isVisible);
    }

    public final StateFlow getGlobalState() {
        return this.globalState;
    }

    public final void updateVolumePanelState(Function1 function1) {
        Object value;
        MutableStateFlow mutableStateFlow = this.mutableGlobalState;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, function1.invoke(value)));
        this.logger.onVolumePanelGlobalStateChanged((VolumePanelGlobalState) this.mutableGlobalState.getValue());
    }
}
