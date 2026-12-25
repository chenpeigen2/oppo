package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.node.TraversableNode;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextContextMenuModifierKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ TextContextMenuModifierKt$$ExternalSyntheticLambda0 f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextContextMenuModifierKt$$ExternalSyntheticLambda0 textContextMenuModifierKt$$ExternalSyntheticLambda0 = this.f$0;
        Function1 function1 = this.f$1;
        TraversableNode traversableNode = (TraversableNode) obj;
        if (traversableNode instanceof AddTextContextMenuDataComponentsNode) {
            textContextMenuModifierKt$$ExternalSyntheticLambda0.invoke(((AddTextContextMenuDataComponentsNode) traversableNode).getBuilder());
        } else {
            if (!(traversableNode instanceof FilterTextContextMenuDataComponentsNode)) {
                Path$$ExternalSyntheticBUOutline0.m$1("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            }
            ((TextContextMenuModifierKt$collectTextContextMenuData$1$1) function1).invoke(((FilterTextContextMenuDataComponentsNode) traversableNode).getFilter());
        }
        return Boolean.TRUE;
    }
}
