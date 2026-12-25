package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ KeyguardRootViewModel this$0;

    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2$1, reason: invalid class name */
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
            return KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2.this.emit(null, this);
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
            com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel r0 = r6.this$0
            boolean r1 = r8 instanceof com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r8
            com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2$1 r1 = (com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2$1 r1 = new com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2$1
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3b
            if (r3 != r4) goto L34
            java.lang.Object r6 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r1.L$1
            com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2$1 r6 = (com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lac
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
            r8 = r7
            com.android.systemui.util.kotlin.WithPrev r8 = (com.android.systemui.util.kotlin.WithPrev) r8
            java.lang.Object r3 = r8.previousValue
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            java.lang.Object r8 = r8.newValue
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r5 = 0
            if (r3 != 0) goto L54
        L52:
            r0 = r5
            goto L80
        L54:
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryBypassInteractor r3 = com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel.access$getDeviceEntryBypassInteractor$p(r0)
            kotlinx.coroutines.flow.StateFlow r3 = r3.isBypassEnabled()
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L6a
        L68:
            r0 = r4
            goto L80
        L6a:
            com.android.systemui.statusbar.phone.DozeParameters r3 = com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel.access$getDozeParameters$p(r0)
            boolean r3 = r3.getAlwaysOn()
            if (r3 != 0) goto L75
            goto L52
        L75:
            com.android.systemui.statusbar.phone.DozeParameters r0 = com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel.access$getDozeParameters$p(r0)
            boolean r0 = r0.getDisplayNeedsBlanking()
            if (r0 == 0) goto L68
            goto L52
        L80:
            com.android.systemui.util.ui.AnimatableEvent r3 = new com.android.systemui.util.ui.AnimatableEvent
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            r3.<init>(r8, r0)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r1.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r1.L$1 = r8
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r1.L$2 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r1.L$3 = r7
            r1.I$0 = r5
            r1.label = r4
            java.lang.Object r6 = r6.emit(r3, r1)
            if (r6 != r2) goto Lac
            return r2
        Lac:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
