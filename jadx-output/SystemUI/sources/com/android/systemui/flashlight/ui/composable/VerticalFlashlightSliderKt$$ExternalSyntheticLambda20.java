package com.android.systemui.flashlight.ui.composable;

import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda20 implements Function2 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ Brush f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderState sliderState = this.f$0;
        float f = this.f$1;
        Brush brush = this.f$2;
        float f2 = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        VerticalFlashlightSliderKt.TrapezoidTrack(sliderState, f, brush, f2, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
