package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChannelEditorDialogController$initDialog$1$3 implements DialogInterface.OnShowListener {
    public /* synthetic */ ChannelEditorListView $listView;
    public /* synthetic */ ChannelEditorDialogController this$0;

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ChannelEditorListView channelEditorListView = this.$listView;
        if (channelEditorListView != null) {
            NotificationChannel notificationChannel = this.this$0.channel;
            notificationChannel.getClass();
            channelEditorListView.highlightChannel(notificationChannel);
        }
    }
}
