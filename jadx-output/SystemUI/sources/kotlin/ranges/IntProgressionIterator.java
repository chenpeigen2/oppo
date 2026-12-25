package kotlin.ranges;

import kotlin.collections.IntIterator;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class IntProgressionIterator extends IntIterator {
    public int finalElement;
    public boolean hasNext;
    public int next;
    public int step;

    public final int getStep() {
        return this.step;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.hasNext;
    }

    @Override // kotlin.collections.IntIterator
    public final int nextInt() {
        int i = this.next;
        if (i != this.finalElement) {
            this.next = this.step + i;
            return i;
        }
        if (this.hasNext) {
            this.hasNext = false;
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }
}
