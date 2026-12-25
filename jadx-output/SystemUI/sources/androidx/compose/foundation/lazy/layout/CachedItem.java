package androidx.compose.foundation.lazy.layout;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CachedItem {
    public static final NoKey NoKey = new NoKey();
    private Object key;
    public int mainAxisSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoKey {
    }

    public CachedItem(Object obj, int i) {
        this.key = obj;
        this.mainAxisSize = i;
    }

    public final Object getKey() {
        return this.key;
    }

    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    public final void setKey(Object obj) {
        this.key = obj;
    }

    public final void setMainAxisSize(int i) {
        this.mainAxisSize = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CachedItem(key=");
        sb.append(this.key);
        sb.append(", mainAxisSize=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.mainAxisSize, ')');
    }
}
