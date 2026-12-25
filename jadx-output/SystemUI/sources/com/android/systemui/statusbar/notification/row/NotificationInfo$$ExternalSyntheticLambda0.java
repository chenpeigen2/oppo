package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationInfo$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View f$0;
    public /* synthetic */ View f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                View view = this.f$0;
                View view2 = this.f$1;
                int i = NotificationInfo.$r8$clinit;
                view.setSelected(true);
                view2.setSelected(false);
                break;
            default:
                View view3 = this.f$0;
                View view4 = this.f$1;
                int i2 = NotificationInfo.$r8$clinit;
                view3.setSelected(false);
                view4.setSelected(true);
                break;
        }
    }
}
