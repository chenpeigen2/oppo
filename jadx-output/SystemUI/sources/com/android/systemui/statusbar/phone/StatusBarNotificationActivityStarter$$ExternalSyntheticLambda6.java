package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.wmshell.BubblesManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda6 implements Consumer {
    public /* synthetic */ NotificationEntry f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((BubblesManager) obj).onUserChangedBubble(this.f$0, !r1.isBubble());
    }
}
