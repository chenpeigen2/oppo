package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FocusRestorerKt {
    private static final String PrevFocusedChild = "pfc";

    @Deprecated
    public static final Modifier focusRestorer(Modifier modifier, Function0 function0) {
        FocusRequester focusRequester;
        if (function0 == null || (focusRequester = (FocusRequester) function0.invoke()) == null) {
            focusRequester = FocusRequester.Companion.getDefault();
        }
        return focusRestorer(modifier, focusRequester);
    }

    public static final PinnableContainer.PinnedHandle pinFocusedChild(FocusTargetNode focusTargetNode) {
        PinnableContainer pinnableContainer;
        FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusTargetNode);
        if (focusTargetNodeFindActiveFocusNode == null || (pinnableContainer = (PinnableContainer) CompositionLocalConsumerModifierNodeKt.currentValueOf(focusTargetNodeFindActiveFocusNode, PinnableContainerKt.getLocalPinnableContainer())) == null) {
            return null;
        }
        return pinnableContainer.pin();
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0067, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean restoreFocusedChild(androidx.compose.ui.focus.FocusTargetNode r10) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusRestorerKt.restoreFocusedChild(androidx.compose.ui.focus.FocusTargetNode):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0038, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean saveFocusedChild(androidx.compose.ui.focus.FocusTargetNode r10) {
        /*
            androidx.compose.ui.focus.FocusStateImpl r0 = r10.getFocusState()
            boolean r0 = r0.getHasFocus()
            r1 = 0
            if (r0 != 0) goto Ld
            goto Lf4
        Ld:
            androidx.compose.ui.Modifier$Node r0 = r10.getNode()
            boolean r0 = r0.isAttached
            if (r0 != 0) goto L1a
            java.lang.String r0 = "visitChildren called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L1a:
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.Modifier$Node[] r3 = new androidx.compose.ui.Modifier.Node[r2]
            r0.<init>(r3, r1)
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui()
            if (r3 != 0) goto L35
            androidx.compose.ui.Modifier$Node r3 = r10.getNode()
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r0, r3, r1)
            goto L38
        L35:
            r0.add(r3)
        L38:
            int r3 = r0.getSize()
            if (r3 == 0) goto Lf4
            r3 = 1
            java.lang.Object r4 = androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(r3, r0)
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r5 = r4.getAggregateChildKindSet$ui()
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 != 0) goto L51
            androidx.compose.ui.node.DelegatableNodeKt.access$addLayoutNodeChildren(r0, r4, r1)
            goto L38
        L51:
            if (r4 == 0) goto L38
            int r5 = r4.getKindSet$ui()
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto Lee
            r5 = 0
            r6 = r5
        L5d:
            if (r4 == 0) goto L38
            boolean r7 = r4 instanceof androidx.compose.ui.focus.FocusTargetNode
            if (r7 == 0) goto La9
            androidx.compose.ui.focus.FocusTargetNode r4 = (androidx.compose.ui.focus.FocusTargetNode) r4
            androidx.compose.ui.focus.FocusStateImpl r7 = r4.getFocusState()
            boolean r7 = r7.getHasFocus()
            if (r7 == 0) goto Le8
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r4)
            int r0 = r0.getCompositeKeyHash()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r10.setPreviouslyFocusedChildHash(r1)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            java.lang.Object r1 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r10, r1)
            androidx.compose.runtime.saveable.SaveableStateRegistry r1 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r1
            if (r1 == 0) goto La8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "pfc"
            r2.<init>(r4)
            androidx.compose.ui.node.LayoutNode r10 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r10)
            int r10 = r10.getCompositeKeyHash()
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            androidx.compose.ui.focus.FocusRestorerKt$saveFocusedChild$1$1 r2 = new androidx.compose.ui.focus.FocusRestorerKt$saveFocusedChild$1$1
            r2.<init>()
            r1.registerProvider(r10, r2)
        La8:
            return r3
        La9:
            int r7 = r4.getKindSet$ui()
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto Le8
            boolean r7 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto Le8
            r7 = r4
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui()
            r8 = r1
        Lbd:
            if (r7 == 0) goto Le4
            int r9 = r7.getKindSet$ui()
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto Ldf
            int r8 = r8 + 1
            if (r8 != r3) goto Lcd
            r4 = r7
            goto Ldf
        Lcd:
            if (r6 != 0) goto Ld6
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r2]
            r6.<init>(r9, r1)
        Ld6:
            if (r4 == 0) goto Ldc
            r6.add(r4)
            r4 = r5
        Ldc:
            r6.add(r7)
        Ldf:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui()
            goto Lbd
        Le4:
            if (r8 != r3) goto Le8
            goto L5d
        Le8:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L5d
        Lee:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui()
            goto L51
        Lf4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusRestorerKt.saveFocusedChild(androidx.compose.ui.focus.FocusTargetNode):boolean");
    }

    public static final Modifier focusRestorer(Modifier modifier, FocusRequester focusRequester) {
        return modifier.then(new FocusRestorerElement(focusRequester));
    }
}
