package com.android.systemui.qs.tiles.impl.screenrecord.domain.model;

import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordTileModel {
    public final boolean isLargeScreenRecordingEnabled;
    private final ScreenRecordModel screenRecordModel;

    public ScreenRecordTileModel(ScreenRecordModel screenRecordModel, boolean z) {
        this.screenRecordModel = screenRecordModel;
        this.isLargeScreenRecordingEnabled = z;
    }

    public final ScreenRecordModel component1() {
        return this.screenRecordModel;
    }

    public final ScreenRecordTileModel copy(ScreenRecordModel screenRecordModel, boolean z) {
        return new ScreenRecordTileModel(screenRecordModel, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenRecordTileModel)) {
            return false;
        }
        ScreenRecordTileModel screenRecordTileModel = (ScreenRecordTileModel) obj;
        return Intrinsics.areEqual(this.screenRecordModel, screenRecordTileModel.screenRecordModel) && this.isLargeScreenRecordingEnabled == screenRecordTileModel.isLargeScreenRecordingEnabled;
    }

    public final ScreenRecordModel getScreenRecordModel() {
        return this.screenRecordModel;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isLargeScreenRecordingEnabled) + (this.screenRecordModel.hashCode() * 31);
    }

    public String toString() {
        return "ScreenRecordTileModel(screenRecordModel=" + this.screenRecordModel + ", isLargeScreenRecordingEnabled=" + this.isLargeScreenRecordingEnabled + ")";
    }
}
