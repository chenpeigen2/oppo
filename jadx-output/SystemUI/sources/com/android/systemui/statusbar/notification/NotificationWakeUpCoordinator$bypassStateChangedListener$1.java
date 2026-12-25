package com.android.systemui.statusbar.notification;

import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.phone.KeyguardBypassController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationWakeUpCoordinator$bypassStateChangedListener$1 implements KeyguardBypassController.OnBypassStateChangedListener {
    public /* synthetic */ NotificationWakeUpCoordinator this$0;

    @Override // com.android.systemui.statusbar.phone.KeyguardBypassController.OnBypassStateChangedListener
    public final void onBypassStateChanged(boolean z) {
        NotificationWakeUpCoordinator notificationWakeUpCoordinator = this.this$0;
        NotificationWakeUpCoordinator.Companion companion = NotificationWakeUpCoordinator.Companion;
        notificationWakeUpCoordinator.maybeClearHardDozeAmountOverrideHidingNotifs();
    }
}
