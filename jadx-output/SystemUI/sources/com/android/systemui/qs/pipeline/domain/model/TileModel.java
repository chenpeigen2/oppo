package com.android.systemui.qs.pipeline.domain.model;

import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TileModel {
    private final Expandable expandable;
    private final TileSpec spec;
    private final QSTile tile;

    public TileModel(TileSpec tileSpec, QSTile qSTile, Expandable expandable) {
        this.spec = tileSpec;
        this.tile = qSTile;
        this.expandable = expandable;
        if (Intrinsics.areEqual(tileSpec.getSpec(), qSTile.getTileSpec())) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        throw null;
    }

    public final TileSpec component1() {
        return this.spec;
    }

    public final QSTile component2() {
        return this.tile;
    }

    public final Expandable component3() {
        return this.expandable;
    }

    public final TileModel copy(TileSpec tileSpec, QSTile qSTile, Expandable expandable) {
        return new TileModel(tileSpec, qSTile, expandable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileModel)) {
            return false;
        }
        TileModel tileModel = (TileModel) obj;
        return Intrinsics.areEqual(this.spec, tileModel.spec) && Intrinsics.areEqual(this.tile, tileModel.tile) && Intrinsics.areEqual(this.expandable, tileModel.expandable);
    }

    public final Expandable getExpandable() {
        return this.expandable;
    }

    public final TileSpec getSpec() {
        return this.spec;
    }

    public final QSTile getTile() {
        return this.tile;
    }

    public final int hashCode() {
        return this.expandable.hashCode() + ((this.tile.hashCode() + (this.spec.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "TileModel(spec=" + this.spec + ", tile=" + this.tile + ", expandable=" + this.expandable + ")";
    }
}
