package androidx.core.view;

import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ViewGroupKt$children$1 implements Sequence {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewGroup $this_children;

    public /* synthetic */ ViewGroupKt$children$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case 0:
                return ViewGroupKt.iterator(this.$this_children);
            default:
                return new TreeIterator(ViewGroupKt.getChildren(this.$this_children).iterator(), ViewGroupKt$descendants$1$1.INSTANCE);
        }
    }
}
