package androidx.compose.animation;

import androidx.compose.ui.graphics.drawscope.DrawScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LayerRenderer {
    void drawInOverlay(DrawScope drawScope);

    SharedElementEntry getParentState();

    float getZIndex();
}
