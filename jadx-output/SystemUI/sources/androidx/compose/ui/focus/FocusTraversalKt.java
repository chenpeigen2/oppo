package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.room.BaseRoomConnectionManager$$ExternalSyntheticBUOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class FocusTraversalKt {
    /* renamed from: customFocusSearch--OM-vw8, reason: not valid java name */
    public static final FocusRequester m2791customFocusSearchOMvw8(FocusTargetNode focusTargetNode, int i, LayoutDirection layoutDirection) {
        FocusRequester end;
        FocusRequester focusRequester;
        FocusRequester start;
        FocusProperties focusPropertiesFetchFocusProperties$ui = focusTargetNode.fetchFocusProperties$ui();
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (i == companion.m2763getNextdhqQ8s()) {
            return focusPropertiesFetchFocusProperties$ui.getNext();
        }
        if (i == companion.m2764getPreviousdhqQ8s()) {
            return focusPropertiesFetchFocusProperties$ui.getPrevious();
        }
        if (i == companion.m2766getUpdhqQ8s()) {
            return focusPropertiesFetchFocusProperties$ui.getUp();
        }
        if (i == companion.m2759getDowndhqQ8s()) {
            return focusPropertiesFetchFocusProperties$ui.getDown();
        }
        if (i == companion.m2762getLeftdhqQ8s()) {
            int iOrdinal = layoutDirection.ordinal();
            if (iOrdinal == 0) {
                start = focusPropertiesFetchFocusProperties$ui.getStart();
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                start = focusPropertiesFetchFocusProperties$ui.getEnd();
            }
            focusRequester = start != FocusRequester.Companion.getDefault() ? start : null;
            return focusRequester == null ? focusPropertiesFetchFocusProperties$ui.getLeft() : focusRequester;
        }
        if (i == companion.m2765getRightdhqQ8s()) {
            int iOrdinal2 = layoutDirection.ordinal();
            if (iOrdinal2 == 0) {
                end = focusPropertiesFetchFocusProperties$ui.getEnd();
            } else {
                if (iOrdinal2 != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                end = focusPropertiesFetchFocusProperties$ui.getStart();
            }
            focusRequester = end != FocusRequester.Companion.getDefault() ? end : null;
            return focusRequester == null ? focusPropertiesFetchFocusProperties$ui.getRight() : focusRequester;
        }
        if (i != companion.m2760getEnterdhqQ8s() && i != companion.m2761getExitdhqQ8s()) {
            Path$$ExternalSyntheticBUOutline0.m$1("invalid FocusDirection");
            return null;
        }
        CancelIndicatingFocusBoundaryScope cancelIndicatingFocusBoundaryScope = new CancelIndicatingFocusBoundaryScope(i);
        FocusOwner focusOwner = DelegatableNodeKt.requireOwner(focusTargetNode).getFocusOwner();
        FocusTargetNode activeFocusTargetNode = focusOwner.getActiveFocusTargetNode();
        if (i == companion.m2760getEnterdhqQ8s()) {
            focusPropertiesFetchFocusProperties$ui.getOnEnter().invoke(cancelIndicatingFocusBoundaryScope);
        } else {
            focusPropertiesFetchFocusProperties$ui.getOnExit().invoke(cancelIndicatingFocusBoundaryScope);
        }
        return cancelIndicatingFocusBoundaryScope.isCanceled ? FocusRequester.Companion.getCancel() : activeFocusTargetNode != focusOwner.getActiveFocusTargetNode() ? FocusRequester.Companion.getRedirect$ui() : FocusRequester.Companion.getDefault();
    }

    public static final FocusTargetNode findActiveFocusNode(FocusTargetNode focusTargetNode) {
        FocusTargetNode activeFocusTargetNode = DelegatableNodeKt.requireOwner(focusTargetNode).getFocusOwner().getActiveFocusTargetNode();
        if (activeFocusTargetNode == null || !activeFocusTargetNode.isAttached) {
            return null;
        }
        return activeFocusTargetNode;
    }

    public static final Rect focusRect(FocusTargetNode focusTargetNode) {
        LayoutCoordinates layoutCoordinatesFindRootCoordinates;
        if (!focusTargetNode.isAttached) {
            return Rect.Companion.getZero();
        }
        NodeCoordinator coordinator$ui = focusTargetNode.getCoordinator$ui();
        if (coordinator$ui != null && (layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(coordinator$ui)) != null) {
            if (!layoutCoordinatesFindRootCoordinates.isAttached$1()) {
                layoutCoordinatesFindRootCoordinates = null;
            }
            if (layoutCoordinatesFindRootCoordinates != null) {
                return focusTargetNode.fetchFocusRect$ui(layoutCoordinatesFindRootCoordinates);
            }
        }
        return Rect.Companion.getZero();
    }

    /* renamed from: focusSearch-0X8WOeE, reason: not valid java name */
    public static final Boolean m2792focusSearch0X8WOeE(FocusTargetNode focusTargetNode, int i, LayoutDirection layoutDirection, Rect rect, Function1 function1) {
        NodeChain nodes$ui;
        int iM2765getRightdhqQ8s;
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (i == companion.m2763getNextdhqQ8s() || i == companion.m2764getPreviousdhqQ8s()) {
            return Boolean.valueOf(OneDimensionalFocusSearchKt.m2799oneDimensionalFocusSearchOMvw8(focusTargetNode, i, function1));
        }
        if (i == companion.m2762getLeftdhqQ8s() || i == companion.m2765getRightdhqQ8s() || i == companion.m2766getUpdhqQ8s() || i == companion.m2759getDowndhqQ8s()) {
            return TwoDimensionalFocusSearchKt.m2808twoDimensionalFocusSearchsMXa3k8(focusTargetNode, i, rect, function1);
        }
        Object obj = null;
        if (i == companion.m2760getEnterdhqQ8s()) {
            int iOrdinal = layoutDirection.ordinal();
            if (iOrdinal == 0) {
                iM2765getRightdhqQ8s = companion.m2765getRightdhqQ8s();
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                iM2765getRightdhqQ8s = companion.m2762getLeftdhqQ8s();
            }
            FocusTargetNode focusTargetNodeFindActiveFocusNode = findActiveFocusNode(focusTargetNode);
            if (focusTargetNodeFindActiveFocusNode != null) {
                return TwoDimensionalFocusSearchKt.m2808twoDimensionalFocusSearchsMXa3k8(focusTargetNodeFindActiveFocusNode, iM2765getRightdhqQ8s, rect, function1);
            }
            return null;
        }
        if (i != companion.m2761getExitdhqQ8s()) {
            BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(FocusDirection.m2758toStringimpl(i), "Focus search invoked with invalid FocusDirection ");
            return null;
        }
        FocusTargetNode focusTargetNodeFindActiveFocusNode2 = findActiveFocusNode(focusTargetNode);
        boolean zBooleanValue = false;
        if (focusTargetNodeFindActiveFocusNode2 != null) {
            if (!focusTargetNodeFindActiveFocusNode2.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node parent$ui = focusTargetNodeFindActiveFocusNode2.getNode().getParent$ui();
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNodeFindActiveFocusNode2);
            loop0: while (true) {
                if (layoutNodeRequireLayoutNode == null) {
                    break;
                }
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & 1024) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                            Modifier.Node nodeAccess$pop = parent$ui;
                            MutableVector mutableVector = null;
                            while (nodeAccess$pop != null) {
                                if (nodeAccess$pop instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeAccess$pop;
                                    if (focusTargetNode2.fetchFocusProperties$ui().getCanFocus()) {
                                        obj = focusTargetNode2;
                                        break loop0;
                                    }
                                } else if ((nodeAccess$pop.getKindSet$ui() & 1024) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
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
        }
        if (obj != null && obj != focusTargetNode) {
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0038, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.focus.FocusTargetNode getActiveChild(androidx.compose.ui.focus.FocusTargetNode r9) {
        /*
            androidx.compose.ui.Modifier$Node r0 = r9.getNode()
            boolean r0 = r0.isAttached
            r1 = 0
            if (r0 != 0) goto Lb
            goto Lcc
        Lb:
            androidx.compose.ui.Modifier$Node r0 = r9.getNode()
            boolean r0 = r0.isAttached
            if (r0 != 0) goto L19
            java.lang.String r0 = "visitChildren called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L19:
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r2]
            r4 = 0
            r0.<init>(r3, r4)
            androidx.compose.ui.Modifier$Node r3 = r9.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui()
            if (r3 != 0) goto L35
            androidx.compose.ui.Modifier$Node r9 = r9.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r0, r9, r4)
            goto L38
        L35:
            r0.add(r3)
        L38:
            int r9 = r0.getSize()
            if (r9 == 0) goto Lcc
            r9 = 1
            java.lang.Object r3 = androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(r9, r0)
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r5 = r3.getAggregateChildKindSet$ui()
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 != 0) goto L51
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r0, r3, r4)
            goto L38
        L51:
            if (r3 == 0) goto L38
            int r5 = r3.getKindSet$ui()
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto Lc7
            r5 = r1
        L5c:
            if (r3 == 0) goto L38
            boolean r6 = r3 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r6 == 0) goto L84
            androidx.compose.ui.focus.FocusTargetNode r3 = (androidx.compose.ui.focus.FocusTargetNode) r3
            androidx.compose.ui.Modifier$Node r6 = r3.getNode()
            boolean r6 = r6.isAttached
            if (r6 == 0) goto Lc2
            androidx.compose.ui.focus.FocusStateImpl r6 = r3.getFocusState()
            int r6 = r6.ordinal()
            if (r6 == 0) goto L83
            if (r6 == r9) goto L83
            r7 = 2
            if (r6 == r7) goto L83
            r3 = 3
            if (r6 != r3) goto L7f
            goto Lc2
        L7f:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r1
        L83:
            return r3
        L84:
            int r6 = r3.getKindSet$ui()
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto Lc2
            boolean r6 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto Lc2
            r6 = r3
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui()
            r7 = r4
        L98:
            if (r6 == 0) goto Lbf
            int r8 = r6.getKindSet$ui()
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto Lba
            int r7 = r7 + 1
            if (r7 != r9) goto La8
            r3 = r6
            goto Lba
        La8:
            if (r5 != 0) goto Lb1
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r2]
            r5.<init>(r8, r4)
        Lb1:
            if (r3 == 0) goto Lb7
            r5.add(r3)
            r3 = r1
        Lb7:
            r5.add(r6)
        Lba:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui()
            goto L98
        Lbf:
            if (r7 != r9) goto Lc2
            goto L5c
        Lc2:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L5c
        Lc7:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui()
            goto L51
        Lcc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusTraversalKt.getActiveChild(androidx.compose.ui.focus.FocusTargetNode):androidx.compose.ui.focus.FocusTargetNode");
    }

    public static final boolean isEligibleForFocusSearch(FocusTargetNode focusTargetNode) {
        LayoutNode layoutNode;
        NodeCoordinator coordinator$ui;
        LayoutNode layoutNode2;
        NodeCoordinator coordinator$ui2 = focusTargetNode.getCoordinator$ui();
        return (coordinator$ui2 == null || (layoutNode = coordinator$ui2.getLayoutNode()) == null || !layoutNode.getMeasurePassDelegate$ui().isPlaced || (coordinator$ui = focusTargetNode.getCoordinator$ui()) == null || (layoutNode2 = coordinator$ui.getLayoutNode()) == null || !layoutNode2.isAttached$1()) ? false : true;
    }
}
