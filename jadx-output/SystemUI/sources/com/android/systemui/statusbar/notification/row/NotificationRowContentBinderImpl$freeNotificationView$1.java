package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationRowContentBinderImpl$freeNotificationView$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ NotificationRowContentBinderImpl this$0;

    public /* synthetic */ NotificationRowContentBinderImpl$freeNotificationView$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$row.getPrivateLayout().setContractedChild(null);
                ((NotifRemoteViewCacheImpl) this.this$0.remoteViewCache).removeCachedView(this.$entry, 1);
                break;
            case 1:
                this.$row.getPrivateLayout().setExpandedChild(null);
                ((NotifRemoteViewCacheImpl) this.this$0.remoteViewCache).removeCachedView(this.$entry, 2);
                break;
            case 2:
                this.$row.getPrivateLayout().setHeadsUpChild(null);
                ((NotifRemoteViewCacheImpl) this.this$0.remoteViewCache).removeCachedView(this.$entry, 4);
                this.$row.getPrivateLayout().setHeadsUpInflatedSmartReplies(null);
                break;
            default:
                this.$row.getPublicLayout().setContractedChild(null);
                ((NotifRemoteViewCacheImpl) this.this$0.remoteViewCache).removeCachedView(this.$entry, 8);
                break;
        }
    }
}
