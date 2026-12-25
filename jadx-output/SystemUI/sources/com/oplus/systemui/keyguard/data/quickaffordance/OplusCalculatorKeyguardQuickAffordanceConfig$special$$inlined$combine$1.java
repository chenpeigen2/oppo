package com.oplus.systemui.keyguard.data.quickaffordance;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1 implements Flow {
    public /* synthetic */ Flow[] $flows$inlined;
    public /* synthetic */ OplusCalculatorKeyguardQuickAffordanceConfig this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flows;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new String[this.$flows.length];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OplusCalculatorKeyguardQuickAffordanceConfig this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, OplusCalculatorKeyguardQuickAffordanceConfig oplusCalculatorKeyguardQuickAffordanceConfig) {
            super(3, continuation);
            this.this$0 = oplusCalculatorKeyguardQuickAffordanceConfig;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3((Continuation) obj3, this.this$0);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0085 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = r7.L$1
                java.lang.Object[] r1 = (java.lang.Object[]) r1
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r7.label
                r4 = 1
                if (r3 == 0) goto L1e
                if (r3 != r4) goto L17
                kotlin.ResultKt.throwOnFailure(r8)
                goto L86
            L17:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L1e:
                kotlin.ResultKt.throwOnFailure(r8)
                r8 = r1
                java.lang.String[] r8 = (java.lang.String[]) r8
                com.oplus.systemui.keyguard.data.quickaffordance.OplusCalculatorKeyguardQuickAffordanceConfig r8 = r7.this$0
                boolean r8 = r8.isStartButtonShow()
                if (r8 == 0) goto L6f
                com.oplus.systemui.keyguard.data.quickaffordance.OplusCalculatorKeyguardQuickAffordanceConfig r8 = r7.this$0
                android.content.Context r3 = r8.getContext()
                java.lang.String r5 = r8.getPackageName()
                java.lang.String r8 = r8.getClassName()
                r6 = 0
                boolean r8 = com.oplus.systemui.keyguard.data.quickaffordance.utils.AffordanceUtils.isAppUnavailable(r3, r5, r8, r6)
                if (r8 == 0) goto L42
                goto L6f
            L42:
                com.oplus.systemui.keyguard.data.quickaffordance.OplusCalculatorKeyguardQuickAffordanceConfig r8 = r7.this$0
                boolean r8 = r8.isInBrickMode()
                if (r8 != 0) goto L6c
                android.net.Uri r8 = com.oplusos.systemui.common.utils.Util.ROM_UPDATE_CONTENT_URI
                com.oplusos.systemui.common.observer.ChildrenModeObserver r8 = com.oplusos.systemui.common.observer.ChildrenModeObserver.getInstance()
                boolean r8 = r8.mIsChildrenMode
                if (r8 != 0) goto L6c
                com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$LockScreenState$Visible r8 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$LockScreenState$Visible
                com.android.systemui.common.shared.model.Icon$Resource r3 = new com.android.systemui.common.shared.model.Icon$Resource
                com.android.systemui.common.shared.model.ContentDescription$Resource r5 = new com.android.systemui.common.shared.model.ContentDescription$Resource
                r6 = 2131956575(0x7f13135f, float:1.954971E38)
                r5.<init>(r6)
                r6 = 2131232449(0x7f0806c1, float:1.8081008E38)
                r3.<init>(r6, r5)
                com.android.systemui.keyguard.shared.quickaffordance.ActivationState$Inactive r5 = com.android.systemui.keyguard.shared.quickaffordance.ActivationState.Inactive.INSTANCE
                r8.<init>(r3, r5)
                goto L71
            L6c:
                com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$LockScreenState$Hidden r8 = com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE
                goto L71
            L6f:
                com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$LockScreenState$Hidden r8 = com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE
            L71:
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r3
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r7.L$1 = r1
                r7.label = r4
                java.lang.Object r7 = r0.emit(r8, r7)
                if (r7 != r2) goto L86
                return r2
            L86:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.data.quickaffordance.OplusCalculatorKeyguardQuickAffordanceConfig$special$$inlined$combine$1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow[] flowArr = this.$flows$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$flows = flowArr;
        VarHandle.storeStoreFence();
        Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, new AnonymousClass3(null, this.this$0), continuation);
        return objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
    }
}
