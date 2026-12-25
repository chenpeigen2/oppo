package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4 biometricAuthIconViewModel$special$$inlined$flatMapLatest$4 = new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$4.L$0 = (FlowCollector) obj;
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$4.L$1 = obj2;
        return biometricAuthIconViewModel$special$$inlined$flatMapLatest$4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r5.L$1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r5.label
            r4 = 1
            if (r3 == 0) goto L1c
            if (r3 != r4) goto L15
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5d
        L15:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L1c:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r1
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r6 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities) r6
            int r6 = r6.ordinal()
            if (r6 == 0) goto L3f
            if (r6 == r4) goto L3f
            r3 = 2
            if (r6 == r3) goto L38
            r3 = 3
            if (r6 == r3) goto L3f
            r3 = 4
            if (r6 == r3) goto L3f
            kotlinx.coroutines.flow.Flow r6 = kotlinx.coroutines.flow.FlowKt.emptyFlow()
            goto L48
        L38:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r6 = r5.this$0
            kotlinx.coroutines.flow.Flow r6 = r6.isAuthenticating()
            goto L48
        L3f:
            r6 = 0
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            kotlinx.coroutines.flow.Flow r6 = kotlinx.coroutines.flow.FlowKt.flowOf(r6)
        L48:
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r5.L$0 = r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r5.L$1 = r1
            r5.label = r4
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r6, r5)
            if (r5 != r2) goto L5d
            return r2
        L5d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
