package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.tuner.TunerService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda13 implements TunerService.Tunable {
    public /* synthetic */ NotificationStackScrollLayoutController f$0;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.f$0;
        boolean z = NotificationStackScrollLayoutController.DEBUG;
        str.hashCode();
        if (str.equals("high_priority")) {
            notificationStackScrollLayoutController.mView.setHighPriorityBeforeSpeedBump("1".equals(str2));
        }
    }
}
