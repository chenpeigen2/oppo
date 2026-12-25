package androidx.compose.ui.focus;

import android.view.KeyEvent;
import android.view.View;
import androidx.collection.MutableLongSet;
import androidx.collection.MutableObjectList;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode;
import androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.AndroidComposeView;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FocusOwnerImpl implements FocusOwner {
    private FocusTargetNode activeFocusTargetNode;
    private final FocusInvalidationManager focusInvalidationManager;
    public boolean isFocusCaptured;
    private MutableLongSet keysCurrentlyDown;
    private final MutableObjectList listeners;
    private final Modifier modifier;
    private final Owner owner;
    private final PlatformFocusOwner platformFocusOwner;
    private FocusTargetNode rootFocusNode = new FocusTargetNode(Focusability.Companion.m2796getNeverLCbbffg(), 14, null);

    public FocusOwnerImpl(PlatformFocusOwner platformFocusOwner, Owner owner) {
        this.platformFocusOwner = platformFocusOwner;
        this.owner = owner;
        this.focusInvalidationManager = new FocusInvalidationManager(this, owner);
        FocusOwnerImpl$modifier$1 focusOwnerImpl$modifier$1 = new FocusOwnerImpl$modifier$1();
        focusOwnerImpl$modifier$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.modifier = focusOwnerImpl$modifier$1;
        this.listeners = new MutableObjectList(1);
    }

    public final boolean clearFocus(boolean z) {
        NodeChain nodes$ui;
        if (getActiveFocusTargetNode() != null) {
            if (this.isFocusCaptured && !z) {
                return false;
            }
            FocusTargetNode activeFocusTargetNode = getActiveFocusTargetNode();
            setActiveFocusTargetNode(null);
            if (activeFocusTargetNode != null) {
                activeFocusTargetNode.dispatchFocusCallbacks$ui(this.isFocusCaptured ? FocusStateImpl.Captured : FocusStateImpl.Active, FocusStateImpl.Inactive);
                if (!activeFocusTargetNode.getNode().isAttached) {
                    InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node parent$ui = activeFocusTargetNode.getNode().getParent$ui();
                LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(activeFocusTargetNode);
                while (layoutNodeRequireLayoutNode != null) {
                    if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & 1024) != 0) {
                        while (parent$ui != null) {
                            if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                                Modifier.Node nodeAccess$pop = parent$ui;
                                MutableVector mutableVector = null;
                                while (nodeAccess$pop != null) {
                                    if (nodeAccess$pop instanceof FocusTargetNode) {
                                        ((FocusTargetNode) nodeAccess$pop).dispatchFocusCallbacks$ui(FocusStateImpl.ActiveParent, FocusStateImpl.Inactive);
                                    } else if ((nodeAccess$pop.getKindSet$ui() & 1024) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                        int i = 0;
                                        for (Modifier.Node delegate$ui = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui != null; delegate$ui = delegate$ui.getChild$ui()) {
                                            if ((delegate$ui.getKindSet$ui() & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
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
                                        if (i == 1) {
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
        }
        return true;
    }

    /* renamed from: clearFocus-I7lrPNg, reason: not valid java name */
    public final boolean m2775clearFocusI7lrPNg(int i, boolean z, boolean z2) {
        boolean zClearFocus;
        int iOrdinal;
        if (z || (iOrdinal = FocusTransactionsKt.m2788performCustomClearFocusMxy_nc0(this.rootFocusNode, i).ordinal()) == 0) {
            zClearFocus = clearFocus(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            zClearFocus = false;
        }
        if (zClearFocus && z2) {
            clearOwnerFocus();
        }
        return zClearFocus;
    }

    public final void clearOwnerFocus() {
        AndroidComposeView androidComposeView = (AndroidComposeView) this.platformFocusOwner;
        if (androidComposeView.isFocused() || androidComposeView.hasFocus()) {
            androidComposeView.clearFocus();
        } else if (androidComposeView.hasFocus()) {
            View viewFindFocus = androidComposeView.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            androidComposeView.clearFocus();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    public final void dispatchIndirectPointerCancel() {
        IndirectPointerInputModifierNode indirectPointerInputModifierNode;
        NodeChain nodes$ui;
        boolean z;
        DelegatingNode delegatingNodeAccess$pop;
        NodeChain nodes$ui2;
        FocusTargetNode activeFocusTargetNode = getActiveFocusTargetNode();
        if (activeFocusTargetNode != null) {
            if (!activeFocusTargetNode.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node = activeFocusTargetNode.getNode();
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(activeFocusTargetNode);
            loop0: while (true) {
                if (layoutNodeRequireLayoutNode == null) {
                    delegatingNodeAccess$pop = 0;
                    break;
                }
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & 2097152) != 0) {
                    while (node != null) {
                        if ((node.getKindSet$ui() & 2097152) != 0) {
                            ?? mutableVector = 0;
                            delegatingNodeAccess$pop = node;
                            while (delegatingNodeAccess$pop != 0) {
                                if (delegatingNodeAccess$pop instanceof IndirectPointerInputModifierNode) {
                                    break loop0;
                                }
                                if ((delegatingNodeAccess$pop.getKindSet$ui() & 2097152) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                                    Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                                    int i = 0;
                                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                    mutableVector = mutableVector;
                                    while (delegate$ui != null) {
                                        if ((delegate$ui.getKindSet$ui() & 2097152) != 0) {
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
                        }
                        node = node.getParent$ui();
                    }
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                node = (layoutNodeRequireLayoutNode == null || (nodes$ui2 = layoutNodeRequireLayoutNode.getNodes$ui()) == null) ? null : nodes$ui2.getTail$ui();
            }
            indirectPointerInputModifierNode = (IndirectPointerInputModifierNode) delegatingNodeAccess$pop;
        } else {
            indirectPointerInputModifierNode = null;
        }
        if (indirectPointerInputModifierNode != null) {
            if (!indirectPointerInputModifierNode.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node parent$ui = indirectPointerInputModifierNode.getNode().getParent$ui();
            LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(indirectPointerInputModifierNode);
            ArrayList arrayList = null;
            while (layoutNodeRequireLayoutNode2 != null) {
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode2) & 2097152) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 2097152) != 0) {
                            Modifier.Node nodeAccess$pop = parent$ui;
                            MutableVector mutableVector2 = null;
                            while (nodeAccess$pop != null) {
                                if (nodeAccess$pop instanceof IndirectPointerInputModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeAccess$pop);
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z && (nodeAccess$pop.getKindSet$ui() & 2097152) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                    int i2 = 0;
                                    for (Modifier.Node delegate$ui2 = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui2 != null; delegate$ui2 = delegate$ui2.getChild$ui()) {
                                        if ((delegate$ui2.getKindSet$ui() & 2097152) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nodeAccess$pop = delegate$ui2;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeAccess$pop != null) {
                                                    mutableVector2.add(nodeAccess$pop);
                                                    nodeAccess$pop = null;
                                                }
                                                mutableVector2.add(delegate$ui2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector2);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui();
                parent$ui = (layoutNodeRequireLayoutNode2 == null || (nodes$ui = layoutNodeRequireLayoutNode2.getNodes$ui()) == null) ? null : nodes$ui.getTail$ui();
            }
            indirectPointerInputModifierNode.onCancelIndirectPointerInput();
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((IndirectPointerInputModifierNode) arrayList.get(i3)).onCancelIndirectPointerInput();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    @Override // androidx.compose.ui.focus.FocusOwner
    public boolean dispatchIndirectPointerEvent(IndirectPointerEvent indirectPointerEvent) {
        IndirectPointerInputModifierNode indirectPointerInputModifierNode;
        int size;
        int size2;
        NodeChain nodes$ui;
        boolean z;
        DelegatingNode delegatingNodeAccess$pop;
        NodeChain nodes$ui2;
        if (this.focusInvalidationManager.isInvalidationScheduled) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated.");
            return false;
        }
        FocusTargetNode activeFocusTargetNode = getActiveFocusTargetNode();
        if (activeFocusTargetNode != null) {
            if (!activeFocusTargetNode.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node = activeFocusTargetNode.getNode();
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(activeFocusTargetNode);
            loop0: while (true) {
                if (layoutNodeRequireLayoutNode == null) {
                    delegatingNodeAccess$pop = 0;
                    break;
                }
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & 2097152) != 0) {
                    while (node != null) {
                        if ((node.getKindSet$ui() & 2097152) != 0) {
                            ?? mutableVector = 0;
                            delegatingNodeAccess$pop = node;
                            while (delegatingNodeAccess$pop != 0) {
                                if (delegatingNodeAccess$pop instanceof IndirectPointerInputModifierNode) {
                                    break loop0;
                                }
                                if ((delegatingNodeAccess$pop.getKindSet$ui() & 2097152) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                                    Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                                    int i = 0;
                                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                    mutableVector = mutableVector;
                                    while (delegate$ui != null) {
                                        if ((delegate$ui.getKindSet$ui() & 2097152) != 0) {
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
                        }
                        node = node.getParent$ui();
                    }
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                node = (layoutNodeRequireLayoutNode == null || (nodes$ui2 = layoutNodeRequireLayoutNode.getNodes$ui()) == null) ? null : nodes$ui2.getTail$ui();
            }
            indirectPointerInputModifierNode = (IndirectPointerInputModifierNode) delegatingNodeAccess$pop;
        } else {
            indirectPointerInputModifierNode = null;
        }
        if (indirectPointerInputModifierNode != null) {
            if (!indirectPointerInputModifierNode.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node parent$ui = indirectPointerInputModifierNode.getNode().getParent$ui();
            LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(indirectPointerInputModifierNode);
            ArrayList arrayList = null;
            while (layoutNodeRequireLayoutNode2 != null) {
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode2) & 2097152) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 2097152) != 0) {
                            Modifier.Node nodeAccess$pop = parent$ui;
                            MutableVector mutableVector2 = null;
                            while (nodeAccess$pop != null) {
                                if (nodeAccess$pop instanceof IndirectPointerInputModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeAccess$pop);
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z && (nodeAccess$pop.getKindSet$ui() & 2097152) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                    int i2 = 0;
                                    for (Modifier.Node delegate$ui2 = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui2 != null; delegate$ui2 = delegate$ui2.getChild$ui()) {
                                        if ((delegate$ui2.getKindSet$ui() & 2097152) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nodeAccess$pop = delegate$ui2;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeAccess$pop != null) {
                                                    mutableVector2.add(nodeAccess$pop);
                                                    nodeAccess$pop = null;
                                                }
                                                mutableVector2.add(delegate$ui2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector2);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui();
                parent$ui = (layoutNodeRequireLayoutNode2 == null || (nodes$ui = layoutNodeRequireLayoutNode2.getNodes$ui()) == null) ? null : nodes$ui.getTail$ui();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i3 = size2 - 1;
                    ((IndirectPointerInputModifierNode) arrayList.get(size2)).onIndirectPointerEvent(indirectPointerEvent, PointerEventPass.Initial);
                    if (i3 < 0) {
                        break;
                    }
                    size2 = i3;
                }
            }
            indirectPointerInputModifierNode.onIndirectPointerEvent(indirectPointerEvent, PointerEventPass.Initial);
            indirectPointerInputModifierNode.onIndirectPointerEvent(indirectPointerEvent, PointerEventPass.Main);
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    ((IndirectPointerInputModifierNode) arrayList.get(i4)).onIndirectPointerEvent(indirectPointerEvent, PointerEventPass.Main);
                }
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i5 = size - 1;
                    ((IndirectPointerInputModifierNode) arrayList.get(size)).onIndirectPointerEvent(indirectPointerEvent, PointerEventPass.Final);
                    if (i5 < 0) {
                        break;
                    }
                    size = i5;
                }
            }
            indirectPointerInputModifierNode.onIndirectPointerEvent(indirectPointerEvent, PointerEventPass.Final);
        }
        List<IndirectPointerInputChange> changes = ((AndroidIndirectPointerEvent) indirectPointerEvent).getChanges();
        int size4 = changes.size();
        for (int i6 = 0; i6 < size4; i6++) {
            if (changes.get(i6).isConsumed) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r13v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r13v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: dispatchInterceptedSoftKeyboardEvent-ZmokQxo */
    public boolean mo2770dispatchInterceptedSoftKeyboardEventZmokQxo(KeyEvent keyEvent) {
        SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode;
        int size;
        NodeChain nodes$ui;
        boolean z;
        DelegatingNode delegatingNodeAccess$pop;
        NodeChain nodes$ui2;
        if (this.focusInvalidationManager.isInvalidationScheduled) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(this.rootFocusNode);
        if (focusTargetNodeFindActiveFocusNode != null) {
            if (!focusTargetNodeFindActiveFocusNode.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node = focusTargetNodeFindActiveFocusNode.getNode();
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNodeFindActiveFocusNode);
            loop0: while (true) {
                if (layoutNodeRequireLayoutNode == null) {
                    delegatingNodeAccess$pop = 0;
                    break;
                }
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & 131072) != 0) {
                    while (node != null) {
                        if ((node.getKindSet$ui() & 131072) != 0) {
                            ?? mutableVector = 0;
                            delegatingNodeAccess$pop = node;
                            while (delegatingNodeAccess$pop != 0) {
                                if (delegatingNodeAccess$pop instanceof SoftKeyboardInterceptionModifierNode) {
                                    break loop0;
                                }
                                if ((delegatingNodeAccess$pop.getKindSet$ui() & 131072) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                                    Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                                    int i = 0;
                                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                    mutableVector = mutableVector;
                                    while (delegate$ui != null) {
                                        if ((delegate$ui.getKindSet$ui() & 131072) != 0) {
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
                        }
                        node = node.getParent$ui();
                    }
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                node = (layoutNodeRequireLayoutNode == null || (nodes$ui2 = layoutNodeRequireLayoutNode.getNodes$ui()) == null) ? null : nodes$ui2.getTail$ui();
            }
            softKeyboardInterceptionModifierNode = (SoftKeyboardInterceptionModifierNode) delegatingNodeAccess$pop;
        } else {
            softKeyboardInterceptionModifierNode = null;
        }
        if (softKeyboardInterceptionModifierNode != null) {
            if (!softKeyboardInterceptionModifierNode.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node parent$ui = softKeyboardInterceptionModifierNode.getNode().getParent$ui();
            LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(softKeyboardInterceptionModifierNode);
            ArrayList arrayList = null;
            while (layoutNodeRequireLayoutNode2 != null) {
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode2) & 131072) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 131072) != 0) {
                            Modifier.Node nodeAccess$pop = parent$ui;
                            MutableVector mutableVector2 = null;
                            while (nodeAccess$pop != null) {
                                if (nodeAccess$pop instanceof SoftKeyboardInterceptionModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeAccess$pop);
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z && (nodeAccess$pop.getKindSet$ui() & 131072) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                    int i2 = 0;
                                    for (Modifier.Node delegate$ui2 = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui2 != null; delegate$ui2 = delegate$ui2.getChild$ui()) {
                                        if ((delegate$ui2.getKindSet$ui() & 131072) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nodeAccess$pop = delegate$ui2;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeAccess$pop != null) {
                                                    mutableVector2.add(nodeAccess$pop);
                                                    nodeAccess$pop = null;
                                                }
                                                mutableVector2.add(delegate$ui2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector2);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui();
                parent$ui = (layoutNodeRequireLayoutNode2 == null || (nodes$ui = layoutNodeRequireLayoutNode2.getNodes$ui()) == null) ? null : nodes$ui.getTail$ui();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i3 = size - 1;
                    if (((SoftKeyboardInterceptionModifierNode) arrayList.get(size)).mo3400onPreInterceptKeyBeforeSoftKeyboardZmokQxo(keyEvent)) {
                        break;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    size = i3;
                }
            }
            DelegatingNode node2 = softKeyboardInterceptionModifierNode.getNode();
            ?? mutableVector3 = 0;
            while (true) {
                if (node2 != 0) {
                    if (node2 instanceof SoftKeyboardInterceptionModifierNode) {
                        if (((SoftKeyboardInterceptionModifierNode) node2).mo3400onPreInterceptKeyBeforeSoftKeyboardZmokQxo(keyEvent)) {
                            break;
                        }
                    } else if ((node2.getKindSet$ui() & 131072) != 0 && (node2 instanceof DelegatingNode)) {
                        Modifier.Node delegate$ui3 = node2.getDelegate$ui();
                        int i4 = 0;
                        mutableVector3 = mutableVector3;
                        node2 = node2;
                        while (delegate$ui3 != null) {
                            if ((delegate$ui3.getKindSet$ui() & 131072) != 0) {
                                i4++;
                                mutableVector3 = mutableVector3;
                                if (i4 == 1) {
                                    node2 = delegate$ui3;
                                } else {
                                    if (mutableVector3 == 0) {
                                        mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                    }
                                    if (node2 != 0) {
                                        mutableVector3.add(node2);
                                        node2 = 0;
                                    }
                                    mutableVector3.add(delegate$ui3);
                                }
                            }
                            delegate$ui3 = delegate$ui3.getChild$ui();
                            mutableVector3 = mutableVector3;
                            node2 = node2;
                        }
                        if (i4 == 1) {
                        }
                    }
                    node2 = DelegatableNodeKt.access$pop(mutableVector3);
                } else {
                    DelegatingNode node3 = softKeyboardInterceptionModifierNode.getNode();
                    ?? mutableVector4 = 0;
                    while (true) {
                        if (node3 != 0) {
                            if (node3 instanceof SoftKeyboardInterceptionModifierNode) {
                                if (((SoftKeyboardInterceptionModifierNode) node3).mo3399onInterceptKeyBeforeSoftKeyboardZmokQxo(keyEvent)) {
                                    break;
                                }
                            } else if ((node3.getKindSet$ui() & 131072) != 0 && (node3 instanceof DelegatingNode)) {
                                Modifier.Node delegate$ui4 = node3.getDelegate$ui();
                                int i5 = 0;
                                mutableVector4 = mutableVector4;
                                node3 = node3;
                                while (delegate$ui4 != null) {
                                    if ((delegate$ui4.getKindSet$ui() & 131072) != 0) {
                                        i5++;
                                        mutableVector4 = mutableVector4;
                                        if (i5 == 1) {
                                            node3 = delegate$ui4;
                                        } else {
                                            if (mutableVector4 == 0) {
                                                mutableVector4 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (node3 != 0) {
                                                mutableVector4.add(node3);
                                                node3 = 0;
                                            }
                                            mutableVector4.add(delegate$ui4);
                                        }
                                    }
                                    delegate$ui4 = delegate$ui4.getChild$ui();
                                    mutableVector4 = mutableVector4;
                                    node3 = node3;
                                }
                                if (i5 == 1) {
                                }
                            }
                            node3 = DelegatableNodeKt.access$pop(mutableVector4);
                        } else if (arrayList != null) {
                            int size2 = arrayList.size();
                            for (int i6 = 0; i6 < size2; i6++) {
                                if (!((SoftKeyboardInterceptionModifierNode) arrayList.get(i6)).mo3399onInterceptKeyBeforeSoftKeyboardZmokQxo(keyEvent)) {
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013f A[Catch: all -> 0x0394, TryCatch #0 {all -> 0x0394, blocks: (B:3:0x0005, B:5:0x000c, B:8:0x0017, B:10:0x0028, B:12:0x002c, B:13:0x0034, B:26:0x0054, B:29:0x0062, B:31:0x006a, B:32:0x0070, B:34:0x007c, B:36:0x0083, B:38:0x008b, B:42:0x0095, B:140:0x01e7, B:142:0x01ef, B:143:0x01f2, B:145:0x0201, B:148:0x0213, B:152:0x021f, B:155:0x0225, B:156:0x022a, B:159:0x0232, B:161:0x023a, B:163:0x023e, B:165:0x0248, B:167:0x0250, B:171:0x0258, B:173:0x0261, B:174:0x0265, B:175:0x0268, B:178:0x0270, B:179:0x0275, B:180:0x027a, B:182:0x0280, B:184:0x0286, B:187:0x0291, B:189:0x0299, B:196:0x02b0, B:198:0x02b7, B:200:0x02bb, B:223:0x0305, B:204:0x02c7, B:206:0x02cf, B:208:0x02d3, B:210:0x02dd, B:212:0x02e5, B:216:0x02ed, B:218:0x02f6, B:219:0x02fa, B:220:0x02fd, B:224:0x030a, B:228:0x031a, B:230:0x0321, B:232:0x0325, B:255:0x036f, B:236:0x0331, B:238:0x0339, B:240:0x033d, B:242:0x0347, B:244:0x034f, B:248:0x0357, B:250:0x0360, B:251:0x0364, B:252:0x0367, B:257:0x0376, B:259:0x037d, B:46:0x009f, B:48:0x00a7, B:49:0x00aa, B:51:0x00b4, B:54:0x00c6, B:58:0x00d2, B:89:0x0135, B:91:0x0139, B:61:0x00d8, B:63:0x00e0, B:65:0x00e4, B:67:0x00ee, B:69:0x00f6, B:73:0x00fe, B:75:0x0107, B:76:0x010b, B:77:0x010e, B:80:0x0116, B:81:0x011b, B:82:0x0120, B:84:0x0126, B:86:0x012c, B:92:0x013f, B:94:0x0149, B:95:0x014c, B:97:0x015a, B:100:0x016c, B:104:0x0178, B:135:0x01db, B:137:0x01df, B:107:0x017e, B:109:0x0186, B:111:0x018a, B:113:0x0194, B:115:0x019c, B:119:0x01a4, B:121:0x01ad, B:122:0x01b1, B:123:0x01b4, B:126:0x01bc, B:127:0x01c1, B:128:0x01c6, B:130:0x01cc, B:132:0x01d2, B:14:0x0038, B:16:0x003e, B:18:0x0042, B:20:0x0048, B:22:0x004c), top: B:269:0x0005 }] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v39, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r12v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v17, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v21, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v30, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: dispatchKeyEvent-YhN2O0w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo2771dispatchKeyEventYhN2O0w(android.view.KeyEvent r13, kotlin.jvm.functions.Function0 r14) {
        /*
            Method dump skipped, instructions count: 921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.mo2771dispatchKeyEventYhN2O0w(android.view.KeyEvent, kotlin.jvm.functions.Function0):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r14v10, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    @Override // androidx.compose.ui.focus.FocusOwner
    public boolean dispatchRotaryEvent(RotaryScrollEvent rotaryScrollEvent, Function0 function0) {
        RotaryInputModifierNode rotaryInputModifierNode;
        int size;
        NodeChain nodes$ui;
        boolean z;
        DelegatingNode delegatingNodeAccess$pop;
        NodeChain nodes$ui2;
        if (this.focusInvalidationManager.isInvalidationScheduled) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(this.rootFocusNode);
        if (focusTargetNodeFindActiveFocusNode != null) {
            if (!focusTargetNodeFindActiveFocusNode.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node = focusTargetNodeFindActiveFocusNode.getNode();
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNodeFindActiveFocusNode);
            loop0: while (true) {
                if (layoutNodeRequireLayoutNode == null) {
                    delegatingNodeAccess$pop = 0;
                    break;
                }
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
                    while (node != null) {
                        if ((node.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
                            ?? mutableVector = 0;
                            delegatingNodeAccess$pop = node;
                            while (delegatingNodeAccess$pop != 0) {
                                if (delegatingNodeAccess$pop instanceof RotaryInputModifierNode) {
                                    break loop0;
                                }
                                if ((delegatingNodeAccess$pop.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                                    Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                                    int i = 0;
                                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                    mutableVector = mutableVector;
                                    while (delegate$ui != null) {
                                        if ((delegate$ui.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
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
                        }
                        node = node.getParent$ui();
                    }
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                node = (layoutNodeRequireLayoutNode == null || (nodes$ui2 = layoutNodeRequireLayoutNode.getNodes$ui()) == null) ? null : nodes$ui2.getTail$ui();
            }
            rotaryInputModifierNode = (RotaryInputModifierNode) delegatingNodeAccess$pop;
        } else {
            rotaryInputModifierNode = null;
        }
        if (rotaryInputModifierNode != null) {
            Modifier.Node node2 = (Modifier.Node) rotaryInputModifierNode;
            if (!node2.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node parent$ui = node2.getNode().getParent$ui();
            LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(rotaryInputModifierNode);
            ArrayList arrayList = null;
            while (layoutNodeRequireLayoutNode2 != null) {
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode2) & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
                            Modifier.Node nodeAccess$pop = parent$ui;
                            MutableVector mutableVector2 = null;
                            while (nodeAccess$pop != null) {
                                if (nodeAccess$pop instanceof RotaryInputModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeAccess$pop);
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z && (nodeAccess$pop.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                    int i2 = 0;
                                    for (Modifier.Node delegate$ui2 = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui2 != null; delegate$ui2 = delegate$ui2.getChild$ui()) {
                                        if ((delegate$ui2.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nodeAccess$pop = delegate$ui2;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeAccess$pop != null) {
                                                    mutableVector2.add(nodeAccess$pop);
                                                    nodeAccess$pop = null;
                                                }
                                                mutableVector2.add(delegate$ui2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector2);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui();
                parent$ui = (layoutNodeRequireLayoutNode2 == null || (nodes$ui = layoutNodeRequireLayoutNode2.getNodes$ui()) == null) ? null : nodes$ui.getTail$ui();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i3 = size - 1;
                    if (((AndroidComposeView.RootModifierNode) ((RotaryInputModifierNode) arrayList.get(size))).onPreRotaryScrollEvent(rotaryScrollEvent)) {
                        break;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    size = i3;
                }
            }
            DelegatingNode node3 = node2.getNode();
            ?? mutableVector3 = 0;
            while (true) {
                if (node3 != 0) {
                    if (node3 instanceof RotaryInputModifierNode) {
                        if (((AndroidComposeView.RootModifierNode) ((RotaryInputModifierNode) node3)).onPreRotaryScrollEvent(rotaryScrollEvent)) {
                            break;
                        }
                    } else if ((node3.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 && (node3 instanceof DelegatingNode)) {
                        Modifier.Node delegate$ui3 = node3.getDelegate$ui();
                        int i4 = 0;
                        node3 = node3;
                        mutableVector3 = mutableVector3;
                        while (delegate$ui3 != null) {
                            if ((delegate$ui3.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
                                i4++;
                                mutableVector3 = mutableVector3;
                                if (i4 == 1) {
                                    node3 = delegate$ui3;
                                } else {
                                    if (mutableVector3 == 0) {
                                        mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                    }
                                    if (node3 != 0) {
                                        mutableVector3.add(node3);
                                        node3 = 0;
                                    }
                                    mutableVector3.add(delegate$ui3);
                                }
                            }
                            delegate$ui3 = delegate$ui3.getChild$ui();
                            node3 = node3;
                            mutableVector3 = mutableVector3;
                        }
                        if (i4 == 1) {
                        }
                    }
                    node3 = DelegatableNodeKt.access$pop(mutableVector3);
                } else if (!((Boolean) function0.invoke()).booleanValue()) {
                    DelegatingNode node4 = node2.getNode();
                    ?? mutableVector4 = 0;
                    while (true) {
                        if (node4 != 0) {
                            if (node4 instanceof RotaryInputModifierNode) {
                                if (((AndroidComposeView.RootModifierNode) ((RotaryInputModifierNode) node4)).onRotaryScrollEvent(rotaryScrollEvent)) {
                                    break;
                                }
                            } else if ((node4.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 && (node4 instanceof DelegatingNode)) {
                                Modifier.Node delegate$ui4 = node4.getDelegate$ui();
                                int i5 = 0;
                                node4 = node4;
                                mutableVector4 = mutableVector4;
                                while (delegate$ui4 != null) {
                                    if ((delegate$ui4.getKindSet$ui() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
                                        i5++;
                                        mutableVector4 = mutableVector4;
                                        if (i5 == 1) {
                                            node4 = delegate$ui4;
                                        } else {
                                            if (mutableVector4 == 0) {
                                                mutableVector4 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (node4 != 0) {
                                                mutableVector4.add(node4);
                                                node4 = 0;
                                            }
                                            mutableVector4.add(delegate$ui4);
                                        }
                                    }
                                    delegate$ui4 = delegate$ui4.getChild$ui();
                                    node4 = node4;
                                    mutableVector4 = mutableVector4;
                                }
                                if (i5 == 1) {
                                }
                            }
                            node4 = DelegatableNodeKt.access$pop(mutableVector4);
                        } else if (arrayList != null) {
                            int size2 = arrayList.size();
                            for (int i6 = 0; i6 < size2; i6++) {
                                if (!((AndroidComposeView.RootModifierNode) ((RotaryInputModifierNode) arrayList.get(i6))).onRotaryScrollEvent(rotaryScrollEvent)) {
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x00a4, code lost:
    
        continue;
     */
    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: focusSearch-ULY8qGw */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean mo2772focusSearchULY8qGw(int r12, androidx.compose.ui.geometry.Rect r13, final kotlin.jvm.functions.Function1 r14) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.mo2772focusSearchULY8qGw(int, androidx.compose.ui.geometry.Rect, kotlin.jvm.functions.Function1):java.lang.Boolean");
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public FocusTargetNode getActiveFocusTargetNode() {
        FocusTargetNode focusTargetNode = this.activeFocusTargetNode;
        if (focusTargetNode == null || !focusTargetNode.isAttached) {
            return null;
        }
        return focusTargetNode;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public Rect getFocusRect() {
        FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(this.rootFocusNode);
        if (focusTargetNodeFindActiveFocusNode != null) {
            return FocusTraversalKt.focusRect(focusTargetNodeFindActiveFocusNode);
        }
        return null;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public MutableObjectList getListeners() {
        return this.listeners;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public Modifier getModifier() {
        return this.modifier;
    }

    public final FocusTargetNode getRootFocusNode$ui() {
        return this.rootFocusNode;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public FocusState getRootState() {
        return this.rootFocusNode.getFocusState();
    }

    public final boolean hasFocusableContent() {
        FocusTargetNode focusTargetNode = this.rootFocusNode;
        if (focusTargetNode.isAttached) {
            if (!focusTargetNode.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitSubtreeIf called on an unattached node");
            }
            MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
            Modifier.Node child$ui = focusTargetNode.getNode().getChild$ui();
            if (child$ui == null) {
                DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector, focusTargetNode.getNode(), false);
            } else {
                mutableVector.add(child$ui);
            }
            while (mutableVector.getSize() != 0) {
                Modifier.Node node = (Modifier.Node) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, mutableVector);
                if ((node.getAggregateChildKindSet$ui() & 1024) != 0) {
                    for (Modifier.Node child$ui2 = node; child$ui2 != null && child$ui2.isAttached; child$ui2 = child$ui2.getChild$ui()) {
                        if ((child$ui2.getKindSet$ui() & 1024) != 0) {
                            Modifier.Node nodeAccess$pop = child$ui2;
                            MutableVector mutableVector2 = null;
                            while (nodeAccess$pop != null) {
                                if (nodeAccess$pop instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeAccess$pop;
                                    if (focusTargetNode2.isAttached && focusTargetNode2.fetchFocusProperties$ui().getCanFocus()) {
                                        return true;
                                    }
                                } else if ((nodeAccess$pop.getKindSet$ui() & 1024) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                    int i = 0;
                                    for (Modifier.Node delegate$ui = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui != null; delegate$ui = delegate$ui.getChild$ui()) {
                                        if ((delegate$ui.getKindSet$ui() & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodeAccess$pop = delegate$ui;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeAccess$pop != null) {
                                                    mutableVector2.add(nodeAccess$pop);
                                                    nodeAccess$pop = null;
                                                }
                                                mutableVector2.add(delegate$ui);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector2);
                            }
                        }
                    }
                }
                DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector, node, false);
            }
        }
        return false;
    }

    public final boolean hasNonInteropFocusableContent() {
        FocusTargetNode focusTargetNode = this.rootFocusNode;
        if (focusTargetNode.isAttached) {
            if (!focusTargetNode.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitSubtreeIf called on an unattached node");
            }
            MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
            Modifier.Node child$ui = focusTargetNode.getNode().getChild$ui();
            if (child$ui == null) {
                DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector, focusTargetNode.getNode(), false);
            } else {
                mutableVector.add(child$ui);
            }
            while (mutableVector.getSize() != 0) {
                Modifier.Node node = (Modifier.Node) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, mutableVector);
                if ((node.getAggregateChildKindSet$ui() & 1024) != 0) {
                    for (Modifier.Node child$ui2 = node; child$ui2 != null && child$ui2.isAttached; child$ui2 = child$ui2.getChild$ui()) {
                        if ((child$ui2.getKindSet$ui() & 1024) != 0) {
                            Modifier.Node nodeAccess$pop = child$ui2;
                            MutableVector mutableVector2 = null;
                            while (nodeAccess$pop != null) {
                                if (nodeAccess$pop instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeAccess$pop;
                                    if (focusTargetNode2.isAttached) {
                                        FocusProperties focusPropertiesFetchFocusProperties$ui = focusTargetNode2.fetchFocusProperties$ui();
                                        if (focusTargetNode2.isAttached && !focusTargetNode2.isInteropViewHost && focusPropertiesFetchFocusProperties$ui.getCanFocus()) {
                                            return true;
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
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeAccess$pop != null) {
                                                    mutableVector2.add(nodeAccess$pop);
                                                    nodeAccess$pop = null;
                                                }
                                                mutableVector2.add(delegate$ui);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector2);
                            }
                        }
                    }
                }
                DelegatableNodeKt.access$addLayoutNodeChildren(mutableVector, node, false);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Boolean] */
    /* renamed from: moveFocus-aToIllA, reason: not valid java name */
    public final boolean m2776moveFocusaToIllA(final int i, boolean z) {
        FocusTargetNode activeFocusTargetNode = getActiveFocusTargetNode();
        if (activeFocusTargetNode == null || !activeFocusTargetNode.isInteropViewHost || !((AndroidComposeView) this.platformFocusOwner).m4017moveFocusInChildren3ESFkO8(i)) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = Boolean.FALSE;
            FocusTargetNode activeFocusTargetNode2 = getActiveFocusTargetNode();
            Boolean boolMo2772focusSearchULY8qGw = mo2772focusSearchULY8qGw(i, this.platformFocusOwner.getEmbeddedViewFocusRect(), new Function1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$moveFocus$focusSearchSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Boolean] */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ref$ObjectRef.element = Boolean.valueOf(((FocusTargetNode) obj).m2787requestFocus3ESFkO8(i));
                    return ref$ObjectRef.element;
                }
            });
            if ((!Intrinsics.areEqual(boolMo2772focusSearchULY8qGw, Boolean.TRUE) || activeFocusTargetNode2 == getActiveFocusTargetNode()) && (boolMo2772focusSearchULY8qGw == null || ref$ObjectRef.element == 0 || ((!boolMo2772focusSearchULY8qGw.booleanValue() || !((Boolean) ref$ObjectRef.element).booleanValue()) && (!FocusOwnerImplKt.m2778is1dFocusSearch3ESFkO8(i) || !z || !m2775clearFocusI7lrPNg(i, false, false) || !mo2774takeFocusaToIllA(i, null))))) {
                return false;
            }
        }
        return true;
    }

    public final void releaseFocus() {
        FocusTransactionsKt.clearFocus(this.rootFocusNode, true, true);
        if (getActiveFocusTargetNode() != null) {
            FocusTargetNode activeFocusTargetNode = getActiveFocusTargetNode();
            setActiveFocusTargetNode(null);
            if (activeFocusTargetNode != null) {
                activeFocusTargetNode.dispatchFocusCallbacks$ui(FocusStateImpl.Active, FocusStateImpl.Inactive);
            }
        }
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: requestOwnerFocus-7o62pno */
    public boolean mo2773requestOwnerFocus7o62pno(FocusDirection focusDirection, Rect rect) {
        return this.platformFocusOwner.mo2801requestOwnerFocus7o62pno(focusDirection, rect);
    }

    /* renamed from: resetFocus-3ESFkO8, reason: not valid java name */
    public final boolean m2777resetFocus3ESFkO8(final int i) {
        if (!m2775clearFocusI7lrPNg(i, false, false)) {
            return false;
        }
        Boolean boolMo2772focusSearchULY8qGw = mo2772focusSearchULY8qGw(i, null, new Function1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$resetFocus$successfulReset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((FocusTargetNode) obj).m2787requestFocus3ESFkO8(i));
            }
        });
        boolean zBooleanValue = boolMo2772focusSearchULY8qGw != null ? boolMo2772focusSearchULY8qGw.booleanValue() : false;
        if (!zBooleanValue) {
            clearOwnerFocus();
        }
        return zBooleanValue;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(FocusTargetNode focusTargetNode) {
        this.focusInvalidationManager.scheduleInvalidation(focusTargetNode);
    }

    public final void scheduleInvalidationForOwner() {
        this.focusInvalidationManager.scheduleInvalidation();
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void setActiveFocusTargetNode(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNode2 = this.activeFocusTargetNode;
        this.activeFocusTargetNode = focusTargetNode;
        if (focusTargetNode == null || focusTargetNode2 != focusTargetNode) {
            setFocusCaptured(false);
        }
        MutableObjectList listeners = getListeners();
        Object[] objArr = listeners.content;
        int i = listeners._size;
        for (int i2 = 0; i2 < i; i2++) {
            ((FocusListener) objArr[i2]).onFocusChanged(focusTargetNode2, focusTargetNode);
        }
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void setFocusCaptured(boolean z) {
        if (!((z && getActiveFocusTargetNode() == null) ? false : true)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot capture focus when the active focus target node is unset");
        }
        this.isFocusCaptured = z;
    }

    public final void setRootFocusNode$ui(FocusTargetNode focusTargetNode) {
        this.rootFocusNode = focusTargetNode;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: takeFocus-aToIllA */
    public boolean mo2774takeFocusaToIllA(final int i, Rect rect) {
        Boolean boolMo2772focusSearchULY8qGw = mo2772focusSearchULY8qGw(i, rect, new Function1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$takeFocus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((FocusTargetNode) obj).m2787requestFocus3ESFkO8(i));
            }
        });
        if (boolMo2772focusSearchULY8qGw != null) {
            return boolMo2772focusSearchULY8qGw.booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(FocusEventModifierNode focusEventModifierNode) {
        this.focusInvalidationManager.scheduleInvalidation(focusEventModifierNode);
    }
}
