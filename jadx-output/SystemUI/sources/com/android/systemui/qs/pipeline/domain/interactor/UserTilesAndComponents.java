package com.android.systemui.qs.pipeline.domain.interactor;

import android.content.ComponentName;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserTilesAndComponents {
    private final Set<ComponentName> installedComponents;
    private final List<TileSpec> tiles;
    public final int userId;

    /* JADX WARN: Multi-variable type inference failed */
    public UserTilesAndComponents(int i, List<? extends TileSpec> list, Set<ComponentName> set) {
        this.userId = i;
        this.tiles = list;
        this.installedComponents = set;
    }

    public final List<TileSpec> component2() {
        return this.tiles;
    }

    public final Set<ComponentName> component3() {
        return this.installedComponents;
    }

    public final UserTilesAndComponents copy(int i, List<? extends TileSpec> list, Set<ComponentName> set) {
        return new UserTilesAndComponents(i, list, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserTilesAndComponents)) {
            return false;
        }
        UserTilesAndComponents userTilesAndComponents = (UserTilesAndComponents) obj;
        return this.userId == userTilesAndComponents.userId && Intrinsics.areEqual(this.tiles, userTilesAndComponents.tiles) && Intrinsics.areEqual(this.installedComponents, userTilesAndComponents.installedComponents);
    }

    public final Set<ComponentName> getInstalledComponents() {
        return this.installedComponents;
    }

    public final List<TileSpec> getTiles() {
        return this.tiles;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return this.installedComponents.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, 31, this.tiles);
    }

    public String toString() {
        return "UserTilesAndComponents(userId=" + this.userId + ", tiles=" + this.tiles + ", installedComponents=" + this.installedComponents + ")";
    }
}
