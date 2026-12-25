package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SingleElementListIterator extends AbstractListIterator {
    public Object element;

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            setIndex(getIndex() + 1);
            return this.element;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            setIndex(getIndex() - 1);
            return this.element;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
