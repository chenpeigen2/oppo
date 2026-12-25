package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class FocusTransactionsKt {
    public static final boolean captureFocus(FocusTargetNode focusTargetNode) {
        int iOrdinal = focusTargetNode.getFocusState().ordinal();
        if (iOrdinal == 0) {
            DelegatableNodeKt.requireOwner(focusTargetNode).getFocusOwner().setFocusCaptured(true);
            focusTargetNode.dispatchFocusCallbacks$ui(FocusStateImpl.Active, FocusStateImpl.Captured);
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
        }
        return false;
    }

    public static final boolean clearFocus(FocusTargetNode focusTargetNode, boolean z, boolean z2) {
        int iOrdinal = focusTargetNode.getFocusState().ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return z;
            }
            if (iOrdinal == 3) {
                return true;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return false;
        }
        FocusTargetNode activeChild = FocusTraversalKt.getActiveChild(focusTargetNode);
        if (!(activeChild != null ? clearFocus(activeChild, z, z2) : true)) {
            return false;
        }
        if (z2) {
            focusTargetNode.dispatchFocusCallbacks$ui(FocusStateImpl.ActiveParent, FocusStateImpl.Inactive);
        }
        return true;
    }

    public static final boolean freeFocus(FocusTargetNode focusTargetNode) {
        int iOrdinal = focusTargetNode.getFocusState().ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                DelegatableNodeKt.requireOwner(focusTargetNode).getFocusOwner().setFocusCaptured(false);
                focusTargetNode.dispatchFocusCallbacks$ui(FocusStateImpl.Captured, FocusStateImpl.Active);
                return true;
            }
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
        }
        return false;
    }

    /* renamed from: performCustomClearFocus-Mxy_nc0, reason: not valid java name */
    public static final CustomDestinationResult m2788performCustomClearFocusMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        int iOrdinal = focusTargetNode.getFocusState().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode activeChild = FocusTraversalKt.getActiveChild(focusTargetNode);
                if (activeChild == null) {
                    Path$$ExternalSyntheticBUOutline0.m("ActiveParent with no focused child");
                    return null;
                }
                CustomDestinationResult customDestinationResultM2788performCustomClearFocusMxy_nc0 = m2788performCustomClearFocusMxy_nc0(activeChild, i);
                CustomDestinationResult customDestinationResult = CustomDestinationResult.None;
                CustomDestinationResult customDestinationResult2 = customDestinationResultM2788performCustomClearFocusMxy_nc0 != customDestinationResult ? customDestinationResultM2788performCustomClearFocusMxy_nc0 : null;
                if (customDestinationResult2 != null) {
                    return customDestinationResult2;
                }
                if (focusTargetNode.isProcessingCustomExit) {
                    return customDestinationResult;
                }
                focusTargetNode.isProcessingCustomExit = true;
                try {
                    FocusProperties focusPropertiesFetchFocusProperties$ui = focusTargetNode.fetchFocusProperties$ui();
                    CancelIndicatingFocusBoundaryScope cancelIndicatingFocusBoundaryScope = new CancelIndicatingFocusBoundaryScope(i);
                    FocusOwner focusOwner = DelegatableNodeKt.requireOwner(focusTargetNode).getFocusOwner();
                    FocusTargetNode activeFocusTargetNode = focusOwner.getActiveFocusTargetNode();
                    focusPropertiesFetchFocusProperties$ui.getOnExit().invoke(cancelIndicatingFocusBoundaryScope);
                    FocusTargetNode activeFocusTargetNode2 = focusOwner.getActiveFocusTargetNode();
                    if (cancelIndicatingFocusBoundaryScope.isCanceled) {
                        FocusRequester.Companion companion = FocusRequester.Companion;
                        FocusRequester cancel = companion.getCancel();
                        if (cancel == companion.getCancel()) {
                            return CustomDestinationResult.Cancelled;
                        }
                        if (cancel == companion.getRedirect$ui()) {
                            return CustomDestinationResult.Redirected;
                        }
                        return FocusRequester.m2779requestFocus3ESFkO8$default(cancel) ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                    }
                    if (activeFocusTargetNode == activeFocusTargetNode2 || activeFocusTargetNode2 == null) {
                        return customDestinationResult;
                    }
                    FocusRequester.Companion companion2 = FocusRequester.Companion;
                    FocusRequester redirect$ui = companion2.getRedirect$ui();
                    if (redirect$ui == companion2.getCancel()) {
                        return CustomDestinationResult.Cancelled;
                    }
                    if (redirect$ui == companion2.getRedirect$ui()) {
                        return CustomDestinationResult.Redirected;
                    }
                    return FocusRequester.m2779requestFocus3ESFkO8$default(redirect$ui) ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                } finally {
                    focusTargetNode.isProcessingCustomExit = false;
                }
            }
            if (iOrdinal == 2) {
                return CustomDestinationResult.Cancelled;
            }
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return CustomDestinationResult.None;
    }

    /* renamed from: performCustomEnter-Mxy_nc0, reason: not valid java name */
    public static final CustomDestinationResult m2789performCustomEnterMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        if (!focusTargetNode.isProcessingCustomEnter) {
            focusTargetNode.isProcessingCustomEnter = true;
            try {
                FocusProperties focusPropertiesFetchFocusProperties$ui = focusTargetNode.fetchFocusProperties$ui();
                CancelIndicatingFocusBoundaryScope cancelIndicatingFocusBoundaryScope = new CancelIndicatingFocusBoundaryScope(i);
                FocusOwner focusOwner = DelegatableNodeKt.requireOwner(focusTargetNode).getFocusOwner();
                FocusTargetNode activeFocusTargetNode = focusOwner.getActiveFocusTargetNode();
                focusPropertiesFetchFocusProperties$ui.getOnEnter().invoke(cancelIndicatingFocusBoundaryScope);
                FocusTargetNode activeFocusTargetNode2 = focusOwner.getActiveFocusTargetNode();
                if (cancelIndicatingFocusBoundaryScope.isCanceled) {
                    FocusRequester.Companion companion = FocusRequester.Companion;
                    FocusRequester cancel = companion.getCancel();
                    if (cancel == companion.getCancel()) {
                        return CustomDestinationResult.Cancelled;
                    }
                    if (cancel == companion.getRedirect$ui()) {
                        return CustomDestinationResult.Redirected;
                    }
                    return FocusRequester.m2779requestFocus3ESFkO8$default(cancel) ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                }
                if (activeFocusTargetNode != activeFocusTargetNode2 && activeFocusTargetNode2 != null) {
                    FocusRequester.Companion companion2 = FocusRequester.Companion;
                    FocusRequester redirect$ui = companion2.getRedirect$ui();
                    if (redirect$ui == companion2.getCancel()) {
                        return CustomDestinationResult.Cancelled;
                    }
                    if (redirect$ui == companion2.getRedirect$ui()) {
                        return CustomDestinationResult.Redirected;
                    }
                    return FocusRequester.m2779requestFocus3ESFkO8$default(redirect$ui) ? CustomDestinationResult.Redirected : CustomDestinationResult.RedirectCancelled;
                }
            } finally {
                focusTargetNode.isProcessingCustomEnter = false;
            }
        }
        return CustomDestinationResult.None;
    }

    /* renamed from: performCustomRequestFocus-Mxy_nc0, reason: not valid java name */
    public static final CustomDestinationResult m2790performCustomRequestFocusMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        Modifier.Node nodeAccess$pop;
        NodeChain nodes$ui;
        int iOrdinal = focusTargetNode.getFocusState().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode activeChild = FocusTraversalKt.getActiveChild(focusTargetNode);
                if (activeChild != null) {
                    return m2788performCustomClearFocusMxy_nc0(activeChild, i);
                }
                Path$$ExternalSyntheticBUOutline0.m("ActiveParent with no focused child");
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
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
                if (focusTargetNode2 == null) {
                    return CustomDestinationResult.None;
                }
                int iOrdinal2 = focusTargetNode2.getFocusState().ordinal();
                if (iOrdinal2 == 0) {
                    return m2789performCustomEnterMxy_nc0(focusTargetNode2, i);
                }
                if (iOrdinal2 == 1) {
                    return m2790performCustomRequestFocusMxy_nc0(focusTargetNode2, i);
                }
                if (iOrdinal2 == 2) {
                    return CustomDestinationResult.Cancelled;
                }
                if (iOrdinal2 != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                CustomDestinationResult customDestinationResultM2790performCustomRequestFocusMxy_nc0 = m2790performCustomRequestFocusMxy_nc0(focusTargetNode2, i);
                CustomDestinationResult customDestinationResult = customDestinationResultM2790performCustomRequestFocusMxy_nc0 != CustomDestinationResult.None ? customDestinationResultM2790performCustomRequestFocusMxy_nc0 : null;
                return customDestinationResult == null ? m2789performCustomEnterMxy_nc0(focusTargetNode2, i) : customDestinationResult;
            }
        }
        return CustomDestinationResult.None;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0191 A[PHI: r14
  0x0191: PHI (r14v2 androidx.compose.runtime.collection.MutableVector) = 
  (r14v1 androidx.compose.runtime.collection.MutableVector)
  (r14v1 androidx.compose.runtime.collection.MutableVector)
  (r14v1 androidx.compose.runtime.collection.MutableVector)
  (r14v4 androidx.compose.runtime.collection.MutableVector)
 binds: [B:88:0x014a, B:90:0x0152, B:92:0x0156, B:106:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0235 A[ADDED_TO_REGION, LOOP:9: B:147:0x0235->B:154:0x0249, LOOP_START, PHI: r4
  0x0235: PHI (r4v7 int) = (r4v6 int), (r4v8 int) binds: [B:146:0x0233, B:154:0x0249] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean performRequestFocus(final androidx.compose.ui.focus.FocusTargetNode r18) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusTransactionsKt.performRequestFocus(androidx.compose.ui.focus.FocusTargetNode):boolean");
    }
}
