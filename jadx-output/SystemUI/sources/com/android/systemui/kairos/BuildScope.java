package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface BuildScope extends HasNetwork, StateScope {
    static /* synthetic */ DisposableHandle observeSync$default(BuildScope buildScope, NameData nameData, Events events, int i) {
        if ((i & 1) != 0) {
            nameData = null;
        }
        return buildScope.observeSync(events, nameData, new BuildScope$$ExternalSyntheticLambda0());
    }

    default <A> State applyLatestSpec(State state) {
        return BuildScopeKt.applyLatestSpec(this, TaggingKt.toNameData(TaggingKt.nameTag("State.applyLatestSpec"), "State.applyLatestSpec"), state);
    }

    <K, A, B> Pair<Events, DeferredValue> applyLatestSpecForKey(Events events, DeferredValue deferredValue, Integer num, NameTag nameTag);

    default <K, A, B> Pair<Events, DeferredValue> applyLatestSpecForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return BuildScopeKt.applyLatestSpecForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.applyLatestSpecForKey"), "Events.applyLatestSpecForKey"), events, map, num);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events applyLatestStateful(Events events) {
        return super.applyLatestStateful(events);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events applyLatestStatefulForKey(Events events, Integer num) {
        return super.applyLatestStatefulForKey(events, num);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* synthetic */ Pair applyLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, NameTag nameTag);

    default <A> A applySpec(Function1 function1) {
        return (A) function1.invoke(this);
    }

    default <A> DeferredValue applySpecDeferred(Function1 function1) {
        BuildScope$$ExternalSyntheticLambda1 buildScope$$ExternalSyntheticLambda1 = new BuildScope$$ExternalSyntheticLambda1();
        buildScope$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        return deferredBuildScope(buildScope$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Incremental applyStateIncrementally(Incremental incremental) {
        return super.applyStateIncrementally(incremental);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Object applyStateful(Function1 function1) {
        return super.applyStateful(function1);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default DeferredValue applyStatefulDeferred(Function1 function1) {
        return super.applyStatefulDeferred(function1);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* synthetic */ Events applyStatefuls(Events events, NameTag nameTag);

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State applyStatefuls(State state) {
        return super.applyStatefuls(state);
    }

    <A> Pair<DeferredValue, Job> asyncScope(CoroutineContext coroutineContext, NameTag nameTag, Function1 function1);

    @Override // com.android.systemui.kairos.StateScope
    /* synthetic */ DeferredValue childStateScope(Events events, NameTag nameTag, Function1 function1);

    <In, Out> Events coalescingEvents(Function1 function1, Function3 function3, NameTag nameTag, Function2 function2);

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State combineStateTransactionally(State state, State state2, Function3 function3) {
        return super.combineStateTransactionally(state, state2, function3);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State combineTransactionally(State state, State state2, State state3, State state4, Function5 function5) {
        return super.combineTransactionally(state, state2, state3, state4, function5);
    }

    <R> DeferredValue deferredBuildScope(Function1 function1);

    void deferredBuildScopeAction(Function1 function1);

    @Override // com.android.systemui.kairos.StateScope
    /* synthetic */ DeferredValue deferredStateScope(Function1 function1);

    @Override // com.android.systemui.kairos.StateScope, com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue deferredTransactionScope(Function1 function1);

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events distinctUntilChanged(Events events, Function2 function2) {
        return super.distinctUntilChanged(events, function2);
    }

    <T> Events events(NameTag nameTag, Function2 function2);

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Incremental filterIncrementally(Incremental incremental, Function2 function2) {
        return super.filterIncrementally(incremental, function2);
    }

    default <A, B> Events flatMapLatestBuild(Events events, Function2 function2) {
        return BuildScopeKt.flatMapLatestBuild(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.flatMapLatestBuild"), "Events.flatMapLatestBuild"), events, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events flatMapLatestStateful(Events events, Function2 function2) {
        return super.flatMapLatestStateful(events, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State flatMapTransactionally(State state, Function2 function2) {
        return super.flatMapTransactionally(state, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events flatten(Events events) {
        return super.flatten(events);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State foldState(Events events, Object obj, NameTag nameTag, Function3 function3) {
        return super.foldState(events, obj, nameTag, function3);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State foldStateDeferred(Events events, DeferredValue deferredValue, Function3 function3) {
        return super.foldStateDeferred(events, deferredValue, function3);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* synthetic */ Incremental foldStateMapIncrementally(Events events, DeferredValue deferredValue, NameTag nameTag);

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Incremental foldStateMapIncrementally(Events events, Map map) {
        return super.foldStateMapIncrementally(events, map);
    }

    @Override // com.android.systemui.kairos.HasNetwork
    /* synthetic */ KairosNetwork getKairosNetwork();

    @Override // com.android.systemui.kairos.StateScope, com.android.systemui.kairos.TransactionScope
    /* synthetic */ Events getNow();

    default <A> State holdLatestSpec(Events events, Function1 function1) {
        return BuildScopeKt.holdLatestSpec(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.holdLatestSpec"), "Events.holdLatestSpec"), events, function1);
    }

    default <K, V> Incremental holdLatestSpecForKey(Events events, DeferredValue deferredValue, Integer num) {
        return BuildScopeKt.holdLatestSpecForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.holdLatestSpecForKey"), "Events.holdLatestSpecForKey"), events, deferredValue, num);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State holdLatestStateful(Events events, Function1 function1) {
        return super.holdLatestStateful(events, function1);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Incremental holdLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num) {
        return super.holdLatestStatefulForKey(events, deferredValue, num);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State holdState(Events events, Object obj, NameTag nameTag) {
        return super.holdState(events, obj, nameTag);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* synthetic */ State holdStateDeferred(Events events, DeferredValue deferredValue, NameTag nameTag);

    default <A, B> Events mapAsyncLatest(Events events, NameTag nameTag, Function2 function2) {
        return BuildScopeKt.mapAsyncLatest(this, TaggingKt.toNameData(nameTag, "Events.mapAsyncLatest"), events, function2);
    }

    <A, B> Events mapBuild(Events events, NameTag nameTag, Function2 function2);

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Incremental mapIncrementalState(Incremental incremental, Function2 function2) {
        return super.mapIncrementalState(incremental, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events mapIndexed(Events events, Function3 function3) {
        return super.mapIndexed(events, function3);
    }

    default <A, B> Pair<Events, DeferredValue> mapLatestBuild(Events events, A a, NameTag nameTag, Function2 function2) {
        return BuildScopeKt.mapLatestBuildDeferred(this, TaggingKt.toNameData(nameTag, "Events.mapLatestBuild"), events, DeferredValueKt.deferredOf(a), function2);
    }

    default <A, B> Pair<Events, DeferredValue> mapLatestBuildDeferred(Events events, DeferredValue deferredValue, Function2 function2) {
        return BuildScopeKt.mapLatestBuildDeferred(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapLatestBuildDeferred"), "Events.mapLatestBuildDeferred"), events, deferredValue, function2);
    }

    default <K, A, B> Pair<Events, DeferredValue> mapLatestBuildForKey(Events events, DeferredValue deferredValue, Integer num, Function3 function3) {
        return BuildScopeKt.mapLatestBuildForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapLatestBuildForKey"), "Events.mapLatestBuildForKey"), events, deferredValue, num, function3);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events mapLatestStateful(Events events, Function2 function2) {
        return super.mapLatestStateful(events, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events mapLatestStatefulForKey(Events events, Integer num, Function2 function2) {
        return super.mapLatestStatefulForKey(events, num, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events mapStateful(Events events, Function2 function2) {
        return super.mapStateful(events, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State mapTransactionally(State state, Function2 function2) {
        return super.mapTransactionally(state, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Incremental mapValuesTransactionally(Incremental incremental, Function2 function2) {
        return super.mapValuesTransactionally(incremental, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events mergeEventsIncrementally(Events events, DeferredValue deferredValue) {
        return super.mergeEventsIncrementally(events, deferredValue);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events mergeEventsIncrementallyPromptly(Events events, DeferredValue deferredValue) {
        return super.mergeEventsIncrementallyPromptly(events, deferredValue);
    }

    default <R> Deferred nextDeferred(Events events) {
        return BuildScopeKt.nextDeferred(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.nextDeferred"), "Events.nextDeferred"), events);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events nextOnly(Events events) {
        return super.nextOnly(events);
    }

    <A> DisposableHandle observe(Events events, CoroutineContext coroutineContext, NameTag nameTag, Function2 function2);

    default <A> DisposableHandle observe(State state, CoroutineContext coroutineContext, NameTag nameTag, Function2 function2) {
        return BuildScopeKt.observe(this, TaggingKt.toNameData(nameTag, "State.observe"), state, coroutineContext, function2);
    }

    default <A> DisposableHandle observeBuild(Events events, Function2 function2) {
        return BuildScopeKt.observeBuild(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.observeBuild"), "Events.observeBuild"), events, function2);
    }

    default <A> DisposableHandle observeLatest(Events events, Function2 function2) {
        return BuildScopeKt.observeLatest(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.observeLatest"), "Events.observeLatest"), events, function2);
    }

    default <A> DisposableHandle observeLatestBuild(Events events, Function2 function2) {
        return BuildScopeKt.observeLatestBuild(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.observeLatestBuild"), "Events.observeLatestBuild"), events, function2);
    }

    default <A> DisposableHandle observeLatestSync(State state, Function2 function2) {
        return BuildScopeKt.observeLatestSync(this, TaggingKt.toNameData(TaggingKt.nameTag("State.observeLatestSync"), "State.observeLatestSync"), state, function2);
    }

    <A> DisposableHandle observeSync(Events events, NameTag nameTag, Function2 function2);

    default <A> DisposableHandle observeSync(State state, Function2 function2) {
        return BuildScopeKt.observeSync(this, TaggingKt.toNameData(TaggingKt.nameTag("State.observeSync"), "State.observeSync"), state, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events pairwise(Events events) {
        return super.pairwise(events);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events sample(Events events, Events events2, Function3 function3) {
        return super.sample(events, events2, function3);
    }

    @Override // com.android.systemui.kairos.StateScope, com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue sampleDeferred(State state);

    @Override // com.android.systemui.kairos.StateScope, com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue sampleDeferred(Transactional transactional);

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Incremental sampleTransactionals(Incremental incremental) {
        return super.sampleTransactionals(incremental);
    }

    default <A, B> State scanToState(Flow flow, B b, Function2 function2) {
        return BuildScopeKt.scanToState(this, TaggingKt.toNameData(TaggingKt.nameTag("Flow.scanToState"), "Flow.scanToState"), flow, b, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events skipNext(Events events) {
        return super.skipNext(events);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events takeUntil(Events events, Events events2) {
        return super.takeUntil(events, events2);
    }

    default <A> Events toEvents(Flow flow, NameTag nameTag) {
        return BuildScopeKt.toEvents(this, TaggingKt.toNameData(nameTag, "Flow.toEvents"), flow);
    }

    default <A> SharedFlow toSharedFlow(Events events, int i) {
        return BuildScopeKt.toSharedFlow(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.toSharedFlow"), "Events.toSharedFlow"), events, i);
    }

    default <A> State toState(StateFlow stateFlow, NameTag nameTag) {
        return BuildScopeKt.toState(this, TaggingKt.toNameData(nameTag, "StateFlow.toState"), stateFlow);
    }

    default <A> StateFlow toStateFlow(State state, NameTag nameTag) {
        return BuildScopeKt.toStateFlow(this, TaggingKt.toNameData(nameTag, "State.toStateFlow"), state);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events withIndex(Events events) {
        return super.withIndex(events);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State applyLatestStateful(State state) {
        return super.applyLatestStateful(state);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Incremental applyLatestStatefulForKey(Incremental incremental, Integer num) {
        return super.applyLatestStatefulForKey(incremental, num);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State combineTransactionally(State state, State state2, State state3, Function4 function4) {
        return super.combineTransactionally(state, state2, state3, function4);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Incremental holdLatestStatefulForKey(Events events, Map map, Integer num) {
        return super.holdLatestStatefulForKey(events, map, num);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Pair mapLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, Function2 function2) {
        return super.mapLatestStatefulForKey(events, deferredValue, num, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events mergeEventsIncrementally(Events events, Map map) {
        return super.mergeEventsIncrementally(events, map);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events mergeEventsIncrementallyPromptly(Events events, Map map) {
        return super.mergeEventsIncrementallyPromptly(events, map);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events pairwise(Events events, Object obj) {
        return super.pairwise(events, (Events) obj);
    }

    @Override // com.android.systemui.kairos.StateScope, com.android.systemui.kairos.TransactionScope
    /* bridge */ /* synthetic */ default Object sample(State state) {
        return super.sample(state);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State sampleTransactionals(State state) {
        return super.sampleTransactionals(state);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Events takeUntil(Events events, Function2 function2) {
        return super.takeUntil(events, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Pair applyLatestStateful(Events events, Function1 function1) {
        return super.applyLatestStateful(events, function1);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Pair applyLatestStatefulForKey(Events events, Map map, Integer num) {
        return super.applyLatestStatefulForKey(events, map, num);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State combineTransactionally(State state, State state2, Function3 function3) {
        return super.combineTransactionally(state, state2, function3);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default Pair mapLatestStatefulForKey(Events events, Map map, Integer num, Function2 function2) {
        return super.mapLatestStatefulForKey(events, map, num, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State pairwise(State state, Object obj) {
        return super.pairwise(state, (State) obj);
    }

    @Override // com.android.systemui.kairos.StateScope, com.android.systemui.kairos.TransactionScope
    /* bridge */ /* synthetic */ default Object sample(Transactional transactional) {
        return super.sample(transactional);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State combineTransactionally(Iterable iterable, Function2 function2) {
        return super.combineTransactionally((Iterable<? extends State>) iterable, function2);
    }

    @Override // com.android.systemui.kairos.StateScope
    /* bridge */ /* synthetic */ default State combineTransactionally(State[] stateArr, Function2 function2) {
        return super.combineTransactionally(stateArr, function2);
    }

    default <A> State toState(Flow flow, A a, NameTag nameTag) {
        return BuildScopeKt.toState(this, TaggingKt.toNameData(nameTag, "Flow.toState"), flow, a);
    }

    default <A> Events applyLatestSpec(Events events) {
        return BuildScopeKt.applyLatestSpec(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.applyLatestSpec"), "Events.applyLatestSpec"), events);
    }

    default <K, V> Incremental applyLatestSpecForKey(Incremental incremental, Integer num, NameTag nameTag) {
        return BuildScopeKt.applyLatestSpecForKey(this, TaggingKt.toNameData(nameTag, "Incremental.applyLatestSpecForKey"), incremental, num);
    }

    default <A, B> State flatMapLatestBuild(State state, Function2 function2) {
        return BuildScopeKt.flatMapLatestBuild(this, TaggingKt.toNameData(TaggingKt.nameTag("State.flatMapLatestBuild"), "State.flatMapLatestBuild"), state, function2);
    }

    default <K, V> Incremental holdLatestSpecForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return BuildScopeKt.holdLatestSpecForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.holdLatestSpecForKey"), "Events.holdLatestSpecForKey"), events, map, num);
    }

    default <A, B> Events mapLatestBuild(Events events, NameTag nameTag, Function2 function2) {
        return BuildScopeKt.mapLatestBuild(this, TaggingKt.toNameData(nameTag, "Events.mapLatestBuild"), events, function2);
    }

    default <A> DisposableHandle observeBuild(State state, Function2 function2) {
        return BuildScopeKt.observeBuild(this, TaggingKt.toNameData(TaggingKt.nameTag("State.observeBuild"), "State.observeBuild"), state, function2);
    }

    default <A> DisposableHandle observeLatestBuild(State state, NameTag nameTag, Function2 function2) {
        return BuildScopeKt.observeLatestBuild(this, TaggingKt.toNameData(nameTag, "State.observeLatestBuild"), state, function2);
    }

    default <A> State scanToState(Flow flow, A a, NameTag nameTag) {
        return BuildScopeKt.scanToState(this, TaggingKt.toNameData(nameTag, "Flow.scanToStateApply"), flow, a);
    }

    default <K, V> Events applyLatestSpecForKey(Events events, Integer num) {
        return BuildScopeKt.applyLatestSpecForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.applyLatestSpecForKey"), "Events.applyLatestSpecForKey"), events, num);
    }

    default <A, B> State mapLatestBuild(State state, NameTag nameTag, Function2 function2) {
        return BuildScopeKt.mapLatestBuild(this, TaggingKt.toNameData(nameTag, "State.mapLatestBuild"), state, function2);
    }

    default <A, B> Pair<Events, DeferredValue> applyLatestSpec(Events events, Function1 function1) {
        return BuildScopeKt.applyLatestSpec(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.applyLatestSpec"), "Events.applyLatestSpec"), events, function1);
    }

    default <K, A, B> Pair<Events, DeferredValue> mapLatestBuildForKey(Events events, Map<K, ? extends A> map, Integer num, Function3 function3) {
        return BuildScopeKt.mapLatestBuildForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapLatestBuildForKey"), "Events.mapLatestBuildForKey"), events, map, num, function3);
    }

    default <K, A, B> Events mapLatestBuildForKey(Events events, Integer num, Function3 function3) {
        return BuildScopeKt.mapLatestBuildForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapLatestBuildForKey"), "Events.mapLatestBuildForKey"), events, num, function3);
    }
}
