package kotlin;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class LazyKt__LazyJVMKt {
    public static <T> Lazy lazy(LazyThreadSafetyMode lazyThreadSafetyMode, Function0 function0) {
        int iOrdinal = lazyThreadSafetyMode.ordinal();
        if (iOrdinal == 0) {
            return new SynchronizedLazyImpl(function0, null);
        }
        if (iOrdinal == 1) {
            return new SafePublicationLazyImpl(function0);
        }
        if (iOrdinal == 2) {
            return new UnsafeLazyImpl(function0);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static <T> Lazy lazy(Function0 function0) {
        return new SynchronizedLazyImpl(function0, null);
    }

    public static final <T> Lazy lazy(Object obj, Function0 function0) {
        return new SynchronizedLazyImpl(function0, obj);
    }
}
