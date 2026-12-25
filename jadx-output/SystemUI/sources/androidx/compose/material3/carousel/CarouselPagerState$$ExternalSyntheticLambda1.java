package androidx.compose.material3.carousel;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselPagerState$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        int iIntValue = ((Integer) list.get(0)).intValue();
        float fFloatValue = ((Float) list.get(1)).floatValue();
        CarouselPagerState$$ExternalSyntheticLambda2 carouselPagerState$$ExternalSyntheticLambda2 = new CarouselPagerState$$ExternalSyntheticLambda2();
        carouselPagerState$$ExternalSyntheticLambda2.f$0 = list;
        VarHandle.storeStoreFence();
        return new CarouselPagerState(iIntValue, fFloatValue, carouselPagerState$$ExternalSyntheticLambda2);
    }
}
