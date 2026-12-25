package com.android.systemui.statusbar.notification.row;

import android.net.Uri;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.NotificationSettingsController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationSettingsController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationSettingsController.Listener f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ String f$3;

    public /* synthetic */ NotificationSettingsController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NotificationSettingsController.Listener listener = this.f$0;
                ExpandableNotificationRowController.AnonymousClass1 anonymousClass1 = (ExpandableNotificationRowController.AnonymousClass1) listener;
                anonymousClass1.onSettingChanged(this.f$3, this.f$1, this.f$2);
                break;
            default:
                NotificationSettingsController.Listener listener2 = this.f$0;
                ExpandableNotificationRowController.AnonymousClass1 anonymousClass12 = (ExpandableNotificationRowController.AnonymousClass1) listener2;
                anonymousClass12.onSettingChanged(this.f$3, this.f$1, this.f$2);
                break;
        }
    }
}
