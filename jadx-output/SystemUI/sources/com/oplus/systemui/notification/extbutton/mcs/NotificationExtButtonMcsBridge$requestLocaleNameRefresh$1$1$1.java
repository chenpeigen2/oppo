package com.oplus.systemui.notification.extbutton.mcs;

import android.app.NotificationChannel;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationExtButtonMcsBridge$requestLocaleNameRefresh$1$1$1 implements Runnable {
    public /* synthetic */ Map $appNames;
    public /* synthetic */ Map $requests;
    public /* synthetic */ NotificationExtButtonMcsBridge this$0;

    @Override // java.lang.Runnable
    public final void run() {
        CharSequence name;
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.$requests.size());
        for (Map.Entry entry : this.$requests.entrySet()) {
            String str = (String) entry.getKey();
            NotificationEntry entry2 = this.this$0.notifCollection.getEntry(((StatusBarNotification) entry.getValue()).getKey());
            if (entry2 != null) {
                NotificationEntry notificationEntry = (NotificationEntry) this.this$0.groupExtButtons.get(str);
                String string = null;
                if (Intrinsics.areEqual(notificationEntry != null ? notificationEntry.getKey() : null, entry2.getKey()) && NotificationExtButtonMcsBridge.matchesGroupExtButtonKey(str, entry2.getSbn())) {
                    NotificationChannel channel = entry2.getChannel();
                    if (channel != null && (name = channel.getName()) != null) {
                        string = name.toString();
                    }
                    if (string == null) {
                        string = "";
                    }
                    linkedHashMap.put(str, TuplesKt.to(MapsKt__MapsKt.getValue(this.$appNames, str), string));
                }
            }
        }
        this.this$0.groupNamesSnapshot = MapsKt__MapsKt.toMap(linkedHashMap);
        this.this$0.api.onLocaleChange();
    }
}
