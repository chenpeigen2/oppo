package kotlin.ranges;

import kotlin.collections.CharIterator;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CharProgressionIterator extends CharIterator {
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

    @Override // kotlin.collections.CharIterator
    public final char nextChar() {
        int i = this.next;
        if (i != this.finalElement) {
            this.next = this.step + i;
        } else {
            if (!this.hasNext) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return (char) 0;
            }
            this.hasNext = false;
        }
        return (char) i;
    }
}
