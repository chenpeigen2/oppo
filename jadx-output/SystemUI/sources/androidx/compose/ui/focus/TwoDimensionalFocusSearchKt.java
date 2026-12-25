package androidx.compose.ui.focus;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class TwoDimensionalFocusSearchKt {
    private static final String InvalidFocusDirection = "This function should only be used for 2-D focus search";
    private static final String NoActiveChild = "ActiveParent must have a focusedChild";

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: beamBeats-I7lrPNg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m2802beamBeatsI7lrPNg(androidx.compose.ui.geometry.Rect r5, androidx.compose.ui.geometry.Rect r6, androidx.compose.ui.geometry.Rect r7, int r8) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt.m2802beamBeatsI7lrPNg(androidx.compose.ui.geometry.Rect, androidx.compose.ui.geometry.Rect, androidx.compose.ui.geometry.Rect, int):boolean");
    }

    public static final boolean beamBeats_I7lrPNg$inSourceBeam(int i, Rect rect, Rect rect2) {
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (i == companion.m2762getLeftdhqQ8s() || i == companion.m2765getRightdhqQ8s()) {
            if (rect.getBottom() > rect2.getTop() && rect.getTop() < rect2.getBottom()) {
                return true;
            }
        } else {
            if (i != companion.m2766getUpdhqQ8s() && i != companion.m2759getDowndhqQ8s()) {
                Path$$ExternalSyntheticBUOutline0.m$1(InvalidFocusDirection);
                return false;
            }
            if (rect.getRight() > rect2.getLeft() && rect.getLeft() < rect2.getRight()) {
                return true;
            }
        }
        return false;
    }

    public static final void collectAccessibleChildren(FocusTargetNode focusTargetNode, MutableVector mutableVector) {
        if (!focusTargetNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child$ui = focusTargetNode.getNode().getChild$ui();
        if (child$ui == null) {
            DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector2, focusTargetNode.getNode(), false);
        } else {
            mutableVector2.add(child$ui);
        }
        while (mutableVector2.getSize() != 0) {
            Modifier.Node nodeAccess$pop = (Modifier.Node) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, mutableVector2);
            if ((nodeAccess$pop.getAggregateChildKindSet$ui() & 1024) == 0) {
                DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector2, nodeAccess$pop, false);
            } else {
                while (true) {
                    if (nodeAccess$pop == null) {
                        break;
                    }
                    if ((nodeAccess$pop.getKindSet$ui() & 1024) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeAccess$pop != null) {
                            if (nodeAccess$pop instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeAccess$pop;
                                if (focusTargetNode2.isAttached && !DelegatableNodeKt.requireLayoutNode(focusTargetNode2).isDeactivated) {
                                    if (focusTargetNode2.fetchFocusProperties$ui().getCanFocus()) {
                                        mutableVector.add(focusTargetNode2);
                                    } else {
                                        collectAccessibleChildren(focusTargetNode2, mutableVector);
                                    }
                                }
                            } else if ((nodeAccess$pop.getKindSet$ui() & 1024) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                int i = 0;
                                for (Modifier.Node delegate$ui = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui != null; delegate$ui = delegate$ui.getChild$ui()) {
                                    if ((delegate$ui.getKindSet$ui() & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeAccess$pop = delegate$ui;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeAccess$pop != null) {
                                                mutableVector3.add(nodeAccess$pop);
                                                nodeAccess$pop = null;
                                            }
                                            mutableVector3.add(delegate$ui);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector3);
                        }
                    } else {
                        nodeAccess$pop = nodeAccess$pop.getChild$ui();
                    }
                }
            }
        }
    }

    /* renamed from: findBestCandidate-4WY_MpI, reason: not valid java name */
    public static final FocusTargetNode m2803findBestCandidate4WY_MpI(MutableVector mutableVector, Rect rect, int i) {
        Rect rectTranslate;
        FocusDirection.Companion companion = FocusDirection.Companion;
        FocusTargetNode focusTargetNode = null;
        if (i == companion.m2762getLeftdhqQ8s()) {
            rectTranslate = rect.translate((rect.getRight() - rect.getLeft()) + 1.0f, 0.0f);
        } else if (i == companion.m2765getRightdhqQ8s()) {
            rectTranslate = rect.translate(-((rect.getRight() - rect.getLeft()) + 1.0f), 0.0f);
        } else if (i == companion.m2766getUpdhqQ8s()) {
            rectTranslate = rect.translate(0.0f, (rect.getBottom() - rect.getTop()) + 1.0f);
        } else {
            if (i != companion.m2759getDowndhqQ8s()) {
                Path$$ExternalSyntheticBUOutline0.m$1(InvalidFocusDirection);
                return null;
            }
            rectTranslate = rect.translate(0.0f, -((rect.getBottom() - rect.getTop()) + 1.0f));
        }
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i2 = 0; i2 < size; i2++) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) objArr[i2];
            if (FocusTraversalKt.isEligibleForFocusSearch(focusTargetNode2)) {
                Rect rectFocusRect = FocusTraversalKt.focusRect(focusTargetNode2);
                if (m2806isBetterCandidateI7lrPNg(rectFocusRect, rectTranslate, rect, i)) {
                    focusTargetNode = focusTargetNode2;
                    rectTranslate = rectFocusRect;
                }
            }
        }
        return focusTargetNode;
    }

    /* renamed from: findChildCorrespondingToFocusEnter--OM-vw8, reason: not valid java name */
    public static final boolean m2804findChildCorrespondingToFocusEnterOMvw8(FocusTargetNode focusTargetNode, int i, Function1 function1) {
        Rect rect;
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16], 0);
        collectAccessibleChildren(focusTargetNode, mutableVector);
        if (mutableVector.getSize() <= 1) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) (mutableVector.getSize() == 0 ? null : mutableVector.content[0]);
            if (focusTargetNode2 != null) {
                return ((Boolean) function1.invoke(focusTargetNode2)).booleanValue();
            }
        } else {
            FocusDirection.Companion companion = FocusDirection.Companion;
            if (i == companion.m2760getEnterdhqQ8s()) {
                i = companion.m2765getRightdhqQ8s();
            }
            if (i == companion.m2765getRightdhqQ8s() || i == companion.m2759getDowndhqQ8s()) {
                Rect rectFocusRect = FocusTraversalKt.focusRect(focusTargetNode);
                rect = new Rect(rectFocusRect.getLeft(), rectFocusRect.getTop(), rectFocusRect.getLeft(), rectFocusRect.getTop());
            } else {
                if (i != companion.m2762getLeftdhqQ8s() && i != companion.m2766getUpdhqQ8s()) {
                    Path$$ExternalSyntheticBUOutline0.m$1(InvalidFocusDirection);
                    return false;
                }
                Rect rectFocusRect2 = FocusTraversalKt.focusRect(focusTargetNode);
                rect = new Rect(rectFocusRect2.getRight(), rectFocusRect2.getBottom(), rectFocusRect2.getRight(), rectFocusRect2.getBottom());
            }
            FocusTargetNode focusTargetNodeM2803findBestCandidate4WY_MpI = m2803findBestCandidate4WY_MpI(mutableVector, rect, i);
            if (focusTargetNodeM2803findBestCandidate4WY_MpI != null) {
                return ((Boolean) function1.invoke(focusTargetNodeM2803findBestCandidate4WY_MpI)).booleanValue();
            }
        }
        return false;
    }

    /* renamed from: generateAndSearchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m2805generateAndSearchChildren4C6V_qg(final FocusTargetNode focusTargetNode, final int i, final Rect rect, final Function1 function1) {
        if (m2807searchChildren4C6V_qg(focusTargetNode, i, rect, function1)) {
            return true;
        }
        final FocusTargetNode activeFocusTargetNode = DelegatableNodeKt.requireOwner(focusTargetNode).getFocusOwner().getActiveFocusTargetNode();
        Boolean bool = (Boolean) BeyondBoundsLayoutKt.m2755searchBeyondBoundsOMvw8(focusTargetNode, i, new Function1() { // from class: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                BeyondBoundsLayout.BeyondBoundsScope beyondBoundsScope = (BeyondBoundsLayout.BeyondBoundsScope) obj;
                if (activeFocusTargetNode != DelegatableNodeKt.requireOwner(focusTargetNode).getFocusOwner().getActiveFocusTargetNode()) {
                    return Boolean.TRUE;
                }
                boolean zM2807searchChildren4C6V_qg = TwoDimensionalFocusSearchKt.m2807searchChildren4C6V_qg(focusTargetNode, i, rect, function1);
                Boolean boolValueOf = Boolean.valueOf(zM2807searchChildren4C6V_qg);
                if (zM2807searchChildren4C6V_qg || !beyondBoundsScope.getHasMoreContent()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: isBetterCandidate-I7lrPNg, reason: not valid java name */
    public static final boolean m2806isBetterCandidateI7lrPNg(Rect rect, Rect rect2, Rect rect3, int i) {
        if (!isBetterCandidate_I7lrPNg$isCandidate(i, rect, rect3)) {
            return false;
        }
        if (isBetterCandidate_I7lrPNg$isCandidate(i, rect2, rect3) && !m2802beamBeatsI7lrPNg(rect3, rect, rect2, i)) {
            return !m2802beamBeatsI7lrPNg(rect3, rect2, rect, i) && isBetterCandidate_I7lrPNg$weightedDistance(i, rect3, rect) < isBetterCandidate_I7lrPNg$weightedDistance(i, rect3, rect2);
        }
        return true;
    }

    public static final boolean isBetterCandidate_I7lrPNg$isCandidate(int i, Rect rect, Rect rect2) {
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (i == companion.m2762getLeftdhqQ8s()) {
            return (rect2.getRight() > rect.getRight() || rect2.getLeft() >= rect.getRight()) && rect2.getLeft() > rect.getLeft();
        }
        if (i == companion.m2765getRightdhqQ8s()) {
            return (rect2.getLeft() < rect.getLeft() || rect2.getRight() <= rect.getLeft()) && rect2.getRight() < rect.getRight();
        }
        if (i == companion.m2766getUpdhqQ8s()) {
            return (rect2.getBottom() > rect.getBottom() || rect2.getTop() >= rect.getBottom()) && rect2.getTop() > rect.getTop();
        }
        if (i == companion.m2759getDowndhqQ8s()) {
            return (rect2.getTop() < rect.getTop() || rect2.getBottom() <= rect.getTop()) && rect2.getBottom() < rect.getBottom();
        }
        Path$$ExternalSyntheticBUOutline0.m$1(InvalidFocusDirection);
        return false;
    }

    public static final long isBetterCandidate_I7lrPNg$weightedDistance(int i, Rect rect, Rect rect2) {
        float top;
        float bottom;
        float bottom2;
        float top2;
        float bottom3;
        float top3;
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (i == companion.m2762getLeftdhqQ8s()) {
            top = rect.getLeft();
            bottom = rect2.getRight();
        } else if (i == companion.m2765getRightdhqQ8s()) {
            top = rect2.getLeft();
            bottom = rect.getRight();
        } else if (i == companion.m2766getUpdhqQ8s()) {
            top = rect.getTop();
            bottom = rect2.getBottom();
        } else {
            if (i != companion.m2759getDowndhqQ8s()) {
                Path$$ExternalSyntheticBUOutline0.m$1(InvalidFocusDirection);
                return 0L;
            }
            top = rect2.getTop();
            bottom = rect.getBottom();
        }
        float f = top - bottom;
        if (f < 0.0f) {
            f = 0.0f;
        }
        long j = (long) f;
        if (i == companion.m2762getLeftdhqQ8s() || i == companion.m2765getRightdhqQ8s()) {
            bottom2 = ((rect.getBottom() - rect.getTop()) / 2.0f) + rect.getTop();
            top2 = rect2.getTop();
            bottom3 = rect2.getBottom();
            top3 = rect2.getTop();
        } else {
            if (i != companion.m2766getUpdhqQ8s() && i != companion.m2759getDowndhqQ8s()) {
                Path$$ExternalSyntheticBUOutline0.m$1(InvalidFocusDirection);
                return 0L;
            }
            bottom2 = ((rect.getRight() - rect.getLeft()) / 2.0f) + rect.getLeft();
            top2 = rect2.getLeft();
            bottom3 = rect2.getRight();
            top3 = rect2.getLeft();
        }
        long j2 = (long) (bottom2 - (((bottom3 - top3) / 2.0f) + top2));
        return (j2 * j2) + (13 * j * j);
    }

    /* renamed from: searchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m2807searchChildren4C6V_qg(FocusTargetNode focusTargetNode, int i, Rect rect, Function1 function1) {
        FocusTargetNode focusTargetNodeM2803findBestCandidate4WY_MpI;
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16], 0);
        if (!focusTargetNode.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child$ui = focusTargetNode.getNode().getChild$ui();
        if (child$ui == null) {
            DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector2, focusTargetNode.getNode(), false);
        } else {
            mutableVector2.add(child$ui);
        }
        while (mutableVector2.getSize() != 0) {
            Modifier.Node nodeAccess$pop = (Modifier.Node) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, mutableVector2);
            if ((nodeAccess$pop.getAggregateChildKindSet$ui() & 1024) == 0) {
                DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector2, nodeAccess$pop, false);
            } else {
                while (true) {
                    if (nodeAccess$pop == null) {
                        break;
                    }
                    if ((nodeAccess$pop.getKindSet$ui() & 1024) != 0) {
                        MutableVector mutableVector3 = null;
                        while (nodeAccess$pop != null) {
                            if (nodeAccess$pop instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeAccess$pop;
                                if (focusTargetNode2.isAttached) {
                                    mutableVector.add(focusTargetNode2);
                                }
                            } else if ((nodeAccess$pop.getKindSet$ui() & 1024) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                int i2 = 0;
                                for (Modifier.Node delegate$ui = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui != null; delegate$ui = delegate$ui.getChild$ui()) {
                                    if ((delegate$ui.getKindSet$ui() & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodeAccess$pop = delegate$ui;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeAccess$pop != null) {
                                                mutableVector3.add(nodeAccess$pop);
                                                nodeAccess$pop = null;
                                            }
                                            mutableVector3.add(delegate$ui);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector3);
                        }
                    } else {
                        nodeAccess$pop = nodeAccess$pop.getChild$ui();
                    }
                }
            }
        }
        while (mutableVector.getSize() != 0 && (focusTargetNodeM2803findBestCandidate4WY_MpI = m2803findBestCandidate4WY_MpI(mutableVector, rect, i)) != null) {
            if (focusTargetNodeM2803findBestCandidate4WY_MpI.fetchFocusProperties$ui().getCanFocus()) {
                return ((Boolean) function1.invoke(focusTargetNodeM2803findBestCandidate4WY_MpI)).booleanValue();
            }
            if (m2805generateAndSearchChildren4C6V_qg(focusTargetNodeM2803findBestCandidate4WY_MpI, i, rect, function1)) {
                return true;
            }
            mutableVector.remove(focusTargetNodeM2803findBestCandidate4WY_MpI);
        }
        return false;
    }

    /* renamed from: twoDimensionalFocusSearch-sMXa3k8, reason: not valid java name */
    public static final Boolean m2808twoDimensionalFocusSearchsMXa3k8(FocusTargetNode focusTargetNode, int i, Rect rect, Function1 function1) {
        int iOrdinal = focusTargetNode.getFocusState().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode activeChild = FocusTraversalKt.getActiveChild(focusTargetNode);
                if (activeChild == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1(NoActiveChild);
                    return null;
                }
                int iOrdinal2 = activeChild.getFocusState().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolM2808twoDimensionalFocusSearchsMXa3k8 = m2808twoDimensionalFocusSearchsMXa3k8(activeChild, i, rect, function1);
                        if (!Intrinsics.areEqual(boolM2808twoDimensionalFocusSearchsMXa3k8, Boolean.FALSE)) {
                            return boolM2808twoDimensionalFocusSearchsMXa3k8;
                        }
                        if (rect == null) {
                            if (activeChild.getFocusState() != FocusStateImpl.ActiveParent) {
                                Path$$ExternalSyntheticBUOutline0.m$1("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(activeChild);
                            if (focusTargetNodeFindActiveFocusNode == null) {
                                Path$$ExternalSyntheticBUOutline0.m$1(NoActiveChild);
                                return null;
                            }
                            rect = FocusTraversalKt.focusRect(focusTargetNodeFindActiveFocusNode);
                        }
                        return Boolean.valueOf(m2805generateAndSearchChildren4C6V_qg(focusTargetNode, i, rect, function1));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                        Path$$ExternalSyntheticBUOutline0.m$1(NoActiveChild);
                        return null;
                    }
                }
                if (rect == null) {
                    rect = FocusTraversalKt.focusRect(activeChild);
                }
                return Boolean.valueOf(m2805generateAndSearchChildren4C6V_qg(focusTargetNode, i, rect, function1));
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return focusTargetNode.fetchFocusProperties$ui().getCanFocus() ? (Boolean) function1.invoke(focusTargetNode) : rect == null ? Boolean.valueOf(m2804findChildCorrespondingToFocusEnterOMvw8(focusTargetNode, i, function1)) : Boolean.valueOf(m2807searchChildren4C6V_qg(focusTargetNode, i, rect, function1));
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return Boolean.valueOf(m2804findChildCorrespondingToFocusEnterOMvw8(focusTargetNode, i, function1));
    }
}
