package androidx.compose.ui.node;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.autofill.AndroidAutofill$$ExternalSyntheticOutline0;
import androidx.compose.ui.focus.BeyondBoundsLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.SemanticsInfo;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DelegatableNodeKt {
    public static final void access$addLayoutNodeChildren(MutableVector mutableVector, Modifier.Node node, boolean z) {
        LayoutNode layoutNodeRequireLayoutNode = requireLayoutNode(node);
        MutableVector zSortedChildren = z ? layoutNodeRequireLayoutNode.getZSortedChildren() : layoutNodeRequireLayoutNode.get_children$ui();
        int size = zSortedChildren.getSize() - 1;
        Object[] objArr = zSortedChildren.content;
        if (size < objArr.length) {
            while (size >= 0) {
                mutableVector.add(((LayoutNode) objArr[size]).getNodes$ui().getHead$ui());
                size--;
            }
        }
    }

    public static final Modifier.Node access$pop(MutableVector mutableVector) {
        if (mutableVector == null || mutableVector.getSize() == 0) {
            return null;
        }
        return (Modifier.Node) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, mutableVector);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final LayoutModifierNode asLayoutModifierNode(Modifier.Node node) {
        if ((node.getKindSet$ui() & 2) != 0) {
            if (node instanceof LayoutModifierNode) {
                return (LayoutModifierNode) node;
            }
            if (node instanceof DelegatingNode) {
                Modifier.Node delegate$ui = ((DelegatingNode) node).getDelegate$ui();
                while (delegate$ui != 0) {
                    if (delegate$ui instanceof LayoutModifierNode) {
                        return (LayoutModifierNode) delegate$ui;
                    }
                    delegate$ui = (!(delegate$ui instanceof DelegatingNode) || (delegate$ui.getKindSet$ui() & 2) == 0) ? delegate$ui.getChild$ui() : ((DelegatingNode) delegate$ui).getDelegate$ui();
                }
            }
        }
        return null;
    }

    /* renamed from: dispatchOnScrollChanged-Uv8p0NA, reason: not valid java name */
    public static final void m3901dispatchOnScrollChangedUv8p0NA(DelegatableNode delegatableNode, long j) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AndroidComposeView.Companion.dispatchOnScrollChanged(((AndroidComposeView) requireOwner(delegatableNode)).getViewTreeObserver());
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c2, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.Modifier$Node] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.layout.BeyondBoundsLayout findNearestBeyondBoundsLayoutAncestor(androidx.compose.ui.node.DelegatableNode r6) {
        /*
            androidx.compose.ui.Modifier$Node r0 = r6.getNode()
            boolean r0 = r0.isAttached
            if (r0 != 0) goto Le
            java.lang.String r0 = "visitAncestors called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Le:
            androidx.compose.ui.Modifier$Node r0 = r6.getNode()
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui()
            androidx.compose.ui.node.LayoutNode r6 = requireLayoutNode(r6)
        L1a:
            r1 = 0
            if (r6 == 0) goto Lc2
            int r2 = androidx.compose.ui.focus.BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(r6)
            r3 = 8388640(0x800020, float:1.1754988E-38)
            r2 = r2 & r3
            if (r2 == 0) goto Lad
        L27:
            if (r0 == 0) goto Lad
            int r2 = r0.getKindSet$ui()
            r2 = r2 & r3
            if (r2 == 0) goto La7
            r2 = 8388608(0x800000, float:1.1754944E-38)
            int r4 = r0.getKindSet$ui()
            r2 = r2 & r4
            if (r2 == 0) goto L5f
            boolean r6 = r0 instanceof androidx.compose.ui.layout.BeyondBoundsLayoutProviderModifierNode
            if (r6 == 0) goto L3e
            goto L56
        L3e:
            boolean r6 = r0 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto L55
            androidx.compose.ui.node.DelegatingNode r0 = (androidx.compose.ui.node.DelegatingNode) r0
            androidx.compose.ui.Modifier$Node r6 = r0.getDelegate$ui()
            r0 = r1
        L49:
            if (r6 == 0) goto L56
            boolean r2 = r6 instanceof androidx.compose.ui.layout.BeyondBoundsLayoutProviderModifierNode
            if (r2 == 0) goto L50
            r0 = r6
        L50:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui()
            goto L49
        L55:
            r0 = r1
        L56:
            androidx.compose.ui.layout.BeyondBoundsLayoutProviderModifierNode r0 = (androidx.compose.ui.layout.BeyondBoundsLayoutProviderModifierNode) r0
            if (r0 == 0) goto Lc2
            androidx.compose.ui.layout.BeyondBoundsLayout r6 = r0.getBeyondBoundsLayout()
            return r6
        L5f:
            int r2 = r0.getKindSet$ui()
            r2 = r2 & 32
            if (r2 == 0) goto La7
            boolean r2 = r0 instanceof androidx.compose.ui.modifier.ModifierLocalModifierNode
            if (r2 == 0) goto L6d
            r4 = r0
            goto L86
        L6d:
            boolean r2 = r0 instanceof androidx.compose.ui.node.DelegatingNode
            if (r2 == 0) goto L85
            r2 = r0
            androidx.compose.ui.node.DelegatingNode r2 = (androidx.compose.ui.node.DelegatingNode) r2
            androidx.compose.ui.Modifier$Node r2 = r2.getDelegate$ui()
            r4 = r1
        L79:
            if (r2 == 0) goto L86
            boolean r5 = r2 instanceof androidx.compose.ui.modifier.ModifierLocalModifierNode
            if (r5 == 0) goto L80
            r4 = r2
        L80:
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui()
            goto L79
        L85:
            r4 = r1
        L86:
            androidx.compose.ui.modifier.ModifierLocalModifierNode r4 = (androidx.compose.ui.modifier.ModifierLocalModifierNode) r4
            if (r4 == 0) goto La7
            androidx.compose.ui.modifier.ModifierLocalMap r2 = r4.getProvidedValues()
            androidx.compose.ui.modifier.ProvidableModifierLocal r5 = androidx.compose.ui.layout.BeyondBoundsLayoutKt.getModifierLocalBeyondBoundsLayout()
            boolean r2 = r2.contains$ui(r5)
            if (r2 == 0) goto La7
            androidx.compose.ui.modifier.ModifierLocalMap r6 = r4.getProvidedValues()
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.ui.layout.BeyondBoundsLayoutKt.getModifierLocalBeyondBoundsLayout()
            java.lang.Object r6 = r6.get$ui(r0)
            androidx.compose.ui.layout.BeyondBoundsLayout r6 = (androidx.compose.ui.layout.BeyondBoundsLayout) r6
            return r6
        La7:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui()
            goto L27
        Lad:
            androidx.compose.ui.node.LayoutNode r6 = r6.getParent$ui()
            if (r6 == 0) goto Lbf
            androidx.compose.ui.node.NodeChain r0 = r6.getNodes$ui()
            if (r0 == 0) goto Lbf
            androidx.compose.ui.Modifier$Node r0 = r0.getTail$ui()
            goto L1a
        Lbf:
            r0 = r1
            goto L1a
        Lc2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.DelegatableNodeKt.findNearestBeyondBoundsLayoutAncestor(androidx.compose.ui.node.DelegatableNode):androidx.compose.ui.layout.BeyondBoundsLayout");
    }

    /* renamed from: has-64DMado, reason: not valid java name */
    public static final boolean m3902has64DMado(DelegatableNode delegatableNode, int i) {
        return (delegatableNode.getNode().getAggregateChildKindSet$ui() & i) != 0;
    }

    public static final void invalidateDrawForSubtree(DelegatableNode delegatableNode) {
        if (delegatableNode.getNode().isAttached) {
            LayoutNode layoutNodeRequireLayoutNode = requireLayoutNode(delegatableNode);
            LayoutNode.Companion companion = LayoutNode.Companion;
            layoutNodeRequireLayoutNode.invalidateDrawForSubtree(true);
        }
    }

    public static final void invalidateMeasurementForSubtree(DelegatableNode delegatableNode) {
        if (delegatableNode.getNode().isAttached) {
            requireLayoutNode(delegatableNode).invalidateMeasurementForSubtree();
        }
    }

    public static final void invalidateSubtree(DelegatableNode delegatableNode) {
        if (delegatableNode.getNode().isAttached) {
            LayoutNode layoutNodeRequireLayoutNode = requireLayoutNode(delegatableNode);
            LayoutNode.Companion companion = LayoutNode.Companion;
            layoutNodeRequireLayoutNode.invalidateSubtree(true);
        }
    }

    public static final boolean isDelegationRoot(DelegatableNode delegatableNode) {
        return delegatableNode.getNode() == delegatableNode;
    }

    public static final Modifier.Node nearestAncestor(DelegatableNode delegatableNode, int i) {
        NodeChain nodes$ui;
        if (!delegatableNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("nearestAncestor called on an unattached node");
        }
        Modifier.Node parent$ui = delegatableNode.getNode().getParent$ui();
        LayoutNode layoutNodeRequireLayoutNode = requireLayoutNode(delegatableNode);
        while (layoutNodeRequireLayoutNode != null) {
            if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & i) != 0) {
                while (parent$ui != null) {
                    if ((parent$ui.getKindSet$ui() & i) != 0) {
                        return parent$ui;
                    }
                    parent$ui = parent$ui.getParent$ui();
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
            parent$ui = (layoutNodeRequireLayoutNode == null || (nodes$ui = layoutNodeRequireLayoutNode.getNodes$ui()) == null) ? null : nodes$ui.getTail$ui();
        }
        return null;
    }

    public static final void requestAutofill(DelegatableNode delegatableNode) {
        LayoutNode layoutNodeRequireLayoutNode = requireLayoutNode(delegatableNode);
        if (layoutNodeRequireLayoutNode.isCurrentlyCalculatingSemanticsConfiguration) {
            return;
        }
        LayoutNodeKt.requireOwner(layoutNodeRequireLayoutNode).requestAutofill(layoutNodeRequireLayoutNode);
    }

    /* renamed from: requireCoordinator-64DMado, reason: not valid java name */
    public static final NodeCoordinator m3903requireCoordinator64DMado(DelegatableNode delegatableNode, int i) {
        NodeCoordinator coordinator$ui = delegatableNode.getNode().getCoordinator$ui();
        coordinator$ui.getClass();
        if (coordinator$ui.getTail() != delegatableNode || !NodeKindKt.m3989getIncludeSelfInTraversalH91voCI(i)) {
            return coordinator$ui;
        }
        NodeCoordinator wrapped$ui = coordinator$ui.getWrapped$ui();
        wrapped$ui.getClass();
        return wrapped$ui;
    }

    public static final Density requireDensity(DelegatableNode delegatableNode) {
        return requireLayoutNode(delegatableNode).getDensity();
    }

    public static final GraphicsContext requireGraphicsContext(DelegatableNode delegatableNode) {
        return requireOwner(delegatableNode).getGraphicsContext();
    }

    public static final LayoutCoordinates requireLayoutCoordinates(DelegatableNode delegatableNode) {
        if (!delegatableNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        LayoutCoordinates coordinates = m3903requireCoordinator64DMado(delegatableNode, 2).getCoordinates();
        if (!coordinates.isAttached$1()) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinates is not attached.");
        }
        return coordinates;
    }

    public static final LayoutDirection requireLayoutDirection(DelegatableNode delegatableNode) {
        return requireLayoutNode(delegatableNode).getLayoutDirection();
    }

    public static final LayoutNode requireLayoutNode(DelegatableNode delegatableNode) {
        NodeCoordinator coordinator$ui = delegatableNode.getNode().getCoordinator$ui();
        if (coordinator$ui != null) {
            return coordinator$ui.getLayoutNode();
        }
        throw AndroidAutofill$$ExternalSyntheticOutline0.m("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final Owner requireOwner(DelegatableNode delegatableNode) {
        Owner owner$ui = requireLayoutNode(delegatableNode).getOwner$ui();
        if (owner$ui != null) {
            return owner$ui;
        }
        throw AndroidAutofill$$ExternalSyntheticOutline0.m("This node does not have an owner.");
    }

    public static final SemanticsInfo requireSemanticsInfo(DelegatableNode delegatableNode) {
        return requireLayoutNode(delegatableNode);
    }

    public static final void visitAncestors(DelegatableNode delegatableNode, int i, boolean z, Function1 function1) {
        NodeChain nodes$ui;
        if (!delegatableNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node node = z ? delegatableNode.getNode() : delegatableNode.getNode().getParent$ui();
        LayoutNode layoutNodeRequireLayoutNode = requireLayoutNode(delegatableNode);
        while (layoutNodeRequireLayoutNode != null) {
            if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & i) != 0) {
                while (node != null) {
                    if ((node.getKindSet$ui() & i) != 0) {
                        function1.invoke(node);
                    }
                    node = node.getParent$ui();
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
            node = (layoutNodeRequireLayoutNode == null || (nodes$ui = layoutNodeRequireLayoutNode.getNodes$ui()) == null) ? null : nodes$ui.getTail$ui();
        }
    }

    public static final void visitChildren(DelegatableNode delegatableNode, int i, boolean z, Function1 function1) {
        if (!delegatableNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child$ui = delegatableNode.getNode().getChild$ui();
        if (child$ui == null) {
            access$addLayoutNodeChildren(mutableVector, delegatableNode.getNode(), z);
        } else {
            mutableVector.add(child$ui);
        }
        while (mutableVector.getSize() != 0) {
            Modifier.Node child$ui2 = (Modifier.Node) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, mutableVector);
            if ((child$ui2.getAggregateChildKindSet$ui() & i) == 0) {
                access$addLayoutNodeChildren(mutableVector, child$ui2, z);
            } else {
                while (true) {
                    if (child$ui2 == null) {
                        break;
                    }
                    if ((child$ui2.getKindSet$ui() & i) != 0) {
                        function1.invoke(child$ui2);
                        break;
                    }
                    child$ui2 = child$ui2.getChild$ui();
                }
            }
        }
    }

    public static final void visitLocalAncestors(DelegatableNode delegatableNode, int i, Function1 function1) {
        if (!delegatableNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitLocalAncestors called on an unattached node");
        }
        for (Modifier.Node parent$ui = delegatableNode.getNode().getParent$ui(); parent$ui != null; parent$ui = parent$ui.getParent$ui()) {
            if ((parent$ui.getKindSet$ui() & i) != 0) {
                function1.invoke(parent$ui);
            }
        }
    }

    public static final void visitLocalDescendants(DelegatableNode delegatableNode, int i, boolean z, Function1 function1) {
        if (!delegatableNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        Modifier.Node node = delegatableNode.getNode();
        if ((node.getAggregateChildKindSet$ui() & i) == 0) {
            return;
        }
        if (!z) {
            node = node.getChild$ui();
        }
        while (node != null) {
            if ((node.getKindSet$ui() & i) != 0) {
                function1.invoke(node);
            }
            node = node.getChild$ui();
        }
    }

    public static final void visitSubtreeIf(DelegatableNode delegatableNode, int i, boolean z, Function1 function1) {
        if (!delegatableNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child$ui = delegatableNode.getNode().getChild$ui();
        if (child$ui == null) {
            access$addLayoutNodeChildren(mutableVector, delegatableNode.getNode(), z);
        } else {
            mutableVector.add(child$ui);
        }
        while (mutableVector.getSize() != 0) {
            Modifier.Node node = (Modifier.Node) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, mutableVector);
            if ((node.getAggregateChildKindSet$ui() & i) != 0) {
                for (Modifier.Node child$ui2 = node; child$ui2 != null && child$ui2.isAttached; child$ui2 = child$ui2.getChild$ui()) {
                    if ((child$ui2.getKindSet$ui() & i) == 0 || ((Boolean) function1.invoke(child$ui2)).booleanValue()) {
                    }
                }
            }
            access$addLayoutNodeChildren(mutableVector, node, z);
        }
    }

    public static final void visitLocalDescendants(DelegatableNode delegatableNode, int i, Function1 function1) {
        if (!delegatableNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        Modifier.Node node = delegatableNode.getNode();
        if ((node.getAggregateChildKindSet$ui() & i) != 0) {
            for (Modifier.Node child$ui = node.getChild$ui(); child$ui != null; child$ui = child$ui.getChild$ui()) {
                if ((child$ui.getKindSet$ui() & i) != 0) {
                    function1.invoke(child$ui);
                }
            }
        }
    }
}
