package androidx.compose.runtime.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AtomicBoolean {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static AtomicInt m2689constructorimpl(boolean z) {
        return m2688constructorimpl(new AtomicInt(z ? 1 : 0));
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static AtomicInt m2688constructorimpl(AtomicInt atomicInt) {
        return atomicInt;
    }
}
