package kotlin.sequences;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlatteningSequence implements Sequence {
    private final Function1 iterator;
    private final Sequence sequence;
    private final Function1 transformer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.FlatteningSequence$iterator$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public Iterator itemIterator;
        public Iterator iterator;
        public int state;
        public /* synthetic */ FlatteningSequence this$0;

        public final boolean ensureItemIterator() {
            Iterator it = this.itemIterator;
            if (it != null && it.hasNext()) {
                this.state = 1;
                return true;
            }
            while (this.iterator.hasNext()) {
                Iterator it2 = (Iterator) this.this$0.iterator.invoke(this.this$0.transformer.invoke(this.iterator.next()));
                if (it2.hasNext()) {
                    this.itemIterator = it2;
                    this.state = 1;
                    return true;
                }
            }
            this.state = 2;
            this.itemIterator = null;
            return false;
        }

        public final Iterator<Object> getItemIterator() {
            return this.itemIterator;
        }

        public final Iterator<Object> getIterator() {
            return this.iterator;
        }

        public final int getState() {
            return this.state;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i = this.state;
            if (i == 1) {
                return true;
            }
            if (i == 2) {
                return false;
            }
            return ensureItemIterator();
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i = this.state;
            if (i == 2) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (i == 0 && !ensureItemIterator()) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            this.state = 0;
            Iterator it = this.itemIterator;
            it.getClass();
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setItemIterator(Iterator<Object> it) {
            this.itemIterator = it;
        }

        public final void setState(int i) {
            this.state = i;
        }
    }

    public FlatteningSequence(Sequence sequence, Function1 function1, Function1 function12) {
        this.sequence = sequence;
        this.transformer = function1;
        this.iterator = function12;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<Object> iterator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.iterator = this.sequence.iterator();
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
