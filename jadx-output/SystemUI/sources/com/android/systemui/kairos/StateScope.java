package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface StateScope extends TransactionScope {
    default <A> Events applyLatestStateful(Events events) {
        return StateScopeKt.applyLatestStateful(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.applyLatestStateful"), "Events.applyLatestStateful"), events);
    }

    <K, A, B> Pair<Events, DeferredValue> applyLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, NameTag nameTag);

    default <K, A, B> Pair<Events, DeferredValue> applyLatestStatefulForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return StateScopeKt.applyLatestStatefulForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.applyLatestStatefulForKey"), "Events.applyLatestStatefulForKey"), events, map, num);
    }

    default <K, V> Incremental applyStateIncrementally(Incremental incremental) {
        return StateScopeKt.applyStateIncrementally(this, TaggingKt.toNameData(TaggingKt.nameTag("Incremental.applyStateIncrementally"), "Incremental.applyStateIncrementally"), incremental);
    }

    default <A> A applyStateful(Function1 function1) {
        return (A) function1.invoke(this);
    }

    default <A> DeferredValue applyStatefulDeferred(Function1 function1) {
        StateScope$$ExternalSyntheticLambda0 stateScope$$ExternalSyntheticLambda0 = new StateScope$$ExternalSyntheticLambda0();
        stateScope$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return deferredStateScope(stateScope$$ExternalSyntheticLambda0);
    }

    <A> Events applyStatefuls(Events events, NameTag nameTag);

    default <A> State applyStatefuls(State state) {
        return StateScopeKt.applyStatefuls(this, TaggingKt.toNameData(TaggingKt.nameTag("State.applyStatefuls"), "State.applyStatefuls"), state);
    }

    <A> DeferredValue childStateScope(Events events, NameTag nameTag, Function1 function1);

    default <A, B, C> State combineStateTransactionally(State state, State state2, Function3 function3) {
        return combineTransactionally(state, state2, function3);
    }

    default <A, Z> State combineTransactionally(State[] stateArr, Function2 function2) {
        return StateScopeKt.combineTransactionally(this, TaggingKt.toNameData(TaggingKt.nameTag("StateScope.combineTransactionallyVarArg"), "StateScope.combineTransactionallyVarArg"), (State[]) Arrays.copyOf(stateArr, stateArr.length), function2);
    }

    <A> DeferredValue deferredStateScope(Function1 function1);

    @Override // com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue deferredTransactionScope(Function1 function1);

    default <A> Events distinctUntilChanged(Events events, Function2 function2) {
        return StateScopeKt.distinctUntilChanged(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.distinctUntilChanged"), "Events.distinctUntilChanged"), events, function2);
    }

    default <K, V> Incremental filterIncrementally(Incremental incremental, Function2 function2) {
        return StateScopeKt.filterIncrementally(this, TaggingKt.toNameData(TaggingKt.nameTag("Incremental.filterIncrementally"), "Incremental.filterIncrementally"), incremental, function2);
    }

    default <A, B> Events flatMapLatestStateful(Events events, Function2 function2) {
        return StateScopeKt.flatMapLatestStateful(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.flatMapLatestStateful"), "Events.flatMapLatestStateful"), events, function2);
    }

    default <A, B> State flatMapTransactionally(State state, Function2 function2) {
        return StateScopeKt.flatMapTransactionally(this, TaggingKt.toNameData(TaggingKt.nameTag("State.flatMapTransactionally"), "State.flatMapTransactionally"), state, function2);
    }

    default <A> Events flatten(Events events) {
        return StateScopeKt.flatten(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.flatten"), "Events.flatten"), events);
    }

    default <A, B> State foldState(Events events, B b, NameTag nameTag, Function3 function3) {
        return StateScopeKt.foldState(this, TaggingKt.toNameData(nameTag, "Events.foldState"), events, b, function3);
    }

    default <A, B> State foldStateDeferred(Events events, DeferredValue deferredValue, Function3 function3) {
        return StateScopeKt.foldStateDeferred(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.foldStateDeferred"), "Events.foldStateDeferred"), events, deferredValue, function3);
    }

    <K, V> Incremental foldStateMapIncrementally(Events events, DeferredValue deferredValue, NameTag nameTag);

    default <K, V> Incremental foldStateMapIncrementally(Events events, Map<K, ? extends V> map) {
        return StateScopeKt.foldStateMapIncrementally(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.foldStateMapIncrementally"), "Events.foldStateMapIncrementally"), events, map);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    /* synthetic */ Events getNow();

    default <A> State holdLatestStateful(Events events, Function1 function1) {
        return StateScopeKt.holdLatestStateful(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.holdLatestStateful"), "Events.holdLatestStateful"), events, function1);
    }

    default <K, A> Incremental holdLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num) {
        return StateScopeKt.holdLatestStatefulForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.holdLatestStatefulForKey"), "Events.holdLatestStatefulForKey"), events, deferredValue, num);
    }

    default <A> State holdState(Events events, A a, NameTag nameTag) {
        return StateScopeKt.holdState(this, TaggingKt.toNameData(nameTag, "Events.holdState"), events, a);
    }

    <A> State holdStateDeferred(Events events, DeferredValue deferredValue, NameTag nameTag);

    default <K, V, U> Incremental mapIncrementalState(Incremental incremental, Function2 function2) {
        return StateScopeKt.mapIncrementalState(this, TaggingKt.toNameData(TaggingKt.nameTag("Incremental.mapIncrementalState"), "Incremental.mapIncrementalState"), incremental, function2);
    }

    default <A, B> Events mapIndexed(Events events, Function3 function3) {
        return StateScopeKt.mapIndexed(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapIndexed"), "Events.mapIndexed"), events, function3);
    }

    default <A, B> Events mapLatestStateful(Events events, Function2 function2) {
        return StateScopeKt.mapLatestStateful(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapLatestStateful"), "Events.mapLatestStateful"), events, function2);
    }

    default <K, A, B> Pair<Events, DeferredValue> mapLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, Function2 function2) {
        return StateScopeKt.mapLatestStatefulForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapLatestStatefulForKeyWithInit"), "Events.mapLatestStatefulForKeyWithInit"), events, deferredValue, num, function2);
    }

    default <A, B> Events mapStateful(Events events, Function2 function2) {
        return StateScopeKt.mapStateful(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapStateful"), "Events.mapStateful"), events, function2);
    }

    default <A, B> State mapTransactionally(State state, Function2 function2) {
        return StateScopeKt.mapTransactionally(this, TaggingKt.toNameData(TaggingKt.nameTag("State.mapTransactionally"), "State.mapTransactionally"), state, function2);
    }

    default <K, V, U> Incremental mapValuesTransactionally(Incremental incremental, Function2 function2) {
        return StateScopeKt.mapValuesTransactionally(this, TaggingKt.toNameData(TaggingKt.nameTag("Incremental.mapValuesTransactionally"), "Incremental.mapValuesTransactionally"), incremental, function2);
    }

    default <K, V> Events mergeEventsIncrementally(Events events, DeferredValue deferredValue) {
        return StateScopeKt.mergeEventsIncrementally(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mergeEventsIncrementally"), "Events.mergeEventsIncrementally"), events, deferredValue);
    }

    default <K, V> Events mergeEventsIncrementallyPromptly(Events events, DeferredValue deferredValue) {
        return StateScopeKt.mergeEventsIncrementallyPromptly(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mergeEventsIncrementallyPromptly"), "Events.mergeEventsIncrementallyPromptly"), events, deferredValue);
    }

    default <A> Events nextOnly(Events events) {
        return StateScopeKt.nextOnly(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.nextOnly"), "Events.nextOnly"), events);
    }

    default <S, T extends S> Events pairwise(Events events, S s) {
        return StateScopeKt.pairwise(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.pairwiseInit"), "Events.pairwiseInit"), events, s);
    }

    default <A, B, C> Events sample(Events events, Events events2, Function3 function3) {
        return StateScopeKt.sample(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.sampleEvents"), "Events.sampleEvents"), events, events2, function3);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue sampleDeferred(State state);

    @Override // com.android.systemui.kairos.TransactionScope
    /* synthetic */ DeferredValue sampleDeferred(Transactional transactional);

    default <A> State sampleTransactionals(State state) {
        return StateScopeKt.sampleTransactionals(this, TaggingKt.toNameData(TaggingKt.nameTag("State.sampleTransactionals"), "State.sampleTransactionals"), state);
    }

    default <A> Events skipNext(Events events) {
        return StateScopeKt.skipNext(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.skipNext"), "Events.skipNext"), events);
    }

    default <A> Events takeUntil(Events events, Events events2) {
        return StateScopeKt.takeUntil(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.takeUntil"), "Events.takeUntil"), events, events2);
    }

    default <A> Events withIndex(Events events) {
        return StateScopeKt.withIndex(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.withIndex"), "Events.withIndex"), events);
    }

    default <A> State applyLatestStateful(State state) {
        return StateScopeKt.applyLatestStateful(this, TaggingKt.toNameData(TaggingKt.nameTag("State.applyLatestStateful"), "State.applyLatestStateful"), state);
    }

    default <K, V> Incremental applyLatestStatefulForKey(Incremental incremental, Integer num) {
        return StateScopeKt.applyLatestStatefulForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Incremental.applyLatestStatefulForKey"), "Incremental.applyLatestStatefulForKey"), incremental, num);
    }

    default <K, A> Incremental holdLatestStatefulForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return StateScopeKt.holdLatestStatefulForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.holdLatestStatefulForKey"), "Events.holdLatestStatefulForKey"), events, map, num);
    }

    default <K, V> Events mergeEventsIncrementally(Events events, Map<K, ? extends Events> map) {
        return StateScopeKt.mergeEventsIncrementally(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mergeEventsIncrementally"), "Events.mergeEventsIncrementally"), events, map);
    }

    default <K, V> Events mergeEventsIncrementallyPromptly(Events events, Map<K, ? extends Events> map) {
        return StateScopeKt.mergeEventsIncrementallyPromptly(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mergeEventsIncrementallyPromptly"), "Events.mergeEventsIncrementallyPromptly"), events, map);
    }

    default <A> Events pairwise(Events events) {
        return StateScopeKt.pairwise(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.pairwise"), "Events.pairwise"), events);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    /* bridge */ /* synthetic */ default Object sample(Transactional transactional) {
        return super.sample(transactional);
    }

    default <K, V> Incremental sampleTransactionals(Incremental incremental) {
        return StateScopeKt.sampleTransactionals(this, TaggingKt.toNameData(TaggingKt.nameTag("Incremental.sampleTransactionals"), "Incremental.sampleTransactionals"), incremental);
    }

    default <A> Events takeUntil(Events events, Function2 function2) {
        return StateScopeKt.takeUntil(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.takeUntilPredicate"), "Events.takeUntilPredicate"), events, function2);
    }

    default <S, T extends S> State pairwise(State state, S s) {
        return StateScopeKt.pairwise(this, TaggingKt.toNameData(TaggingKt.nameTag("State.pairwise"), "State.pairwise"), state, s);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    /* bridge */ /* synthetic */ default Object sample(State state) {
        return super.sample(state);
    }

    default <A, B> Pair<Events, DeferredValue> applyLatestStateful(Events events, Function1 function1) {
        return StateScopeKt.applyLatestStateful(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.applyLatestStatefulWithInit"), "Events.applyLatestStatefulWithInit"), events, function1);
    }

    default <K, A> Events applyLatestStatefulForKey(Events events, Integer num) {
        return StateScopeKt.applyLatestStatefulForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.applyLatestStatefulForKey"), "Events.applyLatestStatefulForKey"), events, num);
    }

    default <K, A, B> Pair<Events, DeferredValue> mapLatestStatefulForKey(Events events, Map<K, ? extends A> map, Integer num, Function2 function2) {
        return StateScopeKt.mapLatestStatefulForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapLatestStatefulForKey"), "Events.mapLatestStatefulForKey"), events, map, num, function2);
    }

    default <A, B, C, Z> State combineTransactionally(State state, State state2, State state3, Function4 function4) {
        return StateScopeKt.combineTransactionally(this, TaggingKt.toNameData(TaggingKt.nameTag("StateScope.combineTransactionally3"), "StateScope.combineTransactionally3"), state, state2, state3, function4);
    }

    default <K, A, B> Events mapLatestStatefulForKey(Events events, Integer num, Function2 function2) {
        return StateScopeKt.mapLatestStatefulForKey(this, TaggingKt.toNameData(TaggingKt.nameTag("Events.mapLatestStatefulForKey"), "Events.mapLatestStatefulForKey"), events, num, function2);
    }

    default <A, B, C, D, Z> State combineTransactionally(State state, State state2, State state3, State state4, Function5 function5) {
        return StateScopeKt.combineTransactionally(this, TaggingKt.toNameData(TaggingKt.nameTag("StateScope.combineTransactionally4"), "StateScope.combineTransactionally4"), state, state2, state3, state4, function5);
    }

    default <A, B, Z> State combineTransactionally(State state, State state2, Function3 function3) {
        return StateScopeKt.combineTransactionally(this, TaggingKt.toNameData(TaggingKt.nameTag("StateScope.combineTransactionally2"), "StateScope.combineTransactionally2"), state, state2, function3);
    }

    default <A, Z> State combineTransactionally(Iterable<? extends State> iterable, Function2 function2) {
        return StateScopeKt.combineTransactionally(this, TaggingKt.toNameData(TaggingKt.nameTag("Iterable<State>.combineTransactionally"), "Iterable<State>.combineTransactionally"), iterable, function2);
    }
}
