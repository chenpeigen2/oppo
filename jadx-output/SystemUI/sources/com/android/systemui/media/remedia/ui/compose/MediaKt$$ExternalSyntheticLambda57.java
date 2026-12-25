package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda57 implements Function2 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ SliderColors f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderState sliderState = this.f$0;
        boolean z = this.f$1;
        SliderColors sliderColors = this.f$2;
        boolean z2 = this.f$3;
        Modifier modifier = this.f$4;
        float f = this.f$5;
        float f2 = this.f$6;
        float f3 = this.f$7;
        int i = this.f$8;
        ((Integer) obj2).getClass();
        MediaKt.m6116SeekBarTrackXTfNENU(sliderState, z, sliderColors, z2, modifier, f, f2, f3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
