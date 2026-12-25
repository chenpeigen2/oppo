package com.android.systemui.controls.management;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ZoneNameWrapper extends ElementWrapper {
    private final CharSequence zoneName;

    public ZoneNameWrapper(CharSequence charSequence) {
        this.zoneName = charSequence;
    }

    public final CharSequence component1() {
        return this.zoneName;
    }

    public final ZoneNameWrapper copy(CharSequence charSequence) {
        return new ZoneNameWrapper(charSequence);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZoneNameWrapper) && Intrinsics.areEqual(this.zoneName, ((ZoneNameWrapper) obj).zoneName);
    }

    public final CharSequence getZoneName() {
        return this.zoneName;
    }

    public final int hashCode() {
        return this.zoneName.hashCode();
    }

    public String toString() {
        return "ZoneNameWrapper(zoneName=" + ((Object) this.zoneName) + ")";
    }
}
