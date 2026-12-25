package com.android.systemui.keyguard.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthenticationFlags {
    public final int flag;
    public final boolean isInUserLockdown;
    public final boolean isPrimaryAuthRequiredAfterDpmLockdown;
    public final boolean isPrimaryAuthRequiredAfterLockout;
    public final boolean isPrimaryAuthRequiredAfterReboot;
    public final boolean isPrimaryAuthRequiredAfterTimeout;
    public final boolean isPrimaryAuthRequiredForSecureLockDevice;
    public final boolean isPrimaryAuthRequiredForUnattendedUpdate;
    public final boolean isSomeAuthRequiredAfterAdaptiveAuthRequest;
    public final boolean isSomeAuthRequiredAfterWatchDisconnected;
    public final boolean isStrongBiometricAuthRequiredForSecureLockDevice;
    public final boolean someAuthRequiredAfterTrustAgentExpired;
    public final boolean someAuthRequiredAfterUserRequest;
    public final boolean strongerAuthRequiredAfterNonStrongBiometricsTimeout;
    public final int userId;

    public AuthenticationFlags(int i, int i2) {
        this.userId = i;
        this.flag = i2;
        this.isInUserLockdown = AuthenticationFlagsKt.access$containsFlag(i2, 32);
        this.isPrimaryAuthRequiredAfterReboot = AuthenticationFlagsKt.access$containsFlag(i2, 1);
        this.isPrimaryAuthRequiredAfterTimeout = AuthenticationFlagsKt.access$containsFlag(i2, 16);
        this.isPrimaryAuthRequiredAfterLockout = AuthenticationFlagsKt.access$containsFlag(i2, 8);
        this.isPrimaryAuthRequiredAfterDpmLockdown = AuthenticationFlagsKt.access$containsFlag(i2, 2);
        this.isPrimaryAuthRequiredForSecureLockDevice = AuthenticationFlagsKt.access$containsFlag(i2, 2048);
        this.isStrongBiometricAuthRequiredForSecureLockDevice = AuthenticationFlagsKt.access$containsFlag(i2, 4096);
        this.someAuthRequiredAfterUserRequest = AuthenticationFlagsKt.access$containsFlag(i2, 4);
        this.someAuthRequiredAfterTrustAgentExpired = AuthenticationFlagsKt.access$containsFlag(i2, 256);
        this.isPrimaryAuthRequiredForUnattendedUpdate = AuthenticationFlagsKt.access$containsFlag(i2, 64);
        this.strongerAuthRequiredAfterNonStrongBiometricsTimeout = AuthenticationFlagsKt.access$containsFlag(i2, 128);
        this.isSomeAuthRequiredAfterAdaptiveAuthRequest = AuthenticationFlagsKt.access$containsFlag(i2, 512);
        this.isSomeAuthRequiredAfterWatchDisconnected = AuthenticationFlagsKt.access$containsFlag(i2, 1024);
    }

    public final AuthenticationFlags copy(int i, int i2) {
        return new AuthenticationFlags(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationFlags)) {
            return false;
        }
        AuthenticationFlags authenticationFlags = (AuthenticationFlags) obj;
        return this.userId == authenticationFlags.userId && this.flag == authenticationFlags.flag;
    }

    public final int getFlag() {
        return this.flag;
    }

    public final boolean getSomeAuthRequiredAfterTrustAgentExpired() {
        return this.someAuthRequiredAfterTrustAgentExpired;
    }

    public final boolean getSomeAuthRequiredAfterUserRequest() {
        return this.someAuthRequiredAfterUserRequest;
    }

    public final boolean getStrongerAuthRequiredAfterNonStrongBiometricsTimeout() {
        return this.strongerAuthRequiredAfterNonStrongBiometricsTimeout;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.flag) + (Integer.hashCode(this.userId) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("AuthenticationFlags(userId=", this.userId, this.flag, ", flag=", ")");
    }
}
