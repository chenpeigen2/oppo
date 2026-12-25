package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.util.PointerIdArray;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.PointerInputModifierNode;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Node extends NodeParent {
    private LayoutCoordinates coordinates;
    private final Modifier.Node modifierNode;
    private PointerEvent pointerEvent;
    public boolean wasIn;
    private final PointerIdArray pointerIds = new PointerIdArray();
    private final LongSparseArray relevantChanges = new LongSparseArray(2);
    public boolean isIn = true;
    public boolean hasExited = true;

    public Node(Modifier.Node node) {
        this.modifierNode = node;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x025a  */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v10, types: [int] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean buildCache(androidx.collection.LongSparseArray r45, androidx.compose.ui.layout.LayoutCoordinates r46, androidx.compose.ui.input.pointer.InternalPointerEvent r47, boolean r48) {
        /*
            Method dump skipped, instructions count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.Node.buildCache(androidx.collection.LongSparseArray, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.input.pointer.InternalPointerEvent, boolean):boolean");
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public void cleanUpHits(InternalPointerEvent internalPointerEvent) {
        super.cleanUpHits(internalPointerEvent);
        PointerEvent pointerEvent = this.pointerEvent;
        if (pointerEvent == null) {
            return;
        }
        this.wasIn = this.isIn;
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = changes.get(i);
            boolean pressed = pointerInputChange.getPressed();
            boolean zM3738activeHoverEvent0FcD4WY = internalPointerEvent.m3738activeHoverEvent0FcD4WY(pointerInputChange.m3773getIdJ3iCeTQ());
            boolean z = this.isIn;
            if ((!pressed && !zM3738activeHoverEvent0FcD4WY) || (!pressed && !z)) {
                this.pointerIds.remove(pointerInputChange.m3773getIdJ3iCeTQ());
            }
        }
        this.isIn = false;
        this.hasExited = pointerEvent.m3745getType7fucELk() == PointerEventType.Companion.m3751getExit7fucELk();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final void dispatchCancel() {
        MutableVector children = getChildren();
        Object[] objArr = children.content;
        int size = children.getSize();
        for (int i = 0; i < size; i++) {
            ((Node) objArr[i]).dispatchCancel();
        }
        DelegatingNode delegatingNodeAccess$pop = this.modifierNode;
        ?? mutableVector = 0;
        while (delegatingNodeAccess$pop != 0) {
            if (delegatingNodeAccess$pop instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) delegatingNodeAccess$pop).onCancelPointerInput();
            } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 16) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                int i2 = 0;
                mutableVector = mutableVector;
                delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                while (delegate$ui != null) {
                    if ((delegate$ui.getKindSet$ui() & 16) != 0) {
                        i2++;
                        mutableVector = mutableVector;
                        if (i2 == 1) {
                            delegatingNodeAccess$pop = delegate$ui;
                        } else {
                            if (mutableVector == 0) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (delegatingNodeAccess$pop != 0) {
                                mutableVector.add(delegatingNodeAccess$pop);
                                delegatingNodeAccess$pop = 0;
                            }
                            mutableVector.add(delegate$ui);
                        }
                    }
                    delegate$ui = delegate$ui.getChild$ui();
                    mutableVector = mutableVector;
                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                }
                if (i2 == 1) {
                }
            }
            delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    public boolean dispatchFinalEventPass(InternalPointerEvent internalPointerEvent) {
        LayoutNode layoutNode;
        boolean z = false;
        z = false;
        z = false;
        if (!this.relevantChanges.isEmpty()) {
            Modifier.Node node = this.modifierNode;
            if (node.isAttached) {
                NodeCoordinator coordinator$ui = node.getCoordinator$ui();
                if ((coordinator$ui == null || (layoutNode = coordinator$ui.getLayoutNode()) == null) ? false : layoutNode.getMeasurePassDelegate$ui().isPlaced) {
                    PointerEvent pointerEvent = this.pointerEvent;
                    pointerEvent.getClass();
                    LayoutCoordinates layoutCoordinates = this.coordinates;
                    layoutCoordinates.getClass();
                    long jMo3828getSizeYbymL2g = layoutCoordinates.mo3828getSizeYbymL2g();
                    DelegatingNode delegatingNodeAccess$pop = this.modifierNode;
                    ?? mutableVector = 0;
                    while (delegatingNodeAccess$pop != 0) {
                        if (delegatingNodeAccess$pop instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) delegatingNodeAccess$pop).mo119onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Final, jMo3828getSizeYbymL2g);
                        } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 16) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                            Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                            int i = 0;
                            delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                            mutableVector = mutableVector;
                            while (delegate$ui != null) {
                                if ((delegate$ui.getKindSet$ui() & 16) != 0) {
                                    i++;
                                    mutableVector = mutableVector;
                                    if (i == 1) {
                                        delegatingNodeAccess$pop = delegate$ui;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                        }
                                        if (delegatingNodeAccess$pop != 0) {
                                            mutableVector.add(delegatingNodeAccess$pop);
                                            delegatingNodeAccess$pop = 0;
                                        }
                                        mutableVector.add(delegate$ui);
                                    }
                                }
                                delegate$ui = delegate$ui.getChild$ui();
                                delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                mutableVector = mutableVector;
                            }
                            if (i == 1) {
                            }
                        }
                        delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                    }
                    if (this.modifierNode.isAttached) {
                        MutableVector children = getChildren();
                        Object[] objArr = children.content;
                        int size = children.getSize();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((Node) objArr[i2]).dispatchFinalEventPass(internalPointerEvent);
                        }
                    }
                    z = true;
                }
            }
        }
        cleanUpHits(internalPointerEvent);
        this.relevantChanges.clear();
        this.coordinates = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    public boolean dispatchMainEventPass(LongSparseArray longSparseArray, LayoutCoordinates layoutCoordinates, InternalPointerEvent internalPointerEvent, boolean z) {
        LayoutNode layoutNode;
        if (!this.relevantChanges.isEmpty()) {
            Modifier.Node node = this.modifierNode;
            if (node.isAttached) {
                NodeCoordinator coordinator$ui = node.getCoordinator$ui();
                if ((coordinator$ui == null || (layoutNode = coordinator$ui.getLayoutNode()) == null) ? false : layoutNode.getMeasurePassDelegate$ui().isPlaced) {
                    PointerEvent pointerEvent = this.pointerEvent;
                    pointerEvent.getClass();
                    LayoutCoordinates layoutCoordinates2 = this.coordinates;
                    layoutCoordinates2.getClass();
                    long jMo3828getSizeYbymL2g = layoutCoordinates2.mo3828getSizeYbymL2g();
                    DelegatingNode delegatingNodeAccess$pop = this.modifierNode;
                    ?? mutableVector = 0;
                    while (delegatingNodeAccess$pop != 0) {
                        if (delegatingNodeAccess$pop instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) delegatingNodeAccess$pop).mo119onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Initial, jMo3828getSizeYbymL2g);
                        } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 16) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                            Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                            int i = 0;
                            delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                            mutableVector = mutableVector;
                            while (delegate$ui != null) {
                                if ((delegate$ui.getKindSet$ui() & 16) != 0) {
                                    i++;
                                    mutableVector = mutableVector;
                                    if (i == 1) {
                                        delegatingNodeAccess$pop = delegate$ui;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                        }
                                        if (delegatingNodeAccess$pop != 0) {
                                            mutableVector.add(delegatingNodeAccess$pop);
                                            delegatingNodeAccess$pop = 0;
                                        }
                                        mutableVector.add(delegate$ui);
                                    }
                                }
                                delegate$ui = delegate$ui.getChild$ui();
                                delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                mutableVector = mutableVector;
                            }
                            if (i == 1) {
                            }
                        }
                        delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                    }
                    if (this.modifierNode.isAttached) {
                        MutableVector children = getChildren();
                        Object[] objArr = children.content;
                        int size = children.getSize();
                        for (int i2 = 0; i2 < size; i2++) {
                            Node node2 = (Node) objArr[i2];
                            LongSparseArray longSparseArray2 = this.relevantChanges;
                            LayoutCoordinates layoutCoordinates3 = this.coordinates;
                            layoutCoordinates3.getClass();
                            node2.dispatchMainEventPass(longSparseArray2, layoutCoordinates3, internalPointerEvent, z);
                        }
                    }
                    DelegatingNode delegatingNodeAccess$pop2 = this.modifierNode;
                    if (delegatingNodeAccess$pop2.isAttached) {
                        ?? mutableVector2 = 0;
                        while (delegatingNodeAccess$pop2 != 0) {
                            if (delegatingNodeAccess$pop2 instanceof PointerInputModifierNode) {
                                ((PointerInputModifierNode) delegatingNodeAccess$pop2).mo119onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Main, jMo3828getSizeYbymL2g);
                            } else if ((delegatingNodeAccess$pop2.getKindSet$ui() & 16) != 0 && (delegatingNodeAccess$pop2 instanceof DelegatingNode)) {
                                Modifier.Node delegate$ui2 = delegatingNodeAccess$pop2.getDelegate$ui();
                                int i3 = 0;
                                delegatingNodeAccess$pop2 = delegatingNodeAccess$pop2;
                                mutableVector2 = mutableVector2;
                                while (delegate$ui2 != null) {
                                    if ((delegate$ui2.getKindSet$ui() & 16) != 0) {
                                        i3++;
                                        mutableVector2 = mutableVector2;
                                        if (i3 == 1) {
                                            delegatingNodeAccess$pop2 = delegate$ui2;
                                        } else {
                                            if (mutableVector2 == 0) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (delegatingNodeAccess$pop2 != 0) {
                                                mutableVector2.add(delegatingNodeAccess$pop2);
                                                delegatingNodeAccess$pop2 = 0;
                                            }
                                            mutableVector2.add(delegate$ui2);
                                        }
                                    }
                                    delegate$ui2 = delegate$ui2.getChild$ui();
                                    delegatingNodeAccess$pop2 = delegatingNodeAccess$pop2;
                                    mutableVector2 = mutableVector2;
                                }
                                if (i3 == 1) {
                                }
                            }
                            delegatingNodeAccess$pop2 = DelegatableNodeKt.access$pop(mutableVector2);
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final Modifier.Node getModifierNode() {
        return this.modifierNode;
    }

    public final PointerIdArray getPointerIds() {
        return this.pointerIds;
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public void removeInvalidPointerIdsAndChanges(long j, MutableObjectList mutableObjectList) {
        if (this.pointerIds.contains(j) && !mutableObjectList.contains(this)) {
            this.pointerIds.remove(j);
            this.relevantChanges.remove(j);
        }
        MutableVector children = getChildren();
        Object[] objArr = children.content;
        int size = children.getSize();
        for (int i = 0; i < size; i++) {
            ((Node) objArr[i]).removeInvalidPointerIdsAndChanges(j, mutableObjectList);
        }
    }

    public String toString() {
        return "Node(modifierNode=" + this.modifierNode + ", children=" + getChildren() + ", pointerIds=" + this.pointerIds + ')';
    }
}
