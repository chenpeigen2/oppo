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
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ SliderState f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ boolean f$11;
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
        float fMo239toPx0680j_4;
        float f = this.f$0;
        SliderState sliderState = this.f$1;
        long j = this.f$2;
        long j2 = this.f$3;
        long j3 = this.f$4;
        long j4 = this.f$5;
        float f2 = this.f$6;
        float f3 = this.f$7;
        Function2 function2 = this.f$8;
        Function3 function3 = this.f$9;
        boolean z = this.f$10;
        boolean z2 = this.f$11;
        DrawScope drawScope = (DrawScope) obj;
        if (Dp.m4515equalsimpl0(f, Dp.Companion.m4522getUnspecifiedD9Ej5fM())) {
            fMo239toPx0680j_4 = (sliderState.getOrientation$material3() == Orientation.Vertical ? Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) : Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L))) / 2.0f;
        } else {
            fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(f);
        }
        SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
        float[] tickFractions$material3 = sliderState.getTickFractions$material3();
        float coercedValueAsFraction = sliderState.getCoercedValueAsFraction();
        float fMo236toDpu2uoSUM = drawScope.mo236toDpu2uoSUM(0);
        float fMo236toDpu2uoSUM2 = drawScope.mo236toDpu2uoSUM(0);
        float fMo236toDpu2uoSUM3 = drawScope.mo236toDpu2uoSUM(sliderState.getThumbWidth$material3());
        float fMo236toDpu2uoSUM4 = drawScope.mo236toDpu2uoSUM(sliderState.getThumbHeight$material3());
        float fMo235toDpu2uoSUM = drawScope.mo235toDpu2uoSUM(fMo239toPx0680j_4);
        Orientation orientation$material3 = sliderState.getOrientation$material3();
        sliderDefaults.getClass();
        SliderDefaults.m1611drawTrackGVD57ws(drawScope, tickFractions$material3, 0.0f, coercedValueAsFraction, j, j2, j3, j4, fMo236toDpu2uoSUM, fMo236toDpu2uoSUM2, fMo236toDpu2uoSUM3, fMo236toDpu2uoSUM4, f2, f3, fMo235toDpu2uoSUM, function2, function3, false, z, orientation$material3, z2);
        return Unit.INSTANCE;
    }
}
