package com.android.systemui.biometrics.shared.model;

import android.hardware.biometrics.BiometricSourceType;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AuthenticationState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Acquired implements AuthenticationState {
        public final int acquiredInfo;
        private final BiometricSourceType biometricSourceType;
        private final AuthenticationReason requestReason;

        public Acquired(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason, int i) {
            this.biometricSourceType = biometricSourceType;
            this.requestReason = authenticationReason;
            this.acquiredInfo = i;
        }

        public final BiometricSourceType component1() {
            return this.biometricSourceType;
        }

        public final AuthenticationReason component2() {
            return this.requestReason;
        }

        public final Acquired copy(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason, int i) {
            return new Acquired(biometricSourceType, authenticationReason, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Acquired)) {
                return false;
            }
            Acquired acquired = (Acquired) obj;
            return this.biometricSourceType == acquired.biometricSourceType && Intrinsics.areEqual(this.requestReason, acquired.requestReason) && this.acquiredInfo == acquired.acquiredInfo;
        }

        public final int getAcquiredInfo() {
            return this.acquiredInfo;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.acquiredInfo) + ((this.requestReason.hashCode() + (this.biometricSourceType.hashCode() * 31)) * 31);
        }

        public String toString() {
            BiometricSourceType biometricSourceType = this.biometricSourceType;
            AuthenticationReason authenticationReason = this.requestReason;
            StringBuilder sb = new StringBuilder("Acquired(biometricSourceType=");
            sb.append(biometricSourceType);
            sb.append(", requestReason=");
            sb.append(authenticationReason);
            sb.append(", acquiredInfo=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.acquiredInfo, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Error implements AuthenticationState {
        private final BiometricSourceType biometricSourceType;
        public final int errCode;
        private final String errString;
        private final AuthenticationReason requestReason;

        public Error(BiometricSourceType biometricSourceType, String str, int i, AuthenticationReason authenticationReason) {
            this.biometricSourceType = biometricSourceType;
            this.errString = str;
            this.errCode = i;
            this.requestReason = authenticationReason;
        }

        public final BiometricSourceType component1() {
            return this.biometricSourceType;
        }

        public final String component2() {
            return this.errString;
        }

        public final AuthenticationReason component4() {
            return this.requestReason;
        }

        public final Error copy(BiometricSourceType biometricSourceType, String str, int i, AuthenticationReason authenticationReason) {
            return new Error(biometricSourceType, str, i, authenticationReason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Error)) {
                return false;
            }
            Error error = (Error) obj;
            return this.biometricSourceType == error.biometricSourceType && Intrinsics.areEqual(this.errString, error.errString) && this.errCode == error.errCode && Intrinsics.areEqual(this.requestReason, error.requestReason);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        public final int getErrCode() {
            return this.errCode;
        }

        public final String getErrString() {
            return this.errString;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            int iHashCode = this.biometricSourceType.hashCode() * 31;
            String str = this.errString;
            return this.requestReason.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.errCode, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        }

        public String toString() {
            return "Error(biometricSourceType=" + this.biometricSourceType + ", errString=" + this.errString + ", errCode=" + this.errCode + ", requestReason=" + this.requestReason + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Failed implements AuthenticationState {
        private final BiometricSourceType biometricSourceType;
        private final AuthenticationReason requestReason;
        public final int userId;

        public Failed(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason, int i) {
            this.biometricSourceType = biometricSourceType;
            this.requestReason = authenticationReason;
            this.userId = i;
        }

        public final BiometricSourceType component1() {
            return this.biometricSourceType;
        }

        public final AuthenticationReason component2() {
            return this.requestReason;
        }

        public final Failed copy(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason, int i) {
            return new Failed(biometricSourceType, authenticationReason, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) obj;
            return this.biometricSourceType == failed.biometricSourceType && Intrinsics.areEqual(this.requestReason, failed.requestReason) && this.userId == failed.userId;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.userId) + ((this.requestReason.hashCode() + (this.biometricSourceType.hashCode() * 31)) * 31);
        }

        public String toString() {
            BiometricSourceType biometricSourceType = this.biometricSourceType;
            AuthenticationReason authenticationReason = this.requestReason;
            StringBuilder sb = new StringBuilder("Failed(biometricSourceType=");
            sb.append(biometricSourceType);
            sb.append(", requestReason=");
            sb.append(authenticationReason);
            sb.append(", userId=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.userId, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Help implements AuthenticationState {
        private final BiometricSourceType biometricSourceType;
        public final int helpCode;
        private final String helpString;
        private final AuthenticationReason requestReason;

        public Help(BiometricSourceType biometricSourceType, String str, int i, AuthenticationReason authenticationReason) {
            this.biometricSourceType = biometricSourceType;
            this.helpString = str;
            this.helpCode = i;
            this.requestReason = authenticationReason;
        }

        public final BiometricSourceType component1() {
            return this.biometricSourceType;
        }

        public final String component2() {
            return this.helpString;
        }

        public final AuthenticationReason component4() {
            return this.requestReason;
        }

        public final Help copy(BiometricSourceType biometricSourceType, String str, int i, AuthenticationReason authenticationReason) {
            return new Help(biometricSourceType, str, i, authenticationReason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Help)) {
                return false;
            }
            Help help = (Help) obj;
            return this.biometricSourceType == help.biometricSourceType && Intrinsics.areEqual(this.helpString, help.helpString) && this.helpCode == help.helpCode && Intrinsics.areEqual(this.requestReason, help.requestReason);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        public final int getHelpCode() {
            return this.helpCode;
        }

        public final String getHelpString() {
            return this.helpString;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            int iHashCode = this.biometricSourceType.hashCode() * 31;
            String str = this.helpString;
            return this.requestReason.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.helpCode, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        }

        public String toString() {
            return "Help(biometricSourceType=" + this.biometricSourceType + ", helpString=" + this.helpString + ", helpCode=" + this.helpCode + ", requestReason=" + this.requestReason + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Idle implements AuthenticationState {
        private final BiometricSourceType biometricSourceType;
        private final AuthenticationReason requestReason;

        public Idle(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason) {
            this.biometricSourceType = biometricSourceType;
            this.requestReason = authenticationReason;
        }

        public final BiometricSourceType component1() {
            return this.biometricSourceType;
        }

        public final AuthenticationReason component2() {
            return this.requestReason;
        }

        public final Idle copy(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason) {
            return new Idle(biometricSourceType, authenticationReason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Idle)) {
                return false;
            }
            Idle idle = (Idle) obj;
            return this.biometricSourceType == idle.biometricSourceType && Intrinsics.areEqual(this.requestReason, idle.requestReason);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            BiometricSourceType biometricSourceType = this.biometricSourceType;
            return this.requestReason.hashCode() + ((biometricSourceType == null ? 0 : biometricSourceType.hashCode()) * 31);
        }

        public String toString() {
            return "Idle(biometricSourceType=" + this.biometricSourceType + ", requestReason=" + this.requestReason + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Started implements AuthenticationState {
        private final BiometricSourceType biometricSourceType;
        private final AuthenticationReason requestReason;

        public Started(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason) {
            this.biometricSourceType = biometricSourceType;
            this.requestReason = authenticationReason;
        }

        public final BiometricSourceType component1() {
            return this.biometricSourceType;
        }

        public final AuthenticationReason component2() {
            return this.requestReason;
        }

        public final Started copy(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason) {
            return new Started(biometricSourceType, authenticationReason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Started)) {
                return false;
            }
            Started started = (Started) obj;
            return this.biometricSourceType == started.biometricSourceType && Intrinsics.areEqual(this.requestReason, started.requestReason);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            return this.requestReason.hashCode() + (this.biometricSourceType.hashCode() * 31);
        }

        public String toString() {
            return "Started(biometricSourceType=" + this.biometricSourceType + ", requestReason=" + this.requestReason + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Stopped implements AuthenticationState {
        private final BiometricSourceType biometricSourceType;
        private final AuthenticationReason requestReason;

        public Stopped(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason) {
            this.biometricSourceType = biometricSourceType;
            this.requestReason = authenticationReason;
        }

        public final BiometricSourceType component1() {
            return this.biometricSourceType;
        }

        public final AuthenticationReason component2() {
            return this.requestReason;
        }

        public final Stopped copy(BiometricSourceType biometricSourceType, AuthenticationReason authenticationReason) {
            return new Stopped(biometricSourceType, authenticationReason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Stopped)) {
                return false;
            }
            Stopped stopped = (Stopped) obj;
            return this.biometricSourceType == stopped.biometricSourceType && Intrinsics.areEqual(this.requestReason, stopped.requestReason);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            return this.requestReason.hashCode() + (this.biometricSourceType.hashCode() * 31);
        }

        public String toString() {
            return "Stopped(biometricSourceType=" + this.biometricSourceType + ", requestReason=" + this.requestReason + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Succeeded implements AuthenticationState {
        private final BiometricSourceType biometricSourceType;
        public final boolean isStrongBiometric;
        private final AuthenticationReason requestReason;
        public final int userId;

        public Succeeded(BiometricSourceType biometricSourceType, boolean z, AuthenticationReason authenticationReason, int i) {
            this.biometricSourceType = biometricSourceType;
            this.isStrongBiometric = z;
            this.requestReason = authenticationReason;
            this.userId = i;
        }

        public final BiometricSourceType component1() {
            return this.biometricSourceType;
        }

        public final AuthenticationReason component3() {
            return this.requestReason;
        }

        public final Succeeded copy(BiometricSourceType biometricSourceType, boolean z, AuthenticationReason authenticationReason, int i) {
            return new Succeeded(biometricSourceType, z, authenticationReason, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Succeeded)) {
                return false;
            }
            Succeeded succeeded = (Succeeded) obj;
            return this.biometricSourceType == succeeded.biometricSourceType && this.isStrongBiometric == succeeded.isStrongBiometric && Intrinsics.areEqual(this.requestReason, succeeded.requestReason) && this.userId == succeeded.userId;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.userId) + ((this.requestReason.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.biometricSourceType.hashCode() * 31, 31, this.isStrongBiometric)) * 31);
        }

        public String toString() {
            return "Succeeded(biometricSourceType=" + this.biometricSourceType + ", isStrongBiometric=" + this.isStrongBiometric + ", requestReason=" + this.requestReason + ", userId=" + this.userId + ")";
        }
    }

    BiometricSourceType getBiometricSourceType();

    AuthenticationReason getRequestReason();
}
