package kotlin.sequences;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GeneratorSequence implements Sequence {
    private final Function0 getInitialValue;
    private final Function1 getNextValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.GeneratorSequence$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public Object nextItem;
        public int nextState;
        public /* synthetic */ GeneratorSequence this$0;

        public final void calcNext$1() {
            Object objInvoke;
            int i = this.nextState;
            GeneratorSequence generatorSequence = this.this$0;
            if (i == -2) {
                objInvoke = generatorSequence.getInitialValue.invoke();
            } else {
                Function1 function1 = generatorSequence.getNextValue;
                Object obj = this.nextItem;
                obj.getClass();
                objInvoke = function1.invoke(obj);
            }
            this.nextItem = objInvoke;
            this.nextState = objInvoke == null ? 0 : 1;
        }

        public final Object getNextItem() {
            return this.nextItem;
        }

        public final int getNextState() {
            return this.nextState;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.nextState < 0) {
                calcNext$1();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.nextState < 0) {
                calcNext$1();
            }
            if (this.nextState == 0) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Object obj = this.nextItem;
            this.nextState = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNextItem(Object obj) {
            this.nextItem = obj;
        }

        public final void setNextState(int i) {
            this.nextState = i;
        }
    }

    public GeneratorSequence(Function0 function0, Function1 function1) {
        this.getInitialValue = function0;
        this.getNextValue = function1;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<Object> iterator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.nextState = -2;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
