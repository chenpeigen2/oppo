package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.shadow.DropShadowPainter;
import androidx.compose.ui.graphics.shadow.InnerShadowPainter;
import androidx.compose.ui.graphics.shadow.PlatformShadowContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GraphicsContext$shadowContext$1 implements PlatformShadowContext {
    @Override // androidx.compose.ui.graphics.shadow.PlatformShadowContext, androidx.compose.ui.graphics.shadow.ShadowContext
    public /* bridge */ /* synthetic */ DropShadowPainter createDropShadowPainter(Shape shape, androidx.compose.ui.graphics.shadow.Shadow shadow) {
        return super.createDropShadowPainter(shape, shadow);
    }

    @Override // androidx.compose.ui.graphics.shadow.PlatformShadowContext, androidx.compose.ui.graphics.shadow.ShadowContext
    public /* bridge */ /* synthetic */ InnerShadowPainter createInnerShadowPainter(Shape shape, androidx.compose.ui.graphics.shadow.Shadow shadow) {
        return super.createInnerShadowPainter(shape, shadow);
    }
}
