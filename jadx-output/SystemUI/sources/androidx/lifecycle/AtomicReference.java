package androidx.lifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AtomicReference {
    private final java.util.concurrent.atomic.AtomicReference<Object> base = new java.util.concurrent.atomic.AtomicReference<>(null);

    public final boolean compareAndSet(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl) {
        return this.base.compareAndSet(null, lifecycleCoroutineScopeImpl);
    }

    public final Object get() {
        return this.base.get();
    }
}
