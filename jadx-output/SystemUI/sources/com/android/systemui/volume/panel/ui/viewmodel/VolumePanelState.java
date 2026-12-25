package com.android.systemui.volume.panel.ui.viewmodel;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelState {
    public final boolean isLargeScreen;
    public final int orientation;

    public VolumePanelState(int i, boolean z) {
        this.orientation = i;
        this.isLargeScreen = z;
        if (i == 1 || i == 2 || i == 0 || i == 3) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown orientation: "));
        throw null;
    }

    public final VolumePanelState copy(int i, boolean z) {
        return new VolumePanelState(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumePanelState)) {
            return false;
        }
        VolumePanelState volumePanelState = (VolumePanelState) obj;
        return this.orientation == volumePanelState.orientation && this.isLargeScreen == volumePanelState.isLargeScreen;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isLargeScreen) + (Integer.hashCode(this.orientation) * 31);
    }

    public String toString() {
        return "VolumePanelState(orientation=" + this.orientation + ", isLargeScreen=" + this.isLargeScreen + ")";
    }
}
