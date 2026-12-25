package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ ClosedFloatingPointRange f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ SliderColors f$5;
    public /* synthetic */ MutableInteractionSource f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ Function3 f$8;
    public /* synthetic */ Function3 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f = this.f$0;
        Function1 function1 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        Function0 function0 = this.f$4;
        SliderColors sliderColors = this.f$5;
        MutableInteractionSource mutableInteractionSource = this.f$6;
        int i = this.f$7;
        Function3 function3 = this.f$8;
        Function3 function32 = this.f$9;
        ClosedFloatingPointRange closedFloatingPointRange = this.f$10;
        int i2 = this.f$11;
        int i3 = this.f$12;
        int i4 = this.f$13;
        ((Integer) obj2).intValue();
        SliderKt.Slider(f, function1, modifier, z, function0, sliderColors, mutableInteractionSource, i, function3, function32, closedFloatingPointRange, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
