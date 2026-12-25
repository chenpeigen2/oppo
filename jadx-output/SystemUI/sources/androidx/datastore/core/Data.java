package androidx.datastore.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Data extends State {
    public final int hashCode;
    public final Object value;

    public Data(Object obj, int i, int i2) {
        super(i2);
        this.value = obj;
        this.hashCode = i;
    }

    public final int getHashCode() {
        return this.hashCode;
    }

    public final Object getValue() {
        return this.value;
    }
}
