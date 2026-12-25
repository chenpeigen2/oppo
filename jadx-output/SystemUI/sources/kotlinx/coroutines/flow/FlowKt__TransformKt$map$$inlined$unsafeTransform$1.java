package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FlowKt__TransformKt$map$$inlined$unsafeTransform$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Function2 $transform$inlined$1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ Function2 $transform$inlined;

        /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
        /* loaded from: classes8.dex */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x00a8, code lost:
        
            if (r9.emit(r10, r0) == r1) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L52
                if (r2 == r5) goto L3c
                if (r2 != r4) goto L36
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lab
            L36:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r3
            L3c:
                int r8 = r0.I$0
                java.lang.Object r9 = r0.L$4
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r5 = r0.L$2
                java.lang.Object r6 = r0.L$1
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                java.lang.Object r7 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r10)
                goto L86
            L52:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                kotlin.jvm.functions.Function2 r8 = r8.$transform$inlined
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$2 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$3 = r2
                r0.L$4 = r10
                r2 = 0
                r0.I$0 = r2
                r0.label = r5
                java.lang.Object r8 = r8.invoke(r9, r0)
                if (r8 != r1) goto L7f
                goto Laa
            L7f:
                r5 = r9
                r7 = r5
                r9 = r10
                r6 = r0
                r10 = r8
                r8 = r2
                r2 = r9
            L86:
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r7
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$1 = r6
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$2 = r5
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r0.L$3 = r2
                r0.L$4 = r3
                r0.I$0 = r8
                r0.label = r4
                java.lang.Object r8 = r9.emit(r10, r0)
                if (r8 != r1) goto Lab
            Laa:
                return r1
            Lab:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ FlowKt__TransformKt$map$$inlined$unsafeTransform$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                Function2 function2 = this.$transform$inlined$1;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$transform$inlined = function2;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                Function2 function22 = this.$transform$inlined$1;
                FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2 flowKt__TransformKt$filter$$inlined$unsafeTransform$1$2 = new FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2();
                flowKt__TransformKt$filter$$inlined$unsafeTransform$1$2.$this_unsafeFlow = flowCollector;
                flowKt__TransformKt$filter$$inlined$unsafeTransform$1$2.$predicate$inlined = function22;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(flowKt__TransformKt$filter$$inlined$unsafeTransform$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Flow flow3 = this.$this_unsafeTransform$inlined;
                Function2 function23 = this.$transform$inlined$1;
                FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2 flowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2 = new FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2();
                flowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2.$this_unsafeFlow = flowCollector;
                flowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2.$predicate$inlined = function23;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow3.collect(flowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                Flow flow4 = this.$this_unsafeTransform$inlined;
                Function2 function24 = this.$transform$inlined$1;
                FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2 flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2 = new FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2();
                flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2.$this_unsafeFlow = flowCollector;
                flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2.$transform$inlined = function24;
                VarHandle.storeStoreFence();
                Object objCollect4 = flow4.collect(flowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow5 = this.$this_unsafeTransform$inlined;
                Function2 function25 = this.$transform$inlined$1;
                FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2 = new FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2();
                flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2.$this_unsafeFlow = flowCollector;
                flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2.$action$inlined = function25;
                VarHandle.storeStoreFence();
                Object objCollect5 = flow5.collect(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2, continuation);
                if (objCollect5 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
