package androidx.core.util;

import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ObjectsCompat {
    public static void requireNonNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ViewKt$$ExternalSyntheticBUOutline0.m(str);
    }
}
