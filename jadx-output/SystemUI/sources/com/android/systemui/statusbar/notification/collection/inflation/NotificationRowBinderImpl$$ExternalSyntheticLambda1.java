package com.android.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.statusbar.notification.collection.NotifInflaterImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowBinderImpl$$ExternalSyntheticLambda1 implements NotifBindPipeline.BindCallback {
    public /* synthetic */ NotificationRowBinderImpl f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ ExpandableNotificationRow f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ NotifInflaterImpl.AnonymousClass1 f$5;

    @Override // com.android.systemui.statusbar.notification.row.NotifBindPipeline.BindCallback
    public final void onBindFinished(NotificationEntry notificationEntry) {
        NotificationRowBinderImpl notificationRowBinderImpl = this.f$0;
        NotificationEntry notificationEntry2 = this.f$1;
        ExpandableNotificationRow expandableNotificationRow = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        NotifInflaterImpl.AnonymousClass1 anonymousClass1 = this.f$5;
        notificationRowBinderImpl.mLogger.logRebindComplete(notificationEntry2);
        expandableNotificationRow.setIsMinimized(z);
        expandableNotificationRow.setRedactionType(i);
        anonymousClass1.onAsyncInflationFinished();
    }
}
