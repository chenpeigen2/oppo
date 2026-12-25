package com.oplus.systemui.seedlingservice.flashlight;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CapsuleData {
    private final Icon firstIcon;
    private final CapsuleTitle lastTitle;
    private final String type;

    public /* synthetic */ CapsuleData(String str, Icon icon, CapsuleTitle capsuleTitle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "t_sym" : str, icon, capsuleTitle);
    }

    public static /* synthetic */ CapsuleData copy$default(CapsuleData capsuleData, String str, Icon icon, CapsuleTitle capsuleTitle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = capsuleData.type;
        }
        if ((i & 2) != 0) {
            icon = capsuleData.firstIcon;
        }
        if ((i & 4) != 0) {
            capsuleTitle = capsuleData.lastTitle;
        }
        return capsuleData.copy(str, icon, capsuleTitle);
    }

    public final String component1() {
        return this.type;
    }

    public final Icon component2() {
        return this.firstIcon;
    }

    public final CapsuleTitle component3() {
        return this.lastTitle;
    }

    public final CapsuleData copy(String str, Icon icon, CapsuleTitle capsuleTitle) {
        return new CapsuleData(str, icon, capsuleTitle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapsuleData)) {
            return false;
        }
        CapsuleData capsuleData = (CapsuleData) obj;
        return Intrinsics.areEqual(this.type, capsuleData.type) && Intrinsics.areEqual(this.firstIcon, capsuleData.firstIcon) && Intrinsics.areEqual(this.lastTitle, capsuleData.lastTitle);
    }

    public final Icon getFirstIcon() {
        return this.firstIcon;
    }

    public final CapsuleTitle getLastTitle() {
        return this.lastTitle;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.lastTitle.hashCode() + ((this.firstIcon.hashCode() + (this.type.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "CapsuleData(type=" + this.type + ", firstIcon=" + this.firstIcon + ", lastTitle=" + this.lastTitle + ")";
    }

    public CapsuleData(String str, Icon icon, CapsuleTitle capsuleTitle) {
        this.type = str;
        this.firstIcon = icon;
        this.lastTitle = capsuleTitle;
    }
}
