package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.graphics.Shape;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PlatformShadowContext extends ShadowContext {
    @Override // androidx.compose.ui.graphics.shadow.ShadowContext
    /* bridge */ /* synthetic */ default DropShadowPainter createDropShadowPainter(Shape shape, Shadow shadow) {
        return super.createDropShadowPainter(shape, shadow);
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowContext
    /* bridge */ /* synthetic */ default InnerShadowPainter createInnerShadowPainter(Shape shape, Shadow shadow) {
        return super.createInnerShadowPainter(shape, shadow);
    }
}
