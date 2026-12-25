package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.Edge;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DynamicSizeEdgeDetector implements SwipeSourceDetector {
    private final Function0 edgeSizeProvider;

    public DynamicSizeEdgeDetector(Function0 function0) {
        this.edgeSizeProvider = function0;
    }

    @Override // com.android.compose.animation.scene.SwipeSourceDetector
    /* renamed from: source-NDhlJko, reason: not valid java name */
    public Edge.Resolved mo4873sourceNDhlJko(long j, long j2, Density density, Orientation orientation) {
        return EdgeDetectorKt.m4874access$resolveEdgeBULR3hU(((Number) this.edgeSizeProvider.invoke()).intValue(), j, j2, orientation);
    }
}
