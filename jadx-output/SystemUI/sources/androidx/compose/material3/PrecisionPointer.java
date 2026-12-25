package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PrecisionPointer {
    private static final MutableState shouldUsePrecisionPointerComponentSizing = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());

    public static final MutableState getShouldUsePrecisionPointerComponentSizing() {
        return shouldUsePrecisionPointerComponentSizing;
    }
}
