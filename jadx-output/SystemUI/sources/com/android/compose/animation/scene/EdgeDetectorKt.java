package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.Edge;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class EdgeDetectorKt {
    private static final FixedSizeEdgeDetector DefaultEdgeDetector;

    static {
        float fM4514constructorimpl = Dp.m4514constructorimpl(40.0f);
        FixedSizeEdgeDetector fixedSizeEdgeDetector = new FixedSizeEdgeDetector();
        fixedSizeEdgeDetector.size = fM4514constructorimpl;
        VarHandle.storeStoreFence();
        DefaultEdgeDetector = fixedSizeEdgeDetector;
    }

    /* renamed from: access$resolveEdge-BULR3hU, reason: not valid java name */
    public static final Edge.Resolved m4874access$resolveEdgeBULR3hU(int i, long j, long j2, Orientation orientation) {
        int i2;
        int i3;
        Edge.Resolved resolved;
        Edge.Resolved resolved2;
        int iOrdinal = orientation.ordinal();
        if (iOrdinal == 0) {
            i2 = (int) (j & 4294967295L);
            i3 = (int) (j2 & 4294967295L);
            resolved = Edge.Resolved.Top;
            resolved2 = Edge.Resolved.Bottom;
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            i2 = (int) (j >> 32);
            i3 = (int) (j2 >> 32);
            resolved = Edge.Resolved.Left;
            resolved2 = Edge.Resolved.Right;
        }
        if (i3 <= i) {
            return resolved;
        }
        if (i3 >= i2 - i) {
            return resolved2;
        }
        return null;
    }

    public static final FixedSizeEdgeDetector getDefaultEdgeDetector() {
        return DefaultEdgeDetector;
    }
}
