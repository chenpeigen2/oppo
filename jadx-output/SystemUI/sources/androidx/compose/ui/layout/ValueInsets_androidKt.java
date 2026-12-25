package androidx.compose.ui.layout;

import androidx.core.graphics.Insets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ValueInsets_androidKt {
    public static final long ValueInsets(Insets insets) {
        return (insets.left << 48) | (insets.top << 32) | (insets.right << 16) | insets.bottom;
    }

    public static final long getUnsetValueInsets() {
        return -1L;
    }

    public static final long getZeroValueInsets() {
        return 0L;
    }
}
