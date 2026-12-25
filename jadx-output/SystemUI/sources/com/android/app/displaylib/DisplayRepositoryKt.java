package com.android.app.displaylib;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DisplayRepositoryKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $this_pairwiseBy;
        final /* synthetic */ Function3 $transform;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00551 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;
            public /* synthetic */ Object $noVal;
            public /* synthetic */ Ref$ObjectRef $previousValue;
            public /* synthetic */ Function3 $transform;

            /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
            
                if (r8.emit(r10, r1) != r2) goto L25;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                /*
                    r8 = this;
                    kotlin.jvm.internal.Ref$ObjectRef r0 = r8.$previousValue
                    boolean r1 = r10 instanceof com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1
                    if (r1 == 0) goto L15
                    r1 = r10
                    com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1 r1 = (com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L15
                    int r2 = r2 - r3
                    r1.label = r2
                    goto L1a
                L15:
                    com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1 r1 = new com.android.app.displaylib.DisplayRepositoryKt$pairwiseBy$1$1$emit$1
                    r1.<init>(r8, r10)
                L1a:
                    java.lang.Object r10 = r1.result
                    java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r3 = r1.label
                    r4 = 0
                    r5 = 2
                    r6 = 1
                    if (r3 == 0) goto L42
                    if (r3 == r6) goto L38
                    if (r3 != r5) goto L32
                    java.lang.Object r8 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r10)
                    r9 = r8
                    goto L72
                L32:
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                    return r4
                L38:
                    java.lang.Object r8 = r1.L$1
                    kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                    java.lang.Object r9 = r1.L$0
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L65
                L42:
                    kotlin.ResultKt.throwOnFailure(r10)
                    T r10 = r0.element
                    java.lang.Object r3 = r8.$noVal
                    boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r3)
                    if (r10 != 0) goto L72
                    kotlinx.coroutines.flow.FlowCollector r10 = r8.$$this$flow
                    kotlin.jvm.functions.Function3 r8 = r8.$transform
                    T r3 = r0.element
                    r1.L$0 = r9
                    r1.L$1 = r10
                    r1.label = r6
                    java.lang.Object r8 = r8.invoke(r3, r9, r1)
                    if (r8 != r2) goto L62
                    goto L71
                L62:
                    r7 = r10
                    r10 = r8
                    r8 = r7
                L65:
                    r1.L$0 = r9
                    r1.L$1 = r4
                    r1.label = r5
                    java.lang.Object r8 = r8.emit(r10, r1)
                    if (r8 != r2) goto L72
                L71:
                    return r2
                L72:
                    r0.element = r9
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplayRepositoryKt.AnonymousClass1.C00551.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_pairwiseBy = flow;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_pairwiseBy, this.$transform, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ?? obj2 = new Object();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = obj2;
                Flow flow = this.$this_pairwiseBy;
                Function3 function3 = this.$transform;
                C00551 c00551 = new C00551();
                c00551.$previousValue = ref$ObjectRef;
                c00551.$noVal = obj2;
                c00551.$$this$flow = flowCollector;
                c00551.$transform = function3;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                this.L$2 = SpillingKt.nullOutSpilledVariable(ref$ObjectRef);
                this.label = 1;
                if (flow.collect(c00551, this) == coroutine_suspended) {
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

    public static final <T, R> Flow pairwiseBy(Flow flow, Function3 function3) {
        return FlowKt.flow(new AnonymousClass1(flow, function3, null));
    }
}
