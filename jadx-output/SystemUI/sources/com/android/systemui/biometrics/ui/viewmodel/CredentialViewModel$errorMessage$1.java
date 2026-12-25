package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.domain.interactor.CredentialStatus;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Reflection;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CredentialViewModel$errorMessage$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ CredentialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialViewModel$errorMessage$1(CredentialViewModel credentialViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = credentialViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CredentialViewModel$errorMessage$1 credentialViewModel$errorMessage$1 = new CredentialViewModel$errorMessage$1(this.this$0, (Continuation) obj3);
        credentialViewModel$errorMessage$1.L$0 = (CredentialStatus.Fail) obj;
        credentialViewModel$errorMessage$1.L$1 = (BiometricPromptRequest.Credential) obj2;
        return credentialViewModel$errorMessage$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CredentialStatus.Fail fail = (CredentialStatus.Fail) this.L$0;
        BiometricPromptRequest.Credential credential = (BiometricPromptRequest.Credential) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (fail instanceof CredentialStatus.Fail.Error) {
            String error = ((CredentialStatus.Fail.Error) fail).getError();
            if (error == null) {
                return CredentialViewModelKt.asBadCredentialErrorMessage(this.this$0.applicationContext, Reflection.getOrCreateKotlinClass(credential != null ? credential.getClass() : BiometricPromptRequest.Credential.Password.class));
            }
            return error;
        }
        if (fail instanceof CredentialStatus.Fail.Throttled) {
            return ((CredentialStatus.Fail.Throttled) fail).getError();
        }
        if (fail == null) {
            return "";
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
