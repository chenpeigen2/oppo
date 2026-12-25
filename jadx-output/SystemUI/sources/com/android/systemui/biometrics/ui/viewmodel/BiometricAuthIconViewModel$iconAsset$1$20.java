package com.android.systemui.biometrics.ui.viewmodel;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.display.shared.model.DisplayRotation;
import com.android.systemui.util.kotlin.Septuple;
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
final class BiometricAuthIconViewModel$iconAsset$1$20 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$iconAsset$1$20(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).booleanValue();
        BiometricAuthIconViewModel$iconAsset$1$20 biometricAuthIconViewModel$iconAsset$1$20 = new BiometricAuthIconViewModel$iconAsset$1$20(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$iconAsset$1$20.L$0 = (Septuple) obj;
        return biometricAuthIconViewModel$iconAsset$1$20.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Septuple septuple = (Septuple) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        DisplayRotation displayRotation = (DisplayRotation) septuple.first;
        boolean zBooleanValue = ((Boolean) septuple.second).booleanValue();
        boolean zBooleanValue2 = ((Boolean) septuple.third).booleanValue();
        PromptAuthState promptAuthState = (PromptAuthState) septuple.fourth;
        boolean zBooleanValue3 = ((Boolean) septuple.fifth).booleanValue();
        ((Boolean) septuple.sixth).getClass();
        boolean zBooleanValue4 = ((Boolean) septuple.seventh).booleanValue();
        BiometricAuthIconViewModel biometricAuthIconViewModel = this.this$0;
        BiometricAuthIconViewModel.Companion companion = BiometricAuthIconViewModel.Companion;
        biometricAuthIconViewModel.getClass();
        return Boxing.boxInt(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewModel().getSfpsIconViewAsset(displayRotation, zBooleanValue, zBooleanValue2, promptAuthState, zBooleanValue3, zBooleanValue4));
    }
}
