package com.android.systemui.statusbar.policy.domain.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenModeInfo {
    private final Icon.Loaded icon;
    private final String id;
    private final String name;

    public ZenModeInfo(String str, String str2, Icon.Loaded loaded) {
        this.id = str;
        this.name = str2;
        this.icon = loaded;
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final Icon.Loaded component3() {
        return this.icon;
    }

    public final ZenModeInfo copy(String str, String str2, Icon.Loaded loaded) {
        return new ZenModeInfo(str, str2, loaded);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZenModeInfo)) {
            return false;
        }
        ZenModeInfo zenModeInfo = (ZenModeInfo) obj;
        return Intrinsics.areEqual(this.id, zenModeInfo.id) && Intrinsics.areEqual(this.name, zenModeInfo.name) && Intrinsics.areEqual(this.icon, zenModeInfo.icon);
    }

    public final Icon.Loaded getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        return this.icon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        Icon.Loaded loaded = this.icon;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ZenModeInfo(id=", str, ", name=", str2, ", icon=");
        sbM.append(loaded);
        sbM.append(")");
        return sbM.toString();
    }
}
