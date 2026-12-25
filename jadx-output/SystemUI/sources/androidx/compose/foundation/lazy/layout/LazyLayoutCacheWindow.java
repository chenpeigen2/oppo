package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.unit.Density;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LazyLayoutCacheWindow {
    default int calculateAheadWindow(Density density, int i) {
        return 0;
    }

    default int calculateBehindWindow(Density density, int i) {
        return 0;
    }
}
