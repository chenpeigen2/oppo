package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BiometricAuthIconViewModel$iconSize$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$iconSize$1(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(5, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((Number) obj3).intValue();
        ((Number) obj4).intValue();
        BiometricAuthIconViewModel$iconSize$1 biometricAuthIconViewModel$iconSize$1 = new BiometricAuthIconViewModel$iconSize$1(this.this$0, (Continuation) obj5);
        biometricAuthIconViewModel$iconSize$1.L$0 = (BiometricAuthIconViewModel.BiometricAuthModalities) obj;
        biometricAuthIconViewModel$iconSize$1.Z$0 = zBooleanValue;
        return biometricAuthIconViewModel$iconSize$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BiometricAuthIconViewModel.BiometricAuthModalities biometricAuthModalities = (BiometricAuthIconViewModel.BiometricAuthModalities) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return biometricAuthModalities == BiometricAuthIconViewModel.BiometricAuthModalities.Face ? new Pair(Boxing.boxInt(this.this$0.faceIconWidth), Boxing.boxInt(this.this$0.faceIconHeight)) : z ? new Pair(Boxing.boxInt(216), Boxing.boxInt(216)) : new Pair(Boxing.boxInt(this.this$0.fingerprintIconWidth), Boxing.boxInt(this.this$0.fingerprintIconHeight));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
