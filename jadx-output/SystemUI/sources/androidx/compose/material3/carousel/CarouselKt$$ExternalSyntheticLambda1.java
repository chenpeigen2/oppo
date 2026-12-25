package androidx.compose.material3.carousel;

import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ CarouselState f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ TargetedFlingBehavior f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ PaddingValues f$6;
    public /* synthetic */ Function4 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CarouselState carouselState = this.f$0;
        float f = this.f$1;
        Modifier modifier = this.f$2;
        float f2 = this.f$3;
        TargetedFlingBehavior targetedFlingBehavior = this.f$4;
        boolean z = this.f$5;
        PaddingValues paddingValues = this.f$6;
        Function4 function4 = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        CarouselKt.m1904HorizontalUncontainedCarouselVUP9l70(carouselState, f, modifier, f2, targetedFlingBehavior, z, paddingValues, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
