package com.oplus.systemui.notification.row.menupanel.overlay;

import android.view.View;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.coui.appcompat.poplist.PopupListItem;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuShowRequest {
    public static final String CAUSE_CLICK_OUTSIDE = "click_outside";
    public static final String CAUSE_ITEM_CLICK = "item_click";
    public static final String CAUSE_PANEL_DETACH = "panel_detach";
    public static final String CAUSE_POPUP_DISMISS = "popup_dismiss";
    public static final Companion Companion = new Companion();
    private final Function0 canAttach;
    public final boolean hapticFeedbackOnShown;
    private final List<PopupListItem> items;
    private final Function0 onAbandoned;
    private final Function0 onClosed;
    private final Function2 onDismissRequested;
    private final Function1 onItemClick;
    private final Function0 onOutsideClick;
    private final Function0 onShown;
    private final View originView;
    private final OverlayMenuPlacement placement;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OverlayMenuShowRequest(View view, OverlayMenuPlacement overlayMenuPlacement, List<? extends PopupListItem> list, Function1 function1, Function0 function0, Function2 function2, Function0 function02, Function0 function03, boolean z, Function0 function04, Function0 function05) {
        this.originView = view;
        this.placement = overlayMenuPlacement;
        this.items = list;
        this.onItemClick = function1;
        this.onOutsideClick = function0;
        this.onDismissRequested = function2;
        this.canAttach = function02;
        this.onShown = function03;
        this.hapticFeedbackOnShown = z;
        this.onAbandoned = function04;
        this.onClosed = function05;
    }

    public final View component1() {
        return this.originView;
    }

    public final Function0 component10() {
        return this.onAbandoned;
    }

    public final Function0 component11() {
        return this.onClosed;
    }

    public final OverlayMenuPlacement component2() {
        return this.placement;
    }

    public final List<PopupListItem> component3() {
        return this.items;
    }

    public final Function1 component4() {
        return this.onItemClick;
    }

    public final Function0 component5() {
        return this.onOutsideClick;
    }

    public final Function2 component6() {
        return this.onDismissRequested;
    }

    public final Function0 component7() {
        return this.canAttach;
    }

    public final Function0 component8() {
        return this.onShown;
    }

    public final OverlayMenuShowRequest copy(View view, OverlayMenuPlacement overlayMenuPlacement, List<? extends PopupListItem> list, Function1 function1, Function0 function0, Function2 function2, Function0 function02, Function0 function03, boolean z, Function0 function04, Function0 function05) {
        return new OverlayMenuShowRequest(view, overlayMenuPlacement, list, function1, function0, function2, function02, function03, z, function04, function05);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OverlayMenuShowRequest)) {
            return false;
        }
        OverlayMenuShowRequest overlayMenuShowRequest = (OverlayMenuShowRequest) obj;
        return Intrinsics.areEqual(this.originView, overlayMenuShowRequest.originView) && this.placement == overlayMenuShowRequest.placement && Intrinsics.areEqual(this.items, overlayMenuShowRequest.items) && Intrinsics.areEqual(this.onItemClick, overlayMenuShowRequest.onItemClick) && Intrinsics.areEqual(this.onOutsideClick, overlayMenuShowRequest.onOutsideClick) && Intrinsics.areEqual(this.onDismissRequested, overlayMenuShowRequest.onDismissRequested) && Intrinsics.areEqual(this.canAttach, overlayMenuShowRequest.canAttach) && Intrinsics.areEqual(this.onShown, overlayMenuShowRequest.onShown) && this.hapticFeedbackOnShown == overlayMenuShowRequest.hapticFeedbackOnShown && Intrinsics.areEqual(this.onAbandoned, overlayMenuShowRequest.onAbandoned) && Intrinsics.areEqual(this.onClosed, overlayMenuShowRequest.onClosed);
    }

    public final Function0 getCanAttach() {
        return this.canAttach;
    }

    public final boolean getHapticFeedbackOnShown() {
        return this.hapticFeedbackOnShown;
    }

    public final List<PopupListItem> getItems() {
        return this.items;
    }

    public final Function0 getOnAbandoned() {
        return this.onAbandoned;
    }

    public final Function0 getOnClosed() {
        return this.onClosed;
    }

    public final Function2 getOnDismissRequested() {
        return this.onDismissRequested;
    }

    public final Function1 getOnItemClick() {
        return this.onItemClick;
    }

    public final Function0 getOnOutsideClick() {
        return this.onOutsideClick;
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

    public final int hashCode() {
        return this.onClosed.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.onDismissRequested.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.placement.hashCode() + (this.originView.hashCode() * 31)) * 31, 31, this.items), 31, this.onItemClick), 31, this.onOutsideClick)) * 31, 31, this.canAttach), 31, this.onShown), 31, this.hapticFeedbackOnShown), 31, this.onAbandoned);
    }

    public String toString() {
        return "OverlayMenuShowRequest(originView=" + this.originView + ", placement=" + this.placement + ", items=" + this.items + ", onItemClick=" + this.onItemClick + ", onOutsideClick=" + this.onOutsideClick + ", onDismissRequested=" + this.onDismissRequested + ", canAttach=" + this.canAttach + ", onShown=" + this.onShown + ", hapticFeedbackOnShown=" + this.hapticFeedbackOnShown + ", onAbandoned=" + this.onAbandoned + ", onClosed=" + this.onClosed + ")";
    }
}
