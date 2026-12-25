package com.android.systemui.activity.data.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppVisibilityModel {
    public final boolean isAppCurrentlyVisible;
    private final Long lastAppVisibleTime;

    public AppVisibilityModel(boolean z, Long l) {
        this.isAppCurrentlyVisible = z;
        this.lastAppVisibleTime = l;
    }

    public final Long component2() {
        return this.lastAppVisibleTime;
    }

    public final AppVisibilityModel copy(boolean z, Long l) {
        return new AppVisibilityModel(z, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppVisibilityModel)) {
            return false;
        }
        AppVisibilityModel appVisibilityModel = (AppVisibilityModel) obj;
        return this.isAppCurrentlyVisible == appVisibilityModel.isAppCurrentlyVisible && Intrinsics.areEqual(this.lastAppVisibleTime, appVisibilityModel.lastAppVisibleTime);
    }

    public final Long getLastAppVisibleTime() {
        return this.lastAppVisibleTime;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isAppCurrentlyVisible) * 31;
        Long l = this.lastAppVisibleTime;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "AppVisibilityModel(isAppCurrentlyVisible=" + this.isAppCurrentlyVisible + ", lastAppVisibleTime=" + this.lastAppVisibleTime + ")";
    }
}
