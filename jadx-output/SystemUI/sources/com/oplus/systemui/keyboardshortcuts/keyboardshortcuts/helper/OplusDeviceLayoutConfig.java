package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusDeviceLayoutConfig {
    public final boolean isFoldOpenNavigationLayout;
    public final boolean isPortrait;
    public final int spanCount;

    public OplusDeviceLayoutConfig(int i, boolean z, boolean z2) {
        this.isPortrait = z;
        this.isFoldOpenNavigationLayout = z2;
        this.spanCount = i;
    }

    public final OplusDeviceLayoutConfig copy(boolean z, boolean z2, int i) {
        return new OplusDeviceLayoutConfig(i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusDeviceLayoutConfig)) {
            return false;
        }
        OplusDeviceLayoutConfig oplusDeviceLayoutConfig = (OplusDeviceLayoutConfig) obj;
        return this.isPortrait == oplusDeviceLayoutConfig.isPortrait && this.isFoldOpenNavigationLayout == oplusDeviceLayoutConfig.isFoldOpenNavigationLayout && this.spanCount == oplusDeviceLayoutConfig.spanCount;
    }

    public final int getSpanCount() {
        return this.spanCount;
    }

    public final int hashCode() {
        return Integer.hashCode(this.spanCount) + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isPortrait) * 31, 31, this.isFoldOpenNavigationLayout);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.spanCount, ")", TextFieldImplKt$$ExternalSyntheticOutline0.m("OplusDeviceLayoutConfig(isPortrait=", ", isFoldOpenNavigationLayout=", ", spanCount=", this.isPortrait, this.isFoldOpenNavigationLayout));
    }
}
