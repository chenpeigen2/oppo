package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.util.kotlin.Quad;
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
final class BiometricAuthIconViewModel$iconAsset$1$12 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$iconAsset$1$12(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BiometricAuthIconViewModel$iconAsset$1$12 biometricAuthIconViewModel$iconAsset$1$12 = new BiometricAuthIconViewModel$iconAsset$1$12(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$iconAsset$1$12.L$0 = (Quad) obj;
        biometricAuthIconViewModel$iconAsset$1$12.Z$0 = zBooleanValue;
        return biometricAuthIconViewModel$iconAsset$1$12.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Quad quad = (Quad) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxInt(this.this$0.getFaceIconViewAsset(z, (PromptAuthState) quad.first, ((Boolean) quad.second).booleanValue(), ((Boolean) quad.third).booleanValue(), ((Boolean) quad.fourth).booleanValue()));
    }
}
