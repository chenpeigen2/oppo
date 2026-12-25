package com.android.systemui.statusbar.systemstatusicons.shared.model;

import com.android.internal.statusbar.StatusBarIcon;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ExternalIconModel {
    private final StatusBarIcon icon;
    private final String slotName;

    public ExternalIconModel(String str, StatusBarIcon statusBarIcon) {
        this.slotName = str;
        this.icon = statusBarIcon;
    }

    public final String component1() {
        return this.slotName;
    }

    public final StatusBarIcon component2() {
        return this.icon;
    }

    public final ExternalIconModel copy(String str, StatusBarIcon statusBarIcon) {
        return new ExternalIconModel(str, statusBarIcon);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExternalIconModel)) {
            return false;
        }
        ExternalIconModel externalIconModel = (ExternalIconModel) obj;
        return Intrinsics.areEqual(this.slotName, externalIconModel.slotName) && Intrinsics.areEqual(this.icon, externalIconModel.icon);
    }

    public final StatusBarIcon getIcon() {
        return this.icon;
    }

    public final String getSlotName() {
        return this.slotName;
    }

    public final int hashCode() {
        return this.icon.hashCode() + (this.slotName.hashCode() * 31);
    }

    public String toString() {
        return "ExternalIconModel(slotName=" + this.slotName + ", icon=" + this.icon + ")";
    }
}
