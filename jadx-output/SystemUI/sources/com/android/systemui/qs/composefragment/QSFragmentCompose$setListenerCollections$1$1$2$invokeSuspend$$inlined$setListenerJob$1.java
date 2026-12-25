package com.android.systemui.qs.composefragment;

import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $dataFlow;
    final /* synthetic */ MutableStateFlow $listenerFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $$this$coroutineScope;
        final /* synthetic */ Flow $dataFlow;
        /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C03361 extends SuspendLambda implements Function2 {
            final /* synthetic */ Object $currentListener;
            final /* synthetic */ Flow $dataFlow;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C03371 implements FlowCollector {
                public /* synthetic */ Object $currentListener;
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ C03371(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            Object obj2 = this.$currentListener;
                            ((Boolean) obj).getClass();
                            ((QS.HeightListener) obj2).onQsHeightChanged();
                            break;
                        default:
                            ((QSContainerController) this.$currentListener).setCustomizerShowing(((Boolean) obj).booleanValue(), 500L);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03361(Flow flow, Object obj, Continuation continuation) {
                super(2, continuation);
                this.$dataFlow = flow;
                this.$currentListener = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03361(this.$dataFlow, this.$currentListener, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03361) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$dataFlow;
                    Object obj2 = this.$currentListener;
                    C03371 c03371 = new C03371(0);
                    c03371.$currentListener = obj2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c03371, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, CoroutineScope coroutineScope, Continuation continuation) {
            super(2, continuation);
            this.$dataFlow = flow;
            this.$$this$coroutineScope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$dataFlow, this.$$this$coroutineScope, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2 = this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (obj2 != null) {
                BuildersKt.launch$default(this.$$this$coroutineScope, null, null, new C03361(this.$dataFlow, obj2, null), 3);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1(Continuation continuation, Flow flow, MutableStateFlow mutableStateFlow) {
        super(2, continuation);
        this.$listenerFlow = mutableStateFlow;
        this.$dataFlow = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1 qSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1 = new QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1(continuation, this.$dataFlow, this.$listenerFlow);
        qSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1.L$0 = obj;
        return qSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (kotlinx.coroutines.DelayKt.awaitCancellation(r7) == r1) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L24
            if (r2 == r5) goto L20
            if (r2 == r4) goto L1a
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L1e
            goto L4e
        L1e:
            r8 = move-exception
            goto L54
        L20:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L1e
            goto L3f
        L24:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.MutableStateFlow r8 = r7.$listenerFlow     // Catch: java.lang.Throwable -> L1e
            com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1$1 r2 = new com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1$1     // Catch: java.lang.Throwable -> L1e
            kotlinx.coroutines.flow.Flow r6 = r7.$dataFlow     // Catch: java.lang.Throwable -> L1e
            r2.<init>(r6, r0, r3)     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L1e
            r7.L$0 = r6     // Catch: java.lang.Throwable -> L1e
            r7.label = r5     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.collectLatest(r8, r2, r7)     // Catch: java.lang.Throwable -> L1e
            if (r8 != r1) goto L3f
            goto L4d
        L3f:
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L1e
            r7.L$0 = r8     // Catch: java.lang.Throwable -> L1e
            r7.label = r4     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.awaitCancellation(r7)     // Catch: java.lang.Throwable -> L1e
            if (r8 != r1) goto L4e
        L4d:
            return r1
        L4e:
            kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L1e
            r8.<init>()     // Catch: java.lang.Throwable -> L1e
            throw r8     // Catch: java.lang.Throwable -> L1e
        L54:
            kotlinx.coroutines.flow.MutableStateFlow r7 = r7.$listenerFlow
            r7.setValue(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose$setListenerCollections$1$1$2$invokeSuspend$$inlined$setListenerJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
