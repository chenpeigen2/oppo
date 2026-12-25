package com.android.keyguard;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import com.android.keyguard.ActiveUnlockConfig;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActiveUnlockConfig$settingsObserver$1 extends ContentObserver {
    public final Uri bioFailUri;
    public final Uri faceAcquireInfoUri;
    public final Uri faceErrorsUri;
    public final /* synthetic */ ActiveUnlockConfig this$0;
    public final Uri unlockIntentLegacyUri;
    public final Uri unlockIntentUri;
    public final Uri unlockIntentWhenBiometricEnrolledUri;
    public final Uri wakeUri;
    public final Uri wakeupsConsideredUnlockIntentsUri;
    public final Uri wakeupsToForceDismissKeyguardUri;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveUnlockConfig$settingsObserver$1(ActiveUnlockConfig activeUnlockConfig, Handler handler) {
        super(handler);
        this.this$0 = activeUnlockConfig;
        this.wakeUri = activeUnlockConfig.secureSettings.getUriFor("active_unlock_on_wake");
        this.unlockIntentLegacyUri = activeUnlockConfig.secureSettings.getUriFor("active_unlock_on_unlock_intent_legacy");
        this.unlockIntentUri = activeUnlockConfig.secureSettings.getUriFor("active_unlock_on_unlock_intent");
        this.bioFailUri = activeUnlockConfig.secureSettings.getUriFor("active_unlock_on_biometric_fail");
        this.faceErrorsUri = activeUnlockConfig.secureSettings.getUriFor("active_unlock_on_face_errors");
        this.faceAcquireInfoUri = activeUnlockConfig.secureSettings.getUriFor("active_unlock_on_face_acquire_info");
        this.unlockIntentWhenBiometricEnrolledUri = activeUnlockConfig.secureSettings.getUriFor("active_unlock_on_unlock_intent_when_biometric_enrolled");
        this.wakeupsConsideredUnlockIntentsUri = activeUnlockConfig.secureSettings.getUriFor("active_unlock_wakeups_considered_unlock_intents");
        this.wakeupsToForceDismissKeyguardUri = activeUnlockConfig.secureSettings.getUriFor("active_unlock_wakeups_to_force_dismiss_keyguard");
    }

    public static void processStringArray(String str, Set set, Set set2) {
        set.clear();
        if (str == null) {
            set.addAll(set2);
            return;
        }
        for (String str2 : StringsKt__StringsKt.split$default(str, new String[]{"|"}, 0, 6)) {
            if (str2.length() > 0) {
                try {
                    set.add(Integer.valueOf(Integer.parseInt(str2)));
                } catch (NumberFormatException unused) {
                    Log.e(ActiveUnlockConfig.TAG, "Passed an invalid setting=".concat(str2));
                }
            }
        }
    }

    public final void onChange(boolean z, Collection collection, int i, int i2) {
        if (this.this$0.selectedUserInteractor.getSelectedUserId() != i2) {
            return;
        }
        if (z || collection.contains(this.wakeUri)) {
            ActiveUnlockConfig activeUnlockConfig = this.this$0;
            activeUnlockConfig.requestActiveUnlockOnWakeup = activeUnlockConfig.secureSettings.getIntForUser("active_unlock_on_wake", 0, this.this$0.selectedUserInteractor.getSelectedUserId()) == 1;
        }
        if (z || collection.contains(this.unlockIntentLegacyUri)) {
            ActiveUnlockConfig activeUnlockConfig2 = this.this$0;
            activeUnlockConfig2.requestActiveUnlockOnUnlockIntentLegacy = activeUnlockConfig2.secureSettings.getIntForUser("active_unlock_on_unlock_intent_legacy", 0, this.this$0.selectedUserInteractor.getSelectedUserId()) == 1;
        }
        if (z || collection.contains(this.unlockIntentUri)) {
            ActiveUnlockConfig activeUnlockConfig3 = this.this$0;
            activeUnlockConfig3.requestActiveUnlockOnUnlockIntent = activeUnlockConfig3.secureSettings.getIntForUser("active_unlock_on_unlock_intent", 0, this.this$0.selectedUserInteractor.getSelectedUserId()) == 1;
        }
        if (z || collection.contains(this.bioFailUri)) {
            ActiveUnlockConfig activeUnlockConfig4 = this.this$0;
            activeUnlockConfig4.requestActiveUnlockOnBioFail = activeUnlockConfig4.secureSettings.getIntForUser("active_unlock_on_biometric_fail", 0, this.this$0.selectedUserInteractor.getSelectedUserId()) == 1;
        }
        if (z || collection.contains(this.faceErrorsUri)) {
            processStringArray(this.this$0.secureSettings.getStringForUser("active_unlock_on_face_errors", this.this$0.selectedUserInteractor.getSelectedUserId()), this.this$0.faceErrorsToTriggerBiometricFailOn, SetsKt__SetsJVMKt.setOf(3));
        }
        if (z || collection.contains(this.faceAcquireInfoUri)) {
            processStringArray(this.this$0.secureSettings.getStringForUser("active_unlock_on_face_acquire_info", this.this$0.selectedUserInteractor.getSelectedUserId()), this.this$0.faceAcquireInfoToTriggerBiometricFailOn, SetsKt__SetsKt.emptySet());
        }
        if (z || collection.contains(this.unlockIntentWhenBiometricEnrolledUri)) {
            processStringArray(this.this$0.secureSettings.getStringForUser("active_unlock_on_unlock_intent_when_biometric_enrolled", this.this$0.selectedUserInteractor.getSelectedUserId()), this.this$0.onUnlockIntentWhenBiometricEnrolled, SetsKt__SetsJVMKt.setOf(Integer.valueOf(ActiveUnlockConfig.BiometricType.NONE.getIntValue())));
        }
        if (z || collection.contains(this.wakeupsConsideredUnlockIntentsUri)) {
            processStringArray(this.this$0.secureSettings.getStringForUser("active_unlock_wakeups_considered_unlock_intents", this.this$0.selectedUserInteractor.getSelectedUserId()), this.this$0.wakeupsConsideredUnlockIntents, SetsKt__SetsJVMKt.setOf(12));
        }
        if (z || collection.contains(this.wakeupsToForceDismissKeyguardUri)) {
            processStringArray(this.this$0.secureSettings.getStringForUser("active_unlock_wakeups_to_force_dismiss_keyguard", this.this$0.selectedUserInteractor.getSelectedUserId()), this.this$0.wakeupsToForceDismissKeyguard, SetsKt__SetsJVMKt.setOf(12));
        }
    }
}
