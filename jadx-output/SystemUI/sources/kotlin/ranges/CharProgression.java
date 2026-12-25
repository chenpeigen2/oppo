package kotlin.ranges;

import java.lang.invoke.VarHandle;
import kotlin.collections.CharIterator;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class CharProgression implements Iterable, KMappedMarker {
    public static final Companion Companion = new Companion();
    public final char first;
    public final char last;
    public final int step;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final CharProgression fromClosedRange(char c, char c2, int i) {
            return new CharProgression(c, c2, i);
        }
    }

    public CharProgression(char c, char c2, int i) {
        if (i == 0) {
            Path$$ExternalSyntheticBUOutline0.m("Step must be non-zero.");
            throw null;
        }
        if (i == Integer.MIN_VALUE) {
            Path$$ExternalSyntheticBUOutline0.m("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.first = c;
        this.last = (char) ProgressionUtilKt.getProgressionLastElement(c, c2, i);
        this.step = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CharProgression)) {
            return false;
        }
        if (isEmpty() && ((CharProgression) obj).isEmpty()) {
            return true;
        }
        CharProgression charProgression = (CharProgression) obj;
        return this.first == charProgression.first && this.last == charProgression.last && this.step == charProgression.step;
    }

    public final char getFirst() {
        return this.first;
    }

    public final char getLast() {
        return this.last;
    }

    public final int getStep() {
        return this.step;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.first * 31) + this.last) * 31) + this.step;
    }

    public boolean isEmpty() {
        int i = this.step;
        int iCompare = Intrinsics.compare((int) this.first, (int) this.last);
        return i > 0 ? iCompare > 0 : iCompare < 0;
    }

    @Override // java.lang.Iterable
    public CharIterator iterator() {
        char c = this.first;
        char c2 = this.last;
        int i = this.step;
        CharProgressionIterator charProgressionIterator = new CharProgressionIterator();
        charProgressionIterator.step = i;
        charProgressionIterator.finalElement = c2;
        boolean z = false;
        if (i <= 0 ? Intrinsics.compare((int) c, (int) c2) >= 0 : Intrinsics.compare((int) c, (int) c2) <= 0) {
            z = true;
        }
        charProgressionIterator.hasNext = z;
        if (!z) {
            c = c2;
        }
        charProgressionIterator.next = c;
        VarHandle.storeStoreFence();
        return charProgressionIterator;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        int i2 = this.step;
        char c = this.first;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(c);
            sb.append("..");
            sb.append(this.last);
            sb.append(" step ");
            i = this.step;
        } else {
            sb = new StringBuilder();
            sb.append(c);
            sb.append(" downTo ");
            sb.append(this.last);
            sb.append(" step ");
            i = -this.step;
        }
        sb.append(i);
        return sb.toString();
    }
}
