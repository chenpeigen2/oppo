package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusKeyguardNotificationVisibilityProviderEx {
    public boolean isRankingVisibilityOverrideSecret(NotificationEntry notificationEntry) {
        return false;
    }

    public void onStartEx(Function1 function1) {
    }

    public boolean shouldForceHideNotification(NotificationEntry notificationEntry) {
        return false;
    }

    public boolean shouldHideNotification(NotificationEntry notificationEntry) {
        return false;
    }

    public boolean shouldHideSilentNotification(PipelineEntry pipelineEntry) {
        return false;
    }

    public boolean shouldShowSilentNotification() {
        return false;
    }

    public boolean shouldTryForceShowNotification(NotificationEntry notificationEntry) {
        return false;
    }
}
