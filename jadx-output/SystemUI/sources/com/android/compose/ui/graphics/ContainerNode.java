package com.android.compose.ui.graphics;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContainerNode extends Modifier.Node implements LayoutAwareModifierNode, DrawModifierNode {
    private ContainerState state;

    public ContainerNode(ContainerState containerState) {
        this.state = containerState;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.drawContent();
        this.state.drawInOverlay$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(layoutNodeDrawScope);
    }

    public final ContainerState getState() {
        return this.state;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public void onPlaced(LayoutCoordinates layoutCoordinates) {
        this.state.m5109xa60ecf38(LayoutCoordinatesKt.positionInWindow(layoutCoordinates));
    }

    public final void setState(ContainerState containerState) {
        this.state = containerState;
    }
}
