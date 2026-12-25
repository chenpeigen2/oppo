package androidx.compose.material3.carousel;

import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.Placeable;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ CarouselState f$2;
    public /* synthetic */ Strategy f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ CarouselItemDrawInfoImpl f$6;
    public /* synthetic */ Shape f$7;
    public /* synthetic */ boolean f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        float f = this.f$1;
        CarouselState carouselState = this.f$2;
        Strategy strategy = this.f$3;
        int i = this.f$4;
        boolean z = this.f$5;
        CarouselItemDrawInfoImpl carouselItemDrawInfoImpl = this.f$6;
        Shape shape = this.f$7;
        boolean z2 = this.f$8;
        CarouselKt$$ExternalSyntheticLambda16 carouselKt$$ExternalSyntheticLambda16 = new CarouselKt$$ExternalSyntheticLambda16();
        carouselKt$$ExternalSyntheticLambda16.f$0 = carouselState;
        carouselKt$$ExternalSyntheticLambda16.f$1 = strategy;
        carouselKt$$ExternalSyntheticLambda16.f$2 = i;
        carouselKt$$ExternalSyntheticLambda16.f$3 = z;
        carouselKt$$ExternalSyntheticLambda16.f$4 = carouselItemDrawInfoImpl;
        carouselKt$$ExternalSyntheticLambda16.f$5 = shape;
        carouselKt$$ExternalSyntheticLambda16.f$6 = z2;
        VarHandle.storeStoreFence();
        ((Placeable.PlacementScope) obj).placeWithLayer(placeable, 0, 0, f, carouselKt$$ExternalSyntheticLambda16);
        return Unit.INSTANCE;
    }
}
