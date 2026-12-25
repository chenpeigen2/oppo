package com.android.systemui.qs.tiles.impl.modes.domain.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ModesDndTileModel {
    private final String extraStatus;
    public final boolean isActivated;

    public ModesDndTileModel(boolean z, String str) {
        this.isActivated = z;
        this.extraStatus = str;
    }

    public final String component2() {
        return this.extraStatus;
    }

    public final ModesDndTileModel copy(boolean z, String str) {
        return new ModesDndTileModel(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModesDndTileModel)) {
            return false;
        }
        ModesDndTileModel modesDndTileModel = (ModesDndTileModel) obj;
        return this.isActivated == modesDndTileModel.isActivated && Intrinsics.areEqual(this.extraStatus, modesDndTileModel.extraStatus);
    }

    public final String getExtraStatus() {
        return this.extraStatus;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isActivated) * 31;
        String str = this.extraStatus;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ModesDndTileModel(isActivated=" + this.isActivated + ", extraStatus=" + this.extraStatus + ")";
    }
}
