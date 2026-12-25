package com.android.systemui.volume.dialog.data.repository;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogStateRepository {
    private final MutableStateFlow mutableState;
    private final Flow state;

    public VolumeDialogStateRepository() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new VolumeDialogStateModel(false, VolumeDialogSafetyWarningModel.Invisible.INSTANCE, VolumeDialogCsdWarningModel.Invisible.INSTANCE, false, MapsKt__MapsKt.emptyMap(), 0, 0, 0, null, null, -1, false, false, false, false));
        this.mutableState = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final Flow getState() {
        return this.state;
    }

    public final void updateState(Function1 function1) {
        Object value;
        MutableStateFlow mutableStateFlow = this.mutableState;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, function1.invoke(value)));
    }
}
