package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityModel;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardSecurityCallback {
    default void dismiss(int i, KeyguardSecurityModel.SecurityMode securityMode) {
    }

    default void onAttemptLockoutStart(long j) {
    }

    default void onCancelClicked() {
    }

    default void onUserInput() {
    }

    default void reportUnlockAttempt(int i, Duration duration, boolean z, boolean z2) {
    }

    default void reset() {
    }

    default void showCurrentSecurityScreen() {
    }

    default void updateBouncerState(boolean z) {
    }

    default void userActivity() {
    }
}
