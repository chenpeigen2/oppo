package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class ShadowGraphicsLayerElement$createBlock$1 extends Lambda implements Function1 {
    final /* synthetic */ ShadowGraphicsLayerElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowGraphicsLayerElement$createBlock$1(ShadowGraphicsLayerElement shadowGraphicsLayerElement) {
        super(1);
        this.this$0 = shadowGraphicsLayerElement;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setShadowElevation(reusableGraphicsLayerScope.getDensity() * this.this$0.m2751getElevationD9Ej5fM());
        reusableGraphicsLayerScope.setShape(this.this$0.getShape());
        reusableGraphicsLayerScope.setClip(this.this$0.getClip());
        reusableGraphicsLayerScope.mo3073setAmbientShadowColor8_81llA(this.this$0.m2750getAmbientColor0d7_KjU());
        reusableGraphicsLayerScope.mo3076setSpotShadowColor8_81llA(this.this$0.m2752getSpotColor0d7_KjU());
        return Unit.INSTANCE;
    }
}
