package com.android.systemui.statusbar.notification;

import android.app.NotificationManager;
import android.os.UserHandle;
import android.util.Pair;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class InstantAppNotifier$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ InstantAppNotifier f$0;
    public /* synthetic */ NotificationManager f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        InstantAppNotifier instantAppNotifier = this.f$0;
        NotificationManager notificationManager = this.f$1;
        Pair pair = (Pair) obj;
        instantAppNotifier.mCurrentNotifs.remove(pair);
        notificationManager.cancelAsUser((String) pair.first, 7, new UserHandle(((Integer) pair.second).intValue()));
    }
}
