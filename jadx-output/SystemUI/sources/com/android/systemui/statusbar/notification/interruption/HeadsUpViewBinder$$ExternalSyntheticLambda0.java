package com.android.systemui.statusbar.notification.interruption;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinder;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpViewBinder$$ExternalSyntheticLambda0 implements NotifBindPipeline.BindCallback {
    public /* synthetic */ HeadsUpViewBinder f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ HeadsUpViewBinder.HeadsUpBindCallback f$2;
    public /* synthetic */ boolean f$3;

    @Override // com.android.systemui.statusbar.notification.row.NotifBindPipeline.BindCallback
    public final void onBindFinished(NotificationEntry notificationEntry) {
        HeadsUpViewBinder headsUpViewBinder = this.f$0;
        NotificationEntry notificationEntry2 = this.f$1;
        HeadsUpViewBinder.HeadsUpBindCallback headsUpBindCallback = this.f$2;
        boolean z = this.f$3;
        headsUpViewBinder.mLogger.entryBoundSuccessfully(notificationEntry2);
        ((ArrayMap) headsUpViewBinder.mOngoingBindCallbacks).remove(notificationEntry2);
        headsUpBindCallback.onHeadsUpBindFinished(notificationEntry, z);
    }
}
