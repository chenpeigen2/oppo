package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSlidersViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ VolumeDialogSlidersViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ VolumeDialogSlidersViewModel this$0;

        /* renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel r0 = r10.this$0
                boolean r1 = r12 instanceof com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r12
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1$2$1 r1 = (com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1$2$1 r1 = new com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1$2$1
                r1.<init>(r12)
            L1a:
                java.lang.Object r12 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3b
                if (r3 != r4) goto L34
                java.lang.Object r10 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r10 = r1.L$1
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1$2$1 r10 = (com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r10
                kotlin.ResultKt.throwOnFailure(r12)
                goto Ldf
            L34:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                r10 = 0
                return r10
            L3b:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.flow.FlowCollector r10 = r10.$this_unsafeFlow
                r12 = r11
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSlidersModel r12 = (com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSlidersModel) r12
                com.android.systemui.volume.dialog.shared.VolumeDialogLogger r3 = com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel.access$getVolumeDialogLogger$p(r0)
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType r5 = r12.getSlider()
                int r5 = r5.getAudioStream()
                java.util.List r6 = r12.getFloatingSliders()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.ArrayList r7 = new java.util.ArrayList
                r8 = 10
                int r9 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r6, r8)
                r7.<init>(r9)
                java.util.Iterator r6 = r6.iterator()
            L64:
                boolean r9 = r6.hasNext()
                if (r9 == 0) goto L7c
                java.lang.Object r9 = r6.next()
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType r9 = (com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType) r9
                int r9 = r9.getAudioStream()
                java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)
                r7.add(r9)
                goto L64
            L7c:
                r3.onVolumeSlidersUpdated(r5, r7)
                com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent$Factory r3 = com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel.access$getSliderComponentFactory$p(r0)
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType r5 = r12.getSlider()
                com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent r3 = r3.create(r5)
                java.util.List r12 = r12.getFloatingSliders()
                java.lang.Iterable r12 = (java.lang.Iterable) r12
                com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent$Factory r0 = com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel.access$getSliderComponentFactory$p(r0)
                java.util.ArrayList r5 = new java.util.ArrayList
                int r6 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r12, r8)
                r5.<init>(r6)
                java.util.Iterator r12 = r12.iterator()
            La2:
                boolean r6 = r12.hasNext()
                if (r6 == 0) goto Lb6
                java.lang.Object r6 = r12.next()
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType r6 = (com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType) r6
                com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent r6 = r0.create(r6)
                r5.add(r6)
                goto La2
            Lb6:
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderUiModel r12 = new com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderUiModel
                r12.<init>(r3, r5)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r0
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$2 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$3 = r11
                r11 = 0
                r1.I$0 = r11
                r1.label = r4
                java.lang.Object r10 = r10.emit(r12, r1)
                if (r10 != r2) goto Ldf
                return r2
            Ldf:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        VolumeDialogSlidersViewModel volumeDialogSlidersViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = volumeDialogSlidersViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
