package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.SafePublicationLazyImplAtomicFieldUpdaterHelper;
import kotlinx.atomicfu.TraceBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AtomicRef {
    private static final Companion Companion = new Companion();
    public static final AtomicReferenceFieldUpdater FU = AtomicReferenceFieldUpdater.newUpdater(AtomicRef.class, Object.class, "value");
    public static final /* synthetic */ long FU$offset = SafePublicationLazyImplAtomicFieldUpdaterHelper.unsafe.objectFieldOffset(AtomicRef.class.getDeclaredField("value"));
    private final TraceBase trace;
    public volatile Object value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public AtomicRef(Object obj, TraceBase traceBase) {
        this.trace = traceBase;
        this.value = obj;
    }

    public final boolean compareAndSet(Object obj, Object obj2) {
        TraceBase traceBase;
        FU.getClass();
        boolean zCompareAndSwapObject = SafePublicationLazyImplAtomicFieldUpdaterHelper.unsafe.compareAndSwapObject(this, FU$offset, obj, obj2);
        if (zCompareAndSwapObject && (traceBase = this.trace) != TraceBase.None.INSTANCE) {
            traceBase.append("CAS(" + obj + ", " + obj2 + ")");
        }
        return zCompareAndSwapObject;
    }

    public final Object getAndSet(Object obj) {
        FU.getClass();
        Object andSetObject = SafePublicationLazyImplAtomicFieldUpdaterHelper.unsafe.getAndSetObject(this, FU$offset, obj);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.INSTANCE) {
            traceBase.append("getAndSet(" + obj + "):" + andSetObject);
        }
        return andSetObject;
    }

    public final TraceBase getTrace() {
        return this.trace;
    }

    public final Object getValue() {
        return this.value;
    }

    public final void lazySet(Object obj) {
        FU.lazySet(this, obj);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.INSTANCE) {
            traceBase.append("lazySet(" + obj + ")");
        }
    }

    public final void setValue(Object obj) {
        this.value = obj;
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.INSTANCE) {
            traceBase.append("set(" + obj + ")");
        }
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
