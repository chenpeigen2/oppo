package com.android.systemui.statusbar.notification.shared;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ActiveNotificationGroupModel extends ActiveNotificationEntryModel {
    private final List<ActiveNotificationModel> children;
    private final String key;
    private final ActiveNotificationModel summary;

    public ActiveNotificationGroupModel(String str, ActiveNotificationModel activeNotificationModel, List<ActiveNotificationModel> list) {
        this.key = str;
        this.summary = activeNotificationModel;
        this.children = list;
    }

    public final String component1() {
        return this.key;
    }

    public final ActiveNotificationModel component2() {
        return this.summary;
    }

    public final List<ActiveNotificationModel> component3() {
        return this.children;
    }

    public final ActiveNotificationGroupModel copy(String str, ActiveNotificationModel activeNotificationModel, List<ActiveNotificationModel> list) {
        return new ActiveNotificationGroupModel(str, activeNotificationModel, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveNotificationGroupModel)) {
            return false;
        }
        ActiveNotificationGroupModel activeNotificationGroupModel = (ActiveNotificationGroupModel) obj;
        return Intrinsics.areEqual(this.key, activeNotificationGroupModel.key) && Intrinsics.areEqual(this.summary, activeNotificationGroupModel.summary) && Intrinsics.areEqual(this.children, activeNotificationGroupModel.children);
    }

    public final List<ActiveNotificationModel> getChildren() {
        return this.children;
    }

    public final String getKey() {
        return this.key;
    }

    public final ActiveNotificationModel getSummary() {
        return this.summary;
    }

    public final int hashCode() {
        return this.children.hashCode() + ((this.summary.hashCode() + (this.key.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.key;
        ActiveNotificationModel activeNotificationModel = this.summary;
        List<ActiveNotificationModel> list = this.children;
        StringBuilder sb = new StringBuilder("ActiveNotificationGroupModel(key=");
        sb.append(str);
        sb.append(", summary=");
        sb.append(activeNotificationModel);
        sb.append(", children=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list, ")");
    }
}
