package androidx.core.util;

import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class Preconditions {
    public static void checkArgument(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void checkArgumentNonnegative(int i, String str) {
        if (i >= 0) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(str);
    }

    public static void checkNotNull(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    public static void checkState(String str, boolean z) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(str);
    }
}
