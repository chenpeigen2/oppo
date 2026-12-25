package com.android.systemui.authentication.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AuthenticationPatternCoordinate {
    public final int x;
    public final int y;

    public AuthenticationPatternCoordinate(int i, int i2) {
        this.x = i;
        this.y = i2;
    }

    public final AuthenticationPatternCoordinate copy(int i, int i2) {
        return new AuthenticationPatternCoordinate(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationPatternCoordinate)) {
            return false;
        }
        AuthenticationPatternCoordinate authenticationPatternCoordinate = (AuthenticationPatternCoordinate) obj;
        return this.x == authenticationPatternCoordinate.x && this.y == authenticationPatternCoordinate.y;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int hashCode() {
        return Integer.hashCode(this.y) + (Integer.hashCode(this.x) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("AuthenticationPatternCoordinate(x=", this.x, this.y, ", y=", ")");
    }
}
