package kotlin.ranges;

import kotlin.collections.LongIterator;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LongProgressionIterator extends LongIterator {
    public long finalElement;
    public boolean hasNext;
    public long next;
    public long step;

    public final long getStep() {
        return this.step;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.hasNext;
    }

    @Override // kotlin.collections.LongIterator
    public final long nextLong() {
        long j = this.next;
        if (j != this.finalElement) {
            this.next = this.step + j;
            return j;
        }
        if (this.hasNext) {
            this.hasNext = false;
            return j;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }
}
