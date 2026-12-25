package com.android.keyguard;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardActiveUnlockModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ KeyguardActiveUnlockModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardActiveUnlockModel keyguardActiveUnlockModel = this.f$0;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{KeyguardListenModelKt.getDATE_FORMAT().format(Long.valueOf(keyguardActiveUnlockModel.getTimeMillis())), String.valueOf(keyguardActiveUnlockModel.getTimeMillis()), String.valueOf(keyguardActiveUnlockModel.getUserId()), String.valueOf(keyguardActiveUnlockModel.getListening()), String.valueOf(keyguardActiveUnlockModel.awakeKeyguard), String.valueOf(keyguardActiveUnlockModel.authInterruptActive), String.valueOf(keyguardActiveUnlockModel.fpLockedOut), String.valueOf(keyguardActiveUnlockModel.primaryAuthRequired), String.valueOf(keyguardActiveUnlockModel.switchingUser), String.valueOf(keyguardActiveUnlockModel.triggerActiveUnlockForAssistant), String.valueOf(keyguardActiveUnlockModel.userCanDismissLockScreen)});
    }
}
