package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(878073318, iIntValue, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$878073318.<anonymous> (CommunalHub.kt:635)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.communal_widgets_disclaimer_button, composer, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getLabelLarge(), composer, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 1:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-761690468, iIntValue2, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalContainerKt.lambda$-761690468.<anonymous> (CommunalContainer.kt:292)");
                    }
                    BoxKt.Box(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 2:
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1858235454, iIntValue3, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalContentKt.lambda$-1858235454.<anonymous> (CommunalContent.kt:96)");
                }
                BoxKt.Box(BackgroundKt.m138backgroundbw27NRU(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composer3, 0).m1196getSurfaceDim0d7_KjU(), RectangleShapeKt.getRectangleShape()), composer3, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            case 3:
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1201601488, iIntValue4, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$-1201601488.<anonymous> (CommunalHub.kt:1254)");
                    }
                    ImageVector add = AddKt.getAdd(Icons.INSTANCE.getDefault());
                    Modifier.Companion companion = Modifier.Companion;
                    IconKt.m1372Iconww6aTOc(add, (String) null, SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(24.0f)), 0L, composer4, 432, 8);
                    SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, ButtonDefaults.INSTANCE.m1106getIconSpacingD9Ej5fM()), composer4, 0);
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.label_for_button_in_empty_state_cta, composer4, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, 0).getTitleSmall(), composer4, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 4:
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if (composer5.shouldExecute((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1696780144, iIntValue5, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$-1696780144.<anonymous> (CommunalHub.kt:1346)");
                    }
                    Arrangement arrangement = Arrangement.INSTANCE;
                    float fM1106getIconSpacingD9Ej5fM = ButtonDefaults.INSTANCE.m1106getIconSpacingD9Ej5fM();
                    Alignment.Companion companion2 = Alignment.Companion;
                    Arrangement.Horizontal horizontalM385spacedByD5KLDUw = arrangement.m385spacedByD5KLDUw(fM1106getIconSpacingD9Ej5fM, companion2.getStart());
                    Alignment.Vertical centerVertically = companion2.getCenterVertically();
                    Modifier.Companion companion3 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM385spacedByD5KLDUw, centerVertically, composer5, 48);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer5.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer5, companion3);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
                    Function0 constructor = companion4.getConstructor();
                    if (composer5.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer5.startReusableNode();
                    if (composer5.getInserting()) {
                        composer5.createNode(constructor);
                    } else {
                        composer5.useNode();
                    }
                    Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer5);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                    Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                    IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer5, 48, 12);
                    CommunalHubKt.ToolbarButtonText(composer5, 0, StringResources_androidKt.stringResource(R.string.button_to_remove_widget, composer5, 0));
                    composer5.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 5:
                Composer composer6 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if (composer6.shouldExecute((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1548944782, iIntValue6, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$-1548944782.<anonymous> (CommunalHub.kt:1406)");
                    }
                    IconKt.m1372Iconww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer6, 48, 12);
                    CommunalHubKt.ToolbarButtonText(composer6, 0, StringResources_androidKt.stringResource(R.string.hub_mode_editing_exit_button_text, composer6, 0));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 6:
                Composer composer7 = (Composer) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                if (composer7.shouldExecute((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1263281864, iIntValue7, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$-1263281864.<anonymous> (CommunalHub.kt:1626)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.cta_tile_button_to_dismiss, composer7, 0), null, 0L, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer7, 24576, 0, 262126);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 7:
                Composer composer8 = (Composer) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                if (composer8.shouldExecute((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1707479242, iIntValue8, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$-1707479242.<anonymous> (CommunalHub.kt:1641)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.cta_tile_button_to_open_widget_editor, composer8, 0), null, 0L, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer8, 24576, 0, 262126);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer8.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 8:
                Composer composer9 = (Composer) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                if (composer9.shouldExecute((iIntValue9 & 17) != 16, iIntValue9 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1769929298, iIntValue9, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$-1769929298.<anonymous> (CommunalHub.kt:1966)");
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer9.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                Composer composer10 = (Composer) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                if (composer10.shouldExecute((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-929515193, iIntValue10, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$EnableWidgetDialogKt.lambda$-929515193.<anonymous> (EnableWidgetDialog.kt:125)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.cancel, composer10, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer10, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer10.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
