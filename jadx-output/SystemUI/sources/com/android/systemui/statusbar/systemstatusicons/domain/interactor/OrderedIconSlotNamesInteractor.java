package com.android.systemui.statusbar.systemstatusicons.domain.interactor;

import com.android.systemui.statusbar.systemstatusicons.data.repository.OrderedIconSlotNamesRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OrderedIconSlotNamesInteractor {
    private final StateFlow orderedIconSlotNames;

    public OrderedIconSlotNamesInteractor(OrderedIconSlotNamesRepository orderedIconSlotNamesRepository) {
        this.orderedIconSlotNames = orderedIconSlotNamesRepository.getOrderedIconSlotNames();
    }

    public final StateFlow getOrderedIconSlotNames() {
        return this.orderedIconSlotNames;
    }
}
