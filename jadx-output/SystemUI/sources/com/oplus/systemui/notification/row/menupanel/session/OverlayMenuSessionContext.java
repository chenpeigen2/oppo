package com.oplus.systemui.notification.row.menupanel.session;

import android.view.View;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuSessionContext {
    private final OverlayMenuHost host;
    private final List<PopupListItem> items;
    private final View originView;
    private final OverlayMenuPhase phase;
    private final OverlayMenuPlacement placement;
    private final OverlayMenuTrack track;

    /* JADX WARN: Multi-variable type inference failed */
    public OverlayMenuSessionContext(OverlayMenuTrack overlayMenuTrack, OverlayMenuPlacement overlayMenuPlacement, OverlayMenuHost overlayMenuHost, View view, List<? extends PopupListItem> list, OverlayMenuPhase overlayMenuPhase) {
        this.track = overlayMenuTrack;
        this.placement = overlayMenuPlacement;
        this.host = overlayMenuHost;
        this.originView = view;
        this.items = list;
        this.phase = overlayMenuPhase;
    }

    public final OverlayMenuTrack component1() {
        return this.track;
    }

    public final OverlayMenuPlacement component2() {
        return this.placement;
    }

    public final OverlayMenuHost component3() {
        return this.host;
    }

    public final View component4() {
        return this.originView;
    }

    public final List<PopupListItem> component5() {
        return this.items;
    }

    public final OverlayMenuPhase component6() {
        return this.phase;
    }

    public final OverlayMenuSessionContext copy(OverlayMenuTrack overlayMenuTrack, OverlayMenuPlacement overlayMenuPlacement, OverlayMenuHost overlayMenuHost, View view, List<? extends PopupListItem> list, OverlayMenuPhase overlayMenuPhase) {
        return new OverlayMenuSessionContext(overlayMenuTrack, overlayMenuPlacement, overlayMenuHost, view, list, overlayMenuPhase);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OverlayMenuSessionContext)) {
            return false;
        }
        OverlayMenuSessionContext overlayMenuSessionContext = (OverlayMenuSessionContext) obj;
        return this.track == overlayMenuSessionContext.track && this.placement == overlayMenuSessionContext.placement && this.host == overlayMenuSessionContext.host && Intrinsics.areEqual(this.originView, overlayMenuSessionContext.originView) && Intrinsics.areEqual(this.items, overlayMenuSessionContext.items) && this.phase == overlayMenuSessionContext.phase;
    }

    public final OverlayMenuHost getHost() {
        return this.host;
    }

    public final List<PopupListItem> getItems() {
        return this.items;
    }

    public final View getOriginView() {
        return this.originView;
    }

    public final OverlayMenuPhase getPhase() {
        return this.phase;
    }

    public final OverlayMenuPlacement getPlacement() {
        return this.placement;
    }

    public final OverlayMenuTrack getTrack() {
        return this.track;
    }

    public final int hashCode() {
        return this.phase.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.originView.hashCode() + ((this.host.hashCode() + ((this.placement.hashCode() + (this.track.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.items);
    }

    public String toString() {
        return "OverlayMenuSessionContext(track=" + this.track + ", placement=" + this.placement + ", host=" + this.host + ", originView=" + this.originView + ", items=" + this.items + ", phase=" + this.phase + ")";
    }
}
