package com.oplus.systemui.notification.interruption;

import android.app.Notification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionType;
import com.oplus.systemui.notification.envelope.EnvelopeHelper;
import com.oplus.systemui.qs.tiles.EnvelopeTile;
import com.oplus.systemui.statusbar.notification.helper.HeadsUpHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PeekEnvelope extends VisualInterruptionFilter {
    private final EnvelopeHelper envelopeHelper;
    private final HeadsUpHelper headsUpHelper;
    private String reason;

    public PeekEnvelope(HeadsUpHelper headsUpHelper, EnvelopeHelper envelopeHelper) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PEEK), "suppress by envelope assistant");
        this.headsUpHelper = headsUpHelper;
        this.envelopeHelper = envelopeHelper;
        this.reason = "suppress by envelope assistant";
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter, com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public String getReason() {
        return this.reason;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public boolean shouldSuppress(NotificationEntry notificationEntry) {
        if (this.envelopeHelper.getEnvelopeAssistantStatus() == 1) {
            EnvelopeHelper envelopeHelper = this.envelopeHelper;
            Notification notification = notificationEntry.getSbn().getNotification();
            envelopeHelper.getClass();
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isLightOs() && (notification.extras.getBoolean(EnvelopeTile.TILE_SPEC, false) || notification.extras.getString("notification_source") != null)) {
                this.reason = "suppress by envelope assistant";
                return true;
            }
        }
        if (!this.headsUpHelper.getEnvelopeShow()) {
            return false;
        }
        this.reason = "suppress by os policy--envelopeShow";
        return true;
    }
}
