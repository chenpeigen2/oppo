package com.android.systemui.biometrics.ui.view;

import androidx.compose.runtime.MutableState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CredentialPinViewKt$CredentialPinView$3$3$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onSuccess;
    final /* synthetic */ Function2 $onVerify;
    final /* synthetic */ MutableState $pinText$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialPinViewKt$CredentialPinView$3$3$1$1(Function2 function2, Function1 function1, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$onVerify = function2;
        this.$onSuccess = function1;
        this.$pinText$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CredentialPinViewKt$CredentialPinView$3$3$1$1(this.$onVerify, this.$onSuccess, this.$pinText$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CredentialPinViewKt$CredentialPinView$3$3$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.$onVerify;
            String str = (String) this.$pinText$delegate.getValue();
            this.label = 1;
            obj = function2.invoke(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            this.$onSuccess.invoke(bArr);
        } else {
            this.$pinText$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }
}
