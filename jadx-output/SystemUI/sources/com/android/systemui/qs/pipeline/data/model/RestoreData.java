package com.android.systemui.qs.pipeline.data.model;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RestoreData {
    private final Set<TileSpec> restoredAutoAddedTiles;
    private final List<TileSpec> restoredTiles;
    private final String sepRestoredTiles;
    public final int userId;

    /* JADX WARN: Multi-variable type inference failed */
    public RestoreData(List<? extends TileSpec> list, Set<? extends TileSpec> set, int i, String str) {
        this.restoredTiles = list;
        this.restoredAutoAddedTiles = set;
        this.userId = i;
        this.sepRestoredTiles = str;
    }

    public final List<TileSpec> component1() {
        return this.restoredTiles;
    }

    public final Set<TileSpec> component2() {
        return this.restoredAutoAddedTiles;
    }

    public final String component4() {
        return this.sepRestoredTiles;
    }

    public final RestoreData copy(List<? extends TileSpec> list, Set<? extends TileSpec> set, int i, String str) {
        return new RestoreData(list, set, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestoreData)) {
            return false;
        }
        RestoreData restoreData = (RestoreData) obj;
        return Intrinsics.areEqual(this.restoredTiles, restoreData.restoredTiles) && Intrinsics.areEqual(this.restoredAutoAddedTiles, restoreData.restoredAutoAddedTiles) && this.userId == restoreData.userId && Intrinsics.areEqual(this.sepRestoredTiles, restoreData.sepRestoredTiles);
    }

    public final Set<TileSpec> getRestoredAutoAddedTiles() {
        return this.restoredAutoAddedTiles;
    }

    public final List<TileSpec> getRestoredTiles() {
        return this.restoredTiles;
    }

    public final String getSepRestoredTiles() {
        return this.sepRestoredTiles;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.userId, (this.restoredAutoAddedTiles.hashCode() + (this.restoredTiles.hashCode() * 31)) * 31, 31);
        String str = this.sepRestoredTiles;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RestoreData(restoredTiles=" + this.restoredTiles + ", restoredAutoAddedTiles=" + this.restoredAutoAddedTiles + ", userId=" + this.userId + ", sepRestoredTiles=" + this.sepRestoredTiles + ")";
    }
}
