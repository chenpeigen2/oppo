package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.wm.shell.bubbles.Bubbles;
import java.util.Optional;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PeekAlreadyBubbledSuppressor extends VisualInterruptionFilter {
    private final Optional<Bubbles> bubbles;
    private final StatusBarStateController statusBarStateController;

    public PeekAlreadyBubbledSuppressor(StatusBarStateController statusBarStateController, Optional<Bubbles> optional) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PEEK), "already bubbled");
        this.statusBarStateController = statusBarStateController;
        this.bubbles = optional;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public boolean shouldSuppress(NotificationEntry notificationEntry) {
        if (this.statusBarStateController.getState() != 0) {
            return false;
        }
        Optional<U> map = this.bubbles.map(PeekAlreadyBubbledSuppressor$shouldSuppress$bubblesCanShowNotification$1.INSTANCE);
        return notificationEntry.isBubble() && ((Boolean) (map.isPresent() ? map.get() : Boolean.FALSE)).booleanValue();
    }
}
