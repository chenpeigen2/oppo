package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DropShadowRendererProvider$Companion$Default$1 implements DropShadowRendererProvider {
    public static final DropShadowRendererProvider$Companion$Default$1 INSTANCE = new DropShadowRendererProvider$Companion$Default$1();

    @Override // androidx.compose.ui.graphics.shadow.DropShadowRendererProvider
    /* renamed from: obtainDropShadowRenderer-eZhPAX0 */
    public final DropShadowRenderer mo3303obtainDropShadowRenderereZhPAX0(Shape shape, long j, LayoutDirection layoutDirection, Density density, Shadow shadow) {
        return new DropShadowRenderer(shadow, shape.mo170createOutlinePq9zytI(j, layoutDirection, density));
    }
}
