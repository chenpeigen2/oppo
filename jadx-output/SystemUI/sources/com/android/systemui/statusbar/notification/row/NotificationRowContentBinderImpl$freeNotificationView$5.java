package com.android.systemui.statusbar.notification.row;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationRowContentBinderImpl$freeNotificationView$5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow $row;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$row.getPrivateLayout().setSingleLineView(null);
                break;
            default:
                this.$row.getPublicLayout().setSingleLineView(null);
                break;
        }
    }
}
