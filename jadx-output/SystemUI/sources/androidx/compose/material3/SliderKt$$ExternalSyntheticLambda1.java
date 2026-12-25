package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SliderColors f$1;

    public /* synthetic */ SliderKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                SliderColors sliderColors = this.f$1;
                SliderState sliderState = (SliderState) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-294493388, iIntValue, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:297)");
                }
                SliderDefaults.INSTANCE.m1617Track4EFweAY(sliderState, (Modifier) null, z, sliderColors, (Function2) null, (Function3) null, 0.0f, 0.0f, composer, (iIntValue & 14) | 100663296, 242);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            case 1:
                boolean z2 = this.f$0;
                SliderColors sliderColors2 = this.f$1;
                RangeSliderState rangeSliderState = (RangeSliderState) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-453269015, iIntValue2, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:739)");
                }
                SliderDefaults.INSTANCE.m1616Track4EFweAY(rangeSliderState, (Modifier) null, z2, sliderColors2, (Function2) null, (Function3) null, 0.0f, 0.0f, composer2, (iIntValue2 & 14) | 100663296, 242);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            case 2:
                boolean z3 = this.f$0;
                SliderColors sliderColors3 = this.f$1;
                SliderState sliderState2 = (SliderState) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-81224541, iIntValue3, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:384)");
                }
                SliderDefaults.INSTANCE.m1617Track4EFweAY(sliderState2, (Modifier) null, z3, sliderColors3, (Function2) null, (Function3) null, 0.0f, 0.0f, composer3, (iIntValue3 & 14) | 100663296, 242);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            case 3:
                boolean z4 = this.f$0;
                SliderColors sliderColors4 = this.f$1;
                RangeSliderState rangeSliderState2 = (RangeSliderState) obj;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(377064480, iIntValue4, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:548)");
                }
                SliderDefaults.INSTANCE.m1616Track4EFweAY(rangeSliderState2, (Modifier) null, z4, sliderColors4, (Function2) null, (Function3) null, 0.0f, 0.0f, composer4, (iIntValue4 & 14) | 100663296, 242);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            case 4:
                boolean z5 = this.f$0;
                SliderColors sliderColors5 = this.f$1;
                SliderState sliderState3 = (SliderState) obj;
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1843234110, iIntValue5, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:210)");
                }
                SliderDefaults.INSTANCE.m1617Track4EFweAY(sliderState3, (Modifier) null, z5, sliderColors5, (Function2) null, (Function3) null, 0.0f, 0.0f, composer5, (iIntValue5 & 14) | 100663296, 242);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            case 5:
                boolean z6 = this.f$0;
                SliderColors sliderColors6 = this.f$1;
                SliderState sliderState4 = (SliderState) obj;
                Composer composer6 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1702448035, iIntValue6, -1, "androidx.compose.material3.VerticalSlider.<anonymous> (Slider.kt:453)");
                }
                SliderDefaults.INSTANCE.m1619TrackmnvyFg4(sliderState4, Dp.Companion.m4522getUnspecifiedD9Ej5fM(), (Modifier) null, z6, sliderColors6, (Function2) null, (Function3) null, 0.0f, 0.0f, composer6, (iIntValue6 & 14) | 805306416, 484);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                boolean z7 = this.f$0;
                SliderColors sliderColors7 = this.f$1;
                RangeSliderState rangeSliderState3 = (RangeSliderState) obj;
                Composer composer7 = (Composer) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1234185578, iIntValue7, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:637)");
                }
                SliderDefaults.INSTANCE.m1616Track4EFweAY(rangeSliderState3, (Modifier) null, z7, sliderColors7, (Function2) null, (Function3) null, 0.0f, 0.0f, composer7, (iIntValue7 & 14) | 100663296, 242);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
