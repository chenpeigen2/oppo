package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.style.StyleModifierKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextStyleProviderNodeKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: inheritedTextStyle-Bh5OqGs, reason: not valid java name */
    public static final TextStyle m956inheritedTextStyleBh5OqGs(DelegatableNode delegatableNode, int i, TextStyle textStyle) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = textStyle;
        TextStyleProviderNodeKt$$ExternalSyntheticLambda0 textStyleProviderNodeKt$$ExternalSyntheticLambda0 = new TextStyleProviderNodeKt$$ExternalSyntheticLambda0();
        textStyleProviderNodeKt$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
        textStyleProviderNodeKt$$ExternalSyntheticLambda0.f$1 = i;
        textStyleProviderNodeKt$$ExternalSyntheticLambda0.f$2 = textStyle;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(delegatableNode, StyleModifierKt.OuterNodeKey, textStyleProviderNodeKt$$ExternalSyntheticLambda0);
        return (TextStyle) ref$ObjectRef.element;
    }
}
