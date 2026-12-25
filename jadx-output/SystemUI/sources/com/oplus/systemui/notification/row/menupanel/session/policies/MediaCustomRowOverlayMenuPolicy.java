package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.view.View;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuTrack;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MediaCustomRowOverlayMenuPolicy implements OverlayMenuPolicy {
    private final String id = "media_custom_row";

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return overlayMenuSessionContext.getTrack() == OverlayMenuTrack.CUSTOM && overlayMenuSessionContext.getPlacement() == OverlayMenuPlacement.SHADE;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        CustomRowEntry entry;
        View originView = overlayMenuSessionContext.getOriginView();
        String serviceId = null;
        OplusCustomRow oplusCustomRow = originView instanceof OplusCustomRow ? (OplusCustomRow) originView : null;
        if (oplusCustomRow != null && (entry = oplusCustomRow.getEntry()) != null) {
            serviceId = entry.getServiceId();
        }
        return OplusCustomRow.Companion.isOplusMediaCustomRow(serviceId) ? new OverlayMenuGateResult.Deny(getId()) : OverlayMenuGateResult.Allow.INSTANCE;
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
