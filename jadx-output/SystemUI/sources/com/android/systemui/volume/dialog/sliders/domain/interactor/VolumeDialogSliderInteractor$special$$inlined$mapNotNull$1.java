package com.android.systemui.volume.dialog.sliders.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ VolumeDialogSliderInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ VolumeDialogSliderInteractor this$0;

        /* renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1 r0 = (com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1 r0 = new com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L3d
                if (r2 != r4) goto L37
                java.lang.Object r6 = r0.L$4
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel r6 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel) r6
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1$2$1 r6 = (com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lb7
            L37:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r3
            L3d:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                r2 = r7
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel r2 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel) r2
                java.util.Map r2 = r2.getStreamModels()
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor r6 = r6.this$0
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType r6 = com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor.access$getSliderType$p(r6)
                int r6 = r6.getAudioStream()
                java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
                java.lang.Object r6 = r2.get(r6)
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel r6 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel) r6
                if (r6 == 0) goto L8b
                int r2 = r6.getLevel()
                int r3 = r6.getLevelMin()
                if (r2 < r3) goto L76
                int r2 = r6.getLevel()
                int r3 = r6.getLevelMax()
                if (r2 <= r3) goto L74
                goto L76
            L74:
                r3 = r6
                goto L8b
            L76:
                int r2 = r6.getLevel()
                int r3 = r6.getLevelMin()
                int r5 = r6.getLevelMax()
                int r2 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r2, r3, r5)
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel r6 = com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel.copy$default(r6, r2)
                goto L74
            L8b:
                if (r3 == 0) goto Lb7
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                r0.L$4 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r4
                java.lang.Object r6 = r8.emit(r3, r0)
                if (r6 != r1) goto Lb7
                return r1
            Lb7:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$special$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        VolumeDialogSliderInteractor volumeDialogSliderInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = volumeDialogSliderInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
