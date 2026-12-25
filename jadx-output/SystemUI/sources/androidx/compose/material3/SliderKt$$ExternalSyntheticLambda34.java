package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda34 implements Function2 {
    public /* synthetic */ MutableInteractionSource f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ SliderColors f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MutableInteractionSource mutableInteractionSource = this.f$0;
        Modifier modifier = this.f$1;
        SliderColors sliderColors = this.f$2;
        boolean z = this.f$3;
        long j = this.f$4;
        boolean z2 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).intValue();
        SliderKt.m1626Thumb9LiSoMs(mutableInteractionSource, modifier, sliderColors, z, j, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
