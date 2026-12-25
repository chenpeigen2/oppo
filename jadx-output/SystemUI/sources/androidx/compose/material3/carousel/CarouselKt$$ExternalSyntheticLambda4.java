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
public final /* synthetic */ class CarouselKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CarouselState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ TargetedFlingBehavior f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ PaddingValues f$8;
    public /* synthetic */ Function4 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                CarouselState carouselState = this.f$0;
                Modifier modifier = this.f$1;
                float f = this.f$2;
                float f2 = this.f$3;
                TargetedFlingBehavior targetedFlingBehavior = this.f$4;
                boolean z = this.f$5;
                float f3 = this.f$6;
                float f4 = this.f$7;
                PaddingValues paddingValues = this.f$8;
                Function4 function4 = this.f$9;
                int i = this.f$10;
                int i2 = this.f$11;
                ((Integer) obj2).intValue();
                CarouselKt.m1902HorizontalCenteredHeroCarouselp2lB3Bg(carouselState, modifier, f, f2, targetedFlingBehavior, z, f3, f4, paddingValues, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                CarouselState carouselState2 = this.f$0;
                float f5 = this.f$2;
                Modifier modifier2 = this.f$1;
                float f6 = this.f$3;
                TargetedFlingBehavior targetedFlingBehavior2 = this.f$4;
                boolean z2 = this.f$5;
                float f7 = this.f$6;
                float f8 = this.f$7;
                PaddingValues paddingValues2 = this.f$8;
                Function4 function42 = this.f$9;
                int i3 = this.f$10;
                int i4 = this.f$11;
                ((Integer) obj2).intValue();
                CarouselKt.m1903HorizontalMultiBrowseCarousel3tcCNu0(carouselState2, f5, modifier2, f6, targetedFlingBehavior2, z2, f7, f8, paddingValues2, function42, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
