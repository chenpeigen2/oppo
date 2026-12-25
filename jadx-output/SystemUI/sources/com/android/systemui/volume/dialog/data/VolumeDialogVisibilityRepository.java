package com.android.systemui.volume.dialog.data;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogVisibilityRepository {
    private final Flow dialogVisibility;
    private final MutableStateFlow mutableDialogVisibility;

    public VolumeDialogVisibilityRepository() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(VolumeDialogVisibilityModel.Invisible.Companion);
        this.mutableDialogVisibility = MutableStateFlow;
        this.dialogVisibility = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final Flow getDialogVisibility() {
        return this.dialogVisibility;
    }

    public final void updateVisibility(Function1 function1) {
        Object value;
        MutableStateFlow mutableStateFlow = this.mutableDialogVisibility;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, function1.invoke(value)));
    }
}
