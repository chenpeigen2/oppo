package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderColors f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ SliderDefaults$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SliderColors sliderColors = this.f$0;
                boolean z = this.f$1;
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                long jM1610trackColorWaAFU9c$material3 = sliderColors.m1610trackColorWaAFU9c$material3(z, true);
                sliderDefaults.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, ((Offset) obj2).packedValue, SliderDefaults.TrackStopIndicatorSize, jM1610trackColorWaAFU9c$material3);
                break;
            case 1:
                SliderColors sliderColors2 = this.f$0;
                boolean z2 = this.f$1;
                SliderDefaults sliderDefaults2 = SliderDefaults.INSTANCE;
                long jM1610trackColorWaAFU9c$material32 = sliderColors2.m1610trackColorWaAFU9c$material3(z2, true);
                sliderDefaults2.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, ((Offset) obj2).packedValue, SliderDefaults.TrackStopIndicatorSize, jM1610trackColorWaAFU9c$material32);
                break;
            case 2:
                SliderColors sliderColors3 = this.f$0;
                boolean z3 = this.f$1;
                SliderDefaults sliderDefaults3 = SliderDefaults.INSTANCE;
                long jM1610trackColorWaAFU9c$material33 = sliderColors3.m1610trackColorWaAFU9c$material3(z3, true);
                sliderDefaults3.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, ((Offset) obj2).packedValue, SliderDefaults.TrackStopIndicatorSize, jM1610trackColorWaAFU9c$material33);
                break;
            case 3:
                SliderColors sliderColors4 = this.f$0;
                boolean z4 = this.f$1;
                SliderDefaults sliderDefaults4 = SliderDefaults.INSTANCE;
                long jM1610trackColorWaAFU9c$material34 = sliderColors4.m1610trackColorWaAFU9c$material3(z4, true);
                sliderDefaults4.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, ((Offset) obj2).packedValue, SliderDefaults.TrackStopIndicatorSize, jM1610trackColorWaAFU9c$material34);
                break;
            default:
                SliderColors sliderColors5 = this.f$0;
                boolean z5 = this.f$1;
                SliderDefaults sliderDefaults5 = SliderDefaults.INSTANCE;
                long jM1610trackColorWaAFU9c$material35 = sliderColors5.m1610trackColorWaAFU9c$material3(z5, true);
                sliderDefaults5.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, ((Offset) obj2).packedValue, SliderDefaults.TrackStopIndicatorSize, jM1610trackColorWaAFU9c$material35);
                break;
        }
        return Unit.INSTANCE;
    }
}
