package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderDefaults f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ SliderColors f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ int f$9;

    public /* synthetic */ SliderDefaults$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SliderDefaults sliderDefaults = this.f$0;
                SliderState sliderState = (SliderState) this.f$1;
                Modifier modifier = this.f$2;
                boolean z = this.f$3;
                SliderColors sliderColors = this.f$4;
                Function2 function2 = this.f$5;
                Function3 function3 = this.f$6;
                float f = this.f$7;
                float f2 = this.f$8;
                int i = this.f$9;
                int i2 = this.f$10;
                ((Integer) obj2).getClass();
                sliderDefaults.m1617Track4EFweAY(sliderState, modifier, z, sliderColors, function2, function3, f, f2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                SliderDefaults sliderDefaults2 = this.f$0;
                RangeSliderState rangeSliderState = (RangeSliderState) this.f$1;
                Modifier modifier2 = this.f$2;
                boolean z2 = this.f$3;
                SliderColors sliderColors2 = this.f$4;
                Function2 function22 = this.f$5;
                Function3 function32 = this.f$6;
                float f3 = this.f$7;
                float f4 = this.f$8;
                int i3 = this.f$9;
                int i4 = this.f$10;
                ((Integer) obj2).getClass();
                sliderDefaults2.m1616Track4EFweAY(rangeSliderState, modifier2, z2, sliderColors2, function22, function32, f3, f4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
