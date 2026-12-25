package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CanvasDrawScope$drawContext$1 implements DrawContext {
    public GraphicsLayer graphicsLayer;
    public /* synthetic */ CanvasDrawScope this$0;
    public CanvasDrawScopeKt$asDrawTransform$1 transform;

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    public Canvas getCanvas() {
        return this.this$0.getDrawParams().getCanvas();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    public Density getDensity() {
        return this.this$0.getDrawParams().getDensity();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    public GraphicsLayer getGraphicsLayer() {
        return this.graphicsLayer;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    public LayoutDirection getLayoutDirection() {
        return this.this$0.getDrawParams().getLayoutDirection();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    /* renamed from: getSize-NH-jbRc, reason: not valid java name */
    public long mo3235getSizeNHjbRc() {
        return this.this$0.getDrawParams().m3233getSizeNHjbRc();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    public DrawTransform getTransform() {
        return this.transform;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    public void setCanvas(Canvas canvas) {
        this.this$0.getDrawParams().setCanvas(canvas);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    public void setDensity(Density density) {
        this.this$0.getDrawParams().setDensity(density);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    public void setGraphicsLayer(GraphicsLayer graphicsLayer) {
        this.graphicsLayer = graphicsLayer;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    public void setLayoutDirection(LayoutDirection layoutDirection) {
        this.this$0.getDrawParams().setLayoutDirection(layoutDirection);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawContext
    /* renamed from: setSize-uvyYCjk, reason: not valid java name */
    public void mo3236setSizeuvyYCjk(long j) {
        this.this$0.getDrawParams().m3234setSizeuvyYCjk(j);
    }
}
