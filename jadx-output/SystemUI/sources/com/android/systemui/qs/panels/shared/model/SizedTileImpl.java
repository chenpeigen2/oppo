package com.android.systemui.qs.panels.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SizedTileImpl implements SizedTile {
    public final Object tile;
    public final int width;

    public SizedTileImpl(Object obj, int i) {
        this.tile = obj;
        this.width = i;
    }

    public final SizedTileImpl copy(Object obj, int i) {
        return new SizedTileImpl(obj, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizedTileImpl)) {
            return false;
        }
        SizedTileImpl sizedTileImpl = (SizedTileImpl) obj;
        return Intrinsics.areEqual(this.tile, sizedTileImpl.tile) && this.width == sizedTileImpl.width;
    }

    @Override // com.android.systemui.qs.panels.shared.model.SizedTile
    public Object getTile() {
        return this.tile;
    }

    @Override // com.android.systemui.qs.panels.shared.model.SizedTile
    public int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        Object obj = this.tile;
        return Integer.hashCode(this.width) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public String toString() {
        return "SizedTileImpl(tile=" + this.tile + ", width=" + this.width + ")";
    }
}
