package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutableVectorWithMutationTracking {
    private final Function0 onVectorMutated;
    private final MutableVector vector;

    public MutableVectorWithMutationTracking(MutableVector mutableVector, Function0 function0) {
        this.vector = mutableVector;
        this.onVectorMutated = function0;
    }

    public final void add(int i, LayoutNode layoutNode) {
        this.vector.add(i, layoutNode);
        this.onVectorMutated.invoke();
    }

    public final List<Object> asList() {
        return getVector().asMutableList();
    }

    public final void clear() {
        this.vector.clear();
        this.onVectorMutated.invoke();
    }

    public final void forEach(Function1 function1) {
        MutableVector vector = getVector();
        Object[] objArr = vector.content;
        int size = vector.getSize();
        for (int i = 0; i < size; i++) {
            function1.invoke(objArr[i]);
        }
    }

    public final Function0 getOnVectorMutated() {
        return this.onVectorMutated;
    }

    public final int getSize() {
        return getVector().getSize();
    }

    public final MutableVector getVector() {
        return this.vector;
    }

    public final Object removeAt(int i) {
        Object objRemoveAt = this.vector.removeAt(i);
        this.onVectorMutated.invoke();
        return objRemoveAt;
    }
}
