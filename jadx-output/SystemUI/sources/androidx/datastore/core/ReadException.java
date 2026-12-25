package androidx.datastore.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ReadException extends State {
    private final Throwable readException;

    public ReadException(Throwable th, int i) {
        super(i);
        this.readException = th;
    }

    public final Throwable getReadException() {
        return this.readException;
    }
}
