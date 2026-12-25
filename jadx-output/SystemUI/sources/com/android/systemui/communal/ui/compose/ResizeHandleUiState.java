package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.communal.ui.viewmodel.ResizeHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResizeHandleUiState {
    public final boolean canExpand;
    public final boolean canShrink;
    public final boolean isAccessibilityControlsVisible;
    private final ResizeHandle orientation;

    public ResizeHandleUiState(ResizeHandle resizeHandle, boolean z, boolean z2, boolean z3) {
        this.orientation = resizeHandle;
        this.isAccessibilityControlsVisible = z;
        this.canExpand = z2;
        this.canShrink = z3;
    }

    public final ResizeHandle component1() {
        return this.orientation;
    }

    public final ResizeHandleUiState copy(ResizeHandle resizeHandle, boolean z, boolean z2, boolean z3) {
        return new ResizeHandleUiState(resizeHandle, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResizeHandleUiState)) {
            return false;
        }
        ResizeHandleUiState resizeHandleUiState = (ResizeHandleUiState) obj;
        return this.orientation == resizeHandleUiState.orientation && this.isAccessibilityControlsVisible == resizeHandleUiState.isAccessibilityControlsVisible && this.canExpand == resizeHandleUiState.canExpand && this.canShrink == resizeHandleUiState.canShrink;
    }

    public final boolean getCanExpand() {
        return this.canExpand;
    }

    public final boolean getCanShrink() {
        return this.canShrink;
    }

    public final ResizeHandle getOrientation() {
        return this.orientation;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.canShrink) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.orientation.hashCode() * 31, 31, this.isAccessibilityControlsVisible), 31, this.canExpand);
    }

    public String toString() {
        ResizeHandle resizeHandle = this.orientation;
        StringBuilder sb = new StringBuilder("ResizeHandleUiState(orientation=");
        sb.append(resizeHandle);
        sb.append(", isAccessibilityControlsVisible=");
        sb.append(this.isAccessibilityControlsVisible);
        sb.append(", canExpand=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", canShrink=", ")", sb, this.canExpand, this.canShrink);
    }
}
