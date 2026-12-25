package com.android.systemui.statusbar;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.view.View;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRemoteInputManager$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationRemoteInputManager f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ RemoteInput[] f$2;
    public /* synthetic */ RemoteInput f$3;
    public /* synthetic */ PendingIntent f$4;
    public /* synthetic */ NotificationEntry.EditedSuggestionInfo f$5;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationRemoteInputManager notificationRemoteInputManager = this.f$0;
        View view = this.f$1;
        RemoteInput[] remoteInputArr = this.f$2;
        RemoteInput remoteInput = this.f$3;
        PendingIntent pendingIntent = this.f$4;
        NotificationEntry.EditedSuggestionInfo editedSuggestionInfo = this.f$5;
        boolean z = NotificationRemoteInputManager.ENABLE_REMOTE_INPUT;
        notificationRemoteInputManager.activateRemoteInput(view, remoteInputArr, remoteInput, pendingIntent, editedSuggestionInfo);
    }
}
