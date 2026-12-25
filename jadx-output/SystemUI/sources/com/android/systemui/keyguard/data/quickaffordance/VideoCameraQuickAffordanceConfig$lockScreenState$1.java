package com.android.systemui.keyguard.data.quickaffordance;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class VideoCameraQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VideoCameraQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCameraQuickAffordanceConfig$lockScreenState$1(VideoCameraQuickAffordanceConfig videoCameraQuickAffordanceConfig, Continuation continuation) {
        super(2, continuation);
        this.this$0 = videoCameraQuickAffordanceConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VideoCameraQuickAffordanceConfig$lockScreenState$1 videoCameraQuickAffordanceConfig$lockScreenState$1 = new VideoCameraQuickAffordanceConfig$lockScreenState$1(this.this$0, continuation);
        videoCameraQuickAffordanceConfig$lockScreenState$1.L$0 = obj;
        return videoCameraQuickAffordanceConfig$lockScreenState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoCameraQuickAffordanceConfig$lockScreenState$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006c, code lost:
    
        if (r2.emit(r9, r8) == r1) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L25
            if (r2 == r3) goto L1d
            if (r2 != r5) goto L17
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6f
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r4
        L1d:
            java.lang.Object r2 = r8.L$1
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3e
        L25:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.keyguard.data.quickaffordance.VideoCameraQuickAffordanceConfig r9 = r8.this$0
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r2
            r8.L$1 = r0
            r8.label = r3
            int r2 = com.android.systemui.keyguard.data.quickaffordance.VideoCameraQuickAffordanceConfig.$r8$clinit
            java.lang.Object r9 = r9.isLaunchable$1(r8)
            if (r9 != r1) goto L3d
            goto L6e
        L3d:
            r2 = r0
        L3e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L5c
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$LockScreenState$Visible r9 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$LockScreenState$Visible
            com.android.systemui.common.shared.model.Icon$Resource r3 = new com.android.systemui.common.shared.model.Icon$Resource
            com.android.systemui.common.shared.model.ContentDescription$Resource r6 = new com.android.systemui.common.shared.model.ContentDescription$Resource
            r7 = 2131957174(0x7f1315b6, float:1.9550925E38)
            r6.<init>(r7)
            r7 = 2131234617(0x7f080f39, float:1.8085405E38)
            r3.<init>(r7, r6)
            r9.<init>(r3)
            goto L5e
        L5c:
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig$LockScreenState$Hidden r9 = com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE
        L5e:
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r0
            r8.L$1 = r4
            r8.label = r5
            java.lang.Object r8 = r2.emit(r9, r8)
            if (r8 != r1) goto L6f
        L6e:
            return r1
        L6f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.VideoCameraQuickAffordanceConfig$lockScreenState$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
