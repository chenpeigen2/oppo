package com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CastToOtherDeviceChipViewModel$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ CastToOtherDeviceChipViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ CastToOtherDeviceChipViewModel this$0;

        /* renamed from: com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel r0 = r7.this$0
                boolean r1 = r9 instanceof com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r9
                com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1$2$1 r1 = (com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1$2$1 r1 = new com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1$2$1
                r1.<init>(r9)
            L1a:
                java.lang.Object r9 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                r5 = 0
                if (r3 == 0) goto L3b
                if (r3 != r4) goto L35
                java.lang.Object r7 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r1.L$1
                com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1$2$1 r7 = (com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto Laf
            L35:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r5
            L3b:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel r9 = (com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel) r9
                boolean r3 = r9 instanceof com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel.NotProjecting
                r6 = 3
                if (r3 == 0) goto L4e
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive r9 = new com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive
                r9.<init>(r6)
                goto L8b
            L4e:
                boolean r3 = r9 instanceof com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel.Projecting
                if (r3 == 0) goto Lb2
                com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel$Projecting r9 = (com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel.Projecting) r9
                com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel$Receiver r3 = r9.getReceiver()
                int r3 = r3.ordinal()
                if (r3 == 0) goto L86
                if (r3 != r4) goto L82
                com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel$ContentType r3 = r9.getContentType()
                int r3 = r3.ordinal()
                if (r3 == 0) goto L7d
                if (r3 != r4) goto L79
                com.android.systemui.mediaprojection.data.model.MediaProjectionState$Projecting r9 = r9.getProjectionState()
                java.lang.String r9 = r9.getHostPackage()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r9 = com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel.access$createIconOnlyCastChip(r0, r9, r5)
                goto L8b
            L79:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r5
            L7d:
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r9 = com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel.access$createCastScreenToOtherDeviceChip(r0, r9)
                goto L8b
            L82:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r5
            L86:
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive r9 = new com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Inactive
                r9.<init>(r6)
            L8b:
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r0
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$3 = r8
                r8 = 0
                r1.I$0 = r8
                r1.label = r4
                java.lang.Object r7 = r7.emit(r9, r1)
                if (r7 != r2) goto Laf
                return r2
            Laf:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            Lb2:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ CastToOtherDeviceChipViewModel$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = this.$this_unsafeTransform$inlined;
                CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = castToOtherDeviceChipViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow2 = this.$this_unsafeTransform$inlined;
                CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel2 = this.this$0;
                CastToOtherDeviceChipViewModel$special$$inlined$map$2$2 castToOtherDeviceChipViewModel$special$$inlined$map$2$2 = new CastToOtherDeviceChipViewModel$special$$inlined$map$2$2();
                castToOtherDeviceChipViewModel$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                castToOtherDeviceChipViewModel$special$$inlined$map$2$2.this$0 = castToOtherDeviceChipViewModel2;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow2.collect(castToOtherDeviceChipViewModel$special$$inlined$map$2$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
