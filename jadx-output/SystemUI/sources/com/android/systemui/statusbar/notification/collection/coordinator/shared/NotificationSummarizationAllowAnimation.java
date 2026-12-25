package com.android.systemui.statusbar.notification.collection.coordinator.shared;

import com.android.systemui.flags.FlagToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationSummarizationAllowAnimation {
    public static final String FLAG_NAME = "com.android.systemui.notification_summarization_allow_animation";
    public static final NotificationSummarizationAllowAnimation INSTANCE = new NotificationSummarizationAllowAnimation();

    public final FlagToken getToken() {
        return new FlagToken(FLAG_NAME, false);
    }
}
