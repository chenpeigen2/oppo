package com.oplus.systemui.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionType;
import com.oplus.systemui.statusbar.notification.helper.HeadsUpHelper;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PeekOplusFilter extends VisualInterruptionFilter {
    private final HeadsUpHelper headsUpHelper;
    private String reason;

    public PeekOplusFilter(HeadsUpHelper headsUpHelper) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PEEK), "oplus reason");
        this.headsUpHelper = headsUpHelper;
        this.reason = "oplus reason";
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter, com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public String getReason() {
        return this.reason;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public boolean shouldSuppress(NotificationEntry notificationEntry) {
        if (notificationEntry.getImportance() < 4) {
            this.reason = "suppress by not important enough";
            return true;
        }
        if (this.headsUpHelper.suppress(notificationEntry.getSbn())) {
            this.reason = "suppress by headsUp suppress";
            return true;
        }
        if (this.headsUpHelper.getImportance(notificationEntry) < 4) {
            this.reason = "suppress by small app not important enough";
            return true;
        }
        if (!this.headsUpHelper.suppressForThirdPartInCall(notificationEntry.getSbn())) {
            return false;
        }
        this.reason = "suppress by thirdPartInCall";
        return true;
    }
}
