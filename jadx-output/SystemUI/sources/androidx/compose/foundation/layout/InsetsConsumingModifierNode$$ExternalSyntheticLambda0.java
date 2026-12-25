package androidx.compose.foundation.layout;

import androidx.compose.ui.node.TraversableNode;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InsetsConsumingModifierNode$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InsetsConsumingModifierNode f$0;

    public /* synthetic */ InsetsConsumingModifierNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        InsetsConsumingModifierNode insetsConsumingModifierNode = this.f$0;
        TraversableNode traversableNode = (TraversableNode) obj;
        switch (i) {
            case 0:
                InsetsConsumingModifierNode.$r8$lambda$Zrgh07GT1_EoWIasDIofm2P1Z7o(insetsConsumingModifierNode, traversableNode);
                return TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
            default:
                insetsConsumingModifierNode.ancestorConsumedInsets = ((InsetsConsumingModifierNode) traversableNode).consumedInsets;
                return Boolean.FALSE;
        }
    }
}
