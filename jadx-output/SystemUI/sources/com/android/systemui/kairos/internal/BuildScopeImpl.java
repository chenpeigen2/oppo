package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.GroupByKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.KeyedEvents;
import com.android.systemui.kairos.LocalNetwork;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateScopeKt;
import com.android.systemui.kairos.Transactional;
import com.android.systemui.kairos.internal.util.CoroutinesKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BuildScopeImpl implements InternalBuildScope, InternalStateScope {
    private final CoroutineScope coroutineScope;
    public final long createdEpoch;
    private final Lazy kairosNetwork$delegate;
    private final NameData nameData;
    private final StateScopeImpl stateScope;

    /* renamed from: $r8$lambda$0iRHkTNOQgQcA4E4wQ-DDmazKck, reason: not valid java name */
    public static LocalNetwork m5823$r8$lambda$0iRHkTNOQgQcA4E4wQDDmazKck(BuildScopeImpl buildScopeImpl) {
        return new LocalNetwork(buildScopeImpl.nameData, buildScopeImpl.getNetwork(), buildScopeImpl.coroutineScope, buildScopeImpl.stateScope.getDeathSignalLazy());
    }

    public static Unit $r8$lambda$BUF4CRqYK_XQy2yhd3zOtkRFljg(AtomicReference atomicReference, CoroutineScope coroutineScope, BuildScopeImpl buildScopeImpl, Events events, NameData nameData, Output output) {
        if (atomicReference.get() != null) {
            CoroutineScopeKt.cancel(coroutineScope, null);
            return Unit.INSTANCE;
        }
        String[] strArr = {"truncateToScope"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        ActivationResult activationResultActivate = ((EventsImpl) EventsKt.getInit(buildScopeImpl.truncateToScope(events, nameData)).connect(buildScopeImpl.stateScope.getEvalScope())).activate(buildScopeImpl.stateScope.getEvalScope(), output.getSchedulable());
        if (activationResultActivate != null) {
            NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
            boolean z = activationResultActivate.needsEval;
            output.setUpstream(nodeConnectionComponent1);
            if (!atomicReference.compareAndSet(null, new Maybe(Maybe.Companion.m5873presentae06X6M(output)))) {
                buildScopeImpl.scheduleDeactivation(output);
            } else if (z) {
                output.schedule(0, buildScopeImpl.stateScope.getEvalScope());
            }
        } else {
            CoroutineScopeKt.cancel(coroutineScope, null);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$gGvW-aOy1QBBEnP9TrviO0Feui4, reason: not valid java name */
    public static Unit m5824$r8$lambda$gGvWaOy1QBBEnP9TrviO0Feui4(BuildScopeImpl buildScopeImpl, BuildScopeImpl buildScopeImpl2, Output output) {
        ActivationResult activationResultActivate = ((EventsImpl) EventsKt.getInit(buildScopeImpl.getDeathSignal()).connect(buildScopeImpl2.stateScope.getEvalScope())).activate(buildScopeImpl2.stateScope.getEvalScope(), output.getSchedulable());
        if (activationResultActivate != null) {
            NodeConnection nodeConnectionComponent1 = activationResultActivate.component1();
            boolean z = activationResultActivate.needsEval;
            output.setUpstream(nodeConnectionComponent1);
            if (z) {
                output.schedule(0, buildScopeImpl2.stateScope.getEvalScope());
            }
        }
        return Unit.INSTANCE;
    }

    public BuildScopeImpl(NameData nameData, long j, StateScopeImpl stateScopeImpl, CoroutineScope coroutineScope) {
        this.nameData = nameData;
        this.createdEpoch = j;
        this.stateScope = stateScopeImpl;
        this.coroutineScope = coroutineScope;
        TaggingKt.forceInit(nameData);
        BuildScopeImpl$$ExternalSyntheticLambda1 buildScopeImpl$$ExternalSyntheticLambda1 = new BuildScopeImpl$$ExternalSyntheticLambda1(0);
        buildScopeImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.kairosNetwork$delegate = LazyKt__LazyJVMKt.lazy(buildScopeImpl$$ExternalSyntheticLambda1);
    }

    private final Job getJob() {
        return JobKt.getJob(this.coroutineScope.getCoroutineContext());
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> Events applyLatestSpec(Events events) {
        return super.applyLatestSpec(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <K, A, B> Pair<Events, DeferredValue> applyLatestSpecForKey(Events events, DeferredValue deferredValue, Integer num, NameTag nameTag) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.applyLatestSpecForKey");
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
        CoroutineScope coroutineScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, EmptyCoroutineContext.INSTANCE);
        BuildScopeImpl$$ExternalSyntheticLambda7 buildScopeImpl$$ExternalSyntheticLambda7 = new BuildScopeImpl$$ExternalSyntheticLambda7();
        buildScopeImpl$$ExternalSyntheticLambda7.f$0 = this;
        buildScopeImpl$$ExternalSyntheticLambda7.f$1 = coroutineScopeChildScope;
        buildScopeImpl$$ExternalSyntheticLambda7.f$2 = deferredValue;
        buildScopeImpl$$ExternalSyntheticLambda7.f$3 = keyedEventsGroupByKey;
        buildScopeImpl$$ExternalSyntheticLambda7.f$4 = nameData;
        VarHandle.storeStoreFence();
        Lazy lazyDeferAsync = deferAsync(buildScopeImpl$$ExternalSyntheticLambda7);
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
        BuildScopeImpl$$ExternalSyntheticLambda8 buildScopeImpl$$ExternalSyntheticLambda8 = new BuildScopeImpl$$ExternalSyntheticLambda8();
        buildScopeImpl$$ExternalSyntheticLambda8.f$0 = this;
        buildScopeImpl$$ExternalSyntheticLambda8.f$1 = coroutineScopeChildScope;
        buildScopeImpl$$ExternalSyntheticLambda8.f$2 = nameData;
        buildScopeImpl$$ExternalSyntheticLambda8.f$3 = keyedEventsGroupByKey;
        VarHandle.storeStoreFence();
        BuildScopeImpl$mapBuild$$inlined$mapImpl$1 buildScopeImpl$mapBuild$$inlined$mapImpl$1 = new BuildScopeImpl$mapBuild$$inlined$mapImpl$1(1);
        buildScopeImpl$mapBuild$$inlined$mapImpl$1.$nameData$inlined = fullNameTag2;
        buildScopeImpl$mapBuild$$inlined$mapImpl$1.$transform$inlined = buildScopeImpl$$ExternalSyntheticLambda8;
        buildScopeImpl$mapBuild$$inlined$mapImpl$1.$this_mapBuild$inlined = events;
        VarHandle.storeStoreFence();
        EventsInit eventsInit = new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(buildScopeImpl$mapBuild$$inlined$mapImpl$1, nameData))));
        String[] strArr3 = {"observeNoop"};
        if (!z) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        BuildScope.observeSync$default(this, nameData, eventsInit, 2);
        return TuplesKt.to(eventsInit, new DeferredValue(lazyDeferAsync));
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events applyLatestStateful(Events events) {
        return this.stateScope.applyLatestStateful(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A> Events applyLatestStatefulForKey(Events events, Integer num) {
        return this.stateScope.applyLatestStatefulForKey(events, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> A applySpec(Function1 function1) {
        return (A) super.applySpec(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DeferredValue applySpecDeferred(Function1 function1) {
        return super.applySpecDeferred(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental applyStateIncrementally(Incremental incremental) {
        return this.stateScope.applyStateIncrementally(incremental);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> A applyStateful(Function1 function1) {
        return (A) this.stateScope.applyStateful(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> DeferredValue applyStatefulDeferred(Function1 function1) {
        return this.stateScope.applyStatefulDeferred(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events applyStatefuls(Events events, NameTag nameTag) {
        return this.stateScope.applyStatefuls(events, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> Pair<DeferredValue, Job> asyncScope(CoroutineContext coroutineContext, NameTag nameTag, Function1 function1) {
        NameData fullNameTag;
        NameData nameData = TaggingKt.toNameData(nameTag, "BuildScope.asyncScope");
        String[] strArr = {"stopEmitter"};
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
        CoalescingMutableEvents coalescingMutableEventsNewStopEmitter = newStopEmitter(fullNameTag);
        CoroutineScope coroutineScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, coroutineContext);
        Job job = JobKt.getJob(coroutineScopeChildScope.getCoroutineContext());
        BuildScopeImpl$$ExternalSyntheticLambda13 buildScopeImpl$$ExternalSyntheticLambda13 = new BuildScopeImpl$$ExternalSyntheticLambda13(0);
        buildScopeImpl$$ExternalSyntheticLambda13.f$0 = coalescingMutableEventsNewStopEmitter;
        VarHandle.storeStoreFence();
        job.invokeOnCompletion(buildScopeImpl$$ExternalSyntheticLambda13);
        BuildScopeImpl buildScopeImplNewChildBuildScope = newChildBuildScope(coroutineScopeChildScope, coalescingMutableEventsNewStopEmitter, nameData);
        BuildScopeImpl$$ExternalSyntheticLambda0 buildScopeImpl$$ExternalSyntheticLambda0 = new BuildScopeImpl$$ExternalSyntheticLambda0(1);
        buildScopeImpl$$ExternalSyntheticLambda0.f$0 = function1;
        buildScopeImpl$$ExternalSyntheticLambda0.f$1 = buildScopeImplNewChildBuildScope;
        VarHandle.storeStoreFence();
        return TuplesKt.to(new DeferredValue(deferAsync(buildScopeImpl$$ExternalSyntheticLambda0)), buildScopeImplNewChildBuildScope.getJob());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, java.lang.Object] */
    public final Events buildEvents(NameData nameData, Function1 function1, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String[] strArr = {"stopEmitter"};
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
        CoalescingMutableEvents coalescingMutableEventsNewStopEmitter = newStopEmitter(fullNameTag);
        CoroutineScope coroutineScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, EmptyCoroutineContext.INSTANCE);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        BuildScopeImpl$$ExternalSyntheticLambda19 buildScopeImpl$$ExternalSyntheticLambda19 = new BuildScopeImpl$$ExternalSyntheticLambda19();
        buildScopeImpl$$ExternalSyntheticLambda19.f$0 = ref$ObjectRef;
        buildScopeImpl$$ExternalSyntheticLambda19.f$1 = coroutineScopeChildScope;
        buildScopeImpl$$ExternalSyntheticLambda19.f$2 = nameData;
        buildScopeImpl$$ExternalSyntheticLambda19.f$3 = this;
        buildScopeImpl$$ExternalSyntheticLambda19.f$4 = function2;
        buildScopeImpl$$ExternalSyntheticLambda19.f$5 = ref$ObjectRef2;
        buildScopeImpl$$ExternalSyntheticLambda19.f$6 = coalescingMutableEventsNewStopEmitter;
        VarHandle.storeStoreFence();
        BuildScopeImpl$$ExternalSyntheticLambda6 buildScopeImpl$$ExternalSyntheticLambda6 = new BuildScopeImpl$$ExternalSyntheticLambda6(1);
        buildScopeImpl$$ExternalSyntheticLambda6.f$1 = ref$ObjectRef;
        buildScopeImpl$$ExternalSyntheticLambda6.f$0 = nameData;
        VarHandle.storeStoreFence();
        ref$ObjectRef2.element = function1.invoke(new InputNode(nameData, buildScopeImpl$$ExternalSyntheticLambda19, buildScopeImpl$$ExternalSyntheticLambda6));
        String[] strArr2 = {"deactivateSignal"};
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
        Events eventsMergeLeft = MergeKt.mergeLeft(fullNameTag2, getDeathSignal(), coalescingMutableEventsNewStopEmitter);
        String[] strArr3 = {"takeUntilStopped"};
        if (!z) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        T t = ref$ObjectRef2.element;
        return StateScopeKt.takeUntil(this, nameData, (Events) (t != 0 ? (Pair) t : null).getFirst(), eventsMergeLeft);
    }

    public final BuildScopeImpl childBuildScope(Events events, NameData nameData) {
        CoroutineScope coroutineScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, EmptyCoroutineContext.INSTANCE);
        BuildScopeImpl buildScopeImplNewChildBuildScope = newChildBuildScope(coroutineScopeChildScope, events, nameData);
        String[] strArr = {"observeLifetime"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        int i = 0;
        BuildScopeImpl$$ExternalSyntheticLambda2 buildScopeImpl$$ExternalSyntheticLambda2 = new BuildScopeImpl$$ExternalSyntheticLambda2(i);
        buildScopeImpl$$ExternalSyntheticLambda2.f$0 = coroutineScopeChildScope;
        VarHandle.storeStoreFence();
        Output output = new Output(nameData, buildScopeImpl$$ExternalSyntheticLambda2);
        BuildScopeImpl$$ExternalSyntheticLambda3 buildScopeImpl$$ExternalSyntheticLambda3 = new BuildScopeImpl$$ExternalSyntheticLambda3(i);
        buildScopeImpl$$ExternalSyntheticLambda3.f$0 = buildScopeImplNewChildBuildScope;
        buildScopeImpl$$ExternalSyntheticLambda3.f$1 = this;
        buildScopeImpl$$ExternalSyntheticLambda3.f$2 = output;
        VarHandle.storeStoreFence();
        deferAction(buildScopeImpl$$ExternalSyntheticLambda3);
        return buildScopeImplNewChildBuildScope;
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> DeferredValue childStateScope(Events events, NameTag nameTag, Function1 function1) {
        return this.stateScope.childStateScope(events, nameTag, function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <In, Out> Events coalescingEvents(Function1 function1, Function3 function3, NameTag nameTag, Function2 function2) {
        NameData nameData = TaggingKt.toNameData(nameTag, "BuildScope.coalescingEvents");
        BuildScopeImpl$$ExternalSyntheticLambda10 buildScopeImpl$$ExternalSyntheticLambda10 = new BuildScopeImpl$$ExternalSyntheticLambda10();
        buildScopeImpl$$ExternalSyntheticLambda10.f$0 = nameData;
        buildScopeImpl$$ExternalSyntheticLambda10.f$1 = this;
        buildScopeImpl$$ExternalSyntheticLambda10.f$2 = function3;
        buildScopeImpl$$ExternalSyntheticLambda10.f$3 = function1;
        VarHandle.storeStoreFence();
        return buildEvents(nameData, buildScopeImpl$$ExternalSyntheticLambda10, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, C> State combineStateTransactionally(State state, State state2, Function3 function3) {
        return this.stateScope.combineStateTransactionally(state, state2, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, C, D, Z> State combineTransactionally(State state, State state2, State state3, State state4, Function5 function5) {
        return this.stateScope.combineTransactionally(state, state2, state3, state4, function5);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.DeferScope
    public void deferAction(Function0 function0) {
        this.stateScope.deferAction(function0);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.DeferScope
    public <R> Lazy deferAsync(Function0 function0) {
        return this.stateScope.deferAsync(function0);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <R> DeferredValue deferredBuildScope(Function1 function1) {
        BuildScopeImpl$$ExternalSyntheticLambda0 buildScopeImpl$$ExternalSyntheticLambda0 = new BuildScopeImpl$$ExternalSyntheticLambda0(0);
        buildScopeImpl$$ExternalSyntheticLambda0.f$0 = function1;
        buildScopeImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return new DeferredValue(deferAsync(buildScopeImpl$$ExternalSyntheticLambda0));
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public void deferredBuildScopeAction(Function1 function1) {
        BuildScopeImpl$$ExternalSyntheticLambda0 buildScopeImpl$$ExternalSyntheticLambda0 = new BuildScopeImpl$$ExternalSyntheticLambda0(2);
        buildScopeImpl$$ExternalSyntheticLambda0.f$0 = function1;
        buildScopeImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        deferAction(buildScopeImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> DeferredValue deferredStateScope(Function1 function1) {
        return this.stateScope.deferredStateScope(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> DeferredValue deferredTransactionScope(Function1 function1) {
        return this.stateScope.deferredTransactionScope(function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events distinctUntilChanged(Events events, Function2 function2) {
        return this.stateScope.distinctUntilChanged(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <T> Events events(NameTag nameTag, Function2 function2) {
        NameData nameData = TaggingKt.toNameData(nameTag, "BuildScope.events");
        BuildScopeImpl$$ExternalSyntheticLambda6 buildScopeImpl$$ExternalSyntheticLambda6 = new BuildScopeImpl$$ExternalSyntheticLambda6(0);
        buildScopeImpl$$ExternalSyntheticLambda6.f$0 = nameData;
        buildScopeImpl$$ExternalSyntheticLambda6.f$1 = this;
        VarHandle.storeStoreFence();
        return buildEvents(nameData, buildScopeImpl$$ExternalSyntheticLambda6, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental filterIncrementally(Incremental incremental, Function2 function2) {
        return this.stateScope.filterIncrementally(incremental, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> Events flatMapLatestBuild(Events events, Function2 function2) {
        return super.flatMapLatestBuild(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Events flatMapLatestStateful(Events events, Function2 function2) {
        return this.stateScope.flatMapLatestStateful(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> State flatMapTransactionally(State state, Function2 function2) {
        return this.stateScope.flatMapTransactionally(state, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events flatten(Events events) {
        return this.stateScope.flatten(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> State foldState(Events events, B b, NameTag nameTag, Function3 function3) {
        return this.stateScope.foldState(events, b, nameTag, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> State foldStateDeferred(Events events, DeferredValue deferredValue, Function3 function3) {
        return this.stateScope.foldStateDeferred(events, deferredValue, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental foldStateMapIncrementally(Events events, DeferredValue deferredValue, NameTag nameTag) {
        return this.stateScope.foldStateMapIncrementally(events, deferredValue, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public Scheduler getCompactor() {
        return this.stateScope.getCompactor();
    }

    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public final long getCreatedEpoch() {
        return this.createdEpoch;
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope
    public Events getDeathSignal() {
        return this.stateScope.getDeathSignal();
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public long getEpoch() {
        return this.stateScope.getEpoch();
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope, com.android.systemui.kairos.HasNetwork
    public LocalNetwork getKairosNetwork() {
        return (LocalNetwork) this.kairosNetwork$delegate.getValue();
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public Network getNetwork() {
        return this.stateScope.getNetwork();
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope, com.android.systemui.kairos.internal.InitScope
    public Object getNetworkId() {
        return this.stateScope.getNetworkId();
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public Events getNow() {
        return this.stateScope.getNow();
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public Scheduler getScheduler() {
        return this.stateScope.getScheduler();
    }

    public final StateScopeImpl getStateScope() {
        return this.stateScope;
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public TransactionStore getTransactionStore() {
        return this.stateScope.getTransactionStore();
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> State holdLatestSpec(Events events, Function1 function1) {
        return super.holdLatestSpec(events, function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <K, V> Incremental holdLatestSpecForKey(Events events, DeferredValue deferredValue, Integer num) {
        return super.holdLatestSpecForKey(events, deferredValue, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State holdLatestStateful(Events events, Function1 function1) {
        return this.stateScope.holdLatestStateful(events, function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A> Incremental holdLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num) {
        return this.stateScope.holdLatestStatefulForKey(events, deferredValue, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State holdState(Events events, A a, NameTag nameTag) {
        return this.stateScope.holdState(events, a, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State holdStateDeferred(Events events, DeferredValue deferredValue, NameTag nameTag) {
        return this.stateScope.holdStateDeferred(events, deferredValue, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> Events mapAsyncLatest(Events events, NameTag nameTag, Function2 function2) {
        return super.mapAsyncLatest(events, nameTag, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> Events mapBuild(Events events, NameTag nameTag, Function2 function2) {
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.mapBuild");
        CoroutineScope coroutineScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, EmptyCoroutineContext.INSTANCE);
        BuildScopeImpl$$ExternalSyntheticLambda11 buildScopeImpl$$ExternalSyntheticLambda11 = new BuildScopeImpl$$ExternalSyntheticLambda11();
        buildScopeImpl$$ExternalSyntheticLambda11.f$0 = function2;
        buildScopeImpl$$ExternalSyntheticLambda11.f$1 = this;
        buildScopeImpl$$ExternalSyntheticLambda11.f$2 = coroutineScopeChildScope;
        VarHandle.storeStoreFence();
        BuildScopeImpl$mapBuild$$inlined$mapImpl$1 buildScopeImpl$mapBuild$$inlined$mapImpl$1 = new BuildScopeImpl$mapBuild$$inlined$mapImpl$1(0);
        buildScopeImpl$mapBuild$$inlined$mapImpl$1.$nameData$inlined = nameData;
        buildScopeImpl$mapBuild$$inlined$mapImpl$1.$transform$inlined = buildScopeImpl$$ExternalSyntheticLambda11;
        buildScopeImpl$mapBuild$$inlined$mapImpl$1.$this_mapBuild$inlined = events;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(PullNodesKt.cached(buildScopeImpl$mapBuild$$inlined$mapImpl$1, nameData))));
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V, U> Incremental mapIncrementalState(Incremental incremental, Function2 function2) {
        return this.stateScope.mapIncrementalState(incremental, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Events mapIndexed(Events events, Function3 function3) {
        return this.stateScope.mapIndexed(events, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> Events mapLatestBuild(Events events, NameTag nameTag, Function2 function2) {
        return super.mapLatestBuild(events, nameTag, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> Pair<Events, DeferredValue> mapLatestBuildDeferred(Events events, DeferredValue deferredValue, Function2 function2) {
        return super.mapLatestBuildDeferred(events, deferredValue, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <K, A, B> Events mapLatestBuildForKey(Events events, Integer num, Function3 function3) {
        return super.mapLatestBuildForKey(events, num, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Events mapLatestStateful(Events events, Function2 function2) {
        return this.stateScope.mapLatestStateful(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Events mapLatestStatefulForKey(Events events, Integer num, Function2 function2) {
        return this.stateScope.mapLatestStatefulForKey(events, num, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Events mapStateful(Events events, Function2 function2) {
        return this.stateScope.mapStateful(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> State mapTransactionally(State state, Function2 function2) {
        return this.stateScope.mapTransactionally(state, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V, U> Incremental mapValuesTransactionally(Incremental incremental, Function2 function2) {
        return this.stateScope.mapValuesTransactionally(incremental, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Events mergeEventsIncrementally(Events events, DeferredValue deferredValue) {
        return this.stateScope.mergeEventsIncrementally(events, deferredValue);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Events mergeEventsIncrementallyPromptly(Events events, DeferredValue deferredValue) {
        return this.stateScope.mergeEventsIncrementallyPromptly(events, deferredValue);
    }

    public final BuildScopeImpl newChildBuildScope(CoroutineScope coroutineScope, Events events, NameData nameData) {
        NameData fullNameTag;
        String[] strArr = {"completeJob"};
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
        BuildScopeImpl$newChildBuildScope$$inlined$OneShot$1 buildScopeImpl$newChildBuildScope$$inlined$OneShot$1 = new BuildScopeImpl$newChildBuildScope$$inlined$OneShot$1();
        buildScopeImpl$newChildBuildScope$$inlined$OneShot$1.$newCoroutineScope$inlined = coroutineScope;
        VarHandle.storeStoreFence();
        Output output = new Output(fullNameTag, buildScopeImpl$newChildBuildScope$$inlined$OneShot$1);
        output.setResult(Unit.INSTANCE);
        scheduleOutput(output);
        return new BuildScopeImpl(nameData, getEpoch(), this.stateScope.childStateScope(events, nameData), coroutineScope);
    }

    public final CoalescingMutableEvents newStopEmitter(NameData nameData) {
        return new CoalescingMutableEvents(nameData, new BuildScopeImpl$$ExternalSyntheticLambda22(), new BuildScopeImpl$$ExternalSyntheticLambda23(), getNetwork());
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <R> Deferred nextDeferred(Events events) {
        return super.nextDeferred(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events nextOnly(Events events) {
        return this.stateScope.nextOnly(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observe(Events events, CoroutineContext coroutineContext, NameTag nameTag, Function2 function2) {
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.observe");
        ContinuationInterceptor.Key key = ContinuationInterceptor.Key;
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext.get(key);
        if (continuationInterceptor == null) {
            continuationInterceptor = (ContinuationInterceptor) this.coroutineScope.getCoroutineContext().get(key);
        }
        BuildScopeImpl$$ExternalSyntheticLambda12 buildScopeImpl$$ExternalSyntheticLambda12 = new BuildScopeImpl$$ExternalSyntheticLambda12();
        buildScopeImpl$$ExternalSyntheticLambda12.f$0 = continuationInterceptor;
        buildScopeImpl$$ExternalSyntheticLambda12.f$1 = function2;
        VarHandle.storeStoreFence();
        return observeInternal(events, nameData, coroutineContext, buildScopeImpl$$ExternalSyntheticLambda12);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observeBuild(Events events, Function2 function2) {
        return super.observeBuild(events, function2);
    }

    public final BuildScopeImpl$observeInternal$handle$1 observeInternal(Events events, NameData nameData, CoroutineContext coroutineContext, Function3 function3) {
        NameData fullNameTag;
        AtomicReference atomicReference = new AtomicReference(null);
        CoroutineScope coroutineScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, coroutineContext);
        BuildScopeImpl$observeInternal$handle$1 buildScopeImpl$observeInternal$handle$1 = new BuildScopeImpl$observeInternal$handle$1();
        buildScopeImpl$observeInternal$handle$1.$subRef = atomicReference;
        buildScopeImpl$observeInternal$handle$1.this$0 = this;
        VarHandle.storeStoreFence();
        String[] strArr = {"effectScope"};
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
        BuildScopeImpl$effectScope$1 buildScopeImpl$effectScope$1 = new BuildScopeImpl$effectScope$1();
        buildScopeImpl$effectScope$1.this$0 = this;
        buildScopeImpl$effectScope$1.$childScope = coroutineScopeChildScope;
        buildScopeImpl$effectScope$1.kairosNetwork = new LocalNetwork(fullNameTag, getNetwork(), coroutineScopeChildScope, getStateScope().getDeathSignalLazy());
        VarHandle.storeStoreFence();
        BuildScopeImpl$$ExternalSyntheticLambda1 buildScopeImpl$$ExternalSyntheticLambda1 = new BuildScopeImpl$$ExternalSyntheticLambda1(1);
        buildScopeImpl$$ExternalSyntheticLambda1.f$0 = atomicReference;
        VarHandle.storeStoreFence();
        BuildScopeImpl$$ExternalSyntheticLambda15 buildScopeImpl$$ExternalSyntheticLambda15 = new BuildScopeImpl$$ExternalSyntheticLambda15();
        buildScopeImpl$$ExternalSyntheticLambda15.f$0 = atomicReference;
        buildScopeImpl$$ExternalSyntheticLambda15.f$1 = function3;
        buildScopeImpl$$ExternalSyntheticLambda15.f$2 = buildScopeImpl$effectScope$1;
        VarHandle.storeStoreFence();
        Output output = new Output(nameData, buildScopeImpl$$ExternalSyntheticLambda1, buildScopeImpl$$ExternalSyntheticLambda15);
        BuildScopeImpl$$ExternalSyntheticLambda16 buildScopeImpl$$ExternalSyntheticLambda16 = new BuildScopeImpl$$ExternalSyntheticLambda16();
        buildScopeImpl$$ExternalSyntheticLambda16.f$0 = atomicReference;
        buildScopeImpl$$ExternalSyntheticLambda16.f$1 = coroutineScopeChildScope;
        buildScopeImpl$$ExternalSyntheticLambda16.f$2 = this;
        buildScopeImpl$$ExternalSyntheticLambda16.f$3 = events;
        buildScopeImpl$$ExternalSyntheticLambda16.f$4 = nameData;
        buildScopeImpl$$ExternalSyntheticLambda16.f$5 = output;
        VarHandle.storeStoreFence();
        deferAction(buildScopeImpl$$ExternalSyntheticLambda16);
        return buildScopeImpl$observeInternal$handle$1;
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observeLatest(Events events, Function2 function2) {
        return super.observeLatest(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observeLatestBuild(Events events, Function2 function2) {
        return super.observeLatestBuild(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observeLatestSync(State state, Function2 function2) {
        return super.observeLatestSync(state, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observeSync(Events events, NameTag nameTag, Function2 function2) {
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.observeSync");
        CoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
        BuildScopeImpl$$ExternalSyntheticLambda4 buildScopeImpl$$ExternalSyntheticLambda4 = new BuildScopeImpl$$ExternalSyntheticLambda4();
        buildScopeImpl$$ExternalSyntheticLambda4.f$0 = function2;
        VarHandle.storeStoreFence();
        return observeInternal(events, nameData, coroutineContext, buildScopeImpl$$ExternalSyntheticLambda4);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events pairwise(Events events) {
        return this.stateScope.pairwise(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, C> Events sample(Events events, Events events2, Function3 function3) {
        return this.stateScope.sample(events, events2, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> DeferredValue sampleDeferred(State state) {
        return this.stateScope.sampleDeferred(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental sampleTransactionals(Incremental incremental) {
        return this.stateScope.sampleTransactionals(incremental);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> State scanToState(Flow flow, A a, NameTag nameTag) {
        return super.scanToState(flow, a, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDeactivation(Output output) {
        this.stateScope.scheduleDeactivation(output);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDispatchedOutput(ContinuationInterceptor continuationInterceptor, Function0 function0) {
        this.stateScope.scheduleDispatchedOutput(continuationInterceptor, function0);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleMuxMover(MuxDeferredNode muxDeferredNode) {
        this.stateScope.scheduleMuxMover(muxDeferredNode);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleOutput(Output output) {
        this.stateScope.scheduleOutput(output);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events skipNext(Events events) {
        return this.stateScope.skipNext(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events takeUntil(Events events, Events events2) {
        return this.stateScope.takeUntil(events, events2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> Events toEvents(Flow flow, NameTag nameTag) {
        return super.toEvents(flow, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> SharedFlow toSharedFlow(Events events, int i) {
        return super.toSharedFlow(events, i);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> State toState(Flow flow, A a, NameTag nameTag) {
        return super.toState(flow, a, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> StateFlow toStateFlow(State state, NameTag nameTag) {
        return super.toStateFlow(state, nameTag);
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope
    public <A> Events truncateToScope(Events events, NameData nameData) {
        return this.stateScope.truncateToScope(events, nameData);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events withIndex(Events events) {
        return this.stateScope.withIndex(events);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> State applyLatestSpec(State state) {
        return super.applyLatestSpec(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> State flatMapLatestBuild(State state, Function2 function2) {
        return super.flatMapLatestBuild(state, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <K, V> Incremental holdLatestSpecForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return super.holdLatestSpecForKey(events, map, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> State mapLatestBuild(State state, NameTag nameTag, Function2 function2) {
        return super.mapLatestBuild(state, nameTag, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <K, A, B> Pair<Events, DeferredValue> mapLatestBuildForKey(Events events, DeferredValue deferredValue, Integer num, Function3 function3) {
        return super.mapLatestBuildForKey(events, deferredValue, num, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observeBuild(State state, Function2 function2) {
        return super.observeBuild(state, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observeLatestBuild(State state, NameTag nameTag, Function2 function2) {
        return super.observeLatestBuild(state, nameTag, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> State scanToState(Flow flow, B b, Function2 function2) {
        return super.scanToState(flow, b, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> State toState(StateFlow stateFlow, NameTag nameTag) {
        return super.toState(stateFlow, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> Pair<Events, DeferredValue> applyLatestSpec(Events events, Function1 function1) {
        return super.applyLatestSpec(events, function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A, B> Pair<Events, DeferredValue> mapLatestBuild(Events events, A a, NameTag nameTag, Function2 function2) {
        return super.mapLatestBuild(events, a, nameTag, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <K, A, B> Pair<Events, DeferredValue> mapLatestBuildForKey(Events events, Map<K, ? extends A> map, Integer num, Function3 function3) {
        return super.mapLatestBuildForKey(events, map, num, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.internal.NetworkScope
    public void scheduleDeactivation(PushNode pushNode) {
        this.stateScope.scheduleDeactivation(pushNode);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State applyLatestStateful(State state) {
        return this.stateScope.applyLatestStateful(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental applyLatestStatefulForKey(Incremental incremental, Integer num) {
        return this.stateScope.applyLatestStatefulForKey(incremental, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State applyStatefuls(State state) {
        return this.stateScope.applyStatefuls(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, C, Z> State combineTransactionally(State state, State state2, State state3, Function4 function4) {
        return this.stateScope.combineTransactionally(state, state2, state3, function4);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Incremental foldStateMapIncrementally(Events events, Map<K, ? extends V> map) {
        return this.stateScope.foldStateMapIncrementally(events, map);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A> Incremental holdLatestStatefulForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return this.stateScope.holdLatestStatefulForKey(events, map, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Pair<Events, DeferredValue> mapLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, Function2 function2) {
        return this.stateScope.mapLatestStatefulForKey(events, deferredValue, num, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Events mergeEventsIncrementally(Events events, Map<K, ? extends Events> map) {
        return this.stateScope.mergeEventsIncrementally(events, map);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, V> Events mergeEventsIncrementallyPromptly(Events events, Map<K, ? extends Events> map) {
        return this.stateScope.mergeEventsIncrementallyPromptly(events, map);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <S, T extends S> Events pairwise(Events events, S s) {
        return this.stateScope.pairwise(events, (Events) s);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> A sample(State state) {
        return (A) this.stateScope.sample(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> DeferredValue sampleDeferred(Transactional transactional) {
        return this.stateScope.sampleDeferred(transactional);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> State sampleTransactionals(State state) {
        return this.stateScope.sampleTransactionals(state);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A> Events takeUntil(Events events, Function2 function2) {
        return this.stateScope.takeUntil(events, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B> Pair<Events, DeferredValue> applyLatestStateful(Events events, Function1 function1) {
        return this.stateScope.applyLatestStateful(events, function1);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Pair<Events, DeferredValue> applyLatestStatefulForKey(Events events, DeferredValue deferredValue, Integer num, NameTag nameTag) {
        return this.stateScope.applyLatestStatefulForKey(events, deferredValue, num, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, B, Z> State combineTransactionally(State state, State state2, Function3 function3) {
        return this.stateScope.combineTransactionally(state, state2, function3);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Pair<Events, DeferredValue> mapLatestStatefulForKey(Events events, Map<K, ? extends A> map, Integer num, Function2 function2) {
        return this.stateScope.mapLatestStatefulForKey(events, map, num, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <S, T extends S> State pairwise(State state, S s) {
        return this.stateScope.pairwise(state, (State) s);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.internal.EvalScope, com.android.systemui.kairos.TransactionScope
    public <A> A sample(Transactional transactional) {
        return (A) this.stateScope.sample(transactional);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <K, A, B> Pair<Events, DeferredValue> applyLatestStatefulForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return this.stateScope.applyLatestStatefulForKey(events, map, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, Z> State combineTransactionally(Iterable<? extends State> iterable, Function2 function2) {
        return this.stateScope.combineTransactionally(iterable, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.internal.InternalStateScope, com.android.systemui.kairos.StateScope
    public <A, Z> State combineTransactionally(State[] stateArr, Function2 function2) {
        return this.stateScope.combineTransactionally(stateArr, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observeSync(State state, Function2 function2) {
        return super.observeSync(state, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <A> DisposableHandle observe(State state, CoroutineContext coroutineContext, NameTag nameTag, Function2 function2) {
        return super.observe(state, coroutineContext, nameTag, function2);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <K, V> Incremental applyLatestSpecForKey(Incremental incremental, Integer num, NameTag nameTag) {
        return super.applyLatestSpecForKey(incremental, num, nameTag);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <K, A, B> Pair<Events, DeferredValue> applyLatestSpecForKey(Events events, Map<K, ? extends Function1> map, Integer num) {
        return super.applyLatestSpecForKey(events, map, num);
    }

    @Override // com.android.systemui.kairos.internal.InternalBuildScope, com.android.systemui.kairos.BuildScope
    public <K, V> Events applyLatestSpecForKey(Events events, Integer num) {
        return super.applyLatestSpecForKey(events, num);
    }
}
