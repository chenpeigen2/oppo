package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3 biometricAuthIconViewModel$special$$inlined$flatMapLatest$3 = new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$3.L$0 = (FlowCollector) obj;
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$3.L$1 = obj2;
        return biometricAuthIconViewModel$special$$inlined$flatMapLatest$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00db A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r9.L$1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r9.label
            r4 = 1
            if (r3 == 0) goto L1d
            if (r3 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r10)
            goto Ldc
        L16:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            r9 = 0
            return r9
        L1d:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r1
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r10 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities) r10
            int r10 = r10.ordinal()
            if (r10 == 0) goto Lbf
            r3 = 0
            if (r10 == r4) goto L95
            r5 = 2
            if (r10 == r5) goto L6b
            r5 = 3
            if (r10 == r5) goto Lbf
            r5 = 4
            if (r10 == r5) goto L3b
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.emptyFlow()
            goto Lc7
        L3b:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r10 = r9.this$0
            kotlinx.coroutines.flow.Flow r10 = r10.isAuthenticated()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r5 = r9.this$0
            kotlinx.coroutines.flow.Flow r5 = r5.isAuthenticating()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r6 = r9.this$0
            kotlinx.coroutines.flow.Flow r6 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.access$isPendingConfirmation$p(r6)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r7 = r9.this$0
            kotlinx.coroutines.flow.Flow r7 = r7.getShowingError()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$11 r8 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$11.INSTANCE
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.combine(r10, r5, r6, r7, r8)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r5 = r9.this$0
            kotlinx.coroutines.flow.MutableStateFlow r5 = r5.getPreviousIconWasError$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$12 r6 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$12
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r7 = r9.this$0
            r6.<init>(r7, r3)
            kotlinx.coroutines.flow.Flow r10 = com.android.systemui.util.kotlin.FlowKt.sample(r10, r5, r6)
            goto Lc7
        L6b:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r10 = r9.this$0
            kotlinx.coroutines.flow.Flow r10 = r10.isAuthenticated()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r5 = r9.this$0
            kotlinx.coroutines.flow.Flow r5 = r5.isAuthenticating()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r6 = r9.this$0
            kotlinx.coroutines.flow.Flow r6 = r6.getShowingError()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$7 r7 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$7.INSTANCE
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.combine(r10, r5, r6, r7)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r5 = r9.this$0
            kotlinx.coroutines.flow.MutableStateFlow r5 = r5.getPreviousIconWasError$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$8 r6 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$8
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r7 = r9.this$0
            r6.<init>(r7, r3)
            kotlinx.coroutines.flow.Flow r10 = com.android.systemui.util.kotlin.FlowKt.sample(r10, r5, r6)
            goto Lc7
        L95:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r10 = r9.this$0
            kotlinx.coroutines.flow.Flow r10 = r10.isAuthenticated()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r5 = r9.this$0
            kotlinx.coroutines.flow.Flow r5 = r5.isAuthenticating()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r6 = r9.this$0
            kotlinx.coroutines.flow.Flow r6 = r6.getShowingError()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$3 r7 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$3.INSTANCE
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.combine(r10, r5, r6, r7)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r5 = r9.this$0
            kotlinx.coroutines.flow.MutableStateFlow r5 = r5.getPreviousIconWasError$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$4 r6 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$4
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r7 = r9.this$0
            r6.<init>(r7, r3)
            kotlinx.coroutines.flow.Flow r10 = com.android.systemui.util.kotlin.FlowKt.sample(r10, r5, r6)
            goto Lc7
        Lbf:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.flowOf(r10)
        Lc7:
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r9.L$1 = r1
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r10, r9)
            if (r9 != r2) goto Ldc
            return r2
        Ldc:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
