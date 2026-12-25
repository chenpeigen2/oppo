package androidx.datastore.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Final extends State {
    private final Throwable finalException;

    public Final(Throwable th) {
        super(Integer.MAX_VALUE);
        this.finalException = th;
    }

    public final Throwable getFinalException() {
        return this.finalException;
    }
}
