package com.android.systemui.display.data.repository;

import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DisplayTypeRepositoryImpl implements DisplayTypeRepository {
    private final Flow display;
    private final StateFlow displayId;
    private final DisplayRepository displayRepository;
    private final CoroutineScope mainScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        DisplayTypeRepositoryImpl create(StateFlow stateFlow);
    }

    public DisplayTypeRepositoryImpl(DisplayRepository displayRepository, StateFlow stateFlow, CoroutineScope coroutineScope) {
        this.displayRepository = displayRepository;
        this.displayId = stateFlow;
        this.mainScope = coroutineScope;
        this.display = FlowKt.transformLatest(stateFlow, new DisplayTypeRepositoryImpl$special$$inlined$flatMapLatest$1(null, this));
    }

    @Override // com.android.systemui.display.data.repository.DisplayTypeRepository
    public StateFlow getDisplayType() {
        Flow flow = this.display;
        DisplayTypeRepositoryImpl$special$$inlined$map$1 displayTypeRepositoryImpl$special$$inlined$map$1 = new DisplayTypeRepositoryImpl$special$$inlined$map$1();
        displayTypeRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(displayTypeRepositoryImpl$special$$inlined$map$1, this.mainScope, SharingStarted.Companion.getEagerly(), 1);
    }
}
