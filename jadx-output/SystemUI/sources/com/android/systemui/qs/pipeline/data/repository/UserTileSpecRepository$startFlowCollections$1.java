package com.android.systemui.qs.pipeline.data.repository;

import android.database.ContentObserver;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class UserTileSpecRepository$startFlowCollections$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ StateFlow $tiles;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserTileSpecRepository this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ StateFlow $tiles;
        int label;
        final /* synthetic */ UserTileSpecRepository this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C03501 implements FlowCollector {
            public /* synthetic */ UserTileSpecRepository this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                UserTileSpecRepository userTileSpecRepository = this.this$0;
                Object objAccess$storeTiles = UserTileSpecRepository.access$storeTiles(userTileSpecRepository, userTileSpecRepository.userId, (List) obj, continuation);
                return objAccess$storeTiles == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccess$storeTiles : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserTileSpecRepository userTileSpecRepository, Continuation continuation, StateFlow stateFlow) {
            super(2, continuation);
            this.$tiles = stateFlow;
            this.this$0 = userTileSpecRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation, this.$tiles);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlow = this.$tiles;
                UserTileSpecRepository userTileSpecRepository = this.this$0;
                C03501 c03501 = new C03501();
                c03501.this$0 = userTileSpecRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlow.collect(c03501, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ StateFlow $tiles;
        int label;
        final /* synthetic */ UserTileSpecRepository this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ UserTileSpecRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UserTileSpecRepository userTileSpecRepository, Continuation continuation) {
                super(2, continuation);
                this.this$0 = userTileSpecRepository;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v1, types: [android.database.ContentObserver, com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1$2$1$observer$1, java.lang.Object] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ?? r7 = new ContentObserver() { // from class: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1$2$1$observer$1
                        {
                            super(null);
                        }

                        @Override // android.database.ContentObserver
                        public final void onChange(boolean z) {
                            producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
                        }
                    };
                    this.this$0.secureSettings.registerContentObserverForUserSync(QsSettingsValueProxy.KEY_TILES_SETTING, (ContentObserver) r7, this.this$0.userId);
                    UserTileSpecRepository userTileSpecRepository = this.this$0;
                    UserTileSpecRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0 userTileSpecRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0 = new UserTileSpecRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0();
                    userTileSpecRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0.f$0 = userTileSpecRepository;
                    userTileSpecRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0.f$1 = r7;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(r7);
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, userTileSpecRepository$startFlowCollections$1$2$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1$2$3, reason: invalid class name */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ StateFlow $tiles;
            public /* synthetic */ UserTileSpecRepository this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                List list = (List) this.$tiles.getValue();
                if (Intrinsics.areEqual((List) obj, list)) {
                    return Unit.INSTANCE;
                }
                UserTileSpecRepository userTileSpecRepository = this.this$0;
                Object objAccess$storeTiles = UserTileSpecRepository.access$storeTiles(userTileSpecRepository, userTileSpecRepository.userId, list, continuation);
                return objAccess$storeTiles == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccess$storeTiles : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserTileSpecRepository userTileSpecRepository, Continuation continuation, StateFlow stateFlow) {
            super(2, continuation);
            this.this$0 = userTileSpecRepository;
            this.$tiles = stateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation, this.$tiles);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(this.this$0, null));
                UserTileSpecRepository userTileSpecRepository = this.this$0;
                UserTileSpecRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1 userTileSpecRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1 = new UserTileSpecRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1();
                userTileSpecRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
                userTileSpecRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1.this$0 = userTileSpecRepository;
                VarHandle.storeStoreFence();
                Flow flowFlowOn = FlowKt.flowOn(userTileSpecRepository$startFlowCollections$1$2$invokeSuspend$$inlined$map$1, userTileSpecRepository.backgroundDispatcher);
                StateFlow stateFlow = this.$tiles;
                UserTileSpecRepository userTileSpecRepository2 = this.this$0;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.$tiles = stateFlow;
                anonymousClass3.this$0 = userTileSpecRepository2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowFlowOn.collect(anonymousClass3, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;
        final /* synthetic */ UserTileSpecRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UserTileSpecRepository userTileSpecRepository, Continuation continuation) {
            super(2, continuation);
            this.this$0 = userTileSpecRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0032 -> B:12:0x0035). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L13
                java.lang.Object r1 = r3.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r4)
                goto L35
            L13:
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r3)
                r3 = 0
                return r3
            L1a:
                kotlin.ResultKt.throwOnFailure(r4)
                com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r4 = r3.this$0
                kotlinx.coroutines.channels.ReceiveChannel r4 = r4.getTilesUpgradePath()
                kotlinx.coroutines.channels.ChannelIterator r4 = r4.iterator()
            L27:
                r3.L$0 = r4
                r3.label = r2
                r1 = r4
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
                java.lang.Object r4 = r1.hasNext(r3)
                if (r4 != r0) goto L35
                return r0
            L35:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L4a
                r4 = r1
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r4 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r4
                java.lang.Object r1 = r4.next()
                com.android.systemui.qs.pipeline.shared.TilesUpgradePath r1 = (com.android.systemui.qs.pipeline.shared.TilesUpgradePath) r1
                r1.hashCode()
                goto L27
            L4a:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserTileSpecRepository$startFlowCollections$1(UserTileSpecRepository userTileSpecRepository, Continuation continuation, StateFlow stateFlow) {
        super(2, continuation);
        this.$tiles = stateFlow;
        this.this$0 = userTileSpecRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserTileSpecRepository$startFlowCollections$1 userTileSpecRepository$startFlowCollections$1 = new UserTileSpecRepository$startFlowCollections$1(this.this$0, continuation, this.$tiles);
        userTileSpecRepository$startFlowCollections$1.L$0 = obj;
        return userTileSpecRepository$startFlowCollections$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserTileSpecRepository$startFlowCollections$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.this$0, null, this.$tiles), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, null, this.$tiles), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.this$0, null), 7);
        return Unit.INSTANCE;
    }
}
