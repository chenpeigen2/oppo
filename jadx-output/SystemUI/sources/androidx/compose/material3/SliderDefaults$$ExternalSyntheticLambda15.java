package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda15 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ RangeSliderState f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function3 f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function3 function3;
        float fMo239toPx0680j_4;
        float f = this.f$0;
        RangeSliderState rangeSliderState = this.f$1;
        long j = this.f$2;
        long j2 = this.f$3;
        long j3 = this.f$4;
        long j4 = this.f$5;
        float f2 = this.f$6;
        float f3 = this.f$7;
        Function2 function2 = this.f$8;
        Function3 function32 = this.f$9;
        DrawScope drawScope = (DrawScope) obj;
        if (Dp.m4515equalsimpl0(f, Dp.Companion.m4522getUnspecifiedD9Ej5fM())) {
            function3 = function32;
            fMo239toPx0680j_4 = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) / 2.0f;
        } else {
            function3 = function32;
            fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(f);
        }
        SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
        float[] tickFractions$material3 = rangeSliderState.getTickFractions$material3();
        float coercedActiveRangeStartAsFraction$material3 = rangeSliderState.getCoercedActiveRangeStartAsFraction$material3();
        float coercedActiveRangeEndAsFraction$material3 = rangeSliderState.getCoercedActiveRangeEndAsFraction$material3();
        float fMo235toDpu2uoSUM = drawScope.mo235toDpu2uoSUM(rangeSliderState.getStartThumbWidth$material3());
        float fMo235toDpu2uoSUM2 = drawScope.mo235toDpu2uoSUM(rangeSliderState.getStartThumbHeight$material3());
        float fMo235toDpu2uoSUM3 = drawScope.mo235toDpu2uoSUM(rangeSliderState.getEndThumbWidth$material3());
        float fMo235toDpu2uoSUM4 = drawScope.mo235toDpu2uoSUM(rangeSliderState.getEndThumbHeight$material3());
        float fMo235toDpu2uoSUM5 = drawScope.mo235toDpu2uoSUM(fMo239toPx0680j_4);
        Orientation orientation = Orientation.Horizontal;
        sliderDefaults.getClass();
        SliderDefaults.m1611drawTrackGVD57ws(drawScope, tickFractions$material3, coercedActiveRangeStartAsFraction$material3, coercedActiveRangeEndAsFraction$material3, j, j2, j3, j4, fMo235toDpu2uoSUM, fMo235toDpu2uoSUM2, fMo235toDpu2uoSUM3, fMo235toDpu2uoSUM4, f2, f3, fMo235toDpu2uoSUM5, function2, function3, true, false, orientation, false);
        return Unit.INSTANCE;
    }
}
