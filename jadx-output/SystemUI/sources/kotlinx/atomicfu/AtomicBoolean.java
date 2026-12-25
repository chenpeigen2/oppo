package kotlinx.atomicfu;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.atomicfu.TraceBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AtomicBoolean {
    private static final Companion Companion = new Companion();
    public static final AtomicIntegerFieldUpdater FU = AtomicIntegerFieldUpdater.newUpdater(AtomicBoolean.class, "_value");
    public volatile int _value;
    private final TraceBase trace;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public AtomicBoolean(boolean z, TraceBase traceBase) {
        this.trace = traceBase;
        this._value = z ? 1 : 0;
    }

    public final boolean compareAndSet(boolean z, boolean z2) {
        TraceBase traceBase;
        boolean zCompareAndSet = FU.compareAndSet(this, z ? 1 : 0, z2 ? 1 : 0);
        if (zCompareAndSet && (traceBase = this.trace) != TraceBase.None.INSTANCE) {
            traceBase.append(IconProvider$$ExternalSyntheticOutline0.m("CAS(", ", ", ")", z, z2));
        }
        return zCompareAndSet;
    }

    public final boolean getAndSet() {
        int andSet = FU.getAndSet(this, 1);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.INSTANCE) {
            traceBase.append("getAndSet(true):" + andSet);
        }
        return andSet == 1;
    }

    public final TraceBase getTrace() {
        return this.trace;
    }

    public final boolean getValue() {
        return this._value != 0;
    }

    public final void setValue(boolean z) {
        this._value = z ? 1 : 0;
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.INSTANCE) {
            traceBase.append("set(" + z + ")");
        }
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
