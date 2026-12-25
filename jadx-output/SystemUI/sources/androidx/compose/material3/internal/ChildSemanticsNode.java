package androidx.compose.material3.internal;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ChildSemanticsNode extends Modifier.Node implements SemanticsModifierNode {
    private Function1 properties;

    public ChildSemanticsNode(Function1 function1) {
        this.properties = function1;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        ParentSemanticsNodeKey parentSemanticsNodeKey = ParentSemanticsNodeKey.INSTANCE;
        ChildSemanticsNode$$ExternalSyntheticLambda0 childSemanticsNode$$ExternalSyntheticLambda0 = new ChildSemanticsNode$$ExternalSyntheticLambda0();
        childSemanticsNode$$ExternalSyntheticLambda0.f$0 = semanticsPropertyReceiver;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(this, parentSemanticsNodeKey, childSemanticsNode$$ExternalSyntheticLambda0);
        this.properties.invoke(semanticsPropertyReceiver);
    }

    public final Function1 getProperties() {
        return this.properties;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
        return super.getShouldMergeDescendantSemantics();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        TraversableNodeKt.traverseAncestors(this, ParentSemanticsNodeKey.INSTANCE, new ChildSemanticsNode$$ExternalSyntheticLambda1());
    }

    public final void setProperties(Function1 function1) {
        this.properties = function1;
    }
}
