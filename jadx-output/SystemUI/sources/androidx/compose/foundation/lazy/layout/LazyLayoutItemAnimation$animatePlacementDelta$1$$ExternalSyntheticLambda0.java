package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyLayoutItemAnimation$animatePlacementDelta$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LazyLayoutItemAnimation f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyLayoutItemAnimation lazyLayoutItemAnimation = this.f$0;
        lazyLayoutItemAnimation.m575setPlacementDeltagyyYBs(IntOffset.m4550minusqkQi6aY(((IntOffset) ((Animatable) obj).getValue()).packedValue, this.f$1));
        lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
        return Unit.INSTANCE;
    }
}
