package androidx.compose.foundation.text.contextmenu.data;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ProcessTextKey {
    public int id;

    public boolean equals(Object obj) {
        return (obj instanceof ProcessTextKey) && this.id == ((ProcessTextKey) obj).id;
    }

    public final int getId() {
        return this.id;
    }

    public final int hashCode() {
        return this.id;
    }
}
