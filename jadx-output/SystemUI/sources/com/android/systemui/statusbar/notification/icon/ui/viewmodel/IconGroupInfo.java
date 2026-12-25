package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import android.graphics.drawable.Icon;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IconGroupInfo {
    private final String groupKey;
    private final Icon sourceIcon;

    public IconGroupInfo(Icon icon, String str) {
        this.sourceIcon = icon;
        this.groupKey = str;
    }

    public final Icon component1() {
        return this.sourceIcon;
    }

    public final String component2() {
        return this.groupKey;
    }

    public final IconGroupInfo copy(Icon icon, String str) {
        return new IconGroupInfo(icon, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!IconGroupInfo.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        IconGroupInfo iconGroupInfo = (IconGroupInfo) obj;
        if (Intrinsics.areEqual(this.groupKey, iconGroupInfo.groupKey)) {
            return this.sourceIcon.sameAs(iconGroupInfo.sourceIcon);
        }
        return false;
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final Icon getSourceIcon() {
        return this.sourceIcon;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.sourceIcon.getType()) + (this.groupKey.hashCode() * 31);
        switch (this.sourceIcon.getType()) {
            case 1:
            case 5:
                return this.sourceIcon.getBitmap().hashCode() + (iHashCode * 31);
            case 2:
                int iHashCode2 = Integer.hashCode(this.sourceIcon.getResId());
                return this.sourceIcon.getResPackage().hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
            case 3:
                int iHashCode3 = Integer.hashCode(this.sourceIcon.getDataLength());
                return Integer.hashCode(this.sourceIcon.getDataOffset()) + ((iHashCode3 + (iHashCode * 31)) * 31);
            case 4:
            case 6:
                return this.sourceIcon.getUriString().hashCode() + (iHashCode * 31);
            default:
                return iHashCode;
        }
    }

    public String toString() {
        return "IconGroupInfo(sourceIcon=" + this.sourceIcon + ", groupKey=" + this.groupKey + ")";
    }
}
