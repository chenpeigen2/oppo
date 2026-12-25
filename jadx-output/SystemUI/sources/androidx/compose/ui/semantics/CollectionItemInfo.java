package androidx.compose.ui.semantics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CollectionItemInfo {
    public final int columnIndex;
    public final int rowIndex;

    public CollectionItemInfo(int i, int i2) {
        this.rowIndex = i;
        this.columnIndex = i2;
    }

    public final int getColumnIndex() {
        return this.columnIndex;
    }

    public final int getColumnSpan() {
        return 1;
    }

    public final int getRowIndex() {
        return this.rowIndex;
    }

    public final int getRowSpan() {
        return 1;
    }
}
