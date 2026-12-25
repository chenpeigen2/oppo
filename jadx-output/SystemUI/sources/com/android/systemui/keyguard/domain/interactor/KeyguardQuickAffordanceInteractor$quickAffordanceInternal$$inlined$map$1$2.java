package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ String $overrideAffordanceId$inlined;
    public /* synthetic */ KeyguardQuickAffordancePosition $position$inlined;
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ KeyguardQuickAffordanceInteractor this$0;

    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1, reason: invalid class name */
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
            return KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.this.emit(null, this);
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
            boolean r0 = r8 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r0.L$1
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1 r6 = (com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L9f
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
            r2 = r7
            java.util.Map r2 = (java.util.Map) r2
            java.lang.String r5 = r6.$overrideAffordanceId$inlined
            if (r5 == 0) goto L66
            java.lang.String r3 = "none"
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L52
            java.util.List r3 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            goto L66
        L52:
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor r3 = r6.this$0
            dagger.Lazy r3 = com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor.access$getRepository$p(r3)
            java.lang.Object r3 = r3.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r3 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r3
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig r3 = r3.getConfig(r5)
            java.util.List r3 = kotlin.collections.CollectionsKt__CollectionsKt.listOfNotNull(r3)
        L66:
            if (r3 != 0) goto L7b
            com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition r6 = r6.$position$inlined
            java.lang.String r6 = r6.toSlotId()
            java.lang.Object r6 = r2.get(r6)
            r3 = r6
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L7b
            java.util.List r3 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        L7b:
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$3 = r6
            r6 = 0
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r6 = r8.emit(r3, r0)
            if (r6 != r1) goto L9f
            return r1
        L9f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
