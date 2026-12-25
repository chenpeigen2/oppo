package com.android.systemui.cursorposition.data.repository;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.data.repository.DisplayRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MultiDisplayCursorPositionRepositoryImpl implements MultiDisplayCursorPositionRepository {
    private final Flow allDisplaysCursorPositions;
    private final CoroutineScope backgroundScope;
    private final StateFlow cursorPositions;
    private final PerDisplayRepository cursorRepositories;
    private final DisplayRepository displayRepository;

    public MultiDisplayCursorPositionRepositoryImpl(DisplayRepository displayRepository, CoroutineScope coroutineScope, PerDisplayRepository perDisplayRepository) {
        this.displayRepository = displayRepository;
        this.backgroundScope = coroutineScope;
        this.cursorRepositories = perDisplayRepository;
        Flow displayAdditionEvent = displayRepository.getDisplayAdditionEvent();
        MultiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1 multiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1 = new MultiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1();
        multiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = displayAdditionEvent;
        VarHandle.storeStoreFence();
        Flow flowFlatMapMerge = FlowKt.flatMapMerge(FlowKt.onStart(multiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1, new MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2(this, null)), FlowKt__MergeKt.DEFAULT_CONCURRENCY, new MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3(this, null));
        this.allDisplaysCursorPositions = flowFlatMapMerge;
        this.cursorPositions = FlowKt.stateIn(flowFlatMapMerge, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    @Override // com.android.systemui.cursorposition.data.repository.MultiDisplayCursorPositionRepository
    public StateFlow getCursorPositions() {
        return this.cursorPositions;
    }
}
