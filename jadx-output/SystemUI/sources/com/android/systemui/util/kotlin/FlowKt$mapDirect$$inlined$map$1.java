package com.android.systemui.util.kotlin;

import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FlowKt$mapDirect$$inlined$map$1 implements Flow {
    public /* synthetic */ Function $callee$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Function1 $callee$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1$2$1 r0 = (com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1$2$1 r0 = new com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1$2$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r0.L$1
                com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1$2$1 r4 = (com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L67
            L31:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L38:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
                kotlin.jvm.functions.Function1 r4 = r4.$callee$inlined
                java.lang.Object r4 = r4.invoke(r5)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$2 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$3 = r5
                r5 = 0
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r4 = r6.emit(r4, r0)
                if (r4 != r1) goto L67
                return r1
            L67:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt$mapDirect$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ FlowKt$mapDirect$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = (Flow) this.$this_unsafeTransform$inlined;
                Function1 function1 = (Function1) this.$callee$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$callee$inlined = function1;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow[] flowArr = (Flow[]) this.$this_unsafeTransform$inlined;
                FlowKt$combine$$inlined$combine$1$2 flowKt$combine$$inlined$combine$1$2 = new FlowKt$combine$$inlined$combine$1$2(0);
                flowKt$combine$$inlined$combine$1$2.$flows = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, flowKt$combine$$inlined$combine$1$2, new FlowKt$combine$$inlined$combine$1$3(null, (Function7) this.$callee$inlined), continuation);
                if (objCombineInternal != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Flow[] flowArr2 = (Flow[]) this.$this_unsafeTransform$inlined;
                FlowKt$combine$$inlined$combine$1$2 flowKt$combine$$inlined$combine$1$22 = new FlowKt$combine$$inlined$combine$1$2(1);
                flowKt$combine$$inlined$combine$1$22.$flows = flowArr2;
                VarHandle.storeStoreFence();
                Object objCombineInternal2 = CombineKt.combineInternal(flowCollector, flowArr2, flowKt$combine$$inlined$combine$1$22, new FlowKt$combine$$inlined$combine$2$3(null, (Function8) this.$callee$inlined), continuation);
                if (objCombineInternal2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                Flow[] flowArr3 = (Flow[]) this.$this_unsafeTransform$inlined;
                FlowKt$combine$$inlined$combine$1$2 flowKt$combine$$inlined$combine$1$23 = new FlowKt$combine$$inlined$combine$1$2(2);
                flowKt$combine$$inlined$combine$1$23.$flows = flowArr3;
                VarHandle.storeStoreFence();
                Object objCombineInternal3 = CombineKt.combineInternal(flowCollector, flowArr3, flowKt$combine$$inlined$combine$1$23, new FlowKt$combine$$inlined$combine$3$3(null, (Function9) this.$callee$inlined), continuation);
                if (objCombineInternal3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                Flow[] flowArr4 = (Flow[]) this.$this_unsafeTransform$inlined;
                FlowKt$combine$$inlined$combine$1$2 flowKt$combine$$inlined$combine$1$24 = new FlowKt$combine$$inlined$combine$1$2(3);
                flowKt$combine$$inlined$combine$1$24.$flows = flowArr4;
                VarHandle.storeStoreFence();
                Object objCombineInternal4 = CombineKt.combineInternal(flowCollector, flowArr4, flowKt$combine$$inlined$combine$1$24, new FlowKt$combine$$inlined$combine$4$3(null, (Function10) this.$callee$inlined), continuation);
                if (objCombineInternal4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow[] flowArr5 = (Flow[]) this.$this_unsafeTransform$inlined;
                FlowKt$combine$$inlined$combine$1$2 flowKt$combine$$inlined$combine$1$25 = new FlowKt$combine$$inlined$combine$1$2(4);
                flowKt$combine$$inlined$combine$1$25.$flows = flowArr5;
                VarHandle.storeStoreFence();
                Object objCombineInternal5 = CombineKt.combineInternal(flowCollector, flowArr5, flowKt$combine$$inlined$combine$1$25, new FlowKt$combine$$inlined$combine$5$3(null, (Function11) this.$callee$inlined), continuation);
                if (objCombineInternal5 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
