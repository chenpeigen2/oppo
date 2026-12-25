package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ RangeSliderState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ SliderColors f$3;
    public /* synthetic */ MutableInteractionSource f$4;
    public /* synthetic */ MutableInteractionSource f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ Function3 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RangeSliderState rangeSliderState = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        SliderColors sliderColors = this.f$3;
        MutableInteractionSource mutableInteractionSource = this.f$4;
        MutableInteractionSource mutableInteractionSource2 = this.f$5;
        Function3 function3 = this.f$6;
        Function3 function32 = this.f$7;
        Function3 function33 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).intValue();
        SliderKt.RangeSlider(rangeSliderState, modifier, z, sliderColors, mutableInteractionSource, mutableInteractionSource2, function3, function32, function33, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
