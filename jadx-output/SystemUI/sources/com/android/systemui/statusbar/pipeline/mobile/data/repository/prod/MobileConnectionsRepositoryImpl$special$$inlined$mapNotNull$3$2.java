package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ MobileConnectionsRepositoryImpl this$0;

    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2$1, reason: invalid class name */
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
            return MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2.this.emit(null, this);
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
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl r0 = r7.this$0
            boolean r1 = r9 instanceof com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r9
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2$1 r1 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2$1 r1 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2$1
            r1.<init>(r9)
        L1a:
            java.lang.Object r9 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L3f
            if (r3 != r4) goto L39
            java.lang.Object r7 = r1.L$4
            kotlin.Unit r7 = (kotlin.Unit) r7
            java.lang.Object r7 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r7 = r1.L$1
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2$1 r7 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2.AnonymousClass1) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lb2
        L39:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r5
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
            r9 = r8
            com.android.systemui.util.kotlin.WithPrev r9 = (com.android.systemui.util.kotlin.WithPrev) r9
            java.lang.Object r3 = r9.previousValue
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Object r9 = r9.newValue
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r3 == 0) goto L86
            if (r9 != 0) goto L54
            goto L86
        L54:
            android.telephony.SubscriptionManager r6 = com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.access$getSubscriptionManager$p(r0)
            int r3 = r3.intValue()
            android.telephony.SubscriptionInfo r3 = r6.getActiveSubscriptionInfo(r3)
            if (r3 == 0) goto L67
            android.os.ParcelUuid r3 = r3.getGroupUuid()
            goto L68
        L67:
            r3 = r5
        L68:
            android.telephony.SubscriptionManager r0 = com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.access$getSubscriptionManager$p(r0)
            int r9 = r9.intValue()
            android.telephony.SubscriptionInfo r9 = r0.getActiveSubscriptionInfo(r9)
            if (r9 == 0) goto L7b
            android.os.ParcelUuid r9 = r9.getGroupUuid()
            goto L7c
        L7b:
            r9 = r5
        L7c:
            if (r3 == 0) goto L86
            boolean r9 = r3.equals(r9)
            if (r9 == 0) goto L86
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L86:
            if (r5 == 0) goto Lb2
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r1.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r1.L$1 = r9
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r1.L$2 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r1.L$3 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r1.L$4 = r8
            r8 = 0
            r1.I$0 = r8
            r1.label = r4
            java.lang.Object r7 = r7.emit(r5, r1)
            if (r7 != r2) goto Lb2
            return r2
        Lb2:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$special$$inlined$mapNotNull$3$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
