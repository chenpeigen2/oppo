package com.google.common.base;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0;
import com.google.common.cache.CacheBuilder;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class Suppliers {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class MemoizingSupplier<T> implements Supplier, Serializable {
        private static final long serialVersionUID = 0;
        final Supplier delegate;
        public volatile transient boolean initialized;
        public transient Object lock = new Object();
        public transient Object value;

        public MemoizingSupplier(Supplier supplier) {
            this.delegate = supplier;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.lock = new Object();
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            if (!this.initialized) {
                synchronized (this.lock) {
                    try {
                        if (!this.initialized) {
                            T t = (T) this.delegate.get();
                            this.value = t;
                            this.initialized = true;
                            return t;
                        }
                    } finally {
                    }
                }
            }
            return (T) this.value;
        }

        public final String toString() {
            return PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(new StringBuilder("Suppliers.memoize("), this.initialized ? PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(new StringBuilder("<supplier that returned "), this.value, ">") : this.delegate, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NonSerializableMemoizingSupplier implements Supplier {
        public static final Suppliers$NonSerializableMemoizingSupplier$$ExternalSyntheticLambda0 SUCCESSFULLY_COMPUTED = new Suppliers$NonSerializableMemoizingSupplier$$ExternalSyntheticLambda0();
        public volatile Supplier delegate;
        public Object lock;
        public Object value;

        @Override // com.google.common.base.Supplier
        public Object get() {
            Supplier supplier = this.delegate;
            Suppliers$NonSerializableMemoizingSupplier$$ExternalSyntheticLambda0 suppliers$NonSerializableMemoizingSupplier$$ExternalSyntheticLambda0 = SUCCESSFULLY_COMPUTED;
            if (supplier != suppliers$NonSerializableMemoizingSupplier$$ExternalSyntheticLambda0) {
                synchronized (this.lock) {
                    try {
                        if (this.delegate != suppliers$NonSerializableMemoizingSupplier$$ExternalSyntheticLambda0) {
                            Object obj = this.delegate.get();
                            this.value = obj;
                            this.delegate = suppliers$NonSerializableMemoizingSupplier$$ExternalSyntheticLambda0;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return this.value;
        }

        public final String toString() {
            Object objM = this.delegate;
            StringBuilder sb = new StringBuilder("Suppliers.memoize(");
            if (objM == SUCCESSFULLY_COMPUTED) {
                objM = PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(new StringBuilder("<supplier that returned "), this.value, ">");
            }
            return PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(sb, objM, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SupplierOfInstance<T> implements Supplier, Serializable {
        private static final long serialVersionUID = 0;
        final T instance;

        /* JADX WARN: Multi-variable type inference failed */
        public SupplierOfInstance(CacheBuilder.AnonymousClass1 anonymousClass1) {
            this.instance = anonymousClass1;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof SupplierOfInstance) {
                return Objects.equal(this.instance, ((SupplierOfInstance) obj).instance);
            }
            return false;
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            return this.instance;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.instance});
        }

        public final String toString() {
            return PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(new StringBuilder("Suppliers.ofInstance("), this.instance, ")");
        }
    }

    public static Supplier memoize(Supplier supplier) {
        if ((supplier instanceof NonSerializableMemoizingSupplier) || (supplier instanceof MemoizingSupplier)) {
            return supplier;
        }
        if (supplier instanceof Serializable) {
            return new MemoizingSupplier(supplier);
        }
        NonSerializableMemoizingSupplier nonSerializableMemoizingSupplier = new NonSerializableMemoizingSupplier();
        nonSerializableMemoizingSupplier.lock = new Object();
        nonSerializableMemoizingSupplier.delegate = supplier;
        VarHandle.storeStoreFence();
        return nonSerializableMemoizingSupplier;
    }

    public static Supplier ofInstance(CacheBuilder.AnonymousClass1 anonymousClass1) {
        return new SupplierOfInstance(anonymousClass1);
    }
}
