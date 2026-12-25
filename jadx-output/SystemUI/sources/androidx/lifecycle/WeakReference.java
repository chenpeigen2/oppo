package androidx.lifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WeakReference {
    private final java.lang.ref.WeakReference<Object> delegate;

    public WeakReference(Object obj) {
        this.delegate = new java.lang.ref.WeakReference<>(obj);
    }

    public final Object get() {
        return this.delegate.get();
    }
}
