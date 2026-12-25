package androidx.compose.material3.carousel;

import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Density f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Density density = this.f$0;
        float f = this.f$1;
        return KeylinesKt.uncontainedKeylineList(density, ((Float) obj).floatValue(), density.mo239toPx0680j_4(f), ((Float) obj2).floatValue());
    }
}
