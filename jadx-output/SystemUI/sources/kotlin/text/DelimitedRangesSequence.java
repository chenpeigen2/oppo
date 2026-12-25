package kotlin.text;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DelimitedRangesSequence implements Sequence {
    private final Function2 getNextMatch;
    private final CharSequence input;
    public final int limit;
    public final int startIndex;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.text.DelimitedRangesSequence$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public int counter;
        public int currentStartIndex;
        public IntRange nextItem;
        public int nextSearchIndex;
        public int nextState;
        public /* synthetic */ DelimitedRangesSequence this$0;

        /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void calcNext$3() {
            /*
                r7 = this;
                int r0 = r7.nextSearchIndex
                r1 = 0
                if (r0 >= 0) goto Lb
                r7.nextState = r1
                r0 = 0
                r7.nextItem = r0
                return
            Lb:
                kotlin.text.DelimitedRangesSequence r2 = r7.this$0
                int r3 = r2.limit
                r4 = -1
                r5 = 1
                if (r3 <= 0) goto L1a
                int r6 = r7.counter
                int r6 = r6 + r5
                r7.counter = r6
                if (r6 >= r3) goto L24
            L1a:
                java.lang.CharSequence r2 = kotlin.text.DelimitedRangesSequence.access$getInput$p(r2)
                int r2 = r2.length()
                if (r0 <= r2) goto L3a
            L24:
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r7.currentStartIndex
                kotlin.text.DelimitedRangesSequence r2 = r7.this$0
                java.lang.CharSequence r2 = kotlin.text.DelimitedRangesSequence.access$getInput$p(r2)
                int r2 = kotlin.text.StringsKt__StringsKt.getLastIndex(r2)
                r0.<init>(r1, r2, r5)
                r7.nextItem = r0
                r7.nextSearchIndex = r4
                goto L8f
            L3a:
                kotlin.text.DelimitedRangesSequence r0 = r7.this$0
                kotlin.jvm.functions.Function2 r0 = kotlin.text.DelimitedRangesSequence.access$getGetNextMatch$p(r0)
                kotlin.text.DelimitedRangesSequence r2 = r7.this$0
                java.lang.CharSequence r2 = kotlin.text.DelimitedRangesSequence.access$getInput$p(r2)
                int r3 = r7.nextSearchIndex
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r0 = r0.invoke(r2, r3)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L6a
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r7.currentStartIndex
                kotlin.text.DelimitedRangesSequence r2 = r7.this$0
                java.lang.CharSequence r2 = kotlin.text.DelimitedRangesSequence.access$getInput$p(r2)
                int r2 = kotlin.text.StringsKt__StringsKt.getLastIndex(r2)
                r0.<init>(r1, r2, r5)
                r7.nextItem = r0
                r7.nextSearchIndex = r4
                goto L8f
            L6a:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r3 = r7.currentStartIndex
                kotlin.ranges.IntRange r3 = kotlin.ranges.RangesKt___RangesKt.until(r3, r2)
                r7.nextItem = r3
                int r2 = r2 + r0
                r7.currentStartIndex = r2
                if (r0 != 0) goto L8c
                r1 = r5
            L8c:
                int r2 = r2 + r1
                r7.nextSearchIndex = r2
            L8f:
                r7.nextState = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.DelimitedRangesSequence.AnonymousClass1.calcNext$3():void");
        }

        public final int getCounter() {
            return this.counter;
        }

        public final int getCurrentStartIndex() {
            return this.currentStartIndex;
        }

        public final IntRange getNextItem() {
            return this.nextItem;
        }

        public final int getNextSearchIndex() {
            return this.nextSearchIndex;
        }

        public final int getNextState() {
            return this.nextState;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.nextState == -1) {
                calcNext$3();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.nextState == -1) {
                calcNext$3();
            }
            if (this.nextState == 0) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            IntRange intRange = this.nextItem;
            this.nextItem = null;
            this.nextState = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setCounter(int i) {
            this.counter = i;
        }

        public final void setCurrentStartIndex(int i) {
            this.currentStartIndex = i;
        }

        public final void setNextItem(IntRange intRange) {
            this.nextItem = intRange;
        }

        public final void setNextSearchIndex(int i) {
            this.nextSearchIndex = i;
        }

        public final void setNextState(int i) {
            this.nextState = i;
        }
    }

    public DelimitedRangesSequence(CharSequence charSequence, int i, int i2, Function2 function2) {
        this.input = charSequence;
        this.startIndex = i;
        this.limit = i2;
        this.getNextMatch = function2;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<IntRange> iterator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.nextState = -1;
        int iCoerceIn = RangesKt___RangesKt.coerceIn(this.startIndex, 0, this.input.length());
        anonymousClass1.currentStartIndex = iCoerceIn;
        anonymousClass1.nextSearchIndex = iCoerceIn;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
