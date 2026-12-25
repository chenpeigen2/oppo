package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.content.Context;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FluidBannerPlacementAdapter extends CustomOverlayPlacementAdapterBase {
    public static final Companion Companion = new Companion();
    private final OverlayMenuPlacement placement;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FluidBannerPlacementAdapter(Context context, OplusCustomViewCloner oplusCustomViewCloner) {
        super(context, oplusCustomViewCloner);
        this.placement = OverlayMenuPlacement.FLUID_BANNER;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public final long dismissPanelDurationMs() {
        return 200L;
    }

    @Override // com.oplus.systemui.statusbar.notification.customcard.popupmenu.CustomOverlayPlacementAdapterBase, com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public OverlayMenuPlacement getPlacement() {
        return this.placement;
    }
}
