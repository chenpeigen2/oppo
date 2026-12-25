package com.android.systemui.statusbar;

import android.app.NotificationChannel;
import android.os.UserHandle;
import com.android.systemui.statusbar.NotificationListener;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationListener$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ NotificationListener f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ UserHandle f$2;
    public /* synthetic */ NotificationChannel f$3;
    public /* synthetic */ int f$4;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationListener notificationListener = this.f$0;
        String str = this.f$1;
        UserHandle userHandle = this.f$2;
        NotificationChannel notificationChannel = this.f$3;
        int i = this.f$4;
        Iterator it = notificationListener.mNotificationHandlers.iterator();
        while (it.hasNext()) {
            ((NotificationListener.NotificationHandler) it.next()).onNotificationChannelModified(str, userHandle, notificationChannel, i);
        }
    }
}
