package com.android.keyguard;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardFingerprintListenModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardFingerprintListenModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardFingerprintListenModel keyguardFingerprintListenModel = this.f$0;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{KeyguardListenModelKt.getDATE_FORMAT().format(Long.valueOf(keyguardFingerprintListenModel.getTimeMillis())), String.valueOf(keyguardFingerprintListenModel.getTimeMillis()), String.valueOf(keyguardFingerprintListenModel.getUserId()), String.valueOf(keyguardFingerprintListenModel.getListening()), String.valueOf(keyguardFingerprintListenModel.allowOnCurrentOccludingActivity), String.valueOf(keyguardFingerprintListenModel.alternateBouncerShowing), String.valueOf(keyguardFingerprintListenModel.biometricEnabledForUser), String.valueOf(keyguardFingerprintListenModel.biometricPromptShowing), String.valueOf(keyguardFingerprintListenModel.bouncerIsOrWillShow), String.valueOf(keyguardFingerprintListenModel.canSkipBouncer), String.valueOf(keyguardFingerprintListenModel.credentialAttempted), String.valueOf(keyguardFingerprintListenModel.deviceInteractive), String.valueOf(keyguardFingerprintListenModel.dreaming), String.valueOf(keyguardFingerprintListenModel.fingerprintDisabled), String.valueOf(keyguardFingerprintListenModel.fingerprintLockedOut), String.valueOf(keyguardFingerprintListenModel.goingToSleep), String.valueOf(keyguardFingerprintListenModel.keyguardGoingAway), String.valueOf(keyguardFingerprintListenModel.keyguardIsVisible), String.valueOf(keyguardFingerprintListenModel.keyguardOccluded), String.valueOf(keyguardFingerprintListenModel.occludingAppRequestingFp), String.valueOf(keyguardFingerprintListenModel.shouldListenForFingerprintAssistant), String.valueOf(keyguardFingerprintListenModel.strongerAuthRequired), String.valueOf(keyguardFingerprintListenModel.switchingUser), String.valueOf(keyguardFingerprintListenModel.systemUser), String.valueOf(keyguardFingerprintListenModel.udfps), String.valueOf(keyguardFingerprintListenModel.userDoesNotHaveTrust), String.valueOf(keyguardFingerprintListenModel.communalShowing)});
    }
}
