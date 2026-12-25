package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda21 implements Function3 {
    public /* synthetic */ ChipHighlightModel f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ ShadeHeaderViewModel f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ChipHighlightModel chipHighlightModel = this.f$0;
        ContentScope contentScope = this.f$1;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$2;
        RowScope rowScope = (RowScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(rowScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-97914278, iIntValue, -1, "com.android.systemui.shade.ui.composable.OverlayShadeHeader.<anonymous>.<anonymous>.<anonymous> (ShadeHeader.kt:444)");
            }
            ShadeHeaderKt.StatusIcons(contentScope, shadeHeaderViewModel, false, ColorKt.m3041toArgb8_81llA(chipHighlightModel.getForegroundColor(composer, 0)), ColorKt.m3041toArgb8_81llA(chipHighlightModel.getBackgroundColor(composer, 0)), rowScope.weight(PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo234toDpGaN1DYA(TextUnitKt.getSp(3)), 0.0f, 11, null), 1.0f, false), composer, 384);
            ShadeHeaderKt.m6676BatteryInfoFHprtrg(shadeHeaderViewModel, true, false, null, 0L, chipHighlightModel, composer, 432, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
