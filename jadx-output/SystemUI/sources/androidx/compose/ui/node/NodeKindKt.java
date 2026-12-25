package androidx.compose.ui.node;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusEventModifierNodeKt;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusPropertiesModifierNodeKt;
import androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode;
import androidx.compose.ui.input.pointer.PointerInputModifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.relocation.BringIntoViewModifierNode;
import androidx.compose.ui.semantics.SemanticsModifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NodeKindKt {
    private static final MutableObjectIntMap classToKindSetMap = ObjectIntMapKt.mutableObjectIntMapOf();

    public static final void autoInvalidateInsertedNode(Modifier.Node node) {
        if (!node.isAttached) {
            InlineClassHelperKt.throwIllegalStateException("autoInvalidateInsertedNode called on unattached node");
        }
        autoInvalidateNodeIncludingDelegates(node, -1, 1);
    }

    public static final void autoInvalidateNodeIncludingDelegates(Modifier.Node node, int i, int i2) {
        if (!(node instanceof DelegatingNode)) {
            autoInvalidateNodeSelf(node, i & node.getKindSet$ui(), i2);
            return;
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        autoInvalidateNodeSelf(node, delegatingNode.getSelfKindSet$ui() & i, i2);
        int i3 = (~delegatingNode.getSelfKindSet$ui()) & i;
        for (Modifier.Node delegate$ui = delegatingNode.getDelegate$ui(); delegate$ui != null; delegate$ui = delegate$ui.getChild$ui()) {
            autoInvalidateNodeIncludingDelegates(delegate$ui, i3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void autoInvalidateNodeSelf(Modifier.Node node, int i, int i2) {
        if (i2 != 0 || node.getShouldAutoInvalidate()) {
            if ((i & 2) != 0 && (node instanceof LayoutModifierNode)) {
                LayoutModifierNodeKt.invalidateMeasurement((LayoutModifierNode) node);
                if (i2 == 2) {
                    DelegatableNodeKt.m3903requireCoordinator64DMado(node, 2).onRelease();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                DelegatableNodeKt.requireLayoutNode(node).invalidateMeasurements$ui();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(node);
                LayoutNode.Companion companion = LayoutNode.Companion;
                layoutNodeRequireLayoutNode.requestRelayout$ui(false);
            }
            if ((i & 256) != 0 && (node instanceof GlobalPositionAwareModifierNode)) {
                if (i2 == 1) {
                    LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(node);
                    layoutNodeRequireLayoutNode2.setGloballyPositionedObservers(layoutNodeRequireLayoutNode2.getGloballyPositionedObservers() + 1);
                } else if (i2 == 2) {
                    DelegatableNodeKt.requireLayoutNode(node).setGloballyPositionedObservers(r0.getGloballyPositionedObservers() - 1);
                }
                if (i2 != 2) {
                    LayoutNode layoutNodeRequireLayoutNode3 = DelegatableNodeKt.requireLayoutNode(node);
                    if (layoutNodeRequireLayoutNode3.globallyPositionedObservers != 0 && !layoutNodeRequireLayoutNode3.getLayoutPending$ui() && !layoutNodeRequireLayoutNode3.getMeasurePending$ui() && !layoutNodeRequireLayoutNode3.needsOnGloballyPositionedDispatch) {
                        LayoutNodeKt.requireOwner(layoutNodeRequireLayoutNode3).requestOnPositionedCallback(layoutNodeRequireLayoutNode3);
                    }
                }
            }
            if ((i & 4) != 0 && (node instanceof DrawModifierNode)) {
                DrawModifierNodeKt.invalidateDraw((DrawModifierNode) node);
            }
            if ((i & 8) != 0 && (node instanceof SemanticsModifierNode)) {
                DelegatableNodeKt.requireLayoutNode(node).setSemanticsInvalidated$ui(true);
            }
            if ((i & 64) != 0 && (node instanceof ParentDataModifierNode)) {
                ParentDataModifierNodeKt.invalidateParentData((ParentDataModifierNode) node);
            }
            if ((i & 2048) != 0 && (node instanceof FocusPropertiesModifierNode)) {
                FocusPropertiesModifierNode focusPropertiesModifierNode = (FocusPropertiesModifierNode) node;
                CanFocusChecker canFocusChecker = CanFocusChecker.INSTANCE;
                canFocusChecker.getClass();
                CanFocusChecker.reset();
                focusPropertiesModifierNode.applyFocusProperties(canFocusChecker);
                if (CanFocusChecker.isCanFocusSet()) {
                    FocusPropertiesModifierNodeKt.invalidateFocusProperties(focusPropertiesModifierNode);
                }
            }
            if ((i & 4096) != 0 && (node instanceof FocusEventModifierNode)) {
                FocusEventModifierNodeKt.invalidateFocusEvent((FocusEventModifierNode) node);
            }
            if ((i & 2097152) != 0 && (node instanceof IndirectPointerInputModifierNode) && i2 == 2) {
                ((IndirectPointerInputModifierNode) node).onCancelIndirectPointerInput();
            }
        }
    }

    public static final void autoInvalidateRemovedNode(Modifier.Node node) {
        if (!node.isAttached) {
            InlineClassHelperKt.throwIllegalStateException("autoInvalidateRemovedNode called on unattached node");
        }
        autoInvalidateNodeIncludingDelegates(node, -1, 2);
    }

    public static final void autoInvalidateUpdatedNode(Modifier.Node node) {
        if (!node.isAttached) {
            InlineClassHelperKt.throwIllegalStateException("autoInvalidateUpdatedNode called on unattached node");
        }
        autoInvalidateNodeIncludingDelegates(node, -1, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int calculateNodeKindSetFrom(androidx.compose.ui.Modifier.Node r4) {
        /*
            int r0 = r4.getKindSet$ui()
            if (r0 == 0) goto Lb
            int r4 = r4.getKindSet$ui()
            return r4
        Lb:
            androidx.collection.MutableObjectIntMap r0 = androidx.compose.ui.node.NodeKindKt.classToKindSetMap
            java.lang.Object r1 = androidx.compose.ui.Actual_jvmAndAndroidKt.classKeyForObject(r4)
            int r2 = r0.findKeyIndex(r1)
            if (r2 < 0) goto L1c
            int[] r4 = r0.values
            r4 = r4[r2]
            return r4
        L1c:
            boolean r2 = r4 instanceof androidx.compose.ui.node.LayoutModifierNode
            if (r2 == 0) goto L22
            r2 = 3
            goto L23
        L22:
            r2 = 1
        L23:
            boolean r3 = r4 instanceof androidx.compose.ui.node.DrawModifierNode
            if (r3 == 0) goto L29
            r2 = r2 | 4
        L29:
            boolean r3 = r4 instanceof androidx.compose.ui.node.SemanticsModifierNode
            if (r3 == 0) goto L2f
            r2 = r2 | 8
        L2f:
            boolean r3 = r4 instanceof androidx.compose.ui.node.PointerInputModifierNode
            if (r3 == 0) goto L35
            r2 = r2 | 16
        L35:
            boolean r3 = r4 instanceof androidx.compose.ui.modifier.ModifierLocalModifierNode
            if (r3 == 0) goto L3b
            r2 = r2 | 32
        L3b:
            boolean r3 = r4 instanceof androidx.compose.ui.node.ParentDataModifierNode
            if (r3 == 0) goto L41
            r2 = r2 | 64
        L41:
            boolean r3 = r4 instanceof androidx.compose.ui.layout.OnPlacedNode
            if (r3 == 0) goto L49
            r3 = 4194304(0x400000, float:5.877472E-39)
        L47:
            r2 = r2 | r3
            goto L57
        L49:
            boolean r3 = r4 instanceof androidx.compose.ui.node.LayoutAwareModifierNode
            if (r3 == 0) goto L51
            r3 = 4194432(0x400080, float:5.877651E-39)
            goto L47
        L51:
            boolean r3 = r4 instanceof androidx.compose.ui.node.MeasuredSizeAwareModifierNode
            if (r3 == 0) goto L57
            r2 = r2 | 128(0x80, float:1.8E-43)
        L57:
            boolean r3 = r4 instanceof androidx.compose.ui.node.GlobalPositionAwareModifierNode
            if (r3 == 0) goto L5d
            r2 = r2 | 256(0x100, float:3.59E-43)
        L5d:
            boolean r3 = r4 instanceof androidx.compose.ui.layout.ApproachLayoutModifierNode
            if (r3 == 0) goto L63
            r2 = r2 | 512(0x200, float:7.17E-43)
        L63:
            boolean r3 = r4 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r3 == 0) goto L69
            r2 = r2 | 1024(0x400, float:1.435E-42)
        L69:
            boolean r3 = r4 instanceof androidx.compose.ui.focus.FocusPropertiesModifierNode
            if (r3 == 0) goto L6f
            r2 = r2 | 2048(0x800, float:2.87E-42)
        L6f:
            boolean r3 = r4 instanceof androidx.compose.ui.focus.FocusEventModifierNode
            if (r3 == 0) goto L75
            r2 = r2 | 4096(0x1000, float:5.74E-42)
        L75:
            boolean r3 = r4 instanceof androidx.compose.ui.input.key.KeyInputModifierNode
            if (r3 == 0) goto L7b
            r2 = r2 | 8192(0x2000, float:1.148E-41)
        L7b:
            boolean r3 = r4 instanceof androidx.compose.ui.input.rotary.RotaryInputModifierNode
            if (r3 == 0) goto L81
            r2 = r2 | 16384(0x4000, float:2.2959E-41)
        L81:
            boolean r3 = r4 instanceof androidx.compose.ui.node.CompositionLocalConsumerModifierNode
            if (r3 == 0) goto L89
            r3 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 | r3
        L89:
            boolean r3 = r4 instanceof androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode
            if (r3 == 0) goto L90
            r3 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 | r3
        L90:
            boolean r3 = r4 instanceof androidx.compose.ui.node.TraversableNode
            if (r3 == 0) goto L97
            r3 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 | r3
        L97:
            boolean r3 = r4 instanceof androidx.compose.ui.relocation.BringIntoViewModifierNode
            if (r3 == 0) goto L9e
            r3 = 524288(0x80000, float:7.34684E-40)
            r2 = r2 | r3
        L9e:
            boolean r3 = r4 instanceof androidx.compose.ui.node.UnplacedAwareModifierNode
            if (r3 == 0) goto La5
            r3 = 1048576(0x100000, float:1.469368E-39)
            r2 = r2 | r3
        La5:
            boolean r3 = r4 instanceof androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
            if (r3 == 0) goto Lac
            r3 = 2097152(0x200000, float:2.938736E-39)
            r2 = r2 | r3
        Lac:
            boolean r4 = r4 instanceof androidx.compose.ui.layout.BeyondBoundsLayoutProviderModifierNode
            if (r4 == 0) goto Lb3
            r4 = 8388608(0x800000, float:1.1754944E-38)
            r2 = r2 | r4
        Lb3:
            r0.set(r2, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeKindKt.calculateNodeKindSetFrom(androidx.compose.ui.Modifier$Node):int");
    }

    public static final int calculateNodeKindSetFromIncludingDelegates(Modifier.Node node) {
        if (!(node instanceof DelegatingNode)) {
            return calculateNodeKindSetFrom(node);
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        int selfKindSet$ui = delegatingNode.getSelfKindSet$ui();
        for (Modifier.Node delegate$ui = delegatingNode.getDelegate$ui(); delegate$ui != null; delegate$ui = delegate$ui.getChild$ui()) {
            selfKindSet$ui |= calculateNodeKindSetFromIncludingDelegates(delegate$ui);
        }
        return selfKindSet$ui;
    }

    /* renamed from: getIncludeSelfInTraversal-H91voCI, reason: not valid java name */
    public static final boolean m3989getIncludeSelfInTraversalH91voCI(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }

    private static /* synthetic */ void getInserted$annotations() {
    }

    private static /* synthetic */ void getRemoved$annotations() {
    }

    private static /* synthetic */ void getUpdated$annotations() {
    }

    public static final int calculateNodeKindSetFrom(Modifier.Element element) {
        int i = element instanceof LayoutModifier ? 3 : 1;
        if (element instanceof DrawModifier) {
            i |= 4;
        }
        if (element instanceof SemanticsModifier) {
            i |= 8;
        }
        if (element instanceof PointerInputModifier) {
            i |= 16;
        }
        if (element instanceof OnGloballyPositionedModifier) {
            i |= 256;
        }
        if (element instanceof ParentDataModifier) {
            i |= 64;
        }
        return element instanceof BringIntoViewModifierNode ? 524288 | i : i;
    }
}
