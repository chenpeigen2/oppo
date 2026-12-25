package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SysIconModel {
    private final IconSource iconSource;
    private final String slot;
    private final String slotDesc;

    public SysIconModel(String str, String str2, IconSource iconSource) {
        this.slot = str;
        this.slotDesc = str2;
        this.iconSource = iconSource;
    }

    public final String component1() {
        return this.slot;
    }

    public final String component2() {
        return this.slotDesc;
    }

    public final IconSource component3() {
        return this.iconSource;
    }

    public final SysIconModel copy(String str, String str2, IconSource iconSource) {
        return new SysIconModel(str, str2, iconSource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SysIconModel)) {
            return false;
        }
        SysIconModel sysIconModel = (SysIconModel) obj;
        return Intrinsics.areEqual(this.slot, sysIconModel.slot) && Intrinsics.areEqual(this.slotDesc, sysIconModel.slotDesc) && Intrinsics.areEqual(this.iconSource, sysIconModel.iconSource);
    }

    public final IconSource getIconSource() {
        return this.iconSource;
    }

    public final String getSlot() {
        return this.slot;
    }

    public final String getSlotDesc() {
        return this.slotDesc;
    }

    public final int hashCode() {
        return this.iconSource.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.slot.hashCode() * 31, 31, this.slotDesc);
    }

    public String toString() {
        String str = this.slot;
        String str2 = this.slotDesc;
        IconSource iconSource = this.iconSource;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("SysIconModel(slot=", str, ", slotDesc=", str2, ", iconSource=");
        sbM.append(iconSource);
        sbM.append(")");
        return sbM.toString();
    }
}
