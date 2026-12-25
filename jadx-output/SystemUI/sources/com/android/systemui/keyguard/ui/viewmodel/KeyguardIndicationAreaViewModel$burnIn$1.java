package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.BurnInModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class KeyguardIndicationAreaViewModel$burnIn$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        KeyguardIndicationAreaViewModel$burnIn$1 keyguardIndicationAreaViewModel$burnIn$1 = new KeyguardIndicationAreaViewModel$burnIn$1(3, (Continuation) obj3);
        keyguardIndicationAreaViewModel$burnIn$1.L$0 = (BurnInModel) obj;
        keyguardIndicationAreaViewModel$burnIn$1.F$0 = fFloatValue;
        return keyguardIndicationAreaViewModel$burnIn$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BurnInModel burnInModel = (BurnInModel) this.L$0;
        float f = this.F$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new BurnInModel((int) (burnInModel.getTranslationX() * f), (int) (burnInModel.getTranslationY() * f), burnInModel.getScale(), burnInModel.getScaleClockOnly());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
