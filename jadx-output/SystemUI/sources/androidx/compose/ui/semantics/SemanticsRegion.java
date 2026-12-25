package androidx.compose.ui.semantics;

import androidx.compose.ui.unit.IntRect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SemanticsRegion {
    boolean difference(IntRect intRect);

    IntRect getBounds();

    boolean intersect(SemanticsRegion semanticsRegion);

    void set(IntRect intRect);
}
