package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderDefaults f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ float f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ SliderColors f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    public /* synthetic */ SliderDefaults$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SliderDefaults sliderDefaults = this.f$0;
                SliderState sliderState = (SliderState) this.f$1;
                float f = this.f$2;
                Modifier modifier = this.f$3;
                boolean z = this.f$4;
                SliderColors sliderColors = this.f$5;
                Function2 function2 = this.f$6;
                Function3 function3 = this.f$7;
                float f2 = this.f$8;
                float f3 = this.f$9;
                int i = this.f$10;
                int i2 = this.f$11;
                ((Integer) obj2).getClass();
                sliderDefaults.m1619TrackmnvyFg4(sliderState, f, modifier, z, sliderColors, function2, function3, f2, f3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                SliderDefaults sliderDefaults2 = this.f$0;
                SliderState sliderState2 = (SliderState) this.f$1;
                Modifier modifier2 = this.f$3;
                boolean z2 = this.f$4;
                SliderColors sliderColors2 = this.f$5;
                Function2 function22 = this.f$6;
                Function3 function32 = this.f$7;
                float f4 = this.f$2;
                float f5 = this.f$8;
                float f6 = this.f$9;
                int i3 = this.f$10;
                int i4 = this.f$11;
                ((Integer) obj2).getClass();
                sliderDefaults2.m1613CenteredTrack7LSsfP0(sliderState2, modifier2, z2, sliderColors2, function22, function32, f4, f5, f6, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            default:
                SliderDefaults sliderDefaults3 = this.f$0;
                RangeSliderState rangeSliderState = (RangeSliderState) this.f$1;
                float f7 = this.f$2;
                Modifier modifier3 = this.f$3;
                boolean z3 = this.f$4;
                SliderColors sliderColors3 = this.f$5;
                Function2 function23 = this.f$6;
                Function3 function33 = this.f$7;
                float f8 = this.f$8;
                float f9 = this.f$9;
                int i5 = this.f$10;
                int i6 = this.f$11;
                ((Integer) obj2).getClass();
                sliderDefaults3.m1618TrackmnvyFg4(rangeSliderState, f7, modifier3, z3, sliderColors3, function23, function33, f8, f9, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
