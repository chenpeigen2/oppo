package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda19 implements Function2 {
    public /* synthetic */ SliderDefaults f$0;
    public /* synthetic */ SliderState f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ float f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ SliderColors f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderDefaults sliderDefaults = this.f$0;
        SliderState sliderState = this.f$1;
        float f = this.f$2;
        Modifier modifier = this.f$3;
        boolean z = this.f$4;
        SliderColors sliderColors = this.f$5;
        Function2 function2 = this.f$6;
        Function3 function3 = this.f$7;
        float f2 = this.f$8;
        float f3 = this.f$9;
        boolean z2 = this.f$10;
        boolean z3 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        ((Integer) obj2).getClass();
        sliderDefaults.m1620TrackImplVvwgllI(sliderState, f, modifier, z, sliderColors, function2, function3, f2, f3, z2, z3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
