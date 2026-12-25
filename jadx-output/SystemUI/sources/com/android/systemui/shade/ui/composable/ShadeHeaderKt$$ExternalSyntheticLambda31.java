package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.graphics.ColorKt;
import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda31 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        long j2 = this.f$1;
        int iM3041toArgb8_81llA = ColorKt.m3041toArgb8_81llA(j);
        int iM3041toArgb8_81llA2 = ColorKt.m3041toArgb8_81llA(j2);
        ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 = ((ModernShadeCarrierGroupMobileView) obj).binding;
        if (modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 == null) {
            modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 = null;
        }
        switch (modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$r8$classId) {
            case 0:
                modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$iconView.setStaticDrawableColor(iM3041toArgb8_81llA, iM3041toArgb8_81llA2);
                modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$shadeCarrierBinding.setTextAppearance(R.style.TextAppearance_QS_Status);
                break;
            default:
                modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$iconView.setStaticDrawableColor(iM3041toArgb8_81llA, iM3041toArgb8_81llA2);
                modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$shadeCarrierBinding.setTextAppearance(R.style.TextAppearance_QS_Status);
                break;
        }
        return Unit.INSTANCE;
    }
}
