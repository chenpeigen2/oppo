package com.android.compose.gesture;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NestedScrollControlState {
    private final SnapshotStateSet activeHolders = SnapshotStateKt.mutableStateSetOf();

    public final void holdOuterScroll$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(NestedScrollControllerNode nestedScrollControllerNode) {
        this.activeHolders.add(nestedScrollControllerNode);
    }

    public final boolean isHolding$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(NestedScrollControllerNode nestedScrollControllerNode) {
        return this.activeHolders.contains(nestedScrollControllerNode);
    }

    public final boolean isOuterScrollAllowed() {
        return this.activeHolders.isEmpty();
    }

    public final void releaseOuterScroll$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(NestedScrollControllerNode nestedScrollControllerNode) {
        this.activeHolders.remove(nestedScrollControllerNode);
    }
}
