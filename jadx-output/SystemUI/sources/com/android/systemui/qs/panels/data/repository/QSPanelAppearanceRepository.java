package com.android.systemui.qs.panels.data.repository;

import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSPanelAppearanceRepository {
    private final MutableStateFlow _qsPanelShape;
    private final StateFlow qsPanelShape;

    public QSPanelAppearanceRepository() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._qsPanelShape = MutableStateFlow;
        this.qsPanelShape = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow getQsPanelShape() {
        return this.qsPanelShape;
    }

    public final void setQsPanelShape(ShadeScrimShape shadeScrimShape) {
        this._qsPanelShape.setValue(shadeScrimShape);
    }
}
