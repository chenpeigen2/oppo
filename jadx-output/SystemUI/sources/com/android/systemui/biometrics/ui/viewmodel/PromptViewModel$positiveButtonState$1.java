package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.ui.PositiveButtonState;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PromptViewModel$positiveButtonState$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        PromptViewModel$positiveButtonState$1 promptViewModel$positiveButtonState$1 = new PromptViewModel$positiveButtonState$1(5, (Continuation) obj5);
        promptViewModel$positiveButtonState$1.L$0 = (PromptSize) obj;
        promptViewModel$positiveButtonState$1.Z$0 = zBooleanValue;
        promptViewModel$positiveButtonState$1.Z$1 = zBooleanValue2;
        promptViewModel$positiveButtonState$1.L$1 = (BiometricModalities) obj4;
        return promptViewModel$positiveButtonState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PromptSize promptSize = (PromptSize) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        BiometricModalities biometricModalities = (BiometricModalities) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (z2 && biometricModalities.getHasFaceOnly()) ? PositiveButtonState.TryAgain.INSTANCE : (PromptSizeKt.isNotSmall(promptSize) && z) ? PositiveButtonState.Confirm.INSTANCE : PositiveButtonState.Gone.INSTANCE;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
