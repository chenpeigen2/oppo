package androidx.slice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SystemClock implements Clock {
    @Override // androidx.slice.Clock
    public final long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
