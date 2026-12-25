package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChannelEditorDialogController$getDisplayableChannels$$inlined$compareBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String id;
        String id2;
        NotificationChannel notificationChannel = (NotificationChannel) obj;
        CharSequence name = notificationChannel.getName();
        if (name == null || (id = name.toString()) == null) {
            id = notificationChannel.getId();
        }
        NotificationChannel notificationChannel2 = (NotificationChannel) obj2;
        CharSequence name2 = notificationChannel2.getName();
        if (name2 == null || (id2 = name2.toString()) == null) {
            id2 = notificationChannel2.getId();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(id, id2);
    }
}
