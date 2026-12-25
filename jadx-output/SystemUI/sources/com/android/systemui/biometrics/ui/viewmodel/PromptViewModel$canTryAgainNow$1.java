package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PromptViewModel$canTryAgainNow$1 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public PromptViewModel$canTryAgainNow$1(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
        PromptViewModel$canTryAgainNow$1 promptViewModel$canTryAgainNow$1 = new PromptViewModel$canTryAgainNow$1((Continuation) obj6);
        promptViewModel$canTryAgainNow$1.Z$0 = zBooleanValue;
        promptViewModel$canTryAgainNow$1.L$0 = (PromptSize) obj2;
        promptViewModel$canTryAgainNow$1.L$1 = (PromptAuthState) obj4;
        promptViewModel$canTryAgainNow$1.Z$1 = zBooleanValue2;
        return promptViewModel$canTryAgainNow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        PromptSize promptSize = (PromptSize) this.L$0;
        PromptAuthState promptAuthState = (PromptAuthState) this.L$1;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(z && PromptSizeKt.isNotSmall(promptSize) && z2 && !promptAuthState.isAuthenticated);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
