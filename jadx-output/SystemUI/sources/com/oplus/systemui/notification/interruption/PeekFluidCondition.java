package com.oplus.systemui.notification.interruption;

import com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionType;
import com.oplus.systemui.statusbar.notification.stack.OplusNotificationSectionsManagerExImpl;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PeekFluidCondition extends VisualInterruptionCondition {
    private String reason;
    private final OplusNotificationSectionsManagerExImpl sectionsManagerExImpl;

    public PeekFluidCondition(OplusNotificationSectionsManagerExImpl oplusNotificationSectionsManagerExImpl) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PEEK), "peek panel state");
        this.sectionsManagerExImpl = oplusNotificationSectionsManagerExImpl;
        this.reason = "peek panel state";
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition, com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public String getReason() {
        return this.reason;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        if (this.sectionsManagerExImpl.canShowHeadsUpNotification()) {
            return false;
        }
        this.reason = "suppress by fluid can not show headsUp";
        return true;
    }
}
