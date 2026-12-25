package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SensorActivityViewModel$special$$inlined$map$2 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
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
                boolean r0 = r6 instanceof com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2$2$1 r0 = (com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2$2$1 r0 = new com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2$2$1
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
                com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2$2$1 r4 = (com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L6f
            L31:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L38:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
                r6 = r5
                java.util.List r6 = (java.util.List) r6
                java.util.Collection r6 = (java.util.Collection) r6
                boolean r6 = r6.isEmpty()
                r6 = r6 ^ r3
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$2 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r0.L$3 = r5
                r5 = 0
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r4 = r4.emit(r6, r0)
                if (r4 != r1) goto L6f
                return r1
            L6f:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ SensorActivityViewModel$special$$inlined$map$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$2 = (SensorActivityViewModel$special$$inlined$map$2) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = sensorActivityViewModel$special$$inlined$map$2.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$22 = (SensorActivityViewModel$special$$inlined$map$2) this.$this_unsafeTransform$inlined;
                SensorActivityViewModel$special$$inlined$map$3$2 sensorActivityViewModel$special$$inlined$map$3$2 = new SensorActivityViewModel$special$$inlined$map$3$2();
                sensorActivityViewModel$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = sensorActivityViewModel$special$$inlined$map$22.collect(sensorActivityViewModel$special$$inlined$map$3$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$23 = (SensorActivityViewModel$special$$inlined$map$2) this.$this_unsafeTransform$inlined;
                SensorActivityViewModel$special$$inlined$map$4$2 sensorActivityViewModel$special$$inlined$map$4$2 = new SensorActivityViewModel$special$$inlined$map$4$2();
                sensorActivityViewModel$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = sensorActivityViewModel$special$$inlined$map$23.collect(sensorActivityViewModel$special$$inlined$map$4$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$24 = (SensorActivityViewModel$special$$inlined$map$2) this.$this_unsafeTransform$inlined;
                SensorActivityViewModel$special$$inlined$map$5$2 sensorActivityViewModel$special$$inlined$map$5$2 = new SensorActivityViewModel$special$$inlined$map$5$2();
                sensorActivityViewModel$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = sensorActivityViewModel$special$$inlined$map$24.collect(sensorActivityViewModel$special$$inlined$map$5$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$25 = (SensorActivityViewModel$special$$inlined$map$2) this.$this_unsafeTransform$inlined;
                SensorActivityViewModel$special$$inlined$map$6$2 sensorActivityViewModel$special$$inlined$map$6$2 = new SensorActivityViewModel$special$$inlined$map$6$2();
                sensorActivityViewModel$special$$inlined$map$6$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = sensorActivityViewModel$special$$inlined$map$25.collect(sensorActivityViewModel$special$$inlined$map$6$2, continuation);
                if (objCollect5 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                SensorActivityViewModel$special$$inlined$map$1$2 sensorActivityViewModel$special$$inlined$map$1$2 = new SensorActivityViewModel$special$$inlined$map$1$2();
                sensorActivityViewModel$special$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = stateFlow.collect(sensorActivityViewModel$special$$inlined$map$1$2, continuation);
                if (objCollect6 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
