package androidx.compose.ui.node;

import androidx.compose.ui.node.LayoutNode;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class LayoutModifierNodeKt {
    public static final void invalidateLayer(LayoutModifierNode layoutModifierNode) {
        DelegatableNodeKt.m3903requireCoordinator64DMado(layoutModifierNode, 2).invalidateLayer();
    }

    public static final void invalidateMeasurement(LayoutModifierNode layoutModifierNode) {
        DelegatableNodeKt.requireLayoutNode(layoutModifierNode).invalidateMeasurements$ui();
    }

    public static final void invalidatePlacement(LayoutModifierNode layoutModifierNode) {
        LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(layoutModifierNode);
        LayoutNode.Companion companion = LayoutNode.Companion;
        layoutNodeRequireLayoutNode.requestRelayout$ui(false);
    }

    public static final void remeasureSync(LayoutModifierNode layoutModifierNode) {
        DelegatableNodeKt.requireLayoutNode(layoutModifierNode).forceRemeasure();
    }

    public static final void requestRemeasure(LayoutModifierNode layoutModifierNode) {
        LayoutNode.requestRemeasure$ui$default(DelegatableNodeKt.requireLayoutNode(layoutModifierNode), false, 7);
    }

    public static final void updateLayerBlock(LayoutModifierNode layoutModifierNode, Function1 function1) {
        NodeCoordinator wrapped$ui;
        if (layoutModifierNode.getNode().isAttached && (wrapped$ui = DelegatableNodeKt.m3903requireCoordinator64DMado(layoutModifierNode, 2).getWrapped$ui()) != null) {
            wrapped$ui.updateLayerBlock(function1, true);
        }
    }
}
