package androidx.compose.ui.draw;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.shadow.ShadowContext;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CacheDrawScope implements Density {
    private BuildDrawCacheParams cacheParams = EmptyBuildDrawCacheParams.INSTANCE;
    private ContentDrawScope contentDrawScope;
    private DrawResult drawResult;
    private Function0 graphicsContextProvider;

    /* renamed from: record-TdoYBX4$default, reason: not valid java name */
    public static /* synthetic */ void m2743recordTdoYBX4$default(CacheDrawScope cacheDrawScope, GraphicsLayer graphicsLayer, long j, Function1 function1, int i) {
        LayoutDirection layoutDirection = cacheDrawScope.getLayoutDirection();
        if ((i & 4) != 0) {
            j = IntSizeKt.m4580toIntSizeuvyYCjk(cacheDrawScope.m2744getSizeNHjbRc());
        }
        cacheDrawScope.m2745recordTdoYBX4(graphicsLayer, cacheDrawScope, layoutDirection, j, function1);
    }

    public final BuildDrawCacheParams getCacheParams$ui() {
        return this.cacheParams;
    }

    public final ContentDrawScope getContentDrawScope$ui() {
        return this.contentDrawScope;
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
        return this.cacheParams.getDensity().getDensity();
    }

    public final DrawResult getDrawResult$ui() {
        return this.drawResult;
    }

    @Override // androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return this.cacheParams.getDensity().getFontScale();
    }

    public final Function0 getGraphicsContextProvider$ui() {
        return this.graphicsContextProvider;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.cacheParams.getLayoutDirection();
    }

    /* renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m2744getSizeNHjbRc() {
        return this.cacheParams.mo2742getSizeNHjbRc();
    }

    public final GraphicsLayer obtainGraphicsLayer() {
        Function0 function0 = this.graphicsContextProvider;
        function0.getClass();
        return ((GraphicsContext) function0.invoke()).createGraphicsLayer();
    }

    public final ShadowContext obtainShadowContext() {
        Function0 function0 = this.graphicsContextProvider;
        function0.getClass();
        return ((GraphicsContext) function0.invoke()).getShadowContext();
    }

    public final DrawResult onDrawBehind(final Function1 function1) {
        return onDrawWithContent(new Function1() { // from class: androidx.compose.ui.draw.CacheDrawScope.onDrawBehind.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
                function1.invoke(contentDrawScope);
                ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                return Unit.INSTANCE;
            }
        });
    }

    public final DrawResult onDrawWithContent(Function1 function1) {
        DrawResult drawResult = new DrawResult(function1);
        this.drawResult = drawResult;
        return drawResult;
    }

    /* renamed from: record-TdoYBX4, reason: not valid java name */
    public final void m2745recordTdoYBX4(GraphicsLayer graphicsLayer, final Density density, final LayoutDirection layoutDirection, long j, final Function1 function1) {
        final ContentDrawScope contentDrawScope = this.contentDrawScope;
        contentDrawScope.getClass();
        final Density density2 = ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getDensity();
        final LayoutDirection layoutDirection2 = ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getLayoutDirection();
        contentDrawScope.mo3231recordJVtK1S4(graphicsLayer, j, new Function1() { // from class: androidx.compose.ui.draw.CacheDrawScope$record$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DrawScope drawScope = (DrawScope) obj;
                DrawContext drawContext = drawScope.getDrawContext();
                Density density3 = density;
                LayoutDirection layoutDirection3 = layoutDirection;
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawContext;
                canvasDrawScope$drawContext$1.setDensity(density3);
                canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection3);
                try {
                    function1.invoke(contentDrawScope);
                    DrawContext drawContext2 = drawScope.getDrawContext();
                    Density density4 = density2;
                    LayoutDirection layoutDirection4 = layoutDirection2;
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$12 = (CanvasDrawScope$drawContext$1) drawContext2;
                    canvasDrawScope$drawContext$12.setDensity(density4);
                    canvasDrawScope$drawContext$12.setLayoutDirection(layoutDirection4);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    DrawContext drawContext3 = drawScope.getDrawContext();
                    Density density5 = density2;
                    LayoutDirection layoutDirection5 = layoutDirection2;
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$13 = (CanvasDrawScope$drawContext$1) drawContext3;
                    canvasDrawScope$drawContext$13.setDensity(density5);
                    canvasDrawScope$drawContext$13.setLayoutDirection(layoutDirection5);
                    throw th;
                }
            }
        });
    }

    public final void setCacheParams$ui(BuildDrawCacheParams buildDrawCacheParams) {
        this.cacheParams = buildDrawCacheParams;
    }

    public final void setContentDrawScope$ui(ContentDrawScope contentDrawScope) {
        this.contentDrawScope = contentDrawScope;
    }

    public final void setDrawResult$ui(DrawResult drawResult) {
        this.drawResult = drawResult;
    }

    public final void setGraphicsContextProvider$ui(Function0 function0) {
        this.graphicsContextProvider = function0;
    }

    @Override // androidx.compose.ui.unit.Density
    public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }
}
