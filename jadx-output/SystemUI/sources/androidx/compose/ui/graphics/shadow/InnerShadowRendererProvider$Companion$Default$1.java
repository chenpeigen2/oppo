package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InnerShadowRendererProvider$Companion$Default$1 implements InnerShadowRendererProvider {
    public static final InnerShadowRendererProvider$Companion$Default$1 INSTANCE = new InnerShadowRendererProvider$Companion$Default$1();

    @Override // androidx.compose.ui.graphics.shadow.InnerShadowRendererProvider
    /* renamed from: obtainInnerShadowRenderer-eZhPAX0 */
    public final InnerShadowRenderer mo3304obtainInnerShadowRenderereZhPAX0(Shape shape, long j, LayoutDirection layoutDirection, Density density, Shadow shadow) {
        return new InnerShadowRenderer(shadow, shape.mo170createOutlinePq9zytI(j, layoutDirection, density));
    }
}
