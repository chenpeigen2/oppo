package com.android.systemui.media.remedia.data.model;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UpdateArtInfoModel {
    public final boolean isAppIconUpdated;
    public final boolean isBackgroundUpdated;

    public UpdateArtInfoModel(boolean z, boolean z2) {
        this.isBackgroundUpdated = z;
        this.isAppIconUpdated = z2;
    }

    public final UpdateArtInfoModel copy(boolean z, boolean z2) {
        return new UpdateArtInfoModel(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateArtInfoModel)) {
            return false;
        }
        UpdateArtInfoModel updateArtInfoModel = (UpdateArtInfoModel) obj;
        return this.isBackgroundUpdated == updateArtInfoModel.isBackgroundUpdated && this.isAppIconUpdated == updateArtInfoModel.isAppIconUpdated;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isAppIconUpdated) + (Boolean.hashCode(this.isBackgroundUpdated) * 31);
    }

    public String toString() {
        return IconProvider$$ExternalSyntheticOutline0.m("UpdateArtInfoModel(isBackgroundUpdated=", ", isAppIconUpdated=", ")", this.isBackgroundUpdated, this.isAppIconUpdated);
    }
}
