package com.android.systemui.statusbar.notification.row;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationInfo$$ExternalSyntheticLambda8 implements OnChannelEditorDialogFinishedListener {
    public /* synthetic */ NotificationInfo f$0;

    @Override // com.android.systemui.statusbar.notification.row.OnChannelEditorDialogFinishedListener
    public final void onChannelEditorDialogFinished() {
        NotificationInfo notificationInfo = this.f$0;
        notificationInfo.mPresentingChannelEditorDialog = false;
        notificationInfo.mGutsContainer.closeControls(notificationInfo, false);
    }
}
