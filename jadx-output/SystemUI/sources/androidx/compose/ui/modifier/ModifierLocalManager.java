package androidx.compose.ui.modifier;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.Owner;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ModifierLocalManager {
    public boolean invalidated;
    private final Owner owner;
    private final MutableVector inserted = new MutableVector(new BackwardsCompatNode[16], 0);
    private final MutableVector insertedLocal = new MutableVector(new ModifierLocal[16], 0);
    private final MutableVector removed = new MutableVector(new LayoutNode[16], 0);
    private final MutableVector removedLocal = new MutableVector(new ModifierLocal[16], 0);

    public ModifierLocalManager(Owner owner) {
        this.owner = owner;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void invalidateConsumersOfNodeForKey(Modifier.Node node, ModifierLocal modifierLocal) {
        if (!node.getNode().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child$ui = node.getNode().getChild$ui();
        if (child$ui == null) {
            DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector, node.getNode(), false);
        } else {
            mutableVector.add(child$ui);
        }
        while (mutableVector.getSize() != 0) {
            Modifier.Node node2 = (Modifier.Node) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, mutableVector);
            if ((node2.getAggregateChildKindSet$ui() & 32) != 0) {
                for (Modifier.Node child$ui2 = node2; child$ui2 != null && child$ui2.isAttached; child$ui2 = child$ui2.getChild$ui()) {
                    if ((child$ui2.getKindSet$ui() & 32) != 0) {
                        DelegatingNode delegatingNodeAccess$pop = child$ui2;
                        ?? mutableVector2 = 0;
                        while (delegatingNodeAccess$pop != 0) {
                            if (delegatingNodeAccess$pop instanceof ModifierLocalModifierNode) {
                                ModifierLocalModifierNode modifierLocalModifierNode = (ModifierLocalModifierNode) delegatingNodeAccess$pop;
                                if (modifierLocalModifierNode instanceof BackwardsCompatNode) {
                                    ((BackwardsCompatNode) modifierLocalModifierNode).getElement();
                                }
                                if (modifierLocalModifierNode.getProvidedValues().contains$ui(modifierLocal)) {
                                    break;
                                }
                            } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 32) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                                Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                                int i = 0;
                                delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                mutableVector2 = mutableVector2;
                                while (delegate$ui != null) {
                                    if ((delegate$ui.getKindSet$ui() & 32) != 0) {
                                        i++;
                                        mutableVector2 = mutableVector2;
                                        if (i == 1) {
                                            delegatingNodeAccess$pop = delegate$ui;
                                        } else {
                                            if (mutableVector2 == 0) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (delegatingNodeAccess$pop != 0) {
                                                mutableVector2.add(delegatingNodeAccess$pop);
                                                delegatingNodeAccess$pop = 0;
                                            }
                                            mutableVector2.add(delegate$ui);
                                        }
                                    }
                                    delegate$ui = delegate$ui.getChild$ui();
                                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                    mutableVector2 = mutableVector2;
                                }
                                if (i == 1) {
                                }
                            }
                            delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector2);
                        }
                    }
                }
            }
            DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector, node2, false);
        }
    }

    public final Owner getOwner() {
        return this.owner;
    }

    public final void insertedProvider(BackwardsCompatNode backwardsCompatNode, ModifierLocal modifierLocal) {
        this.inserted.add(backwardsCompatNode);
        this.insertedLocal.add(modifierLocal);
        invalidate();
    }

    public final void invalidate() {
        if (this.invalidated) {
            return;
        }
        this.invalidated = true;
        this.owner.registerOnEndApplyChangesListener(new Function0() { // from class: androidx.compose.ui.modifier.ModifierLocalManager.invalidate.1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ModifierLocalManager.this.triggerUpdates();
                return Unit.INSTANCE;
            }
        });
    }

    public final void removedProvider(BackwardsCompatNode backwardsCompatNode, ModifierLocal modifierLocal) {
        this.removed.add(DelegatableNodeKt.requireLayoutNode(backwardsCompatNode));
        this.removedLocal.add(modifierLocal);
        invalidate();
    }

    public final void triggerUpdates() {
        this.invalidated = false;
        HashSet hashSet = new HashSet();
        MutableVector mutableVector = this.removed;
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode = (LayoutNode) objArr[i];
            ModifierLocal modifierLocal = (ModifierLocal) this.removedLocal.content[i];
            if (layoutNode.getNodes$ui().getHead$ui().isAttached) {
                invalidateConsumersOfNodeForKey(layoutNode.getNodes$ui().getHead$ui(), modifierLocal);
            }
        }
        this.removed.clear();
        this.removedLocal.clear();
        MutableVector mutableVector2 = this.inserted;
        Object[] objArr2 = mutableVector2.content;
        int size2 = mutableVector2.getSize();
        for (int i2 = 0; i2 < size2; i2++) {
            BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) objArr2[i2];
            ModifierLocal modifierLocal2 = (ModifierLocal) this.insertedLocal.content[i2];
            if (backwardsCompatNode.isAttached) {
                invalidateConsumersOfNodeForKey(backwardsCompatNode, modifierLocal2);
            }
        }
        this.inserted.clear();
        this.insertedLocal.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((BackwardsCompatNode) it.next()).updateModifierLocalConsumer();
        }
    }

    public final void updatedProvider(BackwardsCompatNode backwardsCompatNode, ModifierLocal modifierLocal) {
        this.inserted.add(backwardsCompatNode);
        this.insertedLocal.add(modifierLocal);
        invalidate();
    }
}
