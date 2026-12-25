package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.Edge;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FixedSizeEdgeDetector implements SwipeSourceDetector {
    public float size;

    /* renamed from: getSize-D9Ej5fM, reason: not valid java name */
    public final float m4895getSizeD9Ej5fM() {
        return this.size;
    }

    @Override // com.android.compose.animation.scene.SwipeSourceDetector
    /* renamed from: source-NDhlJko */
    public Edge.Resolved mo4873sourceNDhlJko(long j, long j2, Density density, Orientation orientation) {
        return EdgeDetectorKt.m4874access$resolveEdgeBULR3hU((int) density.mo239toPx0680j_4(this.size), j, j2, orientation);
    }
}
