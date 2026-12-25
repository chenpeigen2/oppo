package androidx.collection.internal;

import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RuntimeHelpersKt {
    public static final void checkPrecondition(boolean z, Function0 function0) {
        if (z) {
            return;
        }
        throwIllegalStateException((String) function0.invoke());
    }

    public static final void requirePrecondition(boolean z, Function0 function0) {
        if (z) {
            return;
        }
        throwIllegalArgumentException((String) function0.invoke());
    }

    public static final void throwIllegalArgumentException(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void throwIllegalStateException(String str) {
        throw new IllegalStateException(str);
    }

    public static final void throwIndexOutOfBoundsException(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static final void throwNoSuchElementException(String str) {
        throw new NoSuchElementException(str);
    }

    public static final Void throwNoSuchElementExceptionForInline(String str) {
        throw new NoSuchElementException(str);
    }
}
