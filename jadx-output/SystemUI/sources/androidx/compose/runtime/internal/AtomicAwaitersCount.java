package androidx.compose.runtime.internal;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class AtomicAwaitersCount {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static AtomicInt m2685constructorimpl() {
        return new AtomicInt(0);
    }

    /* renamed from: incrementCountAndGetVersion-impl, reason: not valid java name */
    public static final int m2686incrementCountAndGetVersionimpl(AtomicInt atomicInt, Function0 function0) {
        int i;
        int i2;
        do {
            i = atomicInt.get();
            i2 = i + 1;
        } while (!atomicInt.compareAndSet(i, i2));
        if ((134217727 & i2) == 1) {
            function0.invoke();
        }
        return (i2 >>> 27) & 15;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m2687toStringimpl(AtomicInt atomicInt) {
        int i = atomicInt.get();
        StringBuilder sb = new StringBuilder("AtomicAwaitersCount(version = ");
        sb.append((i >>> 27) & 15);
        sb.append(", count = ");
        return FloatList$$ExternalSyntheticOutline0.m(sb, i & 134217727, ')');
    }
}
