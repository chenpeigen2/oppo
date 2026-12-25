package com.android.systemui.volume.dialog.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ VolumeDialogVisibilityInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ VolumeDialogVisibilityInteractor this$0;

        /* renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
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
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1 r0 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1 r0 = new com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 0
                if (r2 == 0) goto L66
                r8 = 1
                if (r2 == r8) goto L3c
                if (r2 != r3) goto L36
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1 r8 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lcb
            L36:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r4
            L3c:
                int r8 = r0.I$0
                java.lang.Object r9 = r0.L$6
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel r9 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel) r9
                java.lang.Object r2 = r0.L$5
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel r2 = (com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel) r2
                java.lang.Object r2 = r0.L$4
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r5 = r0.L$2
                java.lang.Object r6 = r0.L$1
                com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1$2$1 r6 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r6
                java.lang.Object r7 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L63
                r9 = r4
                goto L9c
            L63:
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Visible r9 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Visible) r9
                goto L9c
            L66:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r2 = r8.$this_unsafeFlow
                r8 = r9
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel r8 = (com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel) r8
                boolean r10 = r8 instanceof com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.DismissRequested
                if (r10 == 0) goto L7e
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Dismissed r10 = new com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Dismissed
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$DismissRequested r8 = (com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.DismissRequested) r8
                int r8 = r8.getReason()
                r10.<init>(r8)
                goto L97
            L7e:
                boolean r10 = r8 instanceof com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.ShowRequested
                if (r10 == 0) goto L96
                com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Visible r10 = new com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel$Visible
                com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$ShowRequested r8 = (com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.ShowRequested) r8
                int r5 = r8.getReason()
                boolean r6 = r8.getKeyguardLocked()
                int r8 = r8.getLockTaskModeState()
                r10.<init>(r5, r8, r6)
                goto L97
            L96:
                r10 = r4
            L97:
                r8 = 0
                r5 = r9
                r7 = r5
                r9 = r10
                r6 = r0
            L9c:
                if (r9 == 0) goto Lcb
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$1 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r0.L$3 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$4 = r10
                r0.L$5 = r4
                r0.L$6 = r4
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r8 = r2.emit(r9, r0)
                if (r8 != r1) goto Lcb
                return r1
            Lcb:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = volumeDialogVisibilityInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
