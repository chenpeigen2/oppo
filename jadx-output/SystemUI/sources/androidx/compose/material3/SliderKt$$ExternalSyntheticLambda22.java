package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda22 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ ClosedFloatingPointRange f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ SliderColors f$7;
    public /* synthetic */ MutableInteractionSource f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f = this.f$0;
        Function1 function1 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        ClosedFloatingPointRange closedFloatingPointRange = this.f$4;
        int i = this.f$5;
        Function0 function0 = this.f$6;
        SliderColors sliderColors = this.f$7;
        MutableInteractionSource mutableInteractionSource = this.f$8;
        int i2 = this.f$9;
        int i3 = this.f$10;
        ((Integer) obj2).intValue();
        SliderKt.Slider(f, function1, modifier, z, closedFloatingPointRange, i, function0, sliderColors, mutableInteractionSource, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
