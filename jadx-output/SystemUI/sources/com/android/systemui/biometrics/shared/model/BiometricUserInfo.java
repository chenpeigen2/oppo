package com.android.systemui.biometrics.shared.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricUserInfo {
    public final int deviceCredentialOwnerId;
    public final int userId;
    public final int userIdForPasswordEntry;

    public BiometricUserInfo(int i, int i2, int i3) {
        this.userId = i;
        this.deviceCredentialOwnerId = i2;
        this.userIdForPasswordEntry = i3;
    }

    public final BiometricUserInfo copy(int i, int i2, int i3) {
        return new BiometricUserInfo(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricUserInfo)) {
            return false;
        }
        BiometricUserInfo biometricUserInfo = (BiometricUserInfo) obj;
        return this.userId == biometricUserInfo.userId && this.deviceCredentialOwnerId == biometricUserInfo.deviceCredentialOwnerId && this.userIdForPasswordEntry == biometricUserInfo.userIdForPasswordEntry;
    }

    public final int getDeviceCredentialOwnerId() {
        return this.deviceCredentialOwnerId;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int getUserIdForPasswordEntry() {
        return this.userIdForPasswordEntry;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userIdForPasswordEntry) + MonoSpline$$ExternalSyntheticOutline0.m(this.deviceCredentialOwnerId, Integer.hashCode(this.userId) * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.userIdForPasswordEntry, ")", FloatList$$ExternalSyntheticOutline0.m("BiometricUserInfo(userId=", this.userId, this.deviceCredentialOwnerId, ", deviceCredentialOwnerId=", ", userIdForPasswordEntry="));
    }

    public /* synthetic */ BiometricUserInfo(int i, int i2, int i3, int i4) {
        this(i, (i3 & 2) != 0 ? i : i2, i);
    }
}
