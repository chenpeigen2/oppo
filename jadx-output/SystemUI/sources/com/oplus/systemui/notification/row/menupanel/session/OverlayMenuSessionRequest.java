package com.oplus.systemui.notification.row.menupanel.session;

import android.view.View;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.systemui.notification.row.menupanel.OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0;
import com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPlacement;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuSessionRequest {
    public final boolean hapticFeedbackOnShown;
    private final OverlayMenuHost hostHint;
    private List<? extends PopupListItem> items;
    private final Function1 onAborted;
    private final Function1 onItemClick;
    private final Function0 onOutsideClick;
    private final Function0 onOverlayClosed;
    private final Function0 onShown;
    private final View originView;
    private final OverlayMenuPlacement placement;
    private final OverlayMenuTrack track;

    public /* synthetic */ OverlayMenuSessionRequest(OverlayMenuTrack overlayMenuTrack, View view, OverlayMenuPlacement overlayMenuPlacement, OverlayMenuHost overlayMenuHost, Function1 function1, Function1 function12, Function0 function0, boolean z, Function0 function02, OplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0 oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0, int i) {
        this(overlayMenuTrack, view, overlayMenuPlacement, overlayMenuHost, function1, function12, function0, (i & 128) != 0 ? true : z, function02, (i & 512) != 0 ? new OverlayMenuSessionRequest$$ExternalSyntheticLambda0() : oplusNotificationPopupMenuImpl$$ExternalSyntheticLambda0, (List<? extends PopupListItem>) CollectionsKt__CollectionsKt.emptyList());
    }

    public final OverlayMenuTrack component1() {
        return this.track;
    }

    public final Function0 component10() {
        return this.onOutsideClick;
    }

    public final List<PopupListItem> component11() {
        return this.items;
    }

    public final View component2() {
        return this.originView;
    }

    public final OverlayMenuPlacement component3() {
        return this.placement;
    }

    public final OverlayMenuHost component4() {
        return this.hostHint;
    }

    public final Function1 component5() {
        return this.onItemClick;
    }

    public final Function1 component6() {
        return this.onAborted;
    }

    public final Function0 component7() {
        return this.onShown;
    }

    public final Function0 component9() {
        return this.onOverlayClosed;
    }

    public final OverlayMenuSessionRequest copy(OverlayMenuTrack overlayMenuTrack, View view, OverlayMenuPlacement overlayMenuPlacement, OverlayMenuHost overlayMenuHost, Function1 function1, Function1 function12, Function0 function0, boolean z, Function0 function02, Function0 function03, List<? extends PopupListItem> list) {
        return new OverlayMenuSessionRequest(overlayMenuTrack, view, overlayMenuPlacement, overlayMenuHost, function1, function12, function0, z, function02, function03, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OverlayMenuSessionRequest)) {
            return false;
        }
        OverlayMenuSessionRequest overlayMenuSessionRequest = (OverlayMenuSessionRequest) obj;
        return this.track == overlayMenuSessionRequest.track && Intrinsics.areEqual(this.originView, overlayMenuSessionRequest.originView) && this.placement == overlayMenuSessionRequest.placement && this.hostHint == overlayMenuSessionRequest.hostHint && Intrinsics.areEqual(this.onItemClick, overlayMenuSessionRequest.onItemClick) && Intrinsics.areEqual(this.onAborted, overlayMenuSessionRequest.onAborted) && Intrinsics.areEqual(this.onShown, overlayMenuSessionRequest.onShown) && this.hapticFeedbackOnShown == overlayMenuSessionRequest.hapticFeedbackOnShown && Intrinsics.areEqual(this.onOverlayClosed, overlayMenuSessionRequest.onOverlayClosed) && Intrinsics.areEqual(this.onOutsideClick, overlayMenuSessionRequest.onOutsideClick) && Intrinsics.areEqual(this.items, overlayMenuSessionRequest.items);
    }

    public final boolean getHapticFeedbackOnShown() {
        return this.hapticFeedbackOnShown;
    }

    public final OverlayMenuHost getHostHint() {
        return this.hostHint;
    }

    public final List<PopupListItem> getItems() {
        return this.items;
    }

    public final Function1 getOnAborted() {
        return this.onAborted;
    }

    public final Function1 getOnItemClick() {
        return this.onItemClick;
    }

    public final Function0 getOnOutsideClick() {
        return this.onOutsideClick;
    }

    public final Function0 getOnOverlayClosed() {
        return this.onOverlayClosed;
    }

    public final Function0 getOnShown() {
        return this.onShown;
    }

    public final View getOriginView() {
        return this.originView;
    }

    public final OverlayMenuPlacement getPlacement() {
        return this.placement;
    }

    public final OverlayMenuTrack getTrack() {
        return this.track;
    }

    public final int hashCode() {
        return this.items.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.hostHint.hashCode() + ((this.placement.hashCode() + ((this.originView.hashCode() + (this.track.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.onItemClick), 31, this.onAborted), 31, this.onShown), 31, this.hapticFeedbackOnShown), 31, this.onOverlayClosed), 31, this.onOutsideClick);
    }

    public final void setItems(List<? extends PopupListItem> list) {
        this.items = list;
    }

    public String toString() {
        OverlayMenuTrack overlayMenuTrack = this.track;
        View view = this.originView;
        OverlayMenuPlacement overlayMenuPlacement = this.placement;
        OverlayMenuHost overlayMenuHost = this.hostHint;
        Function1 function1 = this.onItemClick;
        Function1 function12 = this.onAborted;
        Function0 function0 = this.onShown;
        Function0 function02 = this.onOverlayClosed;
        Function0 function03 = this.onOutsideClick;
        List<? extends PopupListItem> list = this.items;
        StringBuilder sb = new StringBuilder("OverlayMenuSessionRequest(track=");
        sb.append(overlayMenuTrack);
        sb.append(", originView=");
        sb.append(view);
        sb.append(", placement=");
        sb.append(overlayMenuPlacement);
        sb.append(", hostHint=");
        sb.append(overlayMenuHost);
        sb.append(", onItemClick=");
        sb.append(function1);
        sb.append(", onAborted=");
        sb.append(function12);
        sb.append(", onShown=");
        sb.append(function0);
        sb.append(", hapticFeedbackOnShown=");
        sb.append(this.hapticFeedbackOnShown);
        sb.append(", onOverlayClosed=");
        sb.append(function02);
        sb.append(", onOutsideClick=");
        sb.append(function03);
        sb.append(", items=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list, ")");
    }

    public OverlayMenuSessionRequest(OverlayMenuTrack overlayMenuTrack, View view, OverlayMenuPlacement overlayMenuPlacement, OverlayMenuHost overlayMenuHost, Function1 function1, Function1 function12, Function0 function0, boolean z, Function0 function02, Function0 function03, List<? extends PopupListItem> list) {
        this.track = overlayMenuTrack;
        this.originView = view;
        this.placement = overlayMenuPlacement;
        this.hostHint = overlayMenuHost;
        this.onItemClick = function1;
        this.onAborted = function12;
        this.onShown = function0;
        this.hapticFeedbackOnShown = z;
        this.onOverlayClosed = function02;
        this.onOutsideClick = function03;
        this.items = list;
    }
}
