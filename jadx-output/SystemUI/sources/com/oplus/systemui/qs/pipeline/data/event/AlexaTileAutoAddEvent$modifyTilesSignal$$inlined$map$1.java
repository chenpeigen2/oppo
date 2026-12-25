package com.oplus.systemui.qs.pipeline.data.event;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1$2$1 r0 = (com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1$2$1 r0 = new com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 != r4) goto L32
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1$2$1 r7 = (com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L84
            L32:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r3
            L38:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                java.util.Set r9 = (java.util.Set) r9
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.Iterator r9 = r9.iterator()
            L46:
                boolean r2 = r9.hasNext()
                if (r2 == 0) goto L60
                java.lang.Object r2 = r9.next()
                r5 = r2
                android.content.ComponentName r5 = (android.content.ComponentName) r5
                java.lang.String r5 = r5.getPackageName()
                java.lang.String r6 = "com.amazon.dee.app"
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
                if (r5 == 0) goto L46
                r3 = r2
            L60:
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$0 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r9
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$3 = r8
                r8 = 0
                r0.I$0 = r8
                r0.label = r4
                java.lang.Object r7 = r7.emit(r3, r0)
                if (r7 != r1) goto L84
                return r1
            L84:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.pipeline.data.event.AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1 alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1 = (AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1 alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$12 = (AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$1) this.$this_unsafeTransform$inlined;
                AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$2$2 alexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$2$2 = new AlexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$2$2();
                alexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = alexaTileAutoAddEvent$modifyTilesSignal$$inlined$filter$12.collect(alexaTileAutoAddEvent$modifyTilesSignal$$inlined$map$2$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
