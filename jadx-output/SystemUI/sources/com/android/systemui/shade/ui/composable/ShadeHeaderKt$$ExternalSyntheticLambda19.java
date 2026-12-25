package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda19 implements Function3 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ ChipHighlightModel f$2;
    public /* synthetic */ ShadeHeaderViewModel f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z = this.f$0;
        ContentScope contentScope = this.f$1;
        ChipHighlightModel chipHighlightModel = this.f$2;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(440195131, iIntValue, -1, "com.android.systemui.shade.ui.composable.OverlayShadeHeader.<anonymous>.<anonymous>.<anonymous> (ShadeHeader.kt:410)");
            }
            if (z) {
                composer.startReplaceGroup(1318032894);
                ShadeHeaderKt.m6678ClockM8YrEPQ(contentScope, null, null, 0.0f, Color.m2994boximpl(chipHighlightModel.getForegroundColor(composer, 0)), composer, 0, 7);
            } else {
                composer.startReplaceGroup(1299645895);
            }
            composer.endReplaceGroup();
            VariableDayDateKt.m6681VariableDayDateT042LqI(shadeHeaderViewModel.getLongerDateText(), shadeHeaderViewModel.getShorterDateText(), chipHighlightModel.getForegroundColor(composer, 0), null, null, composer, 0, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
