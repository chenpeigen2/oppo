package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.BiometricPromptLogoProvider;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CredentialViewModel$header$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ BiometricPromptLogoProvider $promptLogoProvider;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ CredentialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialViewModel$header$1(BiometricPromptLogoProvider biometricPromptLogoProvider, CredentialViewModel credentialViewModel, Continuation continuation) {
        super(5, continuation);
        this.$promptLogoProvider = biometricPromptLogoProvider;
        this.this$0 = credentialViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        CredentialViewModel$header$1 credentialViewModel$header$1 = new CredentialViewModel$header$1(this.$promptLogoProvider, this.this$0, (Continuation) obj5);
        credentialViewModel$header$1.L$0 = (BiometricPromptRequest.Credential) obj;
        credentialViewModel$header$1.Z$0 = zBooleanValue;
        credentialViewModel$header$1.Z$1 = zBooleanValue2;
        credentialViewModel$header$1.L$1 = (PromptKind) obj4;
        return credentialViewModel$header$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        int i;
        int i2;
        BiometricPromptRequest.Credential credential = (BiometricPromptRequest.Credential) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        PromptKind promptKind = (PromptKind) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Pair<Drawable, String> logoInfo = this.$promptLogoProvider.getLogoInfo(credential);
        String str = (String) logoInfo.component2();
        if (z2) {
            return new BiometricPromptHeaderViewModelImpl(credential, credential.getUserInfo(), credential.getCredentialTitle(), z ? "" : credential.getCredentialSubtitle(), credential.getContentView() == null ? credential.getCredentialDescription() : "", z ? null : credential.getContentView(), this.$promptLogoProvider.getLockIcon(credential.getUserInfo().getDeviceCredentialOwnerId()), str, credential.getShowEmergencyCallButton());
        }
        BiometricUserInfo userInfo = credential.getUserInfo();
        Context context = this.this$0.applicationContext;
        PromptKind.Pin pin = PromptKind.Pin.INSTANCE;
        if (Intrinsics.areEqual(promptKind, pin)) {
            i = R.string.biometric_dialog_enter_pin;
        } else if (Intrinsics.areEqual(promptKind, PromptKind.Pattern.INSTANCE)) {
            i = R.string.biometric_dialog_enter_pattern;
        } else {
            Intrinsics.areEqual(promptKind, PromptKind.Password.INSTANCE);
            i = R.string.biometric_dialog_enter_password;
        }
        String string = context.getString(i);
        Context context2 = this.this$0.applicationContext;
        if (Intrinsics.areEqual(promptKind, pin)) {
            i2 = R.string.biometric_dialog_recovery_pin;
        } else if (Intrinsics.areEqual(promptKind, PromptKind.Pattern.INSTANCE)) {
            i2 = R.string.biometric_dialog_recovery_pattern;
        } else {
            Intrinsics.areEqual(promptKind, PromptKind.Password.INSTANCE);
            i2 = R.string.biometric_dialog_recovery_password;
        }
        return new BiometricPromptHeaderViewModelImpl(credential, userInfo, string, context2.getString(i2), this.$promptLogoProvider.getLockIcon(credential.getUserInfo().getDeviceCredentialOwnerId()), str, credential.getShowEmergencyCallButton(), 40);
    }
}
