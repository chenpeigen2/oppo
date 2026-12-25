package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.text.TextStyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TextStyleProviderNode extends TraversableNode {
    /* renamed from: computeInheritedTextStyle-B-LjeIk */
    TextStyle mo671computeInheritedTextStyleBLjeIk(int i, TextStyle textStyle);

    @Override // androidx.compose.ui.node.TraversableNode, androidx.compose.ui.node.DelegatableNode
    /* synthetic */ Modifier.Node getNode();

    @Override // androidx.compose.ui.node.TraversableNode
    /* synthetic */ Object getTraverseKey();
}
