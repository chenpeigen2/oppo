package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl$events$1$1;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BuildScopeKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.BuildScopeKt$asyncEvent$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ BuildScope $this_asyncEvent;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function2 function2, BuildScope buildScope, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$this_asyncEvent = buildScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, this.$this_asyncEvent, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((EventProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
        
            if (((com.android.systemui.kairos.internal.BuildScopeImpl$events$1$1) r2).emit(r7, r6) == r1) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                com.android.systemui.kairos.EventProducerScope r0 = (com.android.systemui.kairos.EventProducerScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L25
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L52
            L16:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1d:
                java.lang.Object r2 = r6.L$1
                com.android.systemui.kairos.EventProducerScope r2 = (com.android.systemui.kairos.EventProducerScope) r2
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3e
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.functions.Function2 r7 = r6.$block
                com.android.systemui.kairos.BuildScope r2 = r6.$this_asyncEvent
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r5
                r6.L$1 = r0
                r6.label = r4
                java.lang.Object r7 = r7.invoke(r2, r6)
                if (r7 != r1) goto L3d
                goto L51
            L3d:
                r2 = r0
            L3e:
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                r0 = 0
                r6.L$1 = r0
                r6.label = r3
                com.android.systemui.kairos.internal.BuildScopeImpl$events$1$1 r2 = (com.android.systemui.kairos.internal.BuildScopeImpl$events$1$1) r2
                java.lang.Object r6 = r2.emit(r7, r6)
                if (r6 != r1) goto L52
            L51:
                return r1
            L52:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.BuildScopeKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.BuildScopeKt$asyncState$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13521 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13521(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13521 c13521 = new C13521(this.$block, continuation);
            c13521.L$0 = obj;
            return c13521;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13521) create((KairosScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KairosScope kairosScope = (KairosScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2 function2 = this.$block;
                this.L$0 = SpillingKt.nullOutSpilledVariable(kairosScope);
                this.label = 1;
                obj = function2.invoke(kairosScope, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return new Maybe(MaybeKt.maybeOf(obj));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.BuildScopeKt$awaitClose$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C13531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuildScopeKt.awaitClose(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.BuildScopeKt$scanToState$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final /* synthetic */ class C13541 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ((Function2) this.receiver).invoke(obj, obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.BuildScopeKt$toEvents$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13551 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $flow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13551(Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$flow = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13551 c13551 = new C13551(this.$flow, continuation);
            c13551.L$0 = obj;
            return c13551;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13551) create((EventProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EventProducerScope eventProducerScope = (EventProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$flow;
                C13561.AnonymousClass2 anonymousClass2 = new C13561.AnonymousClass2(i2);
                anonymousClass2.$$this$events = eventProducerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(eventProducerScope);
                this.label = 1;
                if (flow.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.BuildScopeKt$toState$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13561 extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $initial;
        final /* synthetic */ StateFlow $stateFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.kairos.BuildScopeKt$toState$1$1, reason: invalid class name and collision with other inner class name */
        final class C01981 extends SuspendLambda implements Function2 {
            final /* synthetic */ Object $initial;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01981(Object obj, Continuation continuation) {
                super(2, continuation);
                this.$initial = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01981 c01981 = new C01981(this.$initial, continuation);
                c01981.L$0 = obj;
                return c01981;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01981) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object obj2 = this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(Intrinsics.areEqual(obj2, this.$initial));
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.kairos.BuildScopeKt$toState$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ Object $$this$events;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        Object objEmit = ((BuildScopeImpl$events$1$1) ((EventProducerScope) this.$$this$events)).emit(obj, continuation);
                        if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                        break;
                    case 1:
                        Object objEmit2 = ((BuildScopeImpl$events$1$1) ((EventProducerScope) this.$$this$events)).emit(obj, continuation);
                        if (objEmit2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                        break;
                    default:
                        Object objEmit3 = ((FlowCollector) this.$$this$events).emit(((DeferredValue) obj).getValue(), continuation);
                        if (objEmit3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13561(StateFlow stateFlow, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$stateFlow = stateFlow;
            this.$initial = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13561 c13561 = new C13561(this.$stateFlow, this.$initial, continuation);
            c13561.L$0 = obj;
            return c13561;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13561) create((EventProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EventProducerScope eventProducerScope = (EventProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDropWhile = FlowKt.dropWhile(this.$stateFlow, new C01981(this.$initial, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.$$this$events = eventProducerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(eventProducerScope);
                this.label = 1;
                if (flowDropWhile.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.BuildScopeKt$toStateFlow$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements StateFlow {
        public /* synthetic */ MutableStateFlow $innerStateFlow;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.StateFlow, kotlinx.coroutines.flow.SharedFlow, kotlinx.coroutines.flow.Flow
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1 r0 = (com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1 r0 = new com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L34
                if (r2 == r4) goto L2c
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                return r3
            L2c:
                java.lang.Object r5 = r0.L$0
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L53
            L34:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.MutableStateFlow r5 = r5.$innerStateFlow
                com.android.systemui.kairos.BuildScopeKt$toState$1$2 r7 = new com.android.systemui.kairos.BuildScopeKt$toState$1$2
                r2 = 2
                r7.<init>(r2)
                r7.$$this$events = r6
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$0 = r6
                r0.label = r4
                java.lang.Object r5 = r5.collect(r7, r0)
                if (r5 != r1) goto L53
                return r1
            L53:
                kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.BuildScopeKt.AnonymousClass2.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // kotlinx.coroutines.flow.StateFlow, kotlinx.coroutines.flow.SharedFlow
        public List<Object> getReplayCache() {
            List replayCache = this.$innerStateFlow.getReplayCache();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(replayCache, 10));
            Iterator it = replayCache.iterator();
            while (it.hasNext()) {
                arrayList.add(((DeferredValue) it.next()).getValue());
            }
            return arrayList;
        }

        @Override // kotlinx.coroutines.flow.StateFlow
        public Object getValue() {
            return ((DeferredValue) this.$innerStateFlow.getValue()).getValue();
        }
    }

    public static final <A, B> Pair<Events, DeferredValue> applyLatestSpec(BuildScope buildScope, NameData nameData, Events events, Function1 function1) {
        NameData fullNameTag;
        String[] strArr = {"applyLatestSpecForKey"};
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
        int i = 1;
        Pair<Events, DeferredValue> pairApplyLatestSpecForKey = applyLatestSpecForKey(buildScope, fullNameTag, EventsKt.mapCheap(events, new BuildScopeKt$$ExternalSyntheticLambda10(2)), MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Unit.INSTANCE, function1)), 1);
        Events events2 = (Events) pairApplyLatestSpecForKey.component1();
        DeferredValue deferredValue = (DeferredValue) pairApplyLatestSpecForKey.component2();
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
        Events eventsMapMaybe = EventsKt.mapMaybe(events2, nameData, new BuildScopeKt$$ExternalSyntheticLambda10(3));
        BuildScopeKt$$ExternalSyntheticLambda2 buildScopeKt$$ExternalSyntheticLambda2 = new BuildScopeKt$$ExternalSyntheticLambda2(i);
        buildScopeKt$$ExternalSyntheticLambda2.f$0 = deferredValue;
        VarHandle.storeStoreFence();
        return new Pair<>(eventsMapMaybe, buildScope.deferredBuildScope(buildScopeKt$$ExternalSyntheticLambda2));
    }

    public static final <K, V> Incremental applyLatestSpecForKey(BuildScope buildScope, NameData nameData, Incremental incremental, Integer num) {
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
        DeferredValue deferredValueSampleDeferred = buildScope.sampleDeferred(incremental);
        String[] strArr2 = {"applyLatestSpecForKey"};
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
        Pair<Events, DeferredValue> pairApplyLatestSpecForKey = buildScope.applyLatestSpecForKey(eventsInitUpdates, deferredValueSampleDeferred, num, fullNameTag2);
        return buildScope.foldStateMapIncrementally((Events) pairApplyLatestSpecForKey.component1(), (DeferredValue) pairApplyLatestSpecForKey.component2(), nameData);
    }

    public static final <R> Deferred asyncEffect(BuildScope buildScope, NameData nameData, CoroutineContext coroutineContext, Function2 function2) {
        CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
        int i = 0;
        BuildScopeKt$$ExternalSyntheticLambda1 buildScopeKt$$ExternalSyntheticLambda1 = new BuildScopeKt$$ExternalSyntheticLambda1(i);
        buildScopeKt$$ExternalSyntheticLambda1.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda1.f$1 = CompletableDeferred;
        buildScopeKt$$ExternalSyntheticLambda1.f$2 = function2;
        VarHandle.storeStoreFence();
        Job jobEffect = effect(buildScope, nameData, coroutineContext, buildScopeKt$$ExternalSyntheticLambda1);
        BuildScopeKt$$ExternalSyntheticLambda2 buildScopeKt$$ExternalSyntheticLambda2 = new BuildScopeKt$$ExternalSyntheticLambda2(i);
        buildScopeKt$$ExternalSyntheticLambda2.f$0 = CompletableDeferred;
        VarHandle.storeStoreFence();
        DisposableHandle disposableHandleInvokeOnCompletion = jobEffect.invokeOnCompletion(buildScopeKt$$ExternalSyntheticLambda2);
        BuildScopeKt$$ExternalSyntheticLambda3 buildScopeKt$$ExternalSyntheticLambda3 = new BuildScopeKt$$ExternalSyntheticLambda3(i);
        buildScopeKt$$ExternalSyntheticLambda3.f$0 = disposableHandleInvokeOnCompletion;
        buildScopeKt$$ExternalSyntheticLambda3.f$1 = jobEffect;
        VarHandle.storeStoreFence();
        CompletableDeferred.invokeOnCompletion(buildScopeKt$$ExternalSyntheticLambda3);
        return CompletableDeferred;
    }

    public static final <A> Events asyncEvent(BuildScope buildScope, NameData nameData, Function2 function2) {
        Events events = buildScope.events(nameData, new AnonymousClass1(function2, buildScope, null));
        String[] strArr = {"observeNoop"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        BuildScope.observeSync$default(buildScope, nameData, events, 2);
        return events;
    }

    public static final <A> State asyncState(BuildScope buildScope, NameData nameData, A a, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"asyncEvent"};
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
        return StateScopeKt.holdState(buildScope, nameData, asyncEvent(buildScope, fullNameTag, function2), a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object awaitClose(kotlin.jvm.functions.Function0 r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof com.android.systemui.kairos.BuildScopeKt.C13531
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.kairos.BuildScopeKt$awaitClose$1 r0 = (com.android.systemui.kairos.BuildScopeKt.C13531) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.kairos.BuildScopeKt$awaitClose$1 r0 = new com.android.systemui.kairos.BuildScopeKt$awaitClose$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 == r3) goto L2c
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L2c:
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L34
            goto L44
        L34:
            r5 = move-exception
            goto L4a
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L34
            r0.label = r3     // Catch: java.lang.Throwable -> L34
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L34
            if (r5 != r1) goto L44
            return r1
        L44:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L34
            r5.<init>()     // Catch: java.lang.Throwable -> L34
            throw r5     // Catch: java.lang.Throwable -> L34
        L4a:
            r4.invoke()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.BuildScopeKt.awaitClose(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <A> Function1 buildSpec(Function1 function1) {
        return function1;
    }

    public static final <In, Out> Events coalescingEvents(BuildScope buildScope, NameData nameData, Out out, Function3 function3, Function2 function2) {
        BuildScopeKt$$ExternalSyntheticLambda2 buildScopeKt$$ExternalSyntheticLambda2 = new BuildScopeKt$$ExternalSyntheticLambda2(2);
        buildScopeKt$$ExternalSyntheticLambda2.f$0 = out;
        VarHandle.storeStoreFence();
        return buildScope.coalescingEvents(buildScopeKt$$ExternalSyntheticLambda2, function3, nameData, function2);
    }

    public static final <T> Events conflatedEvents(BuildScope buildScope, NameData nameData, Function2 function2) {
        Events eventsCoalescingEvents = coalescingEvents(buildScope, nameData, new Object(), new BuildScopeKt$$ExternalSyntheticLambda24(1), function2);
        String[] strArr = {"castFromAny"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
        }
        return EventsKt.mapCheap(eventsCoalescingEvents, nameData, new BuildScopeKt$$ExternalSyntheticLambda10(4));
    }

    public static final Job effect(BuildScope buildScope, NameData nameData, CoroutineContext coroutineContext, Function1 function1) {
        NameData fullNameTag;
        String[] strArr = {"launchScope"};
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
        BuildScopeKt$$ExternalSyntheticLambda5 buildScopeKt$$ExternalSyntheticLambda5 = new BuildScopeKt$$ExternalSyntheticLambda5(1);
        buildScopeKt$$ExternalSyntheticLambda5.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda5.f$1 = function1;
        VarHandle.storeStoreFence();
        return launchScope(buildScope, fullNameTag, coroutineContext, buildScopeKt$$ExternalSyntheticLambda5);
    }

    public static /* synthetic */ Job effect$default(BuildScope buildScope, NameTag nameTag, Function1 function1, int i) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if ((i & 2) != 0) {
            nameTag = null;
        }
        return effect(buildScope, emptyCoroutineContext, nameTag, function1);
    }

    public static final Job effectSync(BuildScope buildScope, NameData nameData, Function1 function1) {
        NameData fullNameTag;
        String[] strArr = {"launch"};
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
        BuildScopeKt$$ExternalSyntheticLambda5 buildScopeKt$$ExternalSyntheticLambda5 = new BuildScopeKt$$ExternalSyntheticLambda5(0);
        buildScopeKt$$ExternalSyntheticLambda5.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda5.f$1 = function1;
        VarHandle.storeStoreFence();
        return launchScope(buildScope, fullNameTag, EmptyCoroutineContext.INSTANCE, buildScopeKt$$ExternalSyntheticLambda5);
    }

    public static final <A, B> Events flatMapLatestBuild(BuildScope buildScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"applyLatestSpec"};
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
        String[] strArr2 = {"makeSpec"};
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
        BuildScopeKt$$ExternalSyntheticLambda6 buildScopeKt$$ExternalSyntheticLambda6 = new BuildScopeKt$$ExternalSyntheticLambda6(5);
        buildScopeKt$$ExternalSyntheticLambda6.f$0 = function2;
        VarHandle.storeStoreFence();
        return StateScopeKt.flatten(buildScope, nameData, applyLatestSpec(buildScope, fullNameTag, EventsKt.mapCheap(events, fullNameTag2, buildScopeKt$$ExternalSyntheticLambda6)));
    }

    public static final <A> State holdLatestSpec(BuildScope buildScope, NameData nameData, Events events, Function1 function1) {
        NameData fullNameTag;
        String[] strArr = {"applyLatestSpec"};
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
        Pair<Events, DeferredValue> pairApplyLatestSpec = applyLatestSpec(buildScope, fullNameTag, events, function1);
        return buildScope.holdStateDeferred((Events) pairApplyLatestSpec.component1(), (DeferredValue) pairApplyLatestSpec.component2(), nameData);
    }

    public static final <K, V> Incremental holdLatestSpecForKey(BuildScope buildScope, NameData nameData, Events events, DeferredValue deferredValue, Integer num) {
        NameData fullNameTag;
        String[] strArr = {"applyLatestSpecForKey"};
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
        Pair<Events, DeferredValue> pairApplyLatestSpecForKey = buildScope.applyLatestSpecForKey(events, deferredValue, num, fullNameTag);
        return buildScope.foldStateMapIncrementally((Events) pairApplyLatestSpecForKey.component1(), (DeferredValue) pairApplyLatestSpecForKey.component2(), nameData);
    }

    public static final <A> A invoke(BuildScope buildScope, Function1 function1) {
        return (A) function1.invoke(buildScope);
    }

    public static final Job launchEffect(BuildScope buildScope, CoroutineContext coroutineContext, NameTag nameTag, Function2 function2) {
        return launchEffect(buildScope, TaggingKt.toNameData(nameTag, "BuildScope.launchEffect"), coroutineContext, function2);
    }

    public static final Job launchScope(BuildScope buildScope, CoroutineContext coroutineContext, Function1 function1) {
        return launchScope(buildScope, TaggingKt.toNameData(TaggingKt.nameTag("BuildScope.launchScope"), "BuildScope.launchScope"), coroutineContext, function1);
    }

    public static final <A, B> Events mapAsyncLatest(BuildScope buildScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mapLatestBuild"};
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
        BuildScopeKt$$ExternalSyntheticLambda0 buildScopeKt$$ExternalSyntheticLambda0 = new BuildScopeKt$$ExternalSyntheticLambda0(0);
        buildScopeKt$$ExternalSyntheticLambda0.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda0.f$1 = function2;
        VarHandle.storeStoreFence();
        return StateScopeKt.flatten(buildScope, nameData, mapLatestBuild(buildScope, fullNameTag, events, buildScopeKt$$ExternalSyntheticLambda0));
    }

    public static final <A, B> State mapLatestBuild(BuildScope buildScope, NameData nameData, State state, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"makeSpec"};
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
        BuildScopeKt$$ExternalSyntheticLambda6 buildScopeKt$$ExternalSyntheticLambda6 = new BuildScopeKt$$ExternalSyntheticLambda6(4);
        buildScopeKt$$ExternalSyntheticLambda6.f$0 = function2;
        VarHandle.storeStoreFence();
        return applyLatestSpec(buildScope, nameData, StateKt.mapCheapUnsafe(state, fullNameTag, buildScopeKt$$ExternalSyntheticLambda6));
    }

    public static final <A, B> Pair<Events, DeferredValue> mapLatestBuildDeferred(BuildScope buildScope, NameData nameData, Events events, DeferredValue deferredValue, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"makeSpec"};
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
        int i = 1;
        BuildScopeKt$$ExternalSyntheticLambda6 buildScopeKt$$ExternalSyntheticLambda6 = new BuildScopeKt$$ExternalSyntheticLambda6(i);
        buildScopeKt$$ExternalSyntheticLambda6.f$0 = function2;
        VarHandle.storeStoreFence();
        Events eventsMapCheap = EventsKt.mapCheap(events, fullNameTag, buildScopeKt$$ExternalSyntheticLambda6);
        BuildScopeKt$$ExternalSyntheticLambda3 buildScopeKt$$ExternalSyntheticLambda3 = new BuildScopeKt$$ExternalSyntheticLambda3(i);
        buildScopeKt$$ExternalSyntheticLambda3.f$0 = function2;
        buildScopeKt$$ExternalSyntheticLambda3.f$1 = deferredValue;
        VarHandle.storeStoreFence();
        return applyLatestSpec(buildScope, nameData, eventsMapCheap, buildScopeKt$$ExternalSyntheticLambda3);
    }

    public static final <K, A, B> Pair<Events, DeferredValue> mapLatestBuildForKey(BuildScope buildScope, NameData nameData, Events events, DeferredValue deferredValue, Integer num, Function3 function3) {
        NameData fullNameTag;
        String[] strArr = {"makeSpecPatch"};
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
        BuildScopeKt$$ExternalSyntheticLambda13 buildScopeKt$$ExternalSyntheticLambda13 = new BuildScopeKt$$ExternalSyntheticLambda13(1);
        buildScopeKt$$ExternalSyntheticLambda13.f$0 = function3;
        VarHandle.storeStoreFence();
        Events map = EventsKt.map(events, fullNameTag, buildScopeKt$$ExternalSyntheticLambda13);
        BuildScopeKt$$ExternalSyntheticLambda3 buildScopeKt$$ExternalSyntheticLambda3 = new BuildScopeKt$$ExternalSyntheticLambda3(2);
        buildScopeKt$$ExternalSyntheticLambda3.f$0 = deferredValue;
        buildScopeKt$$ExternalSyntheticLambda3.f$1 = function3;
        VarHandle.storeStoreFence();
        return buildScope.applyLatestSpecForKey(map, buildScope.deferredBuildScope(buildScopeKt$$ExternalSyntheticLambda3), num, nameData);
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [T, kotlinx.coroutines.CompletableDeferred, kotlinx.coroutines.Deferred] */
    public static final <R> Deferred nextDeferred(BuildScope buildScope, NameData nameData, Events events) {
        NameData fullNameTag;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String[] strArr = {"launchScope"};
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
        BuildScopeKt$$ExternalSyntheticLambda1 buildScopeKt$$ExternalSyntheticLambda1 = new BuildScopeKt$$ExternalSyntheticLambda1(1);
        buildScopeKt$$ExternalSyntheticLambda1.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda1.f$1 = events;
        buildScopeKt$$ExternalSyntheticLambda1.f$2 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        ?? CompletableDeferred = CompletableDeferredKt.CompletableDeferred(launchScope(buildScope, fullNameTag, EmptyCoroutineContext.INSTANCE, buildScopeKt$$ExternalSyntheticLambda1));
        ref$ObjectRef.element = CompletableDeferred;
        if (CompletableDeferred == 0) {
            return null;
        }
        return CompletableDeferred;
    }

    public static final <A> DisposableHandle observe(BuildScope buildScope, NameData nameData, State state, CoroutineContext coroutineContext, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        Events now = buildScope.getNow();
        String[] strArr = {"sampleNow"};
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
        BuildScopeKt$$ExternalSyntheticLambda23 buildScopeKt$$ExternalSyntheticLambda23 = new BuildScopeKt$$ExternalSyntheticLambda23(1);
        buildScopeKt$$ExternalSyntheticLambda23.f$0 = state;
        VarHandle.storeStoreFence();
        Events map = EventsKt.map(now, fullNameTag, buildScopeKt$$ExternalSyntheticLambda23);
        String[] strArr2 = {"currentOrNew"};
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
        String[] strArr3 = {"changes"};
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
        return buildScope.observe(MergeKt.mergeWith(map, fullNameTag2, StateKt.changes(state, fullNameTag3), new BuildScopeKt$$ExternalSyntheticLambda24(0)), coroutineContext, nameData, function2);
    }

    public static final <A> DisposableHandle observeBuild(BuildScope buildScope, NameData nameData, State state, Function2 function2) {
        NameData fullNameTag;
        function2.invoke(buildScope, buildScope.sample(state));
        String[] strArr = {"changes"};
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
        return observeBuild(buildScope, nameData, StateKt.changes(state, fullNameTag), function2);
    }

    public static final <A> DisposableHandle observeLatest(BuildScope buildScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mapLatestBuild"};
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
        BuildScopeKt$$ExternalSyntheticLambda0 buildScopeKt$$ExternalSyntheticLambda0 = new BuildScopeKt$$ExternalSyntheticLambda0(2);
        buildScopeKt$$ExternalSyntheticLambda0.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda0.f$1 = function2;
        VarHandle.storeStoreFence();
        return BuildScope.observeSync$default(buildScope, nameData, mapLatestBuild(buildScope, fullNameTag, events, buildScopeKt$$ExternalSyntheticLambda0), 2);
    }

    public static final <A> DisposableHandle observeLatestBuild(BuildScope buildScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mapLatestBuild"};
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
        BuildScopeKt$$ExternalSyntheticLambda6 buildScopeKt$$ExternalSyntheticLambda6 = new BuildScopeKt$$ExternalSyntheticLambda6(2);
        buildScopeKt$$ExternalSyntheticLambda6.f$0 = function2;
        VarHandle.storeStoreFence();
        return BuildScope.observeSync$default(buildScope, nameData, mapLatestBuild(buildScope, fullNameTag, events, buildScopeKt$$ExternalSyntheticLambda6), 2);
    }

    public static final <A> DisposableHandle observeLatestSync(BuildScope buildScope, NameData nameData, State state, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mapLatestBuild"};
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
        int i = 1;
        BuildScopeKt$$ExternalSyntheticLambda0 buildScopeKt$$ExternalSyntheticLambda0 = new BuildScopeKt$$ExternalSyntheticLambda0(i);
        buildScopeKt$$ExternalSyntheticLambda0.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda0.f$1 = function2;
        VarHandle.storeStoreFence();
        return observeSync(buildScope, nameData, mapLatestBuild(buildScope, fullNameTag, state, buildScopeKt$$ExternalSyntheticLambda0), new BuildScopeKt$$ExternalSyntheticLambda10(i));
    }

    public static final <A> DisposableHandle observeSync(BuildScope buildScope, NameData nameData, State state, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        Events now = buildScope.getNow();
        String[] strArr = {"sampleNow"};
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
        BuildScopeKt$$ExternalSyntheticLambda23 buildScopeKt$$ExternalSyntheticLambda23 = new BuildScopeKt$$ExternalSyntheticLambda23(0);
        buildScopeKt$$ExternalSyntheticLambda23.f$0 = state;
        VarHandle.storeStoreFence();
        Events map = EventsKt.map(now, fullNameTag, buildScopeKt$$ExternalSyntheticLambda23);
        String[] strArr2 = {"currentOrNew"};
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
        String[] strArr3 = {"changes"};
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
        return buildScope.observeSync(MergeKt.mergeWith(map, fullNameTag2, StateKt.changes(state, fullNameTag3), new BuildScopeKt$$ExternalSyntheticLambda24(0)), nameData, function2);
    }

    public static final <A> State rebuildOn(BuildScope buildScope, NameData nameData, Events events, Function1 function1) {
        NameData fullNameTag;
        String[] strArr = {"makeSpec"};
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
        BuildScopeKt$$ExternalSyntheticLambda28 buildScopeKt$$ExternalSyntheticLambda28 = new BuildScopeKt$$ExternalSyntheticLambda28(0);
        buildScopeKt$$ExternalSyntheticLambda28.f$0 = function1;
        VarHandle.storeStoreFence();
        return holdLatestSpec(buildScope, nameData, EventsKt.mapCheap(events, fullNameTag, buildScopeKt$$ExternalSyntheticLambda28), function1);
    }

    public static final <A, B> State scanToState(BuildScope buildScope, NameData nameData, Flow flow, B b, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"events"};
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
        return StateScopeKt.holdState(buildScope, nameData, toEvents(buildScope, fullNameTag, FlowKt.scan(flow, b, new C13541(3, function2, Intrinsics.Kotlin.class, "suspendConversion0", "scanToState$suspendConversion0(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0))), b);
    }

    public static final <A> Events toEvents(BuildScope buildScope, NameData nameData, Flow flow) {
        return buildScope.events(nameData, new C13551(flow, null));
    }

    public static final <A> SharedFlow toSharedFlow(BuildScope buildScope, NameData nameData, Events events, int i) {
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(i, 1, null, 4);
        BuildScopeKt$$ExternalSyntheticLambda13 buildScopeKt$$ExternalSyntheticLambda13 = new BuildScopeKt$$ExternalSyntheticLambda13(2);
        buildScopeKt$$ExternalSyntheticLambda13.f$0 = mutableSharedFlowMutableSharedFlow$default;
        VarHandle.storeStoreFence();
        buildScope.observeSync(events, nameData, buildScopeKt$$ExternalSyntheticLambda13);
        return mutableSharedFlowMutableSharedFlow$default;
    }

    public static final <A> State toState(BuildScope buildScope, NameData nameData, StateFlow stateFlow) {
        NameData fullNameTag;
        Object value = stateFlow.getValue();
        String[] strArr = {"events"};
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
        return StateScopeKt.holdState(buildScope, nameData, buildScope.events(fullNameTag, new C13561(stateFlow, value, null)), value);
    }

    public static final <A> StateFlow toStateFlow(BuildScope buildScope, NameData nameData, State state) {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(buildScope.sampleDeferred(state));
        Events changes = StateKt.getChanges(state);
        BuildScopeKt$$ExternalSyntheticLambda13 buildScopeKt$$ExternalSyntheticLambda13 = new BuildScopeKt$$ExternalSyntheticLambda13(0);
        buildScopeKt$$ExternalSyntheticLambda13.f$0 = MutableStateFlow;
        VarHandle.storeStoreFence();
        buildScope.observeSync(changes, nameData, buildScopeKt$$ExternalSyntheticLambda13);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$innerStateFlow = MutableStateFlow;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public static final Job launchEffect(BuildScope buildScope, NameData nameData, CoroutineContext coroutineContext, Function2 function2) {
        return asyncEffect(buildScope, nameData, coroutineContext, function2);
    }

    public static final Job launchScope(BuildScope buildScope, NameData nameData, CoroutineContext coroutineContext, Function1 function1) {
        return buildScope.asyncScope(coroutineContext, nameData, function1).getSecond();
    }

    public static final <In, Out> Events coalescingEvents(BuildScope buildScope, Out out, Function3 function3, Function2 function2) {
        return coalescingEvents(buildScope, TaggingKt.toNameData(TaggingKt.nameTag("BuildScope.coalescingEvents"), "BuildScope.coalescingEvents"), out, function3, function2);
    }

    public static final <R> Deferred asyncEffect(BuildScope buildScope, CoroutineContext coroutineContext, Function2 function2) {
        return asyncEffect(buildScope, TaggingKt.toNameData(TaggingKt.nameTag("BuildScope.asyncEffect"), "BuildScope.asyncEffect"), coroutineContext, function2);
    }

    public static final <A> State asyncState(BuildScope buildScope, A a, NameTag nameTag, Function2 function2) {
        return asyncState(buildScope, TaggingKt.toNameData(nameTag, "BuildScope.asyncState"), a, function2);
    }

    public static final <A> State asyncState(BuildScope buildScope, NameTag nameTag, Function2 function2) {
        return asyncState(buildScope, new Maybe(MaybeKt.maybeOf()), nameTag, new C13521(function2, null));
    }

    public static final <A> Events asyncEvent(BuildScope buildScope, NameTag nameTag, Function2 function2) {
        return asyncEvent(buildScope, TaggingKt.toNameData(nameTag, "BuildScope.asyncEvent"), function2);
    }

    public static final <A> DisposableHandle observeBuild(BuildScope buildScope, NameData nameData, Events events, Function2 function2) {
        Events eventsMapBuild = buildScope.mapBuild(events, nameData, function2);
        String[] strArr = {"noop"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (nameData instanceof FullNameTag) {
                nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr, "-")), ((FullNameTag) nameData).getOperatorName());
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return BuildScope.observeSync$default(buildScope, nameData, eventsMapBuild, 2);
    }

    public static final Job effect(BuildScope buildScope, CoroutineContext coroutineContext, NameTag nameTag, Function1 function1) {
        return effect(buildScope, TaggingKt.toNameData(nameTag, "BuildScope.effect"), coroutineContext, function1);
    }

    public static final <A> State toState(BuildScope buildScope, NameData nameData, Flow flow, A a) {
        NameData fullNameTag;
        String[] strArr = {"events"};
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
        return StateScopeKt.holdState(buildScope, nameData, toEvents(buildScope, fullNameTag, flow), a);
    }

    public static final Job effectSync(BuildScope buildScope, NameTag nameTag, Function1 function1) {
        return effectSync(buildScope, TaggingKt.toNameData(nameTag, "BuildScope.effectSync"), function1);
    }

    public static final <A, B> Events mapLatestBuild(BuildScope buildScope, NameData nameData, Events events, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"makeSpec"};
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
        BuildScopeKt$$ExternalSyntheticLambda6 buildScopeKt$$ExternalSyntheticLambda6 = new BuildScopeKt$$ExternalSyntheticLambda6(0);
        buildScopeKt$$ExternalSyntheticLambda6.f$0 = function2;
        VarHandle.storeStoreFence();
        return applyLatestSpec(buildScope, nameData, EventsKt.mapCheap(events, fullNameTag, buildScopeKt$$ExternalSyntheticLambda6));
    }

    public static final <A> DisposableHandle observeLatestBuild(BuildScope buildScope, NameData nameData, State state, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mapLatestBuild"};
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
        return observeSync(buildScope, nameData, mapLatestBuild(buildScope, fullNameTag, state, function2), new BuildScopeKt$$ExternalSyntheticLambda10(1));
    }

    public static final <A> State rebuildOn(BuildScope buildScope, Events events, NameTag nameTag, Function1 function1) {
        return rebuildOn(buildScope, TaggingKt.toNameData(nameTag, "BuildScope.rebuildOn"), events, function1);
    }

    public static final <K, V> Incremental holdLatestSpecForKey(BuildScope buildScope, NameData nameData, Events events, Map<K, ? extends Function1> map, Integer num) {
        return holdLatestSpecForKey(buildScope, nameData, events, DeferredValueKt.deferredOf(map), num);
    }

    public static final <T> Events conflatedEvents(BuildScope buildScope, Function2 function2) {
        return conflatedEvents(buildScope, TaggingKt.toNameData(TaggingKt.nameTag("BuildScope.conflatedEvents"), "BuildScope.conflatedEvents"), function2);
    }

    public static final <A> State scanToState(BuildScope buildScope, NameData nameData, Flow flow, A a) {
        return scanToState(buildScope, nameData, flow, a, new BuildScopeKt$$ExternalSyntheticLambda10(0));
    }

    public static final <K, A, B> Pair<Events, DeferredValue> mapLatestBuildForKey(BuildScope buildScope, NameData nameData, Events events, Map<K, ? extends A> map, Integer num, Function3 function3) {
        return mapLatestBuildForKey(buildScope, nameData, events, DeferredValueKt.deferredOf(map), num, function3);
    }

    public static final <K, A, B> Events mapLatestBuildForKey(BuildScope buildScope, NameData nameData, Events events, Integer num, Function3 function3) {
        return mapLatestBuildForKey(buildScope, nameData, events, MapsKt__MapsKt.emptyMap(), num, function3).getFirst();
    }

    public static final <A, B> State flatMapLatestBuild(BuildScope buildScope, NameData nameData, State state, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"mapLatestBuild"};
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
        BuildScopeKt$$ExternalSyntheticLambda6 buildScopeKt$$ExternalSyntheticLambda6 = new BuildScopeKt$$ExternalSyntheticLambda6(3);
        buildScopeKt$$ExternalSyntheticLambda6.f$0 = function2;
        VarHandle.storeStoreFence();
        return StateKt.flatten(mapLatestBuild(buildScope, fullNameTag, state, buildScopeKt$$ExternalSyntheticLambda6), nameData);
    }

    public static final <K, A, B> Pair<Events, DeferredValue> applyLatestSpecForKey(BuildScope buildScope, NameData nameData, Events events, Map<K, ? extends Function1> map, Integer num) {
        return buildScope.applyLatestSpecForKey(events, DeferredValueKt.deferredOf(map), num, nameData);
    }

    public static final <K, V> Events applyLatestSpecForKey(BuildScope buildScope, NameData nameData, Events events, Integer num) {
        return buildScope.applyLatestSpecForKey(events, DeferredValueKt.deferredOf(MapsKt__MapsKt.emptyMap()), num, nameData).getFirst();
    }

    public static final <A> State applyLatestSpec(BuildScope buildScope, NameData nameData, State state) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"applyLatestSpec"};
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
        BuildScopeKt$$ExternalSyntheticLambda2 buildScopeKt$$ExternalSyntheticLambda2 = new BuildScopeKt$$ExternalSyntheticLambda2(3);
        buildScopeKt$$ExternalSyntheticLambda2.f$0 = state;
        VarHandle.storeStoreFence();
        Pair<Events, DeferredValue> pairApplyLatestSpec = applyLatestSpec(buildScope, fullNameTag, eventsInitChanges, buildScopeKt$$ExternalSyntheticLambda2);
        return buildScope.holdStateDeferred((Events) pairApplyLatestSpec.component1(), (DeferredValue) pairApplyLatestSpec.component2(), nameData);
    }

    public static final <A> Events applyLatestSpec(BuildScope buildScope, NameData nameData, Events events) {
        return applyLatestSpec(buildScope, nameData, events, new BuildScopeKt$$ExternalSyntheticLambda9()).getFirst();
    }
}
