package androidx.compose.material3.carousel;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselPagerState$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CarouselPagerState carouselPagerState = (CarouselPagerState) obj2;
        return CollectionsKt__CollectionsKt.listOf(Integer.valueOf(carouselPagerState.getCurrentPage()), Float.valueOf(RangesKt___RangesKt.coerceIn(carouselPagerState.getCurrentPageOffsetFraction(), -0.5f, 0.5f)), carouselPagerState.pageCountState.getValue());
    }
}
