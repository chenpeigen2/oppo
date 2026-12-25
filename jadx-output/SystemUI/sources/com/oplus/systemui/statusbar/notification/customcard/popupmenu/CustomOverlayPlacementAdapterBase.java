package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapterKt;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CustomOverlayPlacementAdapterBase implements OverlayMenuPlacementAdapter {
    private final OplusCustomViewCloner cloner;
    private final Context context;

    public CustomOverlayPlacementAdapterBase(Context context, OplusCustomViewCloner oplusCustomViewCloner) {
        this.context = context;
        this.cloner = oplusCustomViewCloner;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public void animateCloneBack(View view, View view2) {
        OplusCustomRowCloner oplusCustomRowCloner = (OplusCustomRowCloner) this.cloner;
        oplusCustomRowCloner.getClass();
        oplusCustomRowCloner.animateTo(view, view2);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public Object cloneCard(View view, ViewBlurProxy viewBlurProxy, Continuation continuation) {
        return this.cloner.clone(view, viewBlurProxy, continuation);
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public abstract /* synthetic */ OverlayMenuPlacement getPlacement();

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public final boolean lockNsslScrolling() {
        return false;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacementAdapter
    public int panelBackgroundColor(View view) {
        return OverlayMenuPlacementAdapterKt.overlayMenuPanelBackgroundColor(this.context, false);
    }
}
