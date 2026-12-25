package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2 biometricAuthIconViewModel$special$$inlined$flatMapLatest$2 = new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return biometricAuthIconViewModel$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r11.L$1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r11.label
            r4 = 1
            if (r3 == 0) goto L1d
            if (r3 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r12)
            goto L96
        L16:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L1d:
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r1
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r12 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities) r12
            int r12 = r12.ordinal()
            r3 = 0
            if (r12 == 0) goto L58
            if (r12 == r4) goto L58
            r5 = 2
            if (r12 == r5) goto L3a
            r5 = 3
            if (r12 == r5) goto L58
            r5 = 4
            if (r12 == r5) goto L58
            kotlinx.coroutines.flow.Flow r12 = kotlinx.coroutines.flow.FlowKt.emptyFlow()
            goto L81
        L3a:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r12 = r11.this$0
            kotlinx.coroutines.flow.Flow r12 = r12.isAuthenticated()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r5 = r11.this$0
            kotlinx.coroutines.flow.Flow r5 = r5.isAuthenticating()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r6 = r11.this$0
            kotlinx.coroutines.flow.Flow r6 = r6.getShowingError()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$contentDescriptionId$1$2 r7 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$contentDescriptionId$1$2
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r8 = r11.this$0
            r7.<init>(r8, r3)
            kotlinx.coroutines.flow.Flow r12 = kotlinx.coroutines.flow.FlowKt.combine(r12, r5, r6, r7)
            goto L81
        L58:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r12 = r11.this$0
            kotlinx.coroutines.flow.Flow r5 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.access$getHasSfps$p(r12)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r12 = r11.this$0
            kotlinx.coroutines.flow.Flow r6 = r12.isAuthenticated()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r12 = r11.this$0
            kotlinx.coroutines.flow.Flow r7 = r12.isAuthenticating()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r12 = r11.this$0
            kotlinx.coroutines.flow.Flow r8 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.access$isPendingConfirmation$p(r12)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r12 = r11.this$0
            kotlinx.coroutines.flow.Flow r9 = r12.getShowingError()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$contentDescriptionId$1$1 r10 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$contentDescriptionId$1$1
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r12 = r11.this$0
            r10.<init>(r12, r3)
            kotlinx.coroutines.flow.Flow r12 = kotlinx.coroutines.flow.FlowKt.combine(r5, r6, r7, r8, r9, r10)
        L81:
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r11.L$0 = r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r11.L$1 = r1
            r11.label = r4
            java.lang.Object r11 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r12, r11)
            if (r11 != r2) goto L96
            return r2
        L96:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
