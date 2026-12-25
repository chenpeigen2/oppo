package androidx.compose.material3.carousel;

import androidx.compose.foundation.gestures.Orientation;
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
public final /* synthetic */ class CarouselKt$$ExternalSyntheticLambda11 implements Function2 {
    public /* synthetic */ CarouselState f$0;
    public /* synthetic */ Orientation f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ PaddingValues f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ TargetedFlingBehavior f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ Function4 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CarouselState carouselState = this.f$0;
        Orientation orientation = this.f$1;
        Function2 function2 = this.f$2;
        PaddingValues paddingValues = this.f$3;
        int i = this.f$4;
        Modifier modifier = this.f$5;
        float f = this.f$6;
        TargetedFlingBehavior targetedFlingBehavior = this.f$7;
        boolean z = this.f$8;
        Function4 function4 = this.f$9;
        int i2 = this.f$10;
        int i3 = this.f$11;
        ((Integer) obj2).intValue();
        CarouselKt.m1901CarouselcJHQLPU(carouselState, orientation, function2, paddingValues, i, modifier, f, targetedFlingBehavior, z, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
