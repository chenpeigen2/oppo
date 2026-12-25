package com.android.systemui.dreams.homecontrols.shared.model;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HomeControlsComponentInfo {
    public final boolean allowTrivialControlsOnLockscreen;
    private final ComponentName componentName;

    public HomeControlsComponentInfo(ComponentName componentName, boolean z) {
        this.componentName = componentName;
        this.allowTrivialControlsOnLockscreen = z;
    }

    public final ComponentName component1() {
        return this.componentName;
    }

    public final HomeControlsComponentInfo copy(ComponentName componentName, boolean z) {
        return new HomeControlsComponentInfo(componentName, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeControlsComponentInfo)) {
            return false;
        }
        HomeControlsComponentInfo homeControlsComponentInfo = (HomeControlsComponentInfo) obj;
        return Intrinsics.areEqual(this.componentName, homeControlsComponentInfo.componentName) && this.allowTrivialControlsOnLockscreen == homeControlsComponentInfo.allowTrivialControlsOnLockscreen;
    }

    public final boolean getAllowTrivialControlsOnLockscreen() {
        return this.allowTrivialControlsOnLockscreen;
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final int hashCode() {
        ComponentName componentName = this.componentName;
        return Boolean.hashCode(this.allowTrivialControlsOnLockscreen) + ((componentName == null ? 0 : componentName.hashCode()) * 31);
    }

    public String toString() {
        return "HomeControlsComponentInfo(componentName=" + this.componentName + ", allowTrivialControlsOnLockscreen=" + this.allowTrivialControlsOnLockscreen + ")";
    }
}
