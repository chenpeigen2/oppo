package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuTrack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HunAnimatingAwayOverlayMenuPolicy implements OverlayMenuPolicy {
    private final String id = "hun_animating_away";

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return overlayMenuSessionContext.getTrack() == OverlayMenuTrack.NOTIFICATION && overlayMenuSessionContext.getPlacement() == OverlayMenuPlacement.BANNER;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        View originView = overlayMenuSessionContext.getOriginView();
        ExpandableNotificationRow expandableNotificationRow = originView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) originView : null;
        if (expandableNotificationRow != null && expandableNotificationRow.mHeadsupDisappearRunning) {
            return new OverlayMenuGateResult.Deny(getId());
        }
        return OverlayMenuGateResult.Allow.INSTANCE;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public /* bridge */ /* synthetic */ void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        super.startWatching(overlayMenuSessionContext, overlayMenuInterruptSink);
    }
}
