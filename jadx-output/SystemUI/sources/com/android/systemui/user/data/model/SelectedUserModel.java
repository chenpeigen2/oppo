package com.android.systemui.user.data.model;

import android.content.pm.UserInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SelectedUserModel {
    private final SelectionStatus selectionStatus;
    private final UserInfo userInfo;

    public SelectedUserModel(UserInfo userInfo, SelectionStatus selectionStatus) {
        this.userInfo = userInfo;
        this.selectionStatus = selectionStatus;
    }

    public final UserInfo component1() {
        return this.userInfo;
    }

    public final SelectionStatus component2() {
        return this.selectionStatus;
    }

    public final SelectedUserModel copy(UserInfo userInfo, SelectionStatus selectionStatus) {
        return new SelectedUserModel(userInfo, selectionStatus);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectedUserModel)) {
            return false;
        }
        SelectedUserModel selectedUserModel = (SelectedUserModel) obj;
        return Intrinsics.areEqual(this.userInfo, selectedUserModel.userInfo) && this.selectionStatus == selectedUserModel.selectionStatus;
    }

    public final SelectionStatus getSelectionStatus() {
        return this.selectionStatus;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final int hashCode() {
        return this.selectionStatus.hashCode() + (this.userInfo.hashCode() * 31);
    }

    public String toString() {
        return "SelectedUserModel(userInfo=" + this.userInfo + ", selectionStatus=" + this.selectionStatus + ")";
    }
}
