package com.android.wm.shell.common.pip;

import android.graphics.Rect;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface PipKeepClearAlgorithmInterface {
    default Rect adjust(PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm) {
        return pipBoundsState.getBounds();
    }

    default Rect findUnoccludedPosition(Rect rect, Set<Rect> set, Set<Rect> set2, Rect rect2) {
        return rect;
    }
}
