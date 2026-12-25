package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationConversationInfo$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ View f$2;

    public /* synthetic */ NotificationConversationInfo$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                View view = this.f$0;
                View view2 = this.f$1;
                View view3 = this.f$2;
                int i = NotificationConversationInfo.$r8$clinit;
                view.setSelected(true);
                view2.setSelected(false);
                view3.setSelected(false);
                break;
            case 1:
                View view4 = this.f$0;
                View view5 = this.f$1;
                View view6 = this.f$2;
                int i2 = NotificationConversationInfo.$r8$clinit;
                view4.setSelected(false);
                view5.setSelected(false);
                view6.setSelected(true);
                break;
            default:
                View view7 = this.f$0;
                View view8 = this.f$1;
                View view9 = this.f$2;
                int i3 = NotificationConversationInfo.$r8$clinit;
                view7.setSelected(false);
                view8.setSelected(true);
                view9.setSelected(false);
                break;
        }
    }
}
