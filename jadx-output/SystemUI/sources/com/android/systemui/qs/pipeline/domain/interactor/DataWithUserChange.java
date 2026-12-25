package com.android.systemui.qs.pipeline.domain.interactor;

import android.content.ComponentName;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DataWithUserChange {
    private final Set<ComponentName> installedComponents;
    private final List<TileSpec> tiles;
    public final boolean userChange;
    public final int userId;

    /* JADX WARN: Multi-variable type inference failed */
    public DataWithUserChange(int i, List<? extends TileSpec> list, Set<ComponentName> set, boolean z) {
        this.userId = i;
        this.tiles = list;
        this.installedComponents = set;
        this.userChange = z;
    }

    public final List<TileSpec> component2() {
        return this.tiles;
    }

    public final Set<ComponentName> component3() {
        return this.installedComponents;
    }

    public final DataWithUserChange copy(int i, List<? extends TileSpec> list, Set<ComponentName> set, boolean z) {
        return new DataWithUserChange(i, list, set, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataWithUserChange)) {
            return false;
        }
        DataWithUserChange dataWithUserChange = (DataWithUserChange) obj;
        return this.userId == dataWithUserChange.userId && Intrinsics.areEqual(this.tiles, dataWithUserChange.tiles) && Intrinsics.areEqual(this.installedComponents, dataWithUserChange.installedComponents) && this.userChange == dataWithUserChange.userChange;
    }

    public final Set<ComponentName> getInstalledComponents() {
        return this.installedComponents;
    }

    public final List<TileSpec> getTiles() {
        return this.tiles;
    }

    public final boolean getUserChange() {
        return this.userChange;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.userChange) + ((this.installedComponents.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, 31, this.tiles)) * 31);
    }

    public String toString() {
        return "DataWithUserChange(userId=" + this.userId + ", tiles=" + this.tiles + ", installedComponents=" + this.installedComponents + ", userChange=" + this.userChange + ")";
    }
}
