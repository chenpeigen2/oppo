package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class InsetsConsumingModifierNode extends Modifier.Node implements TraversableNode {
    private WindowInsets ancestorConsumedInsets = WindowInsetsKt.WindowInsets();
    private WindowInsets consumedInsets = WindowInsetsKt.WindowInsets();

    public static void $r8$lambda$Zrgh07GT1_EoWIasDIofm2P1Z7o(InsetsConsumingModifierNode insetsConsumingModifierNode, TraversableNode traversableNode) {
        ((InsetsConsumingModifierNode) traversableNode).setAncestorConsumedInsets(insetsConsumingModifierNode.consumedInsets);
        TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsAction = TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
    }

    private final void setAncestorConsumedInsets(WindowInsets windowInsets) {
        if (Intrinsics.areEqual(this.ancestorConsumedInsets, windowInsets)) {
            return;
        }
        this.ancestorConsumedInsets = windowInsets;
        insetsInvalidated();
    }

    public abstract WindowInsets calculateInsets(WindowInsets windowInsets);

    public final WindowInsets getAncestorConsumedInsets() {
        return this.ancestorConsumedInsets;
    }

    public final WindowInsets getConsumedInsets() {
        return this.consumedInsets;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public Object getTraverseKey() {
        return WindowInsetsPaddingKt.InsetsConsumingModifierNodeKey;
    }

    public void insetsInvalidated() {
        this.consumedInsets = calculateInsets(this.ancestorConsumedInsets);
        Object traverseKey = getTraverseKey();
        InsetsConsumingModifierNode$$ExternalSyntheticLambda0 insetsConsumingModifierNode$$ExternalSyntheticLambda0 = new InsetsConsumingModifierNode$$ExternalSyntheticLambda0(0);
        insetsConsumingModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseDescendants(this, traverseKey, insetsConsumingModifierNode$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
        Object traverseKey = getTraverseKey();
        InsetsConsumingModifierNode$$ExternalSyntheticLambda0 insetsConsumingModifierNode$$ExternalSyntheticLambda0 = new InsetsConsumingModifierNode$$ExternalSyntheticLambda0(1);
        insetsConsumingModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(this, traverseKey, insetsConsumingModifierNode$$ExternalSyntheticLambda0);
        insetsInvalidated();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
        this.consumedInsets = this.ancestorConsumedInsets;
        Object traverseKey = getTraverseKey();
        InsetsConsumingModifierNode$$ExternalSyntheticLambda0 insetsConsumingModifierNode$$ExternalSyntheticLambda0 = new InsetsConsumingModifierNode$$ExternalSyntheticLambda0(0);
        insetsConsumingModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseDescendants(this, traverseKey, insetsConsumingModifierNode$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onReset() {
        this.ancestorConsumedInsets = WindowInsetsKt.WindowInsets();
    }
}
