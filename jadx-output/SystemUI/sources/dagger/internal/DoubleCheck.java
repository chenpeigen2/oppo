package dagger.internal;

import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DoubleCheck implements Provider, Lazy {
    public static final Object UNINITIALIZED = new Object();
    public volatile Object instance = UNINITIALIZED;
    public volatile Provider provider;

    public DoubleCheck(Provider provider) {
        this.provider = provider;
    }

    private synchronized Object getSynchronized() {
        Object obj;
        obj = this.instance;
        Object obj2 = UNINITIALIZED;
        if (obj == obj2) {
            obj = this.provider.get();
            Object obj3 = this.instance;
            if (obj3 != obj2 && obj3 != obj) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
            }
            this.instance = obj;
            this.provider = null;
        }
        return obj;
    }

    public static Lazy lazy(Provider provider) {
        if (provider instanceof Lazy) {
            return (Lazy) provider;
        }
        provider.getClass();
        return new DoubleCheck(provider);
    }

    public static DoubleCheck provider(Provider provider) {
        provider.getClass();
        return provider instanceof DoubleCheck ? (DoubleCheck) provider : new DoubleCheck(provider);
    }

    @Override // dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Object get() {
        Object obj = this.instance;
        return obj == UNINITIALIZED ? getSynchronized() : obj;
    }
}
