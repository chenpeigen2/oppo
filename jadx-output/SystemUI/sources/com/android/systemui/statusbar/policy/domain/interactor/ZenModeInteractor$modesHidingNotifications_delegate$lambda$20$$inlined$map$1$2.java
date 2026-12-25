package com.android.systemui.statusbar.policy.domain.interactor;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ ZenModeInteractor this$0;

    /* renamed from: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2$1, reason: invalid class name */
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
            return ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2.this.emit(null, this);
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
            boolean r0 = r9 instanceof com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r7 = r0.L$1
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2$1 r7 = (com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2.AnonymousClass1) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L93
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
            r9 = r8
            java.util.List r9 = (java.util.List) r9
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
        L4b:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L6f
            java.lang.Object r4 = r9.next()
            r5 = r4
            com.android.settingslib.notification.modes.ZenMode r5 = (com.android.settingslib.notification.modes.ZenMode) r5
            boolean r6 = r5.isActive()
            if (r6 == 0) goto L4b
            android.service.notification.ZenPolicy r5 = com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor.policyOrNull(r5)
            if (r5 == 0) goto L4b
            r6 = 6
            boolean r5 = r5.isVisualEffectAllowed(r6, r3)
            if (r5 != 0) goto L4b
            r2.add(r4)
            goto L4b
        L6f:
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
            r0.label = r3
            java.lang.Object r7 = r7.emit(r2, r0)
            if (r7 != r1) goto L93
            return r1
        L93:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
