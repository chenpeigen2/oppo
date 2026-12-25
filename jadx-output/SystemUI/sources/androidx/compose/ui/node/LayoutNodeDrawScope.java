package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LayoutNodeDrawScope implements DrawScope, ContentDrawScope {
    private final CanvasDrawScope canvasDrawScope;
    private DrawModifierNode drawNode;

    public LayoutNodeDrawScope(CanvasDrawScope canvasDrawScope) {
        this.canvasDrawScope = canvasDrawScope;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* renamed from: draw-eZhPAX0$ui, reason: not valid java name */
    public final void m3934draweZhPAX0$ui(Canvas canvas, long j, NodeCoordinator nodeCoordinator, Modifier.Node node, GraphicsLayer graphicsLayer) {
        DelegatingNode delegatingNodeAccess$pop = node;
        ?? mutableVector = 0;
        while (delegatingNodeAccess$pop != 0) {
            if (delegatingNodeAccess$pop instanceof DrawModifierNode) {
                m3935drawDirecteZhPAX0$ui(canvas, j, nodeCoordinator, delegatingNodeAccess$pop, graphicsLayer);
            } else if ((delegatingNodeAccess$pop.getKindSet$ui() & 4) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                int i = 0;
                delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                mutableVector = mutableVector;
                while (delegate$ui != null) {
                    if ((delegate$ui.getKindSet$ui() & 4) != 0) {
                        i++;
                        mutableVector = mutableVector;
                        if (i == 1) {
                            delegatingNodeAccess$pop = delegate$ui;
                        } else {
                            if (mutableVector == 0) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (delegatingNodeAccess$pop != 0) {
                                mutableVector.add(delegatingNodeAccess$pop);
                                delegatingNodeAccess$pop = 0;
                            }
                            mutableVector.add(delegate$ui);
                        }
                    }
                    delegate$ui = delegate$ui.getChild$ui();
                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                    mutableVector = mutableVector;
                }
                if (i == 1) {
                }
            }
            delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
        }
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawArc-illE91I */
    public void mo3211drawArcillE91I(Brush brush, float f, float f2, boolean z, long j, long j2, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3211drawArcillE91I(brush, f, f2, z, j, j2, f3, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawArc-yD3GUKo */
    public void mo3212drawArcyD3GUKo(long j, float f, float f2, boolean z, long j2, long j3, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3212drawArcyD3GUKo(j, f, f2, z, j2, j3, f3, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawCircle-V9BoPsw */
    public void mo3213drawCircleV9BoPsw(Brush brush, float f, long j, float f2, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3213drawCircleV9BoPsw(brush, f, j, f2, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawCircle-VaOC9Bg */
    public void mo3214drawCircleVaOC9Bg(long j, float f, long j2, float f2, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3214drawCircleVaOC9Bg(j, f, j2, f2, drawStyle, colorFilter, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawContent() {
        /*
            r10 = this;
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r10.getDrawContext()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1 r0 = (androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1) r0
            androidx.compose.ui.graphics.Canvas r0 = r0.getCanvas()
            androidx.compose.ui.node.DrawModifierNode r1 = r10.drawNode
            if (r1 == 0) goto Lbe
            androidx.compose.ui.Modifier$Node r2 = r1.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui()
            r3 = 4
            r4 = 0
            if (r2 != 0) goto L1b
            goto L3b
        L1b:
            int r5 = r2.getAggregateChildKindSet$ui()
            r5 = r5 & r3
            if (r5 != 0) goto L23
            goto L3b
        L23:
            if (r2 == 0) goto L3b
            int r5 = r2.getKindSet$ui()
            r5 = r5 & 2
            if (r5 == 0) goto L2e
            goto L3b
        L2e:
            int r5 = r2.getKindSet$ui()
            r5 = r5 & r3
            if (r5 == 0) goto L36
            goto L3c
        L36:
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui()
            goto L23
        L3b:
            r2 = r4
        L3c:
            if (r2 == 0) goto L9b
            r1 = r4
        L3f:
            if (r2 == 0) goto L9a
            boolean r5 = r2 instanceof androidx.compose.ui.node.DrawModifierNode
            if (r5 == 0) goto L55
            androidx.compose.ui.node.DrawModifierNode r2 = (androidx.compose.ui.node.DrawModifierNode) r2
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r10.getDrawContext()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1 r5 = (androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1) r5
            androidx.compose.ui.graphics.layer.GraphicsLayer r5 = r5.getGraphicsLayer()
            r10.performDraw(r2, r0, r5)
            goto L95
        L55:
            int r5 = r2.getKindSet$ui()
            r5 = r5 & r3
            if (r5 == 0) goto L95
            boolean r5 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto L95
            r5 = r2
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui()
            r6 = 0
            r7 = r6
        L69:
            r8 = 1
            if (r5 == 0) goto L92
            int r9 = r5.getKindSet$ui()
            r9 = r9 & r3
            if (r9 == 0) goto L8d
            int r7 = r7 + 1
            if (r7 != r8) goto L79
            r2 = r5
            goto L8d
        L79:
            if (r1 != 0) goto L84
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r1.<init>(r8, r6)
        L84:
            if (r2 == 0) goto L8a
            r1.add(r2)
            r2 = r4
        L8a:
            r1.add(r5)
        L8d:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui()
            goto L69
        L92:
            if (r7 != r8) goto L95
            goto L3f
        L95:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r1)
            goto L3f
        L9a:
            return
        L9b:
            androidx.compose.ui.node.NodeCoordinator r2 = androidx.compose.ui.node.DelegatableNodeKt.m3903requireCoordinator64DMado(r1, r3)
            androidx.compose.ui.Modifier$Node r3 = r2.getTail()
            androidx.compose.ui.Modifier$Node r1 = r1.getNode()
            if (r3 != r1) goto Lb0
            androidx.compose.ui.node.NodeCoordinator r2 = r2.getWrapped$ui()
            r2.getClass()
        Lb0:
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r10.getDrawContext()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1 r10 = (androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1) r10
            androidx.compose.ui.graphics.layer.GraphicsLayer r10 = r10.getGraphicsLayer()
            r2.performDraw(r0, r10)
            return
        Lbe:
            java.lang.String r10 = "Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer."
            kotlin.KotlinNothingValueException r10 = androidx.compose.ui.autofill.AndroidAutofill$$ExternalSyntheticOutline0.m(r10)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutNodeDrawScope.drawContent():void");
    }

    /* renamed from: drawDirect-eZhPAX0$ui, reason: not valid java name */
    public final void m3935drawDirecteZhPAX0$ui(Canvas canvas, long j, NodeCoordinator nodeCoordinator, DrawModifierNode drawModifierNode, GraphicsLayer graphicsLayer) {
        DrawModifierNode drawModifierNode2 = this.drawNode;
        this.drawNode = drawModifierNode;
        CanvasDrawScope canvasDrawScope = this.canvasDrawScope;
        LayoutDirection layoutDirection = nodeCoordinator.getLayoutDirection();
        Density density = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).getDensity();
        LayoutDirection layoutDirection2 = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).getLayoutDirection();
        Canvas canvas2 = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).getCanvas();
        long jMo3235getSizeNHjbRc = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).mo3235getSizeNHjbRc();
        GraphicsLayer graphicsLayer2 = ((CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext()).getGraphicsLayer();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext();
        canvasDrawScope$drawContext$1.setDensity(nodeCoordinator);
        canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection);
        canvasDrawScope$drawContext$1.setCanvas(canvas);
        canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(j);
        canvasDrawScope$drawContext$1.setGraphicsLayer(graphicsLayer);
        canvas.save();
        try {
            drawModifierNode.draw(this);
            canvas.restore();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$12 = (CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext();
            canvasDrawScope$drawContext$12.setDensity(density);
            canvasDrawScope$drawContext$12.setLayoutDirection(layoutDirection2);
            canvasDrawScope$drawContext$12.setCanvas(canvas2);
            canvasDrawScope$drawContext$12.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc);
            canvasDrawScope$drawContext$12.setGraphicsLayer(graphicsLayer2);
            this.drawNode = drawModifierNode2;
        } catch (Throwable th) {
            canvas.restore();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$13 = (CanvasDrawScope$drawContext$1) canvasDrawScope.getDrawContext();
            canvasDrawScope$drawContext$13.setDensity(density);
            canvasDrawScope$drawContext$13.setLayoutDirection(layoutDirection2);
            canvasDrawScope$drawContext$13.setCanvas(canvas2);
            canvasDrawScope$drawContext$13.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc);
            canvasDrawScope$drawContext$13.setGraphicsLayer(graphicsLayer2);
            throw th;
        }
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawImage-AZ2fEMs */
    public void mo3215drawImageAZ2fEMs(ImageBitmap imageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
        this.canvasDrawScope.mo3215drawImageAZ2fEMs(imageBitmap, j, j2, j3, j4, f, drawStyle, colorFilter, i, i2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawImage-gbVJVH8 */
    public void mo3216drawImagegbVJVH8(ImageBitmap imageBitmap, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3216drawImagegbVJVH8(imageBitmap, j, f, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawLine-1RTmtNc */
    public void mo3217drawLine1RTmtNc(Brush brush, long j, long j2, float f, int i, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i2) {
        this.canvasDrawScope.mo3217drawLine1RTmtNc(brush, j, j2, f, i, pathEffect, f2, colorFilter, i2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawLine-NGM6Ib0 */
    public void mo3218drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i2) {
        this.canvasDrawScope.mo3218drawLineNGM6Ib0(j, j2, j3, f, i, pathEffect, f2, colorFilter, i2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawOval-AsUm42w */
    public void mo3219drawOvalAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3219drawOvalAsUm42w(brush, j, j2, f, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawOval-n-J9OG0 */
    public void mo3220drawOvalnJ9OG0(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3220drawOvalnJ9OG0(j, j2, j3, f, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPath-GBMwjPU */
    public void mo3221drawPathGBMwjPU(Path path, Brush brush, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3221drawPathGBMwjPU(path, brush, f, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPath-LG529CI */
    public void mo3222drawPathLG529CI(Path path, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3222drawPathLG529CI(path, j, f, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPoints-F8ZwMP8 */
    public void mo3223drawPointsF8ZwMP8(List<Offset> list, int i, long j, float f, int i2, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i3) {
        this.canvasDrawScope.mo3223drawPointsF8ZwMP8(list, i, j, f, i2, pathEffect, f2, colorFilter, i3);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPoints-Gsft0Ws */
    public void mo3224drawPointsGsft0Ws(List<Offset> list, int i, Brush brush, float f, int i2, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i3) {
        this.canvasDrawScope.mo3224drawPointsGsft0Ws(list, i, brush, f, i2, pathEffect, f2, colorFilter, i3);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRect-AsUm42w */
    public void mo3225drawRectAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3225drawRectAsUm42w(brush, j, j2, f, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRect-n-J9OG0 */
    public void mo3226drawRectnJ9OG0(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3226drawRectnJ9OG0(j, j2, j3, f, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRoundRect-ZuiqVtQ */
    public void mo3227drawRoundRectZuiqVtQ(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3227drawRoundRectZuiqVtQ(brush, j, j2, j3, f, drawStyle, colorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRoundRect-u-Aw5IA */
    public void mo3228drawRoundRectuAw5IA(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i) {
        this.canvasDrawScope.mo3228drawRoundRectuAw5IA(j, j2, j3, j4, drawStyle, f, colorFilter, i);
    }

    public final CanvasDrawScope getCanvasDrawScope() {
        return this.canvasDrawScope;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: getCenter-F1C5BW0 */
    public long mo3229getCenterF1C5BW0() {
        return this.canvasDrawScope.mo3229getCenterF1C5BW0();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope, androidx.compose.ui.unit.Density
    public float getDensity() {
        return this.canvasDrawScope.getDensity();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public DrawContext getDrawContext() {
        return this.canvasDrawScope.getDrawContext();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return this.canvasDrawScope.getFontScale();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public LayoutDirection getLayoutDirection() {
        return this.canvasDrawScope.getLayoutDirection();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: getSize-NH-jbRc */
    public long mo3230getSizeNHjbRc() {
        return this.canvasDrawScope.mo3230getSizeNHjbRc();
    }

    public final void performDraw(DrawModifierNode drawModifierNode, Canvas canvas, GraphicsLayer graphicsLayer) {
        NodeCoordinator nodeCoordinatorM3903requireCoordinator64DMado = DelegatableNodeKt.m3903requireCoordinator64DMado(drawModifierNode, 4);
        nodeCoordinatorM3903requireCoordinator64DMado.getLayoutNode().getMDrawScope$ui().m3935drawDirecteZhPAX0$ui(canvas, IntSizeKt.m4581toSizeozmzZPI(nodeCoordinatorM3903requireCoordinator64DMado.mo3828getSizeYbymL2g()), nodeCoordinatorM3903requireCoordinator64DMado, drawModifierNode, graphicsLayer);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: record-JVtK1S4 */
    public void mo3231recordJVtK1S4(GraphicsLayer graphicsLayer, long j, final Function1 function1) {
        final DrawModifierNode drawModifierNode = this.drawNode;
        graphicsLayer.m3275recordmLhObY(this, getLayoutDirection(), j, new Function1() { // from class: androidx.compose.ui.node.LayoutNodeDrawScope$record$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.node.DrawModifierNode] */
            /* JADX WARN: Type inference failed for: r2v2 */
            /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.node.DrawModifierNode] */
            /* JADX WARN: Type inference failed for: r2v4 */
            /* JADX WARN: Type inference failed for: r2v6, types: [androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1] */
            /* JADX WARN: Type inference failed for: r2v7 */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                DrawScope drawScope = (DrawScope) obj;
                ?? r2 = this.this$0.drawNode;
                this.this$0.drawNode = drawModifierNode;
                try {
                    LayoutNodeDrawScope layoutNodeDrawScope = this.this$0;
                    Density density = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getDensity();
                    LayoutDirection layoutDirection = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getLayoutDirection();
                    Canvas canvas = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getCanvas();
                    long jMo3235getSizeNHjbRc = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).mo3235getSizeNHjbRc();
                    GraphicsLayer graphicsLayer2 = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getGraphicsLayer();
                    Function1 function12 = function1;
                    Density density2 = ((CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext()).getDensity();
                    LayoutDirection layoutDirection2 = ((CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext()).getLayoutDirection();
                    Canvas canvas2 = ((CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext()).getCanvas();
                    long jMo3235getSizeNHjbRc2 = ((CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext()).mo3235getSizeNHjbRc();
                    GraphicsLayer graphicsLayer3 = ((CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext()).getGraphicsLayer();
                    try {
                        r2 = (CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext();
                        r2.setDensity(density);
                        r2.setLayoutDirection(layoutDirection);
                        r2.setCanvas(canvas);
                        r2.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc);
                        r2.setGraphicsLayer(graphicsLayer2);
                        canvas.save();
                        try {
                            function12.invoke(layoutNodeDrawScope);
                            canvas.restore();
                            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) layoutNodeDrawScope.getDrawContext();
                            canvasDrawScope$drawContext$1.setDensity(density2);
                            canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection2);
                            canvasDrawScope$drawContext$1.setCanvas(canvas2);
                            canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc2);
                            canvasDrawScope$drawContext$1.setGraphicsLayer(graphicsLayer3);
                            this.this$0.drawNode = r2;
                            return Unit.INSTANCE;
                        } finally {
                        }
                    } catch (Throwable th) {
                        th = th;
                        r2 = r2;
                        this.this$0.drawNode = r2;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.this$0.drawNode = r2;
                    throw th;
                }
            }
        });
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx--R2X_6o */
    public final int mo232roundToPxR2X_6o(long j) {
        return this.canvasDrawScope.mo232roundToPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4 */
    public final int mo233roundToPx0680j_4(float f) {
        return this.canvasDrawScope.mo233roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public final float mo234toDpGaN1DYA(long j) {
        return this.canvasDrawScope.mo234toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo235toDpu2uoSUM(float f) {
        return this.canvasDrawScope.mo235toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    public final long mo237toDpSizekrfVVM(long j) {
        return this.canvasDrawScope.mo237toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o */
    public final float mo238toPxR2X_6o(long j) {
        return this.canvasDrawScope.mo238toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4 */
    public final float mo239toPx0680j_4(float f) {
        return this.canvasDrawScope.getDensity() * f;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope, androidx.compose.ui.unit.Density
    public Rect toRect(DpRect dpRect) {
        return this.canvasDrawScope.toRect(dpRect);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    public final long mo240toSizeXkaWNTQ(long j) {
        return this.canvasDrawScope.mo240toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public final long mo241toSp0xMU5do(float f) {
        return this.canvasDrawScope.mo241toSp0xMU5do(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public final long mo242toSpkPz2Gy4(float f) {
        return this.canvasDrawScope.mo242toSpkPz2Gy4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo236toDpu2uoSUM(int i) {
        return this.canvasDrawScope.mo236toDpu2uoSUM(i);
    }
}
