package com.android.systemui.statusbar.notification.row.shared;

import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationContentModel {
    private final HeadsUpStatusBarModel headsUpStatusBarModel;
    private final SingleLineViewModel publicSingleLineViewModel;
    private final SingleLineViewModel singleLineViewModel;

    public NotificationContentModel(HeadsUpStatusBarModel headsUpStatusBarModel, SingleLineViewModel singleLineViewModel, SingleLineViewModel singleLineViewModel2) {
        this.headsUpStatusBarModel = headsUpStatusBarModel;
        this.singleLineViewModel = singleLineViewModel;
        this.publicSingleLineViewModel = singleLineViewModel2;
    }

    public final HeadsUpStatusBarModel component1() {
        return this.headsUpStatusBarModel;
    }

    public final SingleLineViewModel component2() {
        return this.singleLineViewModel;
    }

    public final SingleLineViewModel component3() {
        return this.publicSingleLineViewModel;
    }

    public final NotificationContentModel copy(HeadsUpStatusBarModel headsUpStatusBarModel, SingleLineViewModel singleLineViewModel, SingleLineViewModel singleLineViewModel2) {
        return new NotificationContentModel(headsUpStatusBarModel, singleLineViewModel, singleLineViewModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationContentModel)) {
            return false;
        }
        NotificationContentModel notificationContentModel = (NotificationContentModel) obj;
        return Intrinsics.areEqual(this.headsUpStatusBarModel, notificationContentModel.headsUpStatusBarModel) && Intrinsics.areEqual(this.singleLineViewModel, notificationContentModel.singleLineViewModel) && Intrinsics.areEqual(this.publicSingleLineViewModel, notificationContentModel.publicSingleLineViewModel);
    }

    public final HeadsUpStatusBarModel getHeadsUpStatusBarModel() {
        return this.headsUpStatusBarModel;
    }

    public final SingleLineViewModel getPublicSingleLineViewModel() {
        return this.publicSingleLineViewModel;
    }

    public final SingleLineViewModel getSingleLineViewModel() {
        return this.singleLineViewModel;
    }

    public final int hashCode() {
        int iHashCode = this.headsUpStatusBarModel.hashCode() * 31;
        SingleLineViewModel singleLineViewModel = this.singleLineViewModel;
        int iHashCode2 = (iHashCode + (singleLineViewModel == null ? 0 : singleLineViewModel.hashCode())) * 31;
        SingleLineViewModel singleLineViewModel2 = this.publicSingleLineViewModel;
        return iHashCode2 + (singleLineViewModel2 != null ? singleLineViewModel2.hashCode() : 0);
    }

    public String toString() {
        return "NotificationContentModel(headsUpStatusBarModel=" + this.headsUpStatusBarModel + ", singleLineViewModel=" + this.singleLineViewModel + ", publicSingleLineViewModel=" + this.publicSingleLineViewModel + ")";
    }
}
