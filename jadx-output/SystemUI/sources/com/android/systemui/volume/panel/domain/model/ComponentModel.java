package com.android.systemui.volume.panel.domain.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ComponentModel {
    public final boolean isAvailable;
    private final String key;

    public ComponentModel(String str, boolean z) {
        this.key = str;
        this.isAvailable = z;
    }

    public final String component1() {
        return this.key;
    }

    public final ComponentModel copy(String str, boolean z) {
        return new ComponentModel(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentModel)) {
            return false;
        }
        ComponentModel componentModel = (ComponentModel) obj;
        return Intrinsics.areEqual(this.key, componentModel.key) && this.isAvailable == componentModel.isAvailable;
    }

    public final String getKey() {
        return this.key;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isAvailable) + (this.key.hashCode() * 31);
    }

    public String toString() {
        return "ComponentModel(key=" + this.key + ", isAvailable=" + this.isAvailable + ")";
    }
}
