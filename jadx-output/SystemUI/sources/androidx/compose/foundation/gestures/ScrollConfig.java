package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.unit.Density;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ScrollConfig {
    /* renamed from: calculateMouseWheelScroll-8xgXZGE */
    long mo249calculateMouseWheelScroll8xgXZGE(Density density, PointerEvent pointerEvent, long j);

    default boolean isPreciseWheelScroll(PointerEvent pointerEvent) {
        return false;
    }
}
