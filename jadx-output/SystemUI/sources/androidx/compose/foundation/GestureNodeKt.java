package androidx.compose.foundation;

import androidx.compose.foundation.GestureNode;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class GestureNodeKt {
    public static final DelegatableNode gestureNode(GestureConnection gestureConnection) {
        return new GestureNode(gestureConnection);
    }

    public static final GestureConnection getParentGestureConnection(DelegatableNode delegatableNode) {
        TraversableNode traversableNodeFindNearestAncestor = TraversableNodeKt.findNearestAncestor(delegatableNode, GestureNode.TraverseKey);
        GestureNode gestureNode = traversableNodeFindNearestAncestor instanceof GestureNode ? (GestureNode) traversableNodeFindNearestAncestor : null;
        if (gestureNode != null) {
            return gestureNode.getGestureConnection();
        }
        return null;
    }

    public static final void traverseAncestorGestureConnections(DelegatableNode delegatableNode, Function1 function1) {
        GestureNode.TraverseKey traverseKey = GestureNode.TraverseKey;
        GestureNodeKt$$ExternalSyntheticLambda0 gestureNodeKt$$ExternalSyntheticLambda0 = new GestureNodeKt$$ExternalSyntheticLambda0();
        gestureNodeKt$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(delegatableNode, traverseKey, gestureNodeKt$$ExternalSyntheticLambda0);
    }
}
