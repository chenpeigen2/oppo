package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BeyondBoundsLayoutKt {
    /* renamed from: searchBeyondBounds--OM-vw8, reason: not valid java name */
    public static final <T> T m2755searchBeyondBoundsOMvw8(FocusTargetNode focusTargetNode, int i, Function1 function1) {
        Modifier.Node nodeAccess$pop;
        BeyondBoundsLayout beyondBoundsLayoutParent;
        int iM3819getBeforehoxUOeE;
        NodeChain nodes$ui;
        if (!focusTargetNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent$ui = focusTargetNode.getNode().getParent$ui();
        LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode);
        loop0: while (true) {
            if (layoutNodeRequireLayoutNode == null) {
                nodeAccess$pop = null;
                break;
            }
            if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & 1024) != 0) {
                while (parent$ui != null) {
                    if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                        nodeAccess$pop = parent$ui;
                        MutableVector mutableVector = null;
                        while (nodeAccess$pop != null) {
                            if (nodeAccess$pop instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((nodeAccess$pop.getKindSet$ui() & 1024) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                int i2 = 0;
                                for (Modifier.Node delegate$ui = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui != null; delegate$ui = delegate$ui.getChild$ui()) {
                                    if ((delegate$ui.getKindSet$ui() & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodeAccess$pop = delegate$ui;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeAccess$pop != null) {
                                                mutableVector.add(nodeAccess$pop);
                                                nodeAccess$pop = null;
                                            }
                                            mutableVector.add(delegate$ui);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                        }
                    }
                    parent$ui = parent$ui.getParent$ui();
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
            parent$ui = (layoutNodeRequireLayoutNode == null || (nodes$ui = layoutNodeRequireLayoutNode.getNodes$ui()) == null) ? null : nodes$ui.getTail$ui();
        }
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeAccess$pop;
        if ((focusTargetNode2 == null || !Intrinsics.areEqual(focusTargetNode2.getBeyondBoundsLayoutParent(), focusTargetNode.getBeyondBoundsLayoutParent())) && (beyondBoundsLayoutParent = focusTargetNode.getBeyondBoundsLayoutParent()) != null) {
            FocusDirection.Companion companion = FocusDirection.Companion;
            if (i == companion.m2766getUpdhqQ8s()) {
                iM3819getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m3817getAbovehoxUOeE();
            } else if (i == companion.m2759getDowndhqQ8s()) {
                iM3819getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m3820getBelowhoxUOeE();
            } else if (i == companion.m2762getLeftdhqQ8s()) {
                iM3819getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m3821getLefthoxUOeE();
            } else if (i == companion.m2765getRightdhqQ8s()) {
                iM3819getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m3822getRighthoxUOeE();
            } else if (i == companion.m2763getNextdhqQ8s()) {
                iM3819getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m3818getAfterhoxUOeE();
            } else if (i == companion.m2764getPreviousdhqQ8s()) {
                iM3819getBeforehoxUOeE = BeyondBoundsLayout.LayoutDirection.Companion.m3819getBeforehoxUOeE();
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Unsupported direction for beyond bounds layout");
            }
            return (T) beyondBoundsLayoutParent.mo573layouto7g1Pn8(iM3819getBeforehoxUOeE, function1);
        }
        return null;
    }
}
