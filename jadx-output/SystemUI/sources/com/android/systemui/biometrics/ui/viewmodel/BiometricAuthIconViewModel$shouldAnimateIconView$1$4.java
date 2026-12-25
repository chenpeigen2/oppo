package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BiometricAuthIconViewModel$shouldAnimateIconView$1$4 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$shouldAnimateIconView$1$4(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BiometricAuthIconViewModel$shouldAnimateIconView$1$4 biometricAuthIconViewModel$shouldAnimateIconView$1$4 = new BiometricAuthIconViewModel$shouldAnimateIconView$1$4(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$shouldAnimateIconView$1$4.L$0 = (Triple) obj;
        biometricAuthIconViewModel$shouldAnimateIconView$1$4.Z$0 = zBooleanValue;
        return biometricAuthIconViewModel$shouldAnimateIconView$1$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Triple triple = (Triple) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        PromptAuthState promptAuthState = (PromptAuthState) triple.component1();
        boolean zBooleanValue = ((Boolean) triple.component2()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) triple.component3()).booleanValue();
        BiometricAuthIconViewModel biometricAuthIconViewModel = this.this$0;
        boolean z2 = promptAuthState.isAuthenticated;
        biometricAuthIconViewModel.getClass();
        return Boxing.boxBoolean((zBooleanValue && z) || z2 || zBooleanValue2);
    }
}
