package com.android.systemui.kairos;

import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StateScopeKt {
    public static final <A, B> Pair<Events, DeferredValue> applyLatestStateful(StateScope stateScope, NameData nameData, Events events, Function1 function1) {
        NameData fullNameTag;
        String[] strArr = {"singletonMap"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        int i = 0;
        Pair<Events, DeferredValue> pairApplyLatestStatefulForKey = applyLatestStatefulForKey(stateScope, nameData, EventsKt.mapCheap(events, fullNameTag, new StateScopeKt$$ExternalSyntheticLambda2(i)), MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Unit.INSTANCE, function1)), 1);
        Events events2 = (Events) pairApplyLatestStatefulForKey.component1();
        DeferredValue deferredValue = (DeferredValue) pairApplyLatestStatefulForKey.component2();
        String[] strArr2 = {"outEvents"};
        if (!z) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Events eventsMapMaybe = EventsKt.mapMaybe(events2, nameData, new StateScopeKt$$ExternalSyntheticLambda2(6));
        StateScopeKt$$ExternalSyntheticLambda4 stateScopeKt$$ExternalSyntheticLambda4 = new StateScopeKt$$ExternalSyntheticLambda4(i);
        stateScopeKt$$ExternalSyntheticLambda4.f$0 = deferredValue;
        VarHandle.storeStoreFence();
        return new Pair<>(eventsMapMaybe, stateScope.deferredTransactionScope(stateScopeKt$$ExternalSyntheticLambda4));
    }

    public static final <K, V> Incremental applyLatestStatefulForKey(StateScope stateScope, NameData nameData, Incremental incremental, Integer num) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"updates"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        EventsInit eventsInitUpdates = IncrementalKt.updates(incremental, fullNameTag);
        DeferredValue deferredValueSampleDeferred = stateScope.sampleDeferred(incremental);
        String[] strArr2 = {"applied"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Pair<Events, DeferredValue> pairApplyLatestStatefulForKey = stateScope.applyLatestStatefulForKey(eventsInitUpdates, deferredValueSampleDeferred, num, fullNameTag2);
        return stateScope.foldStateMapIncrementally((Events) pairApplyLatestStatefulForKey.component1(), (DeferredValue) pairApplyLatestStatefulForKey.component2(), nameData);
    }

    public static final <K, V> Incremental applyStateIncrementally(StateScope stateScope, NameData nameData, Incremental incremental) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"getChanges"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Incremental incrementalMapValues = IncrementalKt.mapValues(incremental, fullNameTag, new StateScopeKt$$ExternalSyntheticLambda2(3));
        String[] strArr2 = {"mergeChanges"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Events eventsMergeEventsIncrementallyPromptly = MergeKt.mergeEventsIncrementallyPromptly(incrementalMapValues, fullNameTag2);
        StateScopeKt$$ExternalSyntheticLambda4 stateScopeKt$$ExternalSyntheticLambda4 = new StateScopeKt$$ExternalSyntheticLambda4(1);
        stateScopeKt$$ExternalSyntheticLambda4.f$0 = incremental;
        VarHandle.storeStoreFence();
        return stateScope.foldStateMapIncrementally(eventsMergeEventsIncrementallyPromptly, stateScope.deferredStateScope(stateScopeKt$$ExternalSyntheticLambda4), nameData);
    }

    public static final <A> State applyStatefuls(StateScope stateScope, NameData nameData, State state) {
        NameData fullNameTag;
        NameTag fullNameTag2;
        String[] strArr = {"changes"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Events eventsChanges = StateKt.changes(state, fullNameTag);
        String[] strArr2 = {"applyStatefuls"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Events eventsApplyStatefuls = stateScope.applyStatefuls(eventsChanges, fullNameTag2);
        StateScopeKt$$ExternalSyntheticLambda0 stateScopeKt$$ExternalSyntheticLambda0 = new StateScopeKt$$ExternalSyntheticLambda0(2);
        stateScopeKt$$ExternalSyntheticLambda0.f$0 = state;
        VarHandle.storeStoreFence();
        return stateScope.holdStateDeferred(eventsApplyStatefuls, stateScope.deferredStateScope(stateScopeKt$$ExternalSyntheticLambda0), nameData);
    }

    public static final <A, B, C, D, Z> State combineTransactionally(StateScope stateScope, NameData nameData, State state, State state2, State state3, State state4, Function5 function5) {
        NameData fullNameTag;
        String[] strArr = {"makeTransactional"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda13 stateScopeKt$$ExternalSyntheticLambda13 = new StateScopeKt$$ExternalSyntheticLambda13();
        stateScopeKt$$ExternalSyntheticLambda13.f$0 = function5;
        VarHandle.storeStoreFence();
        return sampleTransactionals(stateScope, nameData, CombineKt.combine(fullNameTag, state, state2, state3, state4, stateScopeKt$$ExternalSyntheticLambda13));
    }

    public static final <A> Events distinctUntilChanged(StateScope stateScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        Object obj = new Object();
        String[] strArr = {AodMediaStatisticUtil.EVENT_PREV};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        State stateHoldState = holdState(stateScope, fullNameTag, events, obj);
        StateScopeKt$$ExternalSyntheticLambda34 stateScopeKt$$ExternalSyntheticLambda34 = new StateScopeKt$$ExternalSyntheticLambda34();
        stateScopeKt$$ExternalSyntheticLambda34.f$0 = stateHoldState;
        stateScopeKt$$ExternalSyntheticLambda34.f$1 = obj;
        stateScopeKt$$ExternalSyntheticLambda34.f$2 = function2;
        VarHandle.storeStoreFence();
        return FilterKt.filter(events, nameData, stateScopeKt$$ExternalSyntheticLambda34);
    }

    public static final <K, V> Incremental filterIncrementally(StateScope stateScope, NameData nameData, Incremental incremental, Function2 function2) {
        StateScopeKt$$ExternalSyntheticLambda15 stateScopeKt$$ExternalSyntheticLambda15 = new StateScopeKt$$ExternalSyntheticLambda15(2);
        stateScopeKt$$ExternalSyntheticLambda15.f$0 = function2;
        stateScopeKt$$ExternalSyntheticLambda15.f$1 = nameData;
        VarHandle.storeStoreFence();
        return mapIncrementalState(stateScope, nameData, incremental, stateScopeKt$$ExternalSyntheticLambda15);
    }

    public static final <A, B> Events flatMapLatestStateful(StateScope stateScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mapToNested"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return flatten(stateScope, nameData, mapLatestStateful(stateScope, fullNameTag, events, function2));
    }

    public static final <A, B> State flatMapTransactionally(StateScope stateScope, NameData nameData, State state, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"sampleTransactionals"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        String[] strArr2 = {"makeTransactional"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda1 stateScopeKt$$ExternalSyntheticLambda1 = new StateScopeKt$$ExternalSyntheticLambda1(2);
        stateScopeKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        return StateKt.flatten(sampleTransactionals(stateScope, fullNameTag, StateKt.map(state, fullNameTag2, stateScopeKt$$ExternalSyntheticLambda1)), nameData);
    }

    public static final <A> Events flatten(StateScope stateScope, NameData nameData, Events events) {
        NameData fullNameTag;
        String[] strArr = {"holdState"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return SwitchKt.switchEvents(holdState(stateScope, fullNameTag, events, EventsKt.getEmptyEvents()), nameData);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [T, com.android.systemui.kairos.State] */
    public static final <A, B> State foldState(StateScope stateScope, NameData nameData, Events events, B b, Function3 function3) {
        NameData fullNameTag;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String[] strArr = {"transformSample"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda15 stateScopeKt$$ExternalSyntheticLambda15 = new StateScopeKt$$ExternalSyntheticLambda15(0);
        stateScopeKt$$ExternalSyntheticLambda15.f$0 = function3;
        stateScopeKt$$ExternalSyntheticLambda15.f$1 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        ?? HoldState = holdState(stateScope, nameData, EventsKt.map(events, fullNameTag, stateScopeKt$$ExternalSyntheticLambda15), b);
        ref$ObjectRef.element = HoldState;
        return HoldState;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [T, com.android.systemui.kairos.State] */
    public static final <A, B> State foldStateDeferred(StateScope stateScope, NameData nameData, Events events, DeferredValue deferredValue, Function3 function3) {
        NameData fullNameTag;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String[] strArr = {"transformSample"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda15 stateScopeKt$$ExternalSyntheticLambda15 = new StateScopeKt$$ExternalSyntheticLambda15(1);
        stateScopeKt$$ExternalSyntheticLambda15.f$0 = function3;
        stateScopeKt$$ExternalSyntheticLambda15.f$1 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        ?? HoldStateDeferred = stateScope.holdStateDeferred(EventsKt.map(events, fullNameTag, stateScopeKt$$ExternalSyntheticLambda15), deferredValue, nameData);
        ref$ObjectRef.element = HoldStateDeferred;
        return HoldStateDeferred;
    }

    public static final <K, V> Incremental foldStateMapIncrementally(StateScope stateScope, NameData nameData, Events events, Map<K, ? extends V> map) {
        return stateScope.foldStateMapIncrementally(events, DeferredValueKt.deferredOf(map), nameData);
    }

    public static final <A> State holdLatestStateful(StateScope stateScope, NameData nameData, Events events, Function1 function1) {
        NameData fullNameTag;
        String[] strArr = {"appliedLatest"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Pair<Events, DeferredValue> pairApplyLatestStateful = applyLatestStateful(stateScope, fullNameTag, events, function1);
        return stateScope.holdStateDeferred((Events) pairApplyLatestStateful.component1(), (DeferredValue) pairApplyLatestStateful.component2(), nameData);
    }

    public static final <K, A> Incremental holdLatestStatefulForKey(StateScope stateScope, NameData nameData, Events events, DeferredValue deferredValue, Integer num) {
        NameData fullNameTag;
        String[] strArr = {"applied"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Pair<Events, DeferredValue> pairApplyLatestStatefulForKey = stateScope.applyLatestStatefulForKey(events, deferredValue, num, fullNameTag);
        return stateScope.foldStateMapIncrementally((Events) pairApplyLatestStatefulForKey.component1(), (DeferredValue) pairApplyLatestStatefulForKey.component2(), nameData);
    }

    public static final <A> State holdState(StateScope stateScope, NameData nameData, Events events, A a) {
        return stateScope.holdStateDeferred(events, DeferredValueKt.deferredOf(a), nameData);
    }

    public static final <K, V, U> Incremental mapIncrementalState(StateScope stateScope, NameData nameData, Incremental incremental, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"transformValues"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda1 stateScopeKt$$ExternalSyntheticLambda1 = new StateScopeKt$$ExternalSyntheticLambda1(6);
        stateScopeKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        return applyStateIncrementally(stateScope, nameData, IncrementalKt.mapValues(incremental, fullNameTag, stateScopeKt$$ExternalSyntheticLambda1));
    }

    public static final <A, B> Events mapIndexed(StateScope stateScope, NameData nameData, Events events, Function3 function3) {
        NameData fullNameTag;
        String[] strArr = {"indexState"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        State stateFoldState = foldState(stateScope, fullNameTag, events, 0, new StateScopeKt$$ExternalSyntheticLambda28(0));
        StateScopeKt$$ExternalSyntheticLambda21 stateScopeKt$$ExternalSyntheticLambda21 = new StateScopeKt$$ExternalSyntheticLambda21(1);
        stateScopeKt$$ExternalSyntheticLambda21.f$1 = function3;
        stateScopeKt$$ExternalSyntheticLambda21.f$0 = stateFoldState;
        VarHandle.storeStoreFence();
        return EventsKt.map(events, nameData, stateScopeKt$$ExternalSyntheticLambda21);
    }

    public static final <A, B> Events mapLatestStateful(StateScope stateScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"makeStatefuls"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda1 stateScopeKt$$ExternalSyntheticLambda1 = new StateScopeKt$$ExternalSyntheticLambda1(3);
        stateScopeKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        return applyLatestStateful(stateScope, nameData, EventsKt.mapCheap(events, fullNameTag, stateScopeKt$$ExternalSyntheticLambda1));
    }

    public static final <K, A, B> Pair<Events, DeferredValue> mapLatestStatefulForKey(StateScope stateScope, NameData nameData, Events events, DeferredValue deferredValue, Integer num, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mapPatchValues"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda1 stateScopeKt$$ExternalSyntheticLambda1 = new StateScopeKt$$ExternalSyntheticLambda1(4);
        stateScopeKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        Events map = EventsKt.map(events, fullNameTag, stateScopeKt$$ExternalSyntheticLambda1);
        StateScopeKt$$ExternalSyntheticLambda7 stateScopeKt$$ExternalSyntheticLambda7 = new StateScopeKt$$ExternalSyntheticLambda7(1);
        stateScopeKt$$ExternalSyntheticLambda7.f$0 = deferredValue;
        stateScopeKt$$ExternalSyntheticLambda7.f$1 = function2;
        VarHandle.storeStoreFence();
        return stateScope.applyLatestStatefulForKey(map, stateScope.deferredStateScope(stateScopeKt$$ExternalSyntheticLambda7), num, nameData);
    }

    public static final <A, B> Events mapStateful(StateScope stateScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"makeStateful"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda1 stateScopeKt$$ExternalSyntheticLambda1 = new StateScopeKt$$ExternalSyntheticLambda1(1);
        stateScopeKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        return stateScope.applyStatefuls(EventsKt.mapCheap(events, fullNameTag, stateScopeKt$$ExternalSyntheticLambda1), nameData);
    }

    public static final <A, B> State mapTransactionally(StateScope stateScope, NameData nameData, State state, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"makeTransactional"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda1 stateScopeKt$$ExternalSyntheticLambda1 = new StateScopeKt$$ExternalSyntheticLambda1(0);
        stateScopeKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        return sampleTransactionals(stateScope, nameData, StateKt.map(state, fullNameTag, stateScopeKt$$ExternalSyntheticLambda1));
    }

    public static final <K, V, U> Incremental mapValuesTransactionally(StateScope stateScope, NameData nameData, Incremental incremental, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"makeTransactional"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda1 stateScopeKt$$ExternalSyntheticLambda1 = new StateScopeKt$$ExternalSyntheticLambda1(5);
        stateScopeKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        return sampleTransactionals(stateScope, nameData, IncrementalKt.mapValues(incremental, fullNameTag, stateScopeKt$$ExternalSyntheticLambda1));
    }

    public static final <K, V> Events mergeEventsIncrementally(StateScope stateScope, NameData nameData, Events events, DeferredValue deferredValue) {
        NameData fullNameTag;
        String[] strArr = {"foldedIncremental"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return MergeKt.mergeEventsIncrementally(stateScope.foldStateMapIncrementally(events, deferredValue, fullNameTag), nameData);
    }

    public static final <K, V> Events mergeEventsIncrementallyPromptly(StateScope stateScope, NameData nameData, Events events, DeferredValue deferredValue) {
        NameData fullNameTag;
        String[] strArr = {"foldedIncremental"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return MergeKt.mergeEventsIncrementallyPromptly(stateScope.foldStateMapIncrementally(events, deferredValue, fullNameTag), nameData);
    }

    public static final <A> Events nextOnly(StateScope stateScope, NameData nameData, Events events) {
        return events == EventsKt.getEmptyEvents() ? events : takeUntil(stateScope, nameData, events, events);
    }

    public static final <A> Events pairwise(StateScope stateScope, NameData nameData, Events events) {
        NameData fullNameTag;
        String[] strArr = {"mapPresent"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Events eventsPairwise = pairwise(stateScope, nameData, EventsKt.mapCheap(events, fullNameTag, new StateScopeKt$$ExternalSyntheticLambda2(1)), new Maybe(MaybeKt.maybeOf()));
        String[] strArr2 = {"zipMaybe"};
        if (!z) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return EventsKt.mapMaybe(eventsPairwise, nameData, new StateScopeKt$$ExternalSyntheticLambda2(2));
    }

    public static final <A, B, C> Events sample(StateScope stateScope, NameData nameData, Events events, Events events2, Function3 function3) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"otherStore"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        String[] strArr2 = {"mapOtherPresent"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        State stateHoldState = holdState(stateScope, fullNameTag, EventsKt.mapCheap(events2, fullNameTag2, new StateScopeKt$$ExternalSyntheticLambda2(4)), new Maybe(MaybeKt.maybeOf()));
        StateScopeKt$$ExternalSyntheticLambda21 stateScopeKt$$ExternalSyntheticLambda21 = new StateScopeKt$$ExternalSyntheticLambda21(0);
        stateScopeKt$$ExternalSyntheticLambda21.f$0 = stateHoldState;
        stateScopeKt$$ExternalSyntheticLambda21.f$1 = function3;
        VarHandle.storeStoreFence();
        Events map = EventsKt.map(events, nameData, stateScopeKt$$ExternalSyntheticLambda21);
        String[] strArr3 = {"filterPresent"};
        if (!z) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return FilterKt.filterPresent(map, nameData);
    }

    public static final <K, V> Incremental sampleTransactionals(StateScope stateScope, NameData nameData, Incremental incremental) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"updates"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        EventsInit eventsInitUpdates = IncrementalKt.updates(incremental, fullNameTag);
        String[] strArr2 = {"sampleUpdates"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Events map = EventsKt.map(eventsInitUpdates, fullNameTag2, new StateScopeKt$$ExternalSyntheticLambda2(5));
        StateScopeKt$$ExternalSyntheticLambda4 stateScopeKt$$ExternalSyntheticLambda4 = new StateScopeKt$$ExternalSyntheticLambda4(2);
        stateScopeKt$$ExternalSyntheticLambda4.f$0 = incremental;
        VarHandle.storeStoreFence();
        return stateScope.foldStateMapIncrementally(map, stateScope.deferredStateScope(stateScopeKt$$ExternalSyntheticLambda4), nameData);
    }

    public static final <A> Events skipNext(StateScope stateScope, NameData nameData, Events events) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        if (events == EventsKt.getEmptyEvents()) {
            return events;
        }
        String[] strArr = {"onlyOne"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Events eventsNextOnly = nextOnly(stateScope, fullNameTag, events);
        String[] strArr2 = {"turnOn"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        StateScopeKt$$ExternalSyntheticLambda5 stateScopeKt$$ExternalSyntheticLambda5 = new StateScopeKt$$ExternalSyntheticLambda5(0);
        stateScopeKt$$ExternalSyntheticLambda5.f$0 = events;
        VarHandle.storeStoreFence();
        Events eventsMapCheap = EventsKt.mapCheap(eventsNextOnly, fullNameTag2, stateScopeKt$$ExternalSyntheticLambda5);
        String[] strArr3 = {"switchedIn"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag3 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return SwitchKt.switchEvents(holdState(stateScope, fullNameTag3, eventsMapCheap, EventsKt.getEmptyEvents()), nameData);
    }

    public static final <A> Function1 statefully(Function1 function1) {
        return function1;
    }

    public static final <A> Events takeUntil(StateScope stateScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"filtered"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return takeUntil(stateScope, nameData, events, FilterKt.filter(events, fullNameTag, function2));
    }

    public static final <A> Events withIndex(StateScope stateScope, NameData nameData, Events events) {
        return mapIndexed(stateScope, nameData, events, new StateScopeKt$$ExternalSyntheticLambda28(1));
    }

    public static final <K, V> Events mergeEventsIncrementally(StateScope stateScope, NameData nameData, Events events, Map<K, ? extends Events> map) {
        return mergeEventsIncrementally(stateScope, nameData, events, DeferredValueKt.deferredOf(map));
    }

    public static final <K, V> Events mergeEventsIncrementallyPromptly(StateScope stateScope, NameData nameData, Events events, Map<K, ? extends Events> map) {
        return mergeEventsIncrementallyPromptly(stateScope, nameData, events, DeferredValueKt.deferredOf(map));
    }

    public static final <A> Events takeUntil(StateScope stateScope, NameData nameData, Events events, Events events2) {
        if (events2 == EventsKt.getEmptyEvents()) {
            return events;
        }
        StateScopeKt$$ExternalSyntheticLambda7 stateScopeKt$$ExternalSyntheticLambda7 = new StateScopeKt$$ExternalSyntheticLambda7(2);
        stateScopeKt$$ExternalSyntheticLambda7.f$0 = nameData;
        stateScopeKt$$ExternalSyntheticLambda7.f$1 = events;
        VarHandle.storeStoreFence();
        return EventsKt.defer(stateScope.childStateScope(events2, nameData, stateScopeKt$$ExternalSyntheticLambda7));
    }

    public static final <K, A> Incremental holdLatestStatefulForKey(StateScope stateScope, NameData nameData, Events events, Map<K, ? extends Function1> map, Integer num) {
        return holdLatestStatefulForKey(stateScope, nameData, events, DeferredValueKt.deferredOf(map), num);
    }

    public static final <A, B, C, Z> State combineTransactionally(StateScope stateScope, NameData nameData, State state, State state2, State state3, Function4 function4) {
        NameData fullNameTag;
        String[] strArr = {"makeTransactional"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateScopeKt$$ExternalSyntheticLambda17 stateScopeKt$$ExternalSyntheticLambda17 = new StateScopeKt$$ExternalSyntheticLambda17();
        stateScopeKt$$ExternalSyntheticLambda17.f$0 = function4;
        VarHandle.storeStoreFence();
        return sampleTransactionals(stateScope, nameData, CombineKt.combine(fullNameTag, state, state2, state3, stateScopeKt$$ExternalSyntheticLambda17));
    }

    public static final <A, B, Z> State combineTransactionally(StateScope stateScope, NameData nameData, State state, State state2, Function3 function3) {
        NameData fullNameTag;
        String[] strArr = {"makeTransactional"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        StateScopeKt$$ExternalSyntheticLambda23 stateScopeKt$$ExternalSyntheticLambda23 = new StateScopeKt$$ExternalSyntheticLambda23();
        stateScopeKt$$ExternalSyntheticLambda23.f$0 = function3;
        VarHandle.storeStoreFence();
        return sampleTransactionals(stateScope, nameData, CombineKt.combine(fullNameTag, state, state2, stateScopeKt$$ExternalSyntheticLambda23));
    }

    public static final <K, A, B> Pair<Events, DeferredValue> mapLatestStatefulForKey(StateScope stateScope, NameData nameData, Events events, Map<K, ? extends A> map, Integer num, Function2 function2) {
        return mapLatestStatefulForKey(stateScope, nameData, events, DeferredValueKt.deferredOf(map), num, function2);
    }

    public static final <K, A, B> Events mapLatestStatefulForKey(StateScope stateScope, NameData nameData, Events events, Integer num, Function2 function2) {
        return mapLatestStatefulForKey(stateScope, nameData, events, MapsKt__MapsKt.emptyMap(), num, function2).getFirst();
    }

    public static final <A, Z> State combineTransactionally(StateScope stateScope, NameData nameData, State[] stateArr, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"combinedToList"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return mapTransactionally(stateScope, nameData, CombineKt.combine(fullNameTag, (State[]) Arrays.copyOf(stateArr, stateArr.length)), function2);
    }

    public static final <A, Z> State combineTransactionally(StateScope stateScope, NameData nameData, Iterable<? extends State> iterable, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"combinedToList"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return mapTransactionally(stateScope, nameData, CombineKt.combine(iterable, fullNameTag), function2);
    }

    public static final <K, A, B> Pair<Events, DeferredValue> applyLatestStatefulForKey(StateScope stateScope, NameData nameData, Events events, Map<K, ? extends Function1> map, Integer num) {
        return stateScope.applyLatestStatefulForKey(events, DeferredValueKt.deferredOf(map), num, nameData);
    }

    public static final <K, A> Events applyLatestStatefulForKey(StateScope stateScope, NameData nameData, Events events, Integer num) {
        return applyLatestStatefulForKey(stateScope, nameData, events, MapsKt__MapsKt.emptyMap(), num).getFirst();
    }

    public static final <S, T extends S> Events pairwise(StateScope stateScope, NameData nameData, Events events, S s) {
        NameData fullNameTag;
        String[] strArr = {"previousVal"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        State stateHoldState = holdState(stateScope, fullNameTag, events, s);
        StateScopeKt$$ExternalSyntheticLambda5 stateScopeKt$$ExternalSyntheticLambda5 = new StateScopeKt$$ExternalSyntheticLambda5(1);
        stateScopeKt$$ExternalSyntheticLambda5.f$0 = stateHoldState;
        VarHandle.storeStoreFence();
        return EventsKt.mapCheap(events, nameData, stateScopeKt$$ExternalSyntheticLambda5);
    }

    public static final <A> State sampleTransactionals(StateScope stateScope, NameData nameData, State state) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"changes"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        EventsInit eventsInitChanges = StateKt.changes(state, fullNameTag);
        String[] strArr2 = {"changesSampled"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Events eventsSampleTransactionals = TransactionScopeKt.sampleTransactionals(eventsInitChanges, fullNameTag2);
        StateScopeKt$$ExternalSyntheticLambda0 stateScopeKt$$ExternalSyntheticLambda0 = new StateScopeKt$$ExternalSyntheticLambda0(1);
        stateScopeKt$$ExternalSyntheticLambda0.f$0 = state;
        VarHandle.storeStoreFence();
        return stateScope.holdStateDeferred(eventsSampleTransactionals, stateScope.deferredTransactionScope(stateScopeKt$$ExternalSyntheticLambda0), nameData);
    }

    public static final <S, T extends S> State pairwise(StateScope stateScope, NameData nameData, State state, S s) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"changes"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        EventsInit eventsInitChanges = StateKt.changes(state, fullNameTag);
        String[] strArr2 = {"pairwiseChanges"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Events eventsPairwise = pairwise(stateScope, fullNameTag2, eventsInitChanges, s);
        StateScopeKt$$ExternalSyntheticLambda7 stateScopeKt$$ExternalSyntheticLambda7 = new StateScopeKt$$ExternalSyntheticLambda7(0);
        stateScopeKt$$ExternalSyntheticLambda7.f$0 = s;
        stateScopeKt$$ExternalSyntheticLambda7.f$1 = state;
        VarHandle.storeStoreFence();
        return stateScope.holdStateDeferred(eventsPairwise, stateScope.deferredTransactionScope(stateScopeKt$$ExternalSyntheticLambda7), nameData);
    }

    public static final <A> State applyLatestStateful(StateScope stateScope, NameData nameData, State state) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"applyLatest"};
        boolean z = TaggingKt.TaggingEnabled;
        if (!z) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        String[] strArr2 = {"changes"};
        if (!z) {
            fullNameTag2 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2, "-")), ((FullNameTag) nameData).getOperatorName());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        EventsInit eventsInitChanges = StateKt.changes(state, fullNameTag2);
        StateScopeKt$$ExternalSyntheticLambda0 stateScopeKt$$ExternalSyntheticLambda0 = new StateScopeKt$$ExternalSyntheticLambda0(0);
        stateScopeKt$$ExternalSyntheticLambda0.f$0 = state;
        VarHandle.storeStoreFence();
        Pair<Events, DeferredValue> pairApplyLatestStateful = applyLatestStateful(stateScope, fullNameTag, eventsInitChanges, stateScopeKt$$ExternalSyntheticLambda0);
        return stateScope.holdStateDeferred((Events) pairApplyLatestStateful.component1(), (DeferredValue) pairApplyLatestStateful.component2(), nameData);
    }

    public static final <A> Events applyLatestStateful(StateScope stateScope, NameData nameData, Events events) {
        return applyLatestStateful(stateScope, nameData, events, new StateScopeKt$$ExternalSyntheticLambda27()).getFirst();
    }
}
