package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ RowScopeInstance f$0;
    public /* synthetic */ ColorScheme f$1;
    public /* synthetic */ BaseCommunalViewModel f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        RowScopeInstance rowScopeInstance = this.f$0;
        ColorScheme colorScheme = this.f$1;
        BaseCommunalViewModel baseCommunalViewModel = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1286552390, iIntValue, -1, "com.android.systemui.communal.ui.compose.CtaTileInViewModeContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunalHub.kt:1619)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null), 1.0f, false, 2, null);
            ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
            ButtonColors buttonColorsM1092buttonColorsro_MJ88 = buttonDefaults.m1092buttonColorsro_MJ88(0L, colorScheme.m1164getOnPrimary0d7_KjU(), 0L, 0L, composer, 0, 13);
            BorderStroke borderStrokeM156BorderStrokecXLIe8U = BorderStrokeKt.m156BorderStrokecXLIe8U(Dp.m4514constructorimpl(1.0f), colorScheme.m1181getPrimaryContainer0d7_KjU());
            boolean zChangedInstance = composer.changedInstance(baseCommunalViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                i = 1;
                CommunalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1 communalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1 = new CommunalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1(0, baseCommunalViewModel, BaseCommunalViewModel.class, "onDismissCtaTile", "onDismissCtaTile()V", 0);
                composer.updateRememberedValue(communalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1);
                objRememberedValue = communalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1;
            } else {
                i = 1;
            }
            PaddingValues paddingValuesM461PaddingValuesa9UjIt4 = PaddingKt.m461PaddingValuesa9UjIt4(Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f));
            ComposableSingletons$CommunalHubKt composableSingletons$CommunalHubKt = ComposableSingletons$CommunalHubKt.INSTANCE;
            ButtonKt.OutlinedButton((Function0) ((KFunction) objRememberedValue), modifierWeight$default, false, (Shape) null, buttonColorsM1092buttonColorsro_MJ88, (ButtonElevation) null, borderStrokeM156BorderStrokecXLIe8U, paddingValuesM461PaddingValuesa9UjIt4, (MutableInteractionSource) null, composableSingletons$CommunalHubKt.m5610x5a5e4292(), composer, 817889280, 300);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxHeight$default(companion, 0.0f, i, null), 1.0f, false, 2, null);
            ButtonColors buttonColorsM1092buttonColorsro_MJ882 = buttonDefaults.m1092buttonColorsro_MJ88(colorScheme.m1181getPrimaryContainer0d7_KjU(), colorScheme.m1165getOnPrimaryContainer0d7_KjU(), 0L, 0L, composer, 0, 12);
            boolean zChangedInstance2 = composer.changedInstance(baseCommunalViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                CommunalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1 communalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1 = new CommunalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1(0, baseCommunalViewModel, BaseCommunalViewModel.class, "onOpenWidgetEditor", "onOpenWidgetEditor(Z)V", 0);
                composer.updateRememberedValue(communalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1);
                objRememberedValue2 = communalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1;
            }
            ButtonKt.Button((Function0) objRememberedValue2, modifierWeight$default2, false, (Shape) null, buttonColorsM1092buttonColorsro_MJ882, (ButtonElevation) null, (BorderStroke) null, PaddingKt.m461PaddingValuesa9UjIt4(Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f)), (MutableInteractionSource) null, composableSingletons$CommunalHubKt.m5613x14d35014(), composer, 817889280, 364);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
