package com.android.systemui.statusbar.pipeline.wifi.ui.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WifiTileIconModel {
    public final int resId;

    public WifiTileIconModel(int i) {
        this.resId = i;
    }

    public final WifiTileIconModel copy(int i) {
        return new WifiTileIconModel(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WifiTileIconModel) && this.resId == ((WifiTileIconModel) obj).resId;
    }

    public final int getResId() {
        return this.resId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.resId);
    }

    public String toString() {
        return ActionsConstraints$$ExternalSyntheticOutline0.m(this.resId, "WifiTileIconModel(resId=", ")");
    }
}
