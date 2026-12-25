package com.android.systemui.qs.panels.ui.compose;

import com.android.compose.animation.Bounceable;
import com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BounceableInfo {
    public final boolean bounceEnd;
    private final BounceableTileViewModel bounceable;
    private final Bounceable nextTile;
    private final Bounceable previousTile;

    public BounceableInfo(BounceableTileViewModel bounceableTileViewModel, Bounceable bounceable, Bounceable bounceable2, boolean z) {
        this.bounceable = bounceableTileViewModel;
        this.previousTile = bounceable;
        this.nextTile = bounceable2;
        this.bounceEnd = z;
    }

    public final BounceableTileViewModel component1() {
        return this.bounceable;
    }

    public final Bounceable component2() {
        return this.previousTile;
    }

    public final Bounceable component3() {
        return this.nextTile;
    }

    public final BounceableInfo copy(BounceableTileViewModel bounceableTileViewModel, Bounceable bounceable, Bounceable bounceable2, boolean z) {
        return new BounceableInfo(bounceableTileViewModel, bounceable, bounceable2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BounceableInfo)) {
            return false;
        }
        BounceableInfo bounceableInfo = (BounceableInfo) obj;
        return Intrinsics.areEqual(this.bounceable, bounceableInfo.bounceable) && Intrinsics.areEqual(this.previousTile, bounceableInfo.previousTile) && Intrinsics.areEqual(this.nextTile, bounceableInfo.nextTile) && this.bounceEnd == bounceableInfo.bounceEnd;
    }

    public final boolean getBounceEnd() {
        return this.bounceEnd;
    }

    public final BounceableTileViewModel getBounceable() {
        return this.bounceable;
    }

    public final Bounceable getNextTile() {
        return this.nextTile;
    }

    public final Bounceable getPreviousTile() {
        return this.previousTile;
    }

    public final int hashCode() {
        int iHashCode = this.bounceable.hashCode() * 31;
        Bounceable bounceable = this.previousTile;
        int iHashCode2 = (iHashCode + (bounceable == null ? 0 : bounceable.hashCode())) * 31;
        Bounceable bounceable2 = this.nextTile;
        return Boolean.hashCode(this.bounceEnd) + ((iHashCode2 + (bounceable2 != null ? bounceable2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "BounceableInfo(bounceable=" + this.bounceable + ", previousTile=" + this.previousTile + ", nextTile=" + this.nextTile + ", bounceEnd=" + this.bounceEnd + ")";
    }
}
