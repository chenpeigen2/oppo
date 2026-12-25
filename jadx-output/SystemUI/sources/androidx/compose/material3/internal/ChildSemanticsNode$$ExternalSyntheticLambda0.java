package androidx.compose.material3.internal;

import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ChildSemanticsNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SemanticsPropertyReceiver f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((ParentSemanticsNode) ((TraversableNode) obj)).obtainSemantics(this.f$0);
        return Boolean.FALSE;
    }
}
