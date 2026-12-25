package com.android.app.displaylib;

import android.view.IWindowManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplaysWithDecorationsRepositoryImpl implements DisplaysWithDecorationsRepository {
    private final Flow decorationEvents = FlowKt.callbackFlow(new DisplaysWithDecorationsRepositoryImpl$decorationEvents$1(this, null));
    private final StateFlow displayIdsWithSystemDecorations;
    private final Set<Integer> initialDisplayIdsWithDecorations;
    private final IWindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class Event {
        public final int displayId;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Add extends Event {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Remove extends Event {
        }

        public Event(int i) {
            this.displayId = i;
        }

        public final int getDisplayId() {
            return this.displayId;
        }
    }

    public DisplaysWithDecorationsRepositoryImpl(IWindowManager iWindowManager, CoroutineScope coroutineScope, DisplayRepository displayRepository) {
        this.windowManager = iWindowManager;
        Iterable iterable = (Iterable) displayRepository.getDisplayIds().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (this.windowManager.shouldShowSystemDecors(((Number) obj).intValue())) {
                arrayList.add(obj);
            }
        }
        Set<Integer> set = CollectionsKt___CollectionsKt.toSet(arrayList);
        this.initialDisplayIdsWithDecorations = set;
        Flow flow = this.decorationEvents;
        Flow displayRemovalEvent = displayRepository.getDisplayRemovalEvent();
        DisplaysWithDecorationsRepositoryImpl$special$$inlined$map$1 displaysWithDecorationsRepositoryImpl$special$$inlined$map$1 = new DisplaysWithDecorationsRepositoryImpl$special$$inlined$map$1();
        displaysWithDecorationsRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = displayRemovalEvent;
        VarHandle.storeStoreFence();
        this.displayIdsWithSystemDecorations = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.scan(FlowKt.merge(flow, displaysWithDecorationsRepositoryImpl$special$$inlined$map$1), set, new DisplaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2(3, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), set);
    }

    @Override // com.android.app.displaylib.DisplaysWithDecorationsRepository
    public StateFlow getDisplayIdsWithSystemDecorations() {
        return this.displayIdsWithSystemDecorations;
    }
}
