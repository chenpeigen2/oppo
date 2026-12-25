package com.android.systemui.statusbar.policy;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.res.Resources;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RemoteInputViewControllerImpl$onSendRemoteInputListener$1 implements Runnable {
    public /* synthetic */ RemoteInputViewControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        RemoteInput remoteInput = this.this$0.getRemoteInput();
        RemoteInputViewControllerImpl remoteInputViewControllerImpl = this.this$0;
        if (remoteInput == null) {
            Log.e("RemoteInput", "cannot send remote input, RemoteInput data is null");
            return;
        }
        PendingIntent pendingIntent = remoteInputViewControllerImpl.getPendingIntent();
        RemoteInputViewControllerImpl remoteInputViewControllerImpl2 = this.this$0;
        if (pendingIntent == null) {
            Log.e("RemoteInput", "cannot send remote input, PendingIntent is null");
        } else {
            RemoteInputViewControllerImpl.access$sendRemoteInput(this.this$0, pendingIntent, RemoteInputViewControllerImpl.access$prepareRemoteInput(remoteInputViewControllerImpl2, remoteInput));
        }
    }
}
