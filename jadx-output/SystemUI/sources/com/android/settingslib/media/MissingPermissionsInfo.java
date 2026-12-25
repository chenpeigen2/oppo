package com.android.settingslib.media;

import android.content.ComponentName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MissingPermissionsInfo {
    private final ComponentName componentName;
    private final Set<String> permissions;

    public MissingPermissionsInfo(ComponentName componentName, Set<String> set) {
        this.componentName = componentName;
        this.permissions = set;
    }

    public final ComponentName component1() {
        return this.componentName;
    }

    public final Set<String> component2() {
        return this.permissions;
    }

    public final MissingPermissionsInfo copy(ComponentName componentName, Set<String> set) {
        return new MissingPermissionsInfo(componentName, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissingPermissionsInfo)) {
            return false;
        }
        MissingPermissionsInfo missingPermissionsInfo = (MissingPermissionsInfo) obj;
        return Intrinsics.areEqual(this.componentName, missingPermissionsInfo.componentName) && Intrinsics.areEqual(this.permissions, missingPermissionsInfo.permissions);
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final Set<String> getPermissions() {
        return this.permissions;
    }

    public final int hashCode() {
        return this.permissions.hashCode() + (this.componentName.hashCode() * 31);
    }

    public String toString() {
        return "MissingPermissionsInfo(componentName=" + this.componentName + ", permissions=" + this.permissions + ")";
    }
}
