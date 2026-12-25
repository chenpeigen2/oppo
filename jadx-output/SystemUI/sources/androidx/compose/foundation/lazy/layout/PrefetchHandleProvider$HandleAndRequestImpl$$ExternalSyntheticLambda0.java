package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.node.TraversableNode;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        T tMutableListOf;
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        LazyLayoutPrefetchState prefetchState = ((TraversablePrefetchStateNode) ((TraversableNode) obj)).getPrefetchState();
        List list = (List) ref$ObjectRef.element;
        if (list != null) {
            list.add(prefetchState);
            tMutableListOf = list;
        } else {
            tMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(prefetchState);
        }
        ref$ObjectRef.element = tMutableListOf;
        return TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
    }
}
