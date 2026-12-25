package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.GroupByKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalInit;
import com.android.systemui.kairos.KeyedEvents;
import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.Transactional;
import com.android.systemui.kairos.internal.MuxDeferredKt;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StateScopeImpl implements InternalStateScope, EvalScope {
    public final long createdEpoch;
    private final Lazy deathSignalLazy;
    private final EvalScope evalScope;
    private final NameData nameData;

    public StateScopeImpl(NameData nameData, long j, EvalScope evalScope, Lazy lazy) {
        this.nameData = nameData;
        this.createdEpoch = j;
        this.evalScope = evalScope;
        this.deathSignalLazy = lazy;
        TaggingKt.forceInit(nameData);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events applyLatestStateful(Events events) {
        return super.applyLatestStateful(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Pair<Events, DeferredValue> applyLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, NameTag nameTag) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.applyLatestStatefulForKey");
        String[] strArr = {"eventsByKey"};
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
        KeyedEvents keyedEventsGroupByKey = GroupByKt.groupByKey(events, fullNameTag, num);
        StateScopeImpl$$ExternalSyntheticLambda3 stateScopeImpl$$ExternalSyntheticLambda3 = new StateScopeImpl$$ExternalSyntheticLambda3();
        stateScopeImpl$$ExternalSyntheticLambda3.f$0 = deferredValue;
        stateScopeImpl$$ExternalSyntheticLambda3.f$1 = keyedEventsGroupByKey;
        stateScopeImpl$$ExternalSyntheticLambda3.f$2 = this;
        stateScopeImpl$$ExternalSyntheticLambda3.f$3 = nameData;
        VarHandle.storeStoreFence();
        Lazy lazyDeferAsync = deferAsync(stateScopeImpl$$ExternalSyntheticLambda3);
        String[] strArr2 = {"changes"};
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
        StateScopeImpl$$ExternalSyntheticLambda4 stateScopeImpl$$ExternalSyntheticLambda4 = new StateScopeImpl$$ExternalSyntheticLambda4();
        stateScopeImpl$$ExternalSyntheticLambda4.f$0 = this;
        stateScopeImpl$$ExternalSyntheticLambda4.f$1 = nameData;
        stateScopeImpl$$ExternalSyntheticLambda4.f$2 = keyedEventsGroupByKey;
        VarHandle.storeStoreFence();
        StateScopeImpl$applyStatefuls$$inlined$mapImpl$1 stateScopeImpl$applyStatefuls$$inlined$mapImpl$1 = new StateScopeImpl$applyStatefuls$$inlined$mapImpl$1(1);
        stateScopeImpl$applyStatefuls$$inlined$mapImpl$1.$nameData$inlined = fullNameTag2;
        stateScopeImpl$applyStatefuls$$inlined$mapImpl$1.$transform$inlined = stateScopeImpl$$ExternalSyntheticLambda4;
        stateScopeImpl$applyStatefuls$$inlined$mapImpl$1.$this_applyStatefuls$inlined = events;
        VarHandle.storeStoreFence();
        return TuplesKt.to(new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(stateScopeImpl$applyStatefuls$$inlined$mapImpl$1, nameData)))), new DeferredValue(lazyDeferAsync));
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental applyStateIncrementally(Incremental incremental) {
        return super.applyStateIncrementally(incremental);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> A applyStateful(Function1 function1) {
        return (A) super.applyStateful(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> DeferredValue applyStatefulDeferred(Function1 function1) {
        return super.applyStatefulDeferred(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events applyStatefuls(Events events, NameTag nameTag) {
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.applyStatefuls");
        StateScopeImpl$$ExternalSyntheticLambda2 stateScopeImpl$$ExternalSyntheticLambda2 = new StateScopeImpl$$ExternalSyntheticLambda2();
        stateScopeImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        StateScopeImpl$applyStatefuls$$inlined$mapImpl$1 stateScopeImpl$applyStatefuls$$inlined$mapImpl$1 = new StateScopeImpl$applyStatefuls$$inlined$mapImpl$1(0);
        stateScopeImpl$applyStatefuls$$inlined$mapImpl$1.$nameData$inlined = nameData;
        stateScopeImpl$applyStatefuls$$inlined$mapImpl$1.$transform$inlined = stateScopeImpl$$ExternalSyntheticLambda2;
        stateScopeImpl$applyStatefuls$$inlined$mapImpl$1.$this_applyStatefuls$inlined = events;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(stateScopeImpl$applyStatefuls$$inlined$mapImpl$1, nameData))));
    }

    public final StateScopeImpl childStateScope(Events events, NameData nameData) {
        long epoch = getEpoch();
        EvalScope evalScope = this.evalScope;
        StateScopeImpl$$ExternalSyntheticLambda5 stateScopeImpl$$ExternalSyntheticLambda5 = new StateScopeImpl$$ExternalSyntheticLambda5();
        stateScopeImpl$$ExternalSyntheticLambda5.f$0 = nameData;
        stateScopeImpl$$ExternalSyntheticLambda5.f$1 = this;
        stateScopeImpl$$ExternalSyntheticLambda5.f$2 = events;
        VarHandle.storeStoreFence();
        return new StateScopeImpl(nameData, epoch, evalScope, LazyKt__LazyJVMKt.lazy(stateScopeImpl$$ExternalSyntheticLambda5));
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, C> State combineStateTransactionally(State state, State state2, Function3 function3) {
        return super.combineStateTransactionally(state, state2, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, C, D, Z> State combineTransactionally(State state, State state2, State state3, State state4, Function5 function5) {
        return super.combineTransactionally(state, state2, state3, state4, function5);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.DeferScope
    public void deferAction(Function0 function0) {
        this.evalScope.deferAction(function0);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.DeferScope
    public <R> Lazy deferAsync(Function0 function0) {
        return this.evalScope.deferAsync(function0);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> DeferredValue deferredStateScope(Function1 function1) {
        StateScopeImpl$$ExternalSyntheticLambda1 stateScopeImpl$$ExternalSyntheticLambda1 = new StateScopeImpl$$ExternalSyntheticLambda1();
        stateScopeImpl$$ExternalSyntheticLambda1.f$0 = function1;
        stateScopeImpl$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return new DeferredValue(deferAsync(stateScopeImpl$$ExternalSyntheticLambda1));
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> DeferredValue deferredTransactionScope(Function1 function1) {
        return this.evalScope.deferredTransactionScope(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events distinctUntilChanged(Events events, Function2 function2) {
        return super.distinctUntilChanged(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental filterIncrementally(Incremental incremental, Function2 function2) {
        return super.filterIncrementally(incremental, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Events flatMapLatestStateful(Events events, Function2 function2) {
        return super.flatMapLatestStateful(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> State flatMapTransactionally(State state, Function2 function2) {
        return super.flatMapTransactionally(state, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events flatten(Events events) {
        return super.flatten(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> State foldState(Events events, B b, NameTag nameTag, Function3 function3) {
        return super.foldState(events, b, nameTag, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> State foldStateDeferred(Events events, DeferredValue deferredValue, Function3 function3) {
        return super.foldStateDeferred(events, deferredValue, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental foldStateMapIncrementally(Events events, DeferredValue deferredValue, NameTag nameTag) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData fullNameTag6;
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.foldStateMapIncrementally");
        EvalScope evalScope = this.evalScope;
        StateSource stateSource = new StateSource(deferredValue.getUnwrapped$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(), nameData);
        String[] strArr = {"maybeChanges"};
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
        IncrementalImplKt$calmUpdates$maybeChanges$1 incrementalImplKt$calmUpdates$maybeChanges$1 = new IncrementalImplKt$calmUpdates$maybeChanges$1(stateSource);
        StateScopeImpl$applyStatefuls$$inlined$mapImpl$1 stateScopeImpl$applyStatefuls$$inlined$mapImpl$1 = new StateScopeImpl$applyStatefuls$$inlined$mapImpl$1(2);
        stateScopeImpl$applyStatefuls$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
        stateScopeImpl$applyStatefuls$$inlined$mapImpl$1.$transform$inlined = incrementalImplKt$calmUpdates$maybeChanges$1;
        stateScopeImpl$applyStatefuls$$inlined$mapImpl$1.$this_applyStatefuls$inlined = events;
        VarHandle.storeStoreFence();
        String[] strArr2 = {"maybeChanges", "cached"};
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
        EventsImpl eventsImplCached = PullNodesKt.cached(stateScopeImpl$applyStatefuls$$inlined$mapImpl$1, fullNameTag2);
        String[] strArr3 = {"calm"};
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
        EventsImpl eventsImplFilterPresentImpl = FilterNodeKt.filterPresentImpl(fullNameTag3, new IncrementalImplKt$calmUpdates$calm$1(eventsImplCached));
        String[] strArr4 = {"incChanges"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag4 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr4, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        IncrementalImplKt$calmUpdates$$inlined$mapImpl$1 incrementalImplKt$calmUpdates$$inlined$mapImpl$1 = new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag4, eventsImplFilterPresentImpl, 0);
        String[] strArr5 = {"incPatches"};
        if (!z) {
            fullNameTag5 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag5 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr5, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Pair pair = TuplesKt.to(new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag5, eventsImplFilterPresentImpl, 1), incrementalImplKt$calmUpdates$$inlined$mapImpl$1);
        EventsImpl eventsImpl = (EventsImpl) pair.component1();
        EventsImpl eventsImpl2 = (EventsImpl) pair.component2();
        String[] strArr6 = {"activateIncremental"};
        if (!z) {
            fullNameTag6 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag6 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr6, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Output output = new Output(fullNameTag6, new IncrementalImplKt$activatedIncremental$$inlined$OneShot$1(eventsImpl2, stateSource));
        output.setResult(Unit.INSTANCE);
        evalScope.scheduleOutput(output);
        return new IncrementalInit(new Init(nameData, new InitKt$constInit$1(new IncrementalImpl(nameData, eventsImpl2, eventsImpl, stateSource))));
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public Scheduler getCompactor() {
        return this.evalScope.getCompactor();
    }

    public final long getCreatedEpoch() {
        return this.createdEpoch;
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope
    public Events getDeathSignal() {
        return (Events) this.deathSignalLazy.getValue();
    }

    public final Lazy getDeathSignalLazy() {
        return this.deathSignalLazy;
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public long getEpoch() {
        return this.evalScope.getEpoch();
    }

    public final EvalScope getEvalScope() {
        return this.evalScope;
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public Network getNetwork() {
        return this.evalScope.getNetwork();
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope, com.android.systemui.kairos.internal.InitScope
    public Object getNetworkId() {
        return this.evalScope.getNetworkId();
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public Events getNow() {
        return this.evalScope.getNow();
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public Scheduler getScheduler() {
        return this.evalScope.getScheduler();
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public TransactionStore getTransactionStore() {
        return this.evalScope.getTransactionStore();
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State holdLatestStateful(Events events, Function1 function1) {
        return super.holdLatestStateful(events, function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A> Incremental holdLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num) {
        return super.holdLatestStatefulForKey(events, deferredValue, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State holdState(Events events, A a, NameTag nameTag) {
        return super.holdState(events, a, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State holdStateDeferred(Events events, DeferredValue deferredValue, NameTag nameTag) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.holdStateDeferred");
        String[] strArr = {"truncatedChanges"};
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
        Events eventsTruncateToScope = truncateToScope(events, fullNameTag);
        StateSource stateSource = new StateSource(deferredValue.getUnwrapped$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos(), nameData);
        String[] strArr2 = {"calm"};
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
        String[] strArr3 = {"newValues"};
        if (!z) {
            fullNameTag3 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(stateSource);
        StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1 stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1 = new StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1(1);
        stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$nameData$inlined = fullNameTag3;
        stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$onlyOne$inlined = eventsTruncateToScope;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"newValues", "cached"};
        if (!z) {
            fullNameTag4 = NameTaggingDisabled.INSTANCE;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4, "-")), ((FullNameTag) fullNameTag2).getOperatorName());
        }
        EventsImpl eventsImplFilterPresentImpl = FilterNodeKt.filterPresentImpl(fullNameTag2, new StateImplKt.AnonymousClass1(PullNodesKt.cached(stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1, fullNameTag4)));
        String[] strArr5 = {"activateState"};
        if (!z) {
            fullNameTag5 = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag5 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr5, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        Output output = new Output(fullNameTag5, new StateImplKt$activatedStateSource$$inlined$OneShot$1(eventsImplFilterPresentImpl, stateSource));
        output.setResult(Unit.INSTANCE);
        scheduleOutput(output);
        return new StateInit(new Init(nameData, new InitKt$constInit$1(new StateImpl(nameData, eventsImplFilterPresentImpl, stateSource))));
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V, U> Incremental mapIncrementalState(Incremental incremental, Function2 function2) {
        return super.mapIncrementalState(incremental, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Events mapIndexed(Events events, Function3 function3) {
        return super.mapIndexed(events, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Events mapLatestStateful(Events events, Function2 function2) {
        return super.mapLatestStateful(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Events mapLatestStatefulForKey(Events events, Integer num, Function2 function2) {
        return super.mapLatestStatefulForKey(events, num, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Events mapStateful(Events events, Function2 function2) {
        return super.mapStateful(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> State mapTransactionally(State state, Function2 function2) {
        return super.mapTransactionally(state, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V, U> Incremental mapValuesTransactionally(Incremental incremental, Function2 function2) {
        return super.mapValuesTransactionally(incremental, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Events mergeEventsIncrementally(Events events, DeferredValue deferredValue) {
        return super.mergeEventsIncrementally(events, deferredValue);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Events mergeEventsIncrementallyPromptly(Events events, DeferredValue deferredValue) {
        return super.mergeEventsIncrementallyPromptly(events, deferredValue);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events nextOnly(Events events) {
        return super.nextOnly(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events pairwise(Events events) {
        return super.pairwise(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> A sample(State state) {
        return (A) this.evalScope.sample(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> DeferredValue sampleDeferred(State state) {
        return this.evalScope.sampleDeferred(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental sampleTransactionals(Incremental incremental) {
        return super.sampleTransactionals(incremental);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDeactivation(Output output) {
        this.evalScope.scheduleDeactivation(output);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDispatchedOutput(ContinuationInterceptor continuationInterceptor, Function0 function0) {
        this.evalScope.scheduleDispatchedOutput(continuationInterceptor, function0);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleMuxMover(MuxDeferredNode muxDeferredNode) {
        this.evalScope.scheduleMuxMover(muxDeferredNode);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleOutput(Output output) {
        this.evalScope.scheduleOutput(output);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events skipNext(Events events) {
        return super.skipNext(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events takeUntil(Events events, Events events2) {
        return super.takeUntil(events, events2);
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope
    public <A> Events truncateToScope(Events events, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        Events deathSignal = getDeathSignal();
        String[] strArr = {"switchOff"};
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
        Events eventsMapCheap = EventsKt.mapCheap(deathSignal, fullNameTag, new StateScopeImpl$$ExternalSyntheticLambda0());
        String[] strArr2 = {"patches"};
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
        StateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1 stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1 = new StateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1();
        stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag2;
        stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1.$switchOff$inlined = eventsMapCheap;
        VarHandle.storeStoreFence();
        StateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2 stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2 = new StateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2();
        stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2.$events$inlined = events;
        VarHandle.storeStoreFence();
        EventsImpl eventsImplSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2, new MuxDeferredKt.AnonymousClass7(stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1), SingletonMapK.Factory.INSTANCE, MuxDeferredKt.AnonymousClass9.INSTANCE$2);
        String[] strArr3 = {"getResult"};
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
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(new MuxDeferredKt$switchDeferredImplSingle$$inlined$mapImpl$1(eventsImplSwitchDeferredImpl, fullNameTag3))));
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events withIndex(Events events) {
        return super.withIndex(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State applyLatestStateful(State state) {
        return super.applyLatestStateful(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, C, Z> State combineTransactionally(State state, State state2, State state3, Function4 function4) {
        return super.combineTransactionally(state, state2, state3, function4);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A> Incremental holdLatestStatefulForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return super.holdLatestStatefulForKey(events, map, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Pair<Events, DeferredValue> mapLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, Function2 function2) {
        return super.mapLatestStatefulForKey(events, deferredValue, num, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Events mergeEventsIncrementally(Events events, Map<K, ? extends Events> map) {
        return super.mergeEventsIncrementally(events, map);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Events mergeEventsIncrementallyPromptly(Events events, Map<K, ? extends Events> map) {
        return super.mergeEventsIncrementallyPromptly(events, map);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <S, T extends S> Events pairwise(Events events, S s) {
        return super.pairwise(events, s);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State sampleTransactionals(State state) {
        return super.sampleTransactionals(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events takeUntil(Events events, Function2 function2) {
        return super.takeUntil(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Pair<Events, DeferredValue> applyLatestStateful(Events events, Function1 function1) {
        return super.applyLatestStateful(events, function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, Z> State combineTransactionally(State state, State state2, Function3 function3) {
        return super.combineTransactionally(state, state2, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Pair<Events, DeferredValue> mapLatestStatefulForKey(Events events, Map<K, ? extends A> map, Integer num, Function2 function2) {
        return super.mapLatestStatefulForKey(events, map, num, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <S, T extends S> State pairwise(State state, S s) {
        return super.pairwise(state, s);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDeactivation(PushNode pushNode) {
        this.evalScope.scheduleDeactivation(pushNode);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, Z> State combineTransactionally(Iterable<? extends State> iterable, Function2 function2) {
        return super.combineTransactionally(iterable, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> A sample(Transactional transactional) {
        return (A) this.evalScope.sample(transactional);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> DeferredValue sampleDeferred(Transactional transactional) {
        return this.evalScope.sampleDeferred(transactional);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, Z> State combineTransactionally(State[] stateArr, Function2 function2) {
        return super.combineTransactionally(stateArr, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, C> Events sample(Events events, Events events2, Function3 function3) {
        return super.sample(events, events2, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> DeferredValue childStateScope(Events events, NameTag nameTag, Function1 function1) {
        return childStateScope(events, TaggingKt.toNameData(nameTag, "StateScope.childStateScope")).deferredStateScope(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State applyStatefuls(State state) {
        return super.applyStatefuls(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental applyLatestStatefulForKey(Incremental incremental, Integer num) {
        return super.applyLatestStatefulForKey(incremental, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Pair<Events, DeferredValue> applyLatestStatefulForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return super.applyLatestStatefulForKey(events, map, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A> Events applyLatestStatefulForKey(Events events, Integer num) {
        return super.applyLatestStatefulForKey(events, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental foldStateMapIncrementally(Events events, Map<K, ? extends V> map) {
        return super.foldStateMapIncrementally(events, map);
    }
}
