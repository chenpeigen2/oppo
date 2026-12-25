package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextContextMenuModifierKt {
    private static final String wrongNodeTypeErrorMessage = "TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.";

    public static final Modifier appendTextContextMenuComponents(Modifier modifier, Function1 function1) {
        return modifier.then(new AddTextContextMenuDataComponentsElement(function1));
    }

    public static final TextContextMenuData collectTextContextMenuData(DelegatableNode delegatableNode) {
        TextContextMenuBuilderScope textContextMenuBuilderScope = new TextContextMenuBuilderScope();
        TextContextMenuModifierKt$collectTextContextMenuData$1$1 textContextMenuModifierKt$collectTextContextMenuData$1$1 = new TextContextMenuModifierKt$collectTextContextMenuData$1$1(1, textContextMenuBuilderScope, TextContextMenuBuilderScope.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0);
        TextContextMenuModifierKt$$ExternalSyntheticLambda0 textContextMenuModifierKt$$ExternalSyntheticLambda0 = new TextContextMenuModifierKt$$ExternalSyntheticLambda0();
        textContextMenuModifierKt$$ExternalSyntheticLambda0.f$0 = textContextMenuBuilderScope;
        VarHandle.storeStoreFence();
        TextContextMenuDataTraverseKey textContextMenuDataTraverseKey = TextContextMenuDataTraverseKey.INSTANCE;
        TextContextMenuModifierKt$$ExternalSyntheticLambda1 textContextMenuModifierKt$$ExternalSyntheticLambda1 = new TextContextMenuModifierKt$$ExternalSyntheticLambda1();
        textContextMenuModifierKt$$ExternalSyntheticLambda1.f$0 = textContextMenuModifierKt$$ExternalSyntheticLambda0;
        textContextMenuModifierKt$$ExternalSyntheticLambda1.f$1 = textContextMenuModifierKt$collectTextContextMenuData$1$1;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(delegatableNode, textContextMenuDataTraverseKey, textContextMenuModifierKt$$ExternalSyntheticLambda1);
        return textContextMenuBuilderScope.build$foundation();
    }

    public static final Modifier filterTextContextMenuComponents(Modifier modifier, Function1 function1) {
        return modifier.then(new FilterTextContextMenuDataComponentsElement(function1));
    }
}
