package androidx.compose.material3.carousel;

import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Density f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ CarouselState f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Density density = this.f$0;
                float f = this.f$1;
                CarouselState carouselState = this.f$2;
                float f2 = this.f$3;
                float f3 = this.f$4;
                return KeylinesKt.heroKeylineList(density, ((Float) obj).floatValue(), !Float.isNaN(f) ? Float.valueOf(density.mo239toPx0680j_4(f)) : null, ((Float) obj2).floatValue(), ((Number) ((Function0) carouselState.getPagerState$material3().getPageCountState().getValue()).invoke()).intValue(), true, density.mo239toPx0680j_4(f2), density.mo239toPx0680j_4(f3));
            default:
                Density density2 = this.f$0;
                return KeylinesKt.multiBrowseKeylineList(density2, ((Float) obj).floatValue(), density2.mo239toPx0680j_4(this.f$1), ((Float) obj2).floatValue(), ((Number) ((Function0) this.f$2.getPagerState$material3().getPageCountState().getValue()).invoke()).intValue(), density2.mo239toPx0680j_4(this.f$3), density2.mo239toPx0680j_4(this.f$4));
        }
    }
}
