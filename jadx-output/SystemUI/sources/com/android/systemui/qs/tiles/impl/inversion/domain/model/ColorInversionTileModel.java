package com.android.systemui.qs.tiles.impl.inversion.domain.model;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ColorInversionTileModel {
    public boolean isEnabled;

    public final boolean equals(Object obj) {
        return (obj instanceof ColorInversionTileModel) && this.isEnabled == ((ColorInversionTileModel) obj).isEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isEnabled);
    }

    public final String toString() {
        return OplusLockIconView$$ExternalSyntheticOutline0.m("ColorInversionTileModel(isEnabled=", ")", this.isEnabled);
    }
}
