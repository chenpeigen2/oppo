package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.PromptInfo;
import com.android.systemui.biometrics.domain.model.BiometricOperationInfo;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;
import com.android.systemui.biometrics.shared.model.PromptKind;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PromptCredentialInteractor$prompt$1 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    /* synthetic */ Object L$4;
    int label;
    final /* synthetic */ PromptCredentialInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptCredentialInteractor$prompt$1(PromptCredentialInteractor promptCredentialInteractor, Continuation continuation) {
        super(6, continuation);
        this.this$0 = promptCredentialInteractor;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        PromptCredentialInteractor$prompt$1 promptCredentialInteractor$prompt$1 = new PromptCredentialInteractor$prompt$1(this.this$0, (Continuation) obj6);
        promptCredentialInteractor$prompt$1.L$0 = (PromptInfo) obj;
        promptCredentialInteractor$prompt$1.L$1 = (Long) obj2;
        promptCredentialInteractor$prompt$1.L$2 = (Integer) obj3;
        promptCredentialInteractor$prompt$1.L$3 = (PromptKind) obj4;
        promptCredentialInteractor$prompt$1.L$4 = (String) obj5;
        return promptCredentialInteractor$prompt$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PromptInfo promptInfo = (PromptInfo) this.L$0;
        Long l = (Long) this.L$1;
        Integer num = (Integer) this.L$2;
        PromptKind promptKind = (PromptKind) this.L$3;
        String str = (String) this.L$4;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (promptInfo != null && num != null && l != null && str != null) {
            if (Intrinsics.areEqual(promptKind, PromptKind.Pin.INSTANCE)) {
                BiometricUserInfo biometricUserInfoAccess$userInfo = PromptCredentialInteractor.access$userInfo(this.this$0, num.intValue(), promptInfo.shouldUseParentProfileForDeviceCredential());
                PromptCredentialInteractor promptCredentialInteractor = this.this$0;
                long jLongValue = l.longValue();
                promptCredentialInteractor.getClass();
                return new BiometricPromptRequest.Credential.Pin(promptInfo, biometricUserInfoAccess$userInfo, new BiometricOperationInfo(jLongValue), str);
            }
            if (Intrinsics.areEqual(promptKind, PromptKind.Pattern.INSTANCE)) {
                BiometricUserInfo biometricUserInfoAccess$userInfo2 = PromptCredentialInteractor.access$userInfo(this.this$0, num.intValue(), promptInfo.shouldUseParentProfileForDeviceCredential());
                PromptCredentialInteractor promptCredentialInteractor2 = this.this$0;
                long jLongValue2 = l.longValue();
                promptCredentialInteractor2.getClass();
                return new BiometricPromptRequest.Credential.Pattern(promptInfo, biometricUserInfoAccess$userInfo2, new BiometricOperationInfo(jLongValue2), str, ((CredentialInteractorImpl) this.this$0.credentialInteractor).isStealthModeActive(num.intValue()));
            }
            if (Intrinsics.areEqual(promptKind, PromptKind.Password.INSTANCE)) {
                BiometricUserInfo biometricUserInfoAccess$userInfo3 = PromptCredentialInteractor.access$userInfo(this.this$0, num.intValue(), promptInfo.shouldUseParentProfileForDeviceCredential());
                PromptCredentialInteractor promptCredentialInteractor3 = this.this$0;
                long jLongValue3 = l.longValue();
                promptCredentialInteractor3.getClass();
                return new BiometricPromptRequest.Credential.Password(promptInfo, biometricUserInfoAccess$userInfo3, new BiometricOperationInfo(jLongValue3), str);
            }
        }
        return null;
    }
}
