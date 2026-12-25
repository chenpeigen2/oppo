package com.android.systemui.biometrics.ui.view;

import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextFieldStateKt;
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
final class CredentialPasswordViewKt$CredentialPasswordView$onSubmit$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onSuccess;
    final /* synthetic */ Function2 $onVerify;
    final /* synthetic */ TextFieldState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialPasswordViewKt$CredentialPasswordView$onSubmit$1$1$1(Function2 function2, TextFieldState textFieldState, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$onVerify = function2;
        this.$state = textFieldState;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CredentialPasswordViewKt$CredentialPasswordView$onSubmit$1$1$1(this.$onVerify, this.$state, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CredentialPasswordViewKt$CredentialPasswordView$onSubmit$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.$onVerify;
            CharSequence text = this.$state.getText();
            this.label = 1;
            obj = function2.invoke(text, this);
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
            TextFieldStateKt.clearText(this.$state);
        }
        return Unit.INSTANCE;
    }
}
