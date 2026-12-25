package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CacheDrawScopeDragShadowCallback {
    private GraphicsLayer graphicsLayer;

    /* renamed from: $r8$lambda$WcrtWHLv1feneYDi8FHqUX-WkTs, reason: not valid java name */
    public static Unit m228$r8$lambda$WcrtWHLv1feneYDi8FHqUXWkTs(CacheDrawScopeDragShadowCallback cacheDrawScopeDragShadowCallback, ContentDrawScope contentDrawScope) {
        GraphicsLayer graphicsLayer = cacheDrawScopeDragShadowCallback.graphicsLayer;
        graphicsLayer.getClass();
        GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer);
        return Unit.INSTANCE;
    }

    public final DrawResult cachePicture(CacheDrawScope cacheDrawScope) {
        GraphicsLayer graphicsLayerObtainGraphicsLayer = cacheDrawScope.obtainGraphicsLayer();
        CacheDrawScope.m2743recordTdoYBX4$default(cacheDrawScope, graphicsLayerObtainGraphicsLayer, 0L, new CacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda0(), 7);
        this.graphicsLayer = graphicsLayerObtainGraphicsLayer;
        CacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1 cacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1 = new CacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1();
        cacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawWithContent(cacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1);
    }

    public final void drawDragShadow(DrawScope drawScope) {
        GraphicsLayer graphicsLayer = this.graphicsLayer;
        if (graphicsLayer != null) {
            GraphicsLayerKt.drawLayer(drawScope, graphicsLayer);
        } else {
            Path$$ExternalSyntheticBUOutline0.m("No cached drag shadow. Check if the drag source node was rendered first");
        }
    }
}
