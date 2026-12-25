package com.android.systemui.communal.domain.interactor;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ CommunalSettingsInteractor $communalSettingsInteractor$inlined;
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2$1, reason: invalid class name */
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
            return CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2.this.emit(null, this);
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
            boolean r0 = r10 instanceof com.android.systemui.communal.domain.interactor.CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.communal.domain.interactor.CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2$1 r0 = (com.android.systemui.communal.domain.interactor.CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2$1 r0 = new com.android.systemui.communal.domain.interactor.CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L32
            java.lang.Object r8 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
            java.lang.Object r8 = r0.L$1
            com.android.systemui.communal.domain.interactor.CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2$1 r8 = (com.android.systemui.communal.domain.interactor.CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2.AnonymousClass1) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto La0
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L39:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
            r2 = r9
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r4 = r2.component1()
            com.android.systemui.keyguard.shared.model.TransitionStep r4 = (com.android.systemui.keyguard.shared.model.TransitionStep) r4
            java.lang.Object r2 = r2.component2()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            com.android.systemui.keyguard.shared.model.KeyguardState r5 = r4.getFrom()
            com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.GLANCEABLE_HUB
            r7 = 0
            if (r5 != r6) goto L5c
            r5 = r3
            goto L5d
        L5c:
            r5 = r7
        L5d:
            com.android.systemui.keyguard.shared.model.KeyguardState r4 = r4.getFrom()
            com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.DREAMING
            if (r4 != r6) goto L6f
            com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor r8 = r8.$communalSettingsInteractor$inlined
            boolean r8 = r8.isV2FlagEnabled()
            if (r8 != 0) goto L6f
            r8 = r3
            goto L70
        L6f:
            r8 = r7
        L70:
            if (r2 == 0) goto L78
            if (r5 != 0) goto L76
            if (r8 == 0) goto L78
        L76:
            r8 = r3
            goto L79
        L78:
            r8 = r7
        L79:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r2
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$2 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$3 = r9
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r8 = r10.emit(r8, r0)
            if (r8 != r1) goto La0
            return r1
        La0:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalInteractor$showCommunalFromOccluded_delegate$lambda$3$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
