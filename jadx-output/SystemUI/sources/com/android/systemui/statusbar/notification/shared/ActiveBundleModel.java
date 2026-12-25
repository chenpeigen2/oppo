package com.android.systemui.statusbar.notification.shared;

import android.graphics.drawable.Icon;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ActiveBundleModel extends ActivePipelineEntryModel {
    private final List<ActiveNotificationEntryModel> children;
    private final Icon icon;
    private final String key;

    /* JADX WARN: Multi-variable type inference failed */
    public ActiveBundleModel(String str, Icon icon, List<? extends ActiveNotificationEntryModel> list) {
        this.key = str;
        this.icon = icon;
        this.children = list;
    }

    public final String component1() {
        return this.key;
    }

    public final Icon component2() {
        return this.icon;
    }

    public final List<ActiveNotificationEntryModel> component3() {
        return this.children;
    }

    public final ActiveBundleModel copy(String str, Icon icon, List<? extends ActiveNotificationEntryModel> list) {
        return new ActiveBundleModel(str, icon, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveBundleModel)) {
            return false;
        }
        ActiveBundleModel activeBundleModel = (ActiveBundleModel) obj;
        return Intrinsics.areEqual(this.key, activeBundleModel.key) && Intrinsics.areEqual(this.icon, activeBundleModel.icon) && Intrinsics.areEqual(this.children, activeBundleModel.children);
    }

    public final List<ActiveNotificationEntryModel> getChildren() {
        return this.children;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getKey() {
        return this.key;
    }

    public final int hashCode() {
        return this.children.hashCode() + ((this.icon.hashCode() + (this.key.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.key;
        Icon icon = this.icon;
        List<ActiveNotificationEntryModel> list = this.children;
        StringBuilder sb = new StringBuilder("ActiveBundleModel(key=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", children=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list, ")");
    }
}
