package androidx.media3.common;

import android.util.SparseBooleanArray;
import com.google.common.base.Preconditions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FlagSet {
    public SparseBooleanArray flags;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public boolean buildCalled;
        public final SparseBooleanArray flags = new SparseBooleanArray();

        public final void add(int i) {
            Preconditions.checkState(!this.buildCalled);
            this.flags.append(i, true);
        }

        public final void addAll(int... iArr) {
            for (int i : iArr) {
                add(i);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FlagSet) {
            return this.flags.equals(((FlagSet) obj).flags);
        }
        return false;
    }

    public final int get(int i) {
        Preconditions.checkElementIndex(i, this.flags.size());
        return this.flags.keyAt(i);
    }

    public final int hashCode() {
        return this.flags.hashCode();
    }
}
