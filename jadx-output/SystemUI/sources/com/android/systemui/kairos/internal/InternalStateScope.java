package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateScope;
import com.android.systemui.kairos.Transactional;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface InternalStateScope extends EvalScope, StateScope {
    /* bridge */ /* synthetic */ default Events applyLatestStateful(Events events) {
        return super.applyLatestStateful(events);
    }

    /* bridge */ /* synthetic */ default Events applyLatestStatefulForKey(Events events, Integer num) {
        return super.applyLatestStatefulForKey(events, num);
    }

    /* synthetic */ Pair applyLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, NameTag nameTag);

    /* bridge */ /* synthetic */ default Incremental applyStateIncrementally(Incremental incremental) {
        return super.applyStateIncrementally(incremental);
    }

    /* bridge */ /* synthetic */ default Object applyStateful(Function1 function1) {
        return super.applyStateful(function1);
    }

    /* bridge */ /* synthetic */ default DeferredValue applyStatefulDeferred(Function1 function1) {
        return super.applyStatefulDeferred(function1);
    }

    /* synthetic */ Events applyStatefuls(Events events, NameTag nameTag);

    /* bridge */ /* synthetic */ default State applyStatefuls(State state) {
        return super.applyStatefuls(state);
    }

    /* synthetic */ DeferredValue childStateScope(Events events, NameTag nameTag, Function1 function1);

    /* bridge */ /* synthetic */ default State combineStateTransactionally(State state, State state2, Function3 function3) {
        return super.combineStateTransactionally(state, state2, function3);
    }

    /* bridge */ /* synthetic */ default State combineTransactionally(State state, State state2, State state3, State state4, Function5 function5) {
        return super.combineTransactionally(state, state2, state3, state4, function5);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.DeferScope
    /* synthetic */ void deferAction(Function0 function0);

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.DeferScope
    /* synthetic */ Lazy deferAsync(Function0 function0);

    /* synthetic */ DeferredValue deferredStateScope(Function1 function1);

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue deferredTransactionScope(Function1 function1);

    /* bridge */ /* synthetic */ default Events distinctUntilChanged(Events events, Function2 function2) {
        return super.distinctUntilChanged(events, function2);
    }

    /* bridge */ /* synthetic */ default Incremental filterIncrementally(Incremental incremental, Function2 function2) {
        return super.filterIncrementally(incremental, function2);
    }

    /* bridge */ /* synthetic */ default Events flatMapLatestStateful(Events events, Function2 function2) {
        return super.flatMapLatestStateful(events, function2);
    }

    /* bridge */ /* synthetic */ default State flatMapTransactionally(State state, Function2 function2) {
        return super.flatMapTransactionally(state, function2);
    }

    /* bridge */ /* synthetic */ default Events flatten(Events events) {
        return super.flatten(events);
    }

    /* bridge */ /* synthetic */ default State foldState(Events events, Object obj, NameTag nameTag, Function3 function3) {
        return super.foldState(events, obj, nameTag, function3);
    }

    /* bridge */ /* synthetic */ default State foldStateDeferred(Events events, DeferredValue deferredValue, Function3 function3) {
        return super.foldStateDeferred(events, deferredValue, function3);
    }

    /* synthetic */ Incremental foldStateMapIncrementally(Events events, DeferredValue deferredValue, NameTag nameTag);

    /* bridge */ /* synthetic */ default Incremental foldStateMapIncrementally(Events events, Map map) {
        return super.foldStateMapIncrementally(events, map);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ Scheduler getCompactor();

    Events getDeathSignal();

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ long getEpoch();

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ Network getNetwork();

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope, com.android.systemui.kairos.internal.InitScope
    /* synthetic */ Object getNetworkId();

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    /* synthetic */ Events getNow();

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ Scheduler getScheduler();

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ TransactionStore getTransactionStore();

    /* bridge */ /* synthetic */ default State holdLatestStateful(Events events, Function1 function1) {
        return super.holdLatestStateful(events, function1);
    }

    /* bridge */ /* synthetic */ default Incremental holdLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num) {
        return super.holdLatestStatefulForKey(events, deferredValue, num);
    }

    /* bridge */ /* synthetic */ default State holdState(Events events, Object obj, NameTag nameTag) {
        return super.holdState(events, obj, nameTag);
    }

    /* synthetic */ State holdStateDeferred(Events events, DeferredValue deferredValue, NameTag nameTag);

    /* bridge */ /* synthetic */ default Incremental mapIncrementalState(Incremental incremental, Function2 function2) {
        return super.mapIncrementalState(incremental, function2);
    }

    /* bridge */ /* synthetic */ default Events mapIndexed(Events events, Function3 function3) {
        return super.mapIndexed(events, function3);
    }

    /* bridge */ /* synthetic */ default Events mapLatestStateful(Events events, Function2 function2) {
        return super.mapLatestStateful(events, function2);
    }

    /* bridge */ /* synthetic */ default Events mapLatestStatefulForKey(Events events, Integer num, Function2 function2) {
        return super.mapLatestStatefulForKey(events, num, function2);
    }

    /* bridge */ /* synthetic */ default Events mapStateful(Events events, Function2 function2) {
        return super.mapStateful(events, function2);
    }

    /* bridge */ /* synthetic */ default State mapTransactionally(State state, Function2 function2) {
        return super.mapTransactionally(state, function2);
    }

    /* bridge */ /* synthetic */ default Incremental mapValuesTransactionally(Incremental incremental, Function2 function2) {
        return super.mapValuesTransactionally(incremental, function2);
    }

    /* bridge */ /* synthetic */ default Events mergeEventsIncrementally(Events events, DeferredValue deferredValue) {
        return super.mergeEventsIncrementally(events, deferredValue);
    }

    /* bridge */ /* synthetic */ default Events mergeEventsIncrementallyPromptly(Events events, DeferredValue deferredValue) {
        return super.mergeEventsIncrementallyPromptly(events, deferredValue);
    }

    /* bridge */ /* synthetic */ default Events nextOnly(Events events) {
        return super.nextOnly(events);
    }

    /* bridge */ /* synthetic */ default Events pairwise(Events events) {
        return super.pairwise(events);
    }

    /* bridge */ /* synthetic */ default Events sample(Events events, Events events2, Function3 function3) {
        return super.sample(events, events2, function3);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue sampleDeferred(State state);

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue sampleDeferred(Transactional transactional);

    /* bridge */ /* synthetic */ default Incremental sampleTransactionals(Incremental incremental) {
        return super.sampleTransactionals(incremental);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleDeactivation(Output output);

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleDeactivation(PushNode pushNode);

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleDispatchedOutput(ContinuationInterceptor continuationInterceptor, Function0 function0);

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleMuxMover(MuxDeferredNode muxDeferredNode);

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    /* synthetic */ void scheduleOutput(Output output);

    /* bridge */ /* synthetic */ default Events skipNext(Events events) {
        return super.skipNext(events);
    }

    /* bridge */ /* synthetic */ default Events takeUntil(Events events, Events events2) {
        return super.takeUntil(events, events2);
    }

    <A> Events truncateToScope(Events events, NameData nameData);

    /* bridge */ /* synthetic */ default Events withIndex(Events events) {
        return super.withIndex(events);
    }

    /* bridge */ /* synthetic */ default State applyLatestStateful(State state) {
        return super.applyLatestStateful(state);
    }

    /* bridge */ /* synthetic */ default Incremental applyLatestStatefulForKey(Incremental incremental, Integer num) {
        return super.applyLatestStatefulForKey(incremental, num);
    }

    /* bridge */ /* synthetic */ default State combineTransactionally(State state, State state2, State state3, Function4 function4) {
        return super.combineTransactionally(state, state2, state3, function4);
    }

    /* bridge */ /* synthetic */ default Incremental holdLatestStatefulForKey(Events events, Map map, Integer num) {
        return super.holdLatestStatefulForKey(events, map, num);
    }

    /* bridge */ /* synthetic */ default Pair mapLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, Function2 function2) {
        return super.mapLatestStatefulForKey(events, deferredValue, num, function2);
    }

    /* bridge */ /* synthetic */ default Events mergeEventsIncrementally(Events events, Map map) {
        return super.mergeEventsIncrementally(events, map);
    }

    /* bridge */ /* synthetic */ default Events mergeEventsIncrementallyPromptly(Events events, Map map) {
        return super.mergeEventsIncrementallyPromptly(events, map);
    }

    /* bridge */ /* synthetic */ default Events pairwise(Events events, Object obj) {
        return super.pairwise(events, (Events) obj);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    /* bridge */ /* synthetic */ default Object sample(State state) {
        return super.sample(state);
    }

    /* bridge */ /* synthetic */ default State sampleTransactionals(State state) {
        return super.sampleTransactionals(state);
    }

    /* bridge */ /* synthetic */ default Events takeUntil(Events events, Function2 function2) {
        return super.takeUntil(events, function2);
    }

    /* bridge */ /* synthetic */ default Pair applyLatestStateful(Events events, Function1 function1) {
        return super.applyLatestStateful(events, function1);
    }

    /* bridge */ /* synthetic */ default Pair applyLatestStatefulForKey(Events events, Map map, Integer num) {
        return super.applyLatestStatefulForKey(events, map, num);
    }

    /* bridge */ /* synthetic */ default State combineTransactionally(State state, State state2, Function3 function3) {
        return super.combineTransactionally(state, state2, function3);
    }

    /* bridge */ /* synthetic */ default Pair mapLatestStatefulForKey(Events events, Map map, Integer num, Function2 function2) {
        return super.mapLatestStatefulForKey(events, map, num, function2);
    }

    /* bridge */ /* synthetic */ default State pairwise(State state, Object obj) {
        return super.pairwise(state, (State) obj);
    }

    @Override // com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    /* bridge */ /* synthetic */ default Object sample(Transactional transactional) {
        return super.sample(transactional);
    }

    /* bridge */ /* synthetic */ default State combineTransactionally(Iterable iterable, Function2 function2) {
        return super.combineTransactionally((Iterable<? extends State>) iterable, function2);
    }

    /* bridge */ /* synthetic */ default State combineTransactionally(State[] stateArr, Function2 function2) {
        return super.combineTransactionally(stateArr, function2);
    }
}
