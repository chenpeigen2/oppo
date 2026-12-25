package androidx.compose.ui.semantics;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SemanticsNodeKt {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074 A[LOOP:0: B:5:0x0011->B:36:0x0074, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079 A[EDGE_INSN: B:44:0x0079->B:37:0x0079 BREAK  A[LOOP:0: B:5:0x0011->B:36:0x0074], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.semantics.SemanticsNode SemanticsNode(androidx.compose.ui.node.LayoutNode r9, boolean r10) {
        /*
            androidx.compose.ui.node.NodeChain r0 = r9.getNodes$ui()
            int r1 = androidx.compose.ui.node.NodeChain.access$getAggregateChildKindSet(r0)
            r1 = r1 & 8
            r2 = 0
            if (r1 == 0) goto L79
            androidx.compose.ui.Modifier$Node r0 = r0.getHead$ui()
        L11:
            if (r0 == 0) goto L79
            int r1 = r0.getKindSet$ui()
            r1 = r1 & 8
            if (r1 == 0) goto L6c
            r1 = r0
            r3 = r2
        L1d:
            if (r1 == 0) goto L6c
            boolean r4 = r1 instanceof androidx.compose.ui.node.SemanticsModifierNode
            if (r4 == 0) goto L25
            r2 = r1
            goto L79
        L25:
            int r4 = r1.getKindSet$ui()
            r4 = r4 & 8
            if (r4 == 0) goto L67
            boolean r4 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L67
            r4 = r1
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui()
            r5 = 0
            r6 = r5
        L3a:
            r7 = 1
            if (r4 == 0) goto L64
            int r8 = r4.getKindSet$ui()
            r8 = r8 & 8
            if (r8 == 0) goto L5f
            int r6 = r6 + 1
            if (r6 != r7) goto L4b
            r1 = r4
            goto L5f
        L4b:
            if (r3 != 0) goto L56
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
        L56:
            if (r1 == 0) goto L5c
            r3.add(r1)
            r1 = r2
        L5c:
            r3.add(r4)
        L5f:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui()
            goto L3a
        L64:
            if (r6 != r7) goto L67
            goto L1d
        L67:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L1d
        L6c:
            int r1 = r0.getAggregateChildKindSet$ui()
            r1 = r1 & 8
            if (r1 == 0) goto L79
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui()
            goto L11
        L79:
            r2.getClass()
            androidx.compose.ui.node.SemanticsModifierNode r2 = (androidx.compose.ui.node.SemanticsModifierNode) r2
            androidx.compose.ui.Modifier$Node r0 = r2.getNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r9.getSemanticsConfiguration()
            if (r1 != 0) goto L8d
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = new androidx.compose.ui.semantics.SemanticsConfiguration
            r1.<init>()
        L8d:
            androidx.compose.ui.semantics.SemanticsNode r2 = new androidx.compose.ui.semantics.SemanticsNode
            r2.<init>(r0, r10, r9, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.semantics.SemanticsNodeKt.SemanticsNode(androidx.compose.ui.node.LayoutNode, boolean):androidx.compose.ui.semantics.SemanticsNode");
    }

    public static final LayoutNode findClosestParentNode(LayoutNode layoutNode, Function1 function1) {
        for (LayoutNode parent$ui = layoutNode.getParent$ui(); parent$ui != null; parent$ui = parent$ui.getParent$ui()) {
            if (((Boolean) function1.invoke(parent$ui)).booleanValue()) {
                return parent$ui;
            }
        }
        return null;
    }

    public static final SemanticsNode SemanticsNode(SemanticsModifierNode semanticsModifierNode, boolean z, LayoutNode layoutNode) {
        Modifier.Node node = semanticsModifierNode.getNode();
        SemanticsConfiguration semanticsConfiguration = layoutNode.getSemanticsConfiguration();
        if (semanticsConfiguration == null) {
            semanticsConfiguration = new SemanticsConfiguration();
        }
        return new SemanticsNode(node, z, layoutNode, semanticsConfiguration);
    }
}
