package com.android.systemui.flashlight.ui.composable;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iMo233roundToPx0680j_4;
        switch (this.$r8$classId) {
            case 0:
                iMo233roundToPx0680j_4 = ((Density) obj).mo233roundToPx0680j_4(DpSize.m4542getWidthD9Ej5fM(this.f$0));
                break;
            default:
                iMo233roundToPx0680j_4 = ((Density) obj).mo233roundToPx0680j_4(DpSize.m4540getHeightD9Ej5fM(this.f$0));
                break;
        }
        return Integer.valueOf(iMo233roundToPx0680j_4);
    }
}
