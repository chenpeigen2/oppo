package androidx.compose.ui.semantics;

import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SemanticsSortKt$special$$inlined$thenBy$1 implements Comparator {
    public /* synthetic */ Comparator $comparator;
    public /* synthetic */ Comparator $this_thenBy;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.$this_thenBy.compare(obj, obj2);
        return iCompare != 0 ? iCompare : this.$comparator.compare(((SemanticsNode) obj).getLayoutNode$ui(), ((SemanticsNode) obj2).getLayoutNode$ui());
    }
}
