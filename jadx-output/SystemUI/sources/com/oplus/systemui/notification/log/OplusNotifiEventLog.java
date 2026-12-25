package com.oplus.systemui.notification.log;

import android.service.notification.StatusBarNotification;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.EventLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotifiEventLog {
    public static final Companion Companion = new Companion();
    public static final String TYPE_ATTACH_INFO = "attachInfo";
    public static final String TYPE_GROUP = "group";
    public static final String TYPE_INTERRUPT = "interrupt";
    public static final String TYPE_NOTIFICATION_HASH = "hash";
    private final EventLog eventLog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusNotifiEventLog(EventLog eventLog) {
        this.eventLog = eventLog;
    }

    public final void log(String str, Object... objArr) {
        this.eventLog.writeEvent(36009, str, objArr);
    }

    public final void logInitNotification(ListEntry listEntry) {
        StatusBarNotification sbn;
        EventLog eventLog = this.eventLog;
        String strLogKey = NotificationUtils.logKey(listEntry);
        NotificationEntry representativeEntry = listEntry.getRepresentativeEntry();
        eventLog.writeEvent(36009, CursorUtil$$ExternalSyntheticOutline0.m("hash:", strLogKey, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, (representativeEntry == null || (sbn = representativeEntry.getSbn()) == null) ? null : sbn.getOpPkg()), Integer.valueOf(NotificationUtils.logKey(listEntry).hashCode()));
    }

    public final void logNotification(String str, ListEntry listEntry, String str2) {
        this.eventLog.writeEvent(36009, PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(NotificationUtils.logKey(listEntry).hashCode(), str, UserA11yQsShortcutsRepository.SETTING_SEPARATOR), str2);
    }
}
