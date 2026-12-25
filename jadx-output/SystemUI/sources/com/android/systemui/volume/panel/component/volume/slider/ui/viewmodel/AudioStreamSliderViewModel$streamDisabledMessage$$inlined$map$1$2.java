package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ AudioStreamSliderViewModel this$0;

    /* renamed from: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2$1, reason: invalid class name */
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
            return AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel r0 = r6.this$0
            boolean r1 = r8 instanceof com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r8
            com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2$1 r1 = (com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2$1 r1 = new com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2$1
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3a
            if (r3 != r4) goto L33
            java.lang.Object r6 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r1.L$1
            com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2$1 r6 = (com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8e
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
            r8 = r7
            com.android.systemui.statusbar.policy.domain.model.ActiveZenModes r8 = (com.android.systemui.statusbar.policy.domain.model.ActiveZenModes) r8
            com.android.systemui.statusbar.policy.domain.model.ZenModeInfo r8 = r8.getMain()
            if (r8 == 0) goto L5f
            java.lang.String r8 = r8.getName()
            if (r8 == 0) goto L5f
            android.content.Context r3 = com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel.access$getContext$p(r0)
            r5 = 2131956700(0x7f1313dc, float:1.9549963E38)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r8 = r3.getString(r5, r8)
            if (r8 != 0) goto L6a
        L5f:
            android.content.Context r8 = com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel.access$getContext$p(r0)
            r0 = 2131956701(0x7f1313dd, float:1.9549965E38)
            java.lang.String r8 = r8.getString(r0)
        L6a:
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r1.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r1.L$1 = r0
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r1.L$2 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r1.L$3 = r7
            r7 = 0
            r1.I$0 = r7
            r1.label = r4
            java.lang.Object r6 = r6.emit(r8, r1)
            if (r6 != r2) goto L8e
            return r2
        L8e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel$streamDisabledMessage$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
