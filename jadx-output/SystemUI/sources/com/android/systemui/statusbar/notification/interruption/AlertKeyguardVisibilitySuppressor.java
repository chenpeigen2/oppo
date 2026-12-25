package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AlertKeyguardVisibilitySuppressor extends VisualInterruptionFilter {
    private final KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider;

    public AlertKeyguardVisibilitySuppressor(KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider) {
        super(SetsKt__SetsKt.setOf((Object[]) new VisualInterruptionType[]{VisualInterruptionType.PEEK, VisualInterruptionType.PULSE, VisualInterruptionType.BUBBLE}), "hidden on keyguard");
        this.keyguardNotificationVisibilityProvider = keyguardNotificationVisibilityProvider;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public boolean shouldSuppress(NotificationEntry notificationEntry) {
        return this.keyguardNotificationVisibilityProvider.shouldHideNotification(notificationEntry);
    }
}
