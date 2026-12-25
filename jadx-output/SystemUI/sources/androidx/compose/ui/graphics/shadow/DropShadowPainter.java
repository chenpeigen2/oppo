package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DropShadowPainter extends Painter {
    public float alpha;
    private ColorFilter colorFilter;
    private LayoutDirection layoutDirection;
    private final DropShadowRendererProvider renderCreator;
    private final Shadow shadow;
    private final Shape shape;

    public DropShadowPainter(Shape shape, Shadow shadow, DropShadowRendererProvider dropShadowRendererProvider) {
        this.shape = shape;
        this.shadow = shadow;
        this.renderCreator = dropShadowRendererProvider;
        this.alpha = 1.0f;
        this.layoutDirection = LayoutDirection.Ltr;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyAlpha(float f) {
        this.alpha = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public boolean applyColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public boolean applyLayoutDirection(LayoutDirection layoutDirection) {
        this.layoutDirection = layoutDirection;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo3297getIntrinsicSizeNHjbRc() {
        return Size.Companion.m2878getUnspecifiedNHjbRc();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public void onDraw(DrawScope drawScope) {
        DropShadowRenderer dropShadowRendererMo3303obtainDropShadowRenderereZhPAX0 = this.renderCreator.mo3303obtainDropShadowRenderereZhPAX0(this.shape, drawScope.mo3230getSizeNHjbRc(), drawScope.getLayoutDirection(), drawScope, this.shadow);
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(DpOffset.m4528getXD9Ej5fM(this.shadow.m3315getOffsetRKDOV3M()));
        float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(DpOffset.m4530getYD9Ej5fM(this.shadow.m3315getOffsetRKDOV3M()));
        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(fMo239toPx0680j_4, fMo239toPx0680j_42);
        try {
            dropShadowRendererMo3303obtainDropShadowRenderereZhPAX0.m3318drawShadowerFMhIw(drawScope, this.colorFilter, drawScope.mo3230getSizeNHjbRc(), dropShadowRendererMo3303obtainDropShadowRenderereZhPAX0.getShadow().m3314getColor0d7_KjU(), dropShadowRendererMo3303obtainDropShadowRenderereZhPAX0.getShadow().getBrush(), RangesKt___RangesKt.coerceIn(this.alpha * dropShadowRendererMo3303obtainDropShadowRenderereZhPAX0.getShadow().getAlpha(), 0.0f, 1.0f), dropShadowRendererMo3303obtainDropShadowRenderereZhPAX0.getShadow().m3313getBlendMode0nO6VwU());
        } finally {
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(-fMo239toPx0680j_4, -fMo239toPx0680j_42);
        }
    }

    public DropShadowPainter(Shape shape, Shadow shadow) {
        this(shape, shadow, DropShadowRendererProvider.Companion.getDefault());
    }
}
