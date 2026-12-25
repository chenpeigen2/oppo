package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ SliderDefaults f$0;
    public /* synthetic */ SliderPositions f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ SliderColors f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderDefaults sliderDefaults = this.f$0;
        SliderPositions sliderPositions = this.f$1;
        Modifier modifier = this.f$2;
        SliderColors sliderColors = this.f$3;
        boolean z = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).getClass();
        sliderDefaults.Track(sliderPositions, modifier, sliderColors, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
