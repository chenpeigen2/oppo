package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.display.shared.model.DisplayRotation;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BiometricAuthIconViewModel$iconViewRotation$1 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$iconViewRotation$1(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        BiometricAuthIconViewModel$iconViewRotation$1 biometricAuthIconViewModel$iconViewRotation$1 = new BiometricAuthIconViewModel$iconViewRotation$1(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$iconViewRotation$1.I$0 = iIntValue;
        biometricAuthIconViewModel$iconViewRotation$1.L$0 = (DisplayRotation) obj2;
        return biometricAuthIconViewModel$iconViewRotation$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iOrdinal;
        int i = this.I$0;
        DisplayRotation displayRotation = (DisplayRotation) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        float f = 0.0f;
        if (this.this$0.assetReusedAcrossRotations(i) && (iOrdinal = displayRotation.ordinal()) != 0) {
            if (iOrdinal == 1) {
                f = 270.0f;
            } else if (iOrdinal == 2) {
                f = 180.0f;
            } else {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                f = 90.0f;
            }
        }
        return Boxing.boxFloat(f);
    }
}
