package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumePanelRadioButtonsKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ CornerSize f$4;
    public /* synthetic */ CornerSize f$5;
    public /* synthetic */ VolumePanelRadioButtonBarColors f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        float f3 = this.f$3;
        CornerSize cornerSize = this.f$4;
        CornerSize cornerSize2 = this.f$5;
        VolumePanelRadioButtonBarColors volumePanelRadioButtonBarColors = this.f$6;
        Function1 function1 = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        VolumePanelRadioButtonsKt.m6947VolumePanelRadioButtonBarcjTkxnM(modifier, f, f2, f3, cornerSize, cornerSize2, volumePanelRadioButtonBarColors, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
