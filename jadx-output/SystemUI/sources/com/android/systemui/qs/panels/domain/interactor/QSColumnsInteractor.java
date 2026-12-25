package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.QSColumnsRepository;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSColumnsInteractor {
    private final StateFlow columns;

    public QSColumnsInteractor(CoroutineScope coroutineScope, QSColumnsRepository qSColumnsRepository, ShadeModeInteractor shadeModeInteractor) {
        this.columns = FlowKt.stateIn(FlowKt.transformLatest(shadeModeInteractor.getShadeMode(), new QSColumnsInteractor$special$$inlined$flatMapLatest$1(null, qSColumnsRepository)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Integer.valueOf(qSColumnsRepository.getDefaultColumns()));
    }

    public final StateFlow getColumns() {
        return this.columns;
    }
}
