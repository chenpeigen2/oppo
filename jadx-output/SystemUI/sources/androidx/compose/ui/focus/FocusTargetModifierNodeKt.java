package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.DelegatableNodeKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FocusTargetModifierNodeKt {
    /* renamed from: FocusTargetModifierNode-PYyLHbc, reason: not valid java name */
    public static final FocusTargetModifierNode m2783FocusTargetModifierNodePYyLHbc(int i, Function2 function2) {
        return new FocusTargetNode(i, 10, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Rect getFocusedRect(FocusTargetModifierNode focusTargetModifierNode) {
        if (((Modifier.Node) focusTargetModifierNode).getNode().isAttached) {
            FocusState focusState = ((FocusTargetNode) focusTargetModifierNode).getFocusState();
            if (focusState.getHasFocus()) {
                if (((FocusStateImpl) focusState).isFocused()) {
                    return ((FocusTargetNode) focusTargetModifierNode).fetchFocusRect$ui(null);
                }
                FocusTargetNode activeFocusTargetNode = DelegatableNodeKt.requireOwner(focusTargetModifierNode).getFocusOwner().getActiveFocusTargetNode();
                if (activeFocusTargetNode != null) {
                    return activeFocusTargetNode.fetchFocusRect$ui(DelegatableNodeKt.requireLayoutCoordinates(focusTargetModifierNode));
                }
            }
        }
        return null;
    }
}
