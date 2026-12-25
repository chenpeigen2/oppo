package com.android.systemui.statusbar.notification.logging.dagger;

import com.android.app.tracing.TrackGroupUtils;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationsLogModule {
    public static final NotificationsLogModule INSTANCE = new NotificationsLogModule();

    public static final TableLogBuffer provideNotificationAlphaTableLogBuffer(TableLogBufferFactory tableLogBufferFactory) {
        return tableLogBufferFactory.create("NotificationAlphaTableLog", 1000);
    }

    public final LogBuffer provideNotifInflationLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifInflationLog", 500, false, TrackGroupUtils.trackGroup("Notification pipeline", "NotifInflationLog"), 12);
    }

    public final LogBuffer provideNotifInteractionLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifInteractionLog", 50, false, TrackGroupUtils.trackGroup("Notification pipeline", "NotifInteractionLog"), 12);
    }

    public final LogBuffer provideNotificationHeadsUpLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifHeadsUpLog", 1000, false, TrackGroupUtils.trackGroup("Notification pipeline", "NotifHeadsUpLog"), 12);
    }

    public final LogBuffer provideNotificationInterruptLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifInterruptLog", 100, false, TrackGroupUtils.trackGroup("Notification pipeline", "NotifInterruptLog"), 12);
    }

    public final LogBuffer provideNotificationLockScreenLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifLockscreenLog", 50, false, null, 24);
    }

    public final LogBuffer provideNotificationRemoteInputLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifRemoteInputLog", 50, false, null, 24);
    }

    public final LogBuffer provideNotificationRenderLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifRenderLog", 100, false, TrackGroupUtils.trackGroup("Notification pipeline", "NotifRenderLog"), 12);
    }

    public final LogBuffer provideNotificationSectionLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifSectionLog", 1000, false, null, 24);
    }

    public final LogBuffer provideNotificationsLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "NotifLog", 1000, false, TrackGroupUtils.trackGroup("Notification pipeline", "NotifLog"), 8);
    }

    public final LogBuffer provideSensitiveNotificationProtectionLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "SensitiveNotificationProtectionLog", 10, false, null, 28);
    }

    public final LogBuffer provideUnseenNotificationLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "UnseenNotifLog", 20, false, null, 24);
    }

    public final LogBuffer provideVisualStabilityLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "VisualStabilityLog", 50, false, null, 24);
    }

    public final LogBuffer providesPromotedNotificationLog(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "PromotedNotifLog", 50, false, null, 28);
    }
}
