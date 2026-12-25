package com.android.systemui.statusbar.notification.row;

import com.android.internal.logging.UiEventLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
enum NotificationFeedbackEvent implements UiEventLogger.UiEventEnum {
    NOTIFICATION_FEEDBACK_BUNDLE(2280),
    NOTIFICATION_FEEDBACK_CONVERSATION(2281);

    private final int mId;

    NotificationFeedbackEvent(int i) {
        this.mId = i;
    }

    public int getId() {
        return this.mId;
    }
}
