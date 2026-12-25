package com.android.systemui.authentication.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AuthenticationResultModel {
    public final boolean isDuplicate;
    public final boolean isSuccessful;
    public final long lockoutDuration;

    public AuthenticationResultModel(boolean z, long j, boolean z2) {
        this.isSuccessful = z;
        this.lockoutDuration = j;
        this.isDuplicate = z2;
    }

    /* renamed from: copy-8Mi8wO0, reason: not valid java name */
    public final AuthenticationResultModel m5481copy8Mi8wO0(boolean z, long j, boolean z2) {
        return new AuthenticationResultModel(z, j, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuthenticationResultModel) {
            AuthenticationResultModel authenticationResultModel = (AuthenticationResultModel) obj;
            if (this.isSuccessful == authenticationResultModel.isSuccessful) {
                long j = authenticationResultModel.lockoutDuration;
                Duration.Companion companion = Duration.Companion;
                if (this.lockoutDuration == j && this.isDuplicate == authenticationResultModel.isDuplicate) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: getLockoutDuration-UwyO8pc, reason: not valid java name */
    public final long m5482getLockoutDurationUwyO8pc() {
        return this.lockoutDuration;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSuccessful) * 31;
        Duration.Companion companion = Duration.Companion;
        return Boolean.hashCode(this.isDuplicate) + ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, this.lockoutDuration);
    }

    public String toString() {
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", AuthenticationResultModel$$ExternalSyntheticOutline0.m("AuthenticationResultModel(isSuccessful=", ", lockoutDuration=", Duration.m11105toStringimpl(this.lockoutDuration), this.isSuccessful, ", isDuplicate="), this.isDuplicate);
    }
}
