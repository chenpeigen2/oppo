package com.oplus.systemui.notification.headsup.windowframe;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusHeadsUpNotificationInteractor {
    void dismiss(boolean z, String str, Function1 function1);

    NotificationEntry headsUpEntry();
}
