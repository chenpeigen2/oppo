package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ SliderDefaults f$0;
    public /* synthetic */ MutableInteractionSource f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ SliderColors f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderDefaults sliderDefaults = this.f$0;
        MutableInteractionSource mutableInteractionSource = this.f$1;
        Modifier modifier = this.f$2;
        SliderColors sliderColors = this.f$3;
        boolean z = this.f$4;
        long j = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).getClass();
        sliderDefaults.m1614Thumb9LiSoMs(mutableInteractionSource, modifier, sliderColors, z, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
