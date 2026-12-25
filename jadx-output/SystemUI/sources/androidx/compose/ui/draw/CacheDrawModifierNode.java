package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.DrawModifierNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface CacheDrawModifierNode extends DrawModifierNode {
    @Override // androidx.compose.ui.node.DrawModifierNode
    /* synthetic */ void draw(ContentDrawScope contentDrawScope);

    @Override // androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.node.DelegatableNode
    /* synthetic */ Modifier.Node getNode();
}
