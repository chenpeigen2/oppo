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
public final class VolumeDialogSlidersInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ VolumeDialogSlidersInteractor$special$$inlined$map$2 $this_unsafeTransform$inlined;
    public /* synthetic */ VolumeDialogSlidersInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ VolumeDialogSlidersInteractor this$0;

        /* renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor r0 = r8.this$0
                boolean r1 = r10 instanceof com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r10
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1$2$1 r1 = (com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1$2$1 r1 = new com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1$2$1
                r1.<init>(r10)
            L1a:
                java.lang.Object r10 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3b
                if (r3 != r4) goto L34
                java.lang.Object r8 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r1.L$1
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1$2$1 r8 = (com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lec
            L34:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                r8 = 0
                return r8
            L3b:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
                r10 = r9
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel r10 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel) r10
                java.util.Map r3 = r10.getStreamModels()
                java.util.Collection r3 = r3.values()
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.Iterator r3 = r3.iterator()
            L56:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto L6d
                java.lang.Object r6 = r3.next()
                r7 = r6
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel r7 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel) r7
                boolean r7 = com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor.access$shouldShowSliders(r0, r10, r7)
                if (r7 == 0) goto L56
                r5.add(r6)
                goto L56
            L6d:
                com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter r10 = com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor.access$getStreamsSorter$p(r0)
                java.util.List r10 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r5, r10)
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.ArrayList r0 = new java.util.ArrayList
                r3 = 10
                int r3 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r10, r3)
                r0.<init>(r3)
                java.util.Iterator r10 = r10.iterator()
            L86:
                boolean r3 = r10.hasNext()
                if (r3 == 0) goto Lc3
                java.lang.Object r3 = r10.next()
                com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel r3 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel) r3
                int r5 = r3.getStream()
                r6 = 99
                if (r5 != r6) goto La4
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType$AudioSharingStream r5 = new com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType$AudioSharingStream
                int r3 = r3.getStream()
                r5.<init>(r3)
                goto Lbf
            La4:
                int r5 = r3.getStream()
                r6 = 100
                if (r5 < r6) goto Lb6
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType$RemoteMediaStream r5 = new com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType$RemoteMediaStream
                int r3 = r3.getStream()
                r5.<init>(r3)
                goto Lbf
            Lb6:
                com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType$Stream r5 = new com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType$Stream
                int r3 = r3.getStream()
                r5.<init>(r3)
            Lbf:
                r0.add(r5)
                goto L86
            Lc3:
                java.util.LinkedHashSet r10 = new java.util.LinkedHashSet
                r10.<init>(r0)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r0
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$3 = r9
                r9 = 0
                r1.I$0 = r9
                r1.label = r4
                java.lang.Object r8 = r8.emit(r10, r1)
                if (r8 != r2) goto Lec
                return r2
            Lec:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        VolumeDialogSlidersInteractor$special$$inlined$map$2 volumeDialogSlidersInteractor$special$$inlined$map$2 = this.$this_unsafeTransform$inlined;
        VolumeDialogSlidersInteractor volumeDialogSlidersInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = volumeDialogSlidersInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = volumeDialogSlidersInteractor$special$$inlined$map$2.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
