package androidx.compose.foundation;

import androidx.compose.ui.node.TraversableNode;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class GestureNodeKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        TraversableNode traversableNode = (TraversableNode) obj;
        if (!(traversableNode instanceof GestureNode)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Node is not a GestureNode instance");
            return null;
        }
        Boolean bool = (Boolean) function1.invoke(((GestureNode) traversableNode).getGestureConnection());
        bool.booleanValue();
        return bool;
    }
}
