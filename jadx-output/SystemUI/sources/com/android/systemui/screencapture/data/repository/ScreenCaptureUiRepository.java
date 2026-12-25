package com.android.systemui.screencapture.data.repository;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureUiRepository {
    private final Map<ScreenCaptureType, MutableStateFlow> _uiStates = new LinkedHashMap();

    public final StateFlow uiState(ScreenCaptureType screenCaptureType) {
        Map<ScreenCaptureType, MutableStateFlow> map = this._uiStates;
        MutableStateFlow MutableStateFlow = map.get(screenCaptureType);
        if (MutableStateFlow == null) {
            MutableStateFlow = StateFlowKt.MutableStateFlow(new ScreenCaptureUiState.Invisible());
            map.put(screenCaptureType, MutableStateFlow);
        }
        return FlowKt.asStateFlow(MutableStateFlow);
    }

    public final void updateStateForType(ScreenCaptureType screenCaptureType, Function1 function1) {
        Object value;
        Map<ScreenCaptureType, MutableStateFlow> map = this._uiStates;
        MutableStateFlow MutableStateFlow = map.get(screenCaptureType);
        if (MutableStateFlow == null) {
            MutableStateFlow = StateFlowKt.MutableStateFlow(new ScreenCaptureUiState.Invisible());
            map.put(screenCaptureType, MutableStateFlow);
        }
        MutableStateFlow mutableStateFlow = MutableStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, function1.invoke(value)));
    }
}
