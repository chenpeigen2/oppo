package kotlin;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class SafePublicationLazyImpl<T> implements Lazy, Serializable {
    public static final Companion Companion = new Companion();
    public static final AtomicReferenceFieldUpdater valueUpdater = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    public static final /* synthetic */ long valueUpdater$offset = SafePublicationLazyImplAtomicFieldUpdaterHelper.unsafe.objectFieldOffset(SafePublicationLazyImpl.class.getDeclaredField("_value"));
    private volatile Object _value;

    /* renamed from: final, reason: not valid java name */
    private final Object f121final;
    private volatile Function0 initializer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public SafePublicationLazyImpl(Function0 function0) {
        this.initializer = function0;
        UNINITIALIZED_VALUE uninitialized_value = UNINITIALIZED_VALUE.INSTANCE;
        this._value = uninitialized_value;
        this.f121final = uninitialized_value;
    }

    private static /* synthetic */ void getFinal$annotations() {
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // kotlin.Lazy
    public T getValue() {
        SafePublicationLazyImpl<T> safePublicationLazyImpl;
        T t = (T) this._value;
        UNINITIALIZED_VALUE uninitialized_value = UNINITIALIZED_VALUE.INSTANCE;
        if (t != uninitialized_value) {
            return t;
        }
        Function0 function0 = this.initializer;
        if (function0 != null) {
            T t2 = (T) function0.invoke();
            valueUpdater.getClass();
            safePublicationLazyImpl = this;
            if (SafePublicationLazyImplAtomicFieldUpdaterHelper.unsafe.compareAndSwapObject(safePublicationLazyImpl, valueUpdater$offset, uninitialized_value, t2)) {
                safePublicationLazyImpl.initializer = null;
                return t2;
            }
        } else {
            safePublicationLazyImpl = this;
        }
        return (T) safePublicationLazyImpl._value;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this._value != UNINITIALIZED_VALUE.INSTANCE;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
