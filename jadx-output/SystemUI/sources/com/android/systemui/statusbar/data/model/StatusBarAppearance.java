package com.android.systemui.statusbar.data.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.layout.BoundsPair;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarAppearance {
    private final List<AppearanceRegion> appearanceRegions;
    private final BoundsPair bounds;
    private final StatusBarMode mode;
    public final boolean navbarColorManagedByIme;

    public StatusBarAppearance(StatusBarMode statusBarMode, BoundsPair boundsPair, List<? extends AppearanceRegion> list, boolean z) {
        this.mode = statusBarMode;
        this.bounds = boundsPair;
        this.appearanceRegions = list;
        this.navbarColorManagedByIme = z;
    }

    public final StatusBarMode component1() {
        return this.mode;
    }

    public final BoundsPair component2() {
        return this.bounds;
    }

    public final List<AppearanceRegion> component3() {
        return this.appearanceRegions;
    }

    public final StatusBarAppearance copy(StatusBarMode statusBarMode, BoundsPair boundsPair, List<? extends AppearanceRegion> list, boolean z) {
        return new StatusBarAppearance(statusBarMode, boundsPair, list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusBarAppearance)) {
            return false;
        }
        StatusBarAppearance statusBarAppearance = (StatusBarAppearance) obj;
        return this.mode == statusBarAppearance.mode && Intrinsics.areEqual(this.bounds, statusBarAppearance.bounds) && Intrinsics.areEqual(this.appearanceRegions, statusBarAppearance.appearanceRegions) && this.navbarColorManagedByIme == statusBarAppearance.navbarColorManagedByIme;
    }

    public final List<AppearanceRegion> getAppearanceRegions() {
        return this.appearanceRegions;
    }

    public final BoundsPair getBounds() {
        return this.bounds;
    }

    public final StatusBarMode getMode() {
        return this.mode;
    }

    public final boolean getNavbarColorManagedByIme() {
        return this.navbarColorManagedByIme;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.navbarColorManagedByIme) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.bounds.hashCode() + (this.mode.hashCode() * 31)) * 31, 31, this.appearanceRegions);
    }

    public String toString() {
        return "StatusBarAppearance(mode=" + this.mode + ", bounds=" + this.bounds + ", appearanceRegions=" + this.appearanceRegions + ", navbarColorManagedByIme=" + this.navbarColorManagedByIme + ")";
    }
}
