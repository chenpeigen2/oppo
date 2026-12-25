package com.android.systemui.statusbar.systemstatusicons.data.repository;

import kotlin.collections.ArraysKt___ArraysKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OrderedIconSlotNamesRepository {
    private final MutableStateFlow _orderedIconSlotNames;
    private final StateFlow orderedIconSlotNames;

    public OrderedIconSlotNamesRepository(String[] strArr) {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(ArraysKt___ArraysKt.toList(strArr));
        this._orderedIconSlotNames = MutableStateFlow;
        this.orderedIconSlotNames = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow getOrderedIconSlotNames() {
        return this.orderedIconSlotNames;
    }
}
