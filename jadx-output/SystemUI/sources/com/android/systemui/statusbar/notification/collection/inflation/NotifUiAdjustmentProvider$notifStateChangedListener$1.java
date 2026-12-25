package com.android.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotifUiAdjustmentProvider$notifStateChangedListener$1 implements NotificationLockscreenUserManager.NotificationStateChangedListener {
    public /* synthetic */ NotifUiAdjustmentProvider this$0;

    @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.NotificationStateChangedListener
    public final void onNotificationStateChanged() {
        Iterator<E> it = this.this$0.dirtyListeners.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
