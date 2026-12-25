package com.android.systemui.keyguard.data.repository;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AodDimRepository {
    private final MutableFloatState dimAmount$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    private final MutableFloatState wallpaperDimAmount$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);

    public final float getDimAmount() {
        return this.dimAmount$delegate.getFloatValue();
    }

    public final float getWallpaperDimAmount() {
        return this.wallpaperDimAmount$delegate.getFloatValue();
    }

    public final void setDimAmount(float f) {
        ((SnapshotMutableFloatStateImpl) this.dimAmount$delegate).setFloatValue(f);
    }

    public final void setWallpaperDimAmount(float f) {
        ((SnapshotMutableFloatStateImpl) this.wallpaperDimAmount$delegate).setFloatValue(f);
    }
}
