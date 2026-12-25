package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GraphicsLayer f$0;
    public /* synthetic */ LazyLayoutItemAnimation f$1;

    public /* synthetic */ LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                GraphicsLayer graphicsLayer = this.f$0;
                LazyLayoutItemAnimation lazyLayoutItemAnimation = this.f$1;
                graphicsLayer.setAlpha(((Number) ((Animatable) obj).getValue()).floatValue());
                lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
                break;
            default:
                GraphicsLayer graphicsLayer2 = this.f$0;
                LazyLayoutItemAnimation lazyLayoutItemAnimation2 = this.f$1;
                graphicsLayer2.setAlpha(((Number) ((Animatable) obj).getValue()).floatValue());
                lazyLayoutItemAnimation2.onLayerPropertyChanged.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
