package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AccessibilityNewKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$QuickAccessDialogContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1383822628, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ComposableSingletons$QuickAccessDialogContentKt.lambda$-1383822628.<anonymous> (QuickAccessDialogContent.kt:60)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.accessibility_quick_access_dialog_title, composer, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1750783498, iIntValue2, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ComposableSingletons$NavBarMoreOptionsDialogContentKt.lambda$-1750783498.<anonymous> (NavBarMoreOptionsDialogContent.kt:49)");
                    }
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer2, 0);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                    Function0 constructor = companion2.getConstructor();
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer2);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                    Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                    String strStringResource = StringResources_androidKt.stringResource(R.string.accessibility_nav_bar_more_options_title, composer2, 0);
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    TextKt.m1734TextNvy7gAk(strStringResource, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composer2, 0).getHeadlineSmall(), composer2, 0, 0, 131070);
                    SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(16.0f)), composer2, 6);
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.accessibility_nav_bar_more_options_subtitle, composer2, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composer2, 0).getBodyMedium(), composer2, 0, 0, 131070);
                    composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 2:
                boolean z = true;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if ((iIntValue3 & 3) == 2) {
                    z = false;
                }
                if (composer3.shouldExecute(z, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-876067873, iIntValue3, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ComposableSingletons$QuickAccessDialogContentKt.lambda$-876067873.<anonymous> (QuickAccessDialogContent.kt:53)");
                    }
                    IconKt.m1372Iconww6aTOc(AccessibilityNewKt.getAccessibilityNew(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(32.0f)), 0L, composer3, 432, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 3:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2054197630, iIntValue4, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ComposableSingletons$ShortcutPickerDialogContentKt.lambda$2054197630.<anonymous> (ShortcutPickerDialogContent.kt:53)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.accessibility_shortcutchooser_picker_dialog_title, composer4, 0), SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4457getStarte0LSkKk()), 0L, 0, false, 0, 0, null, null, composer4, 48, 0, 261116);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 4:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (composer5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1724917199, iIntValue5, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ComposableSingletons$TopRowKeyTutorialDialogContentKt.lambda$1724917199.<anonymous> (TopRowKeyTutorialDialogContent.kt:44)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.accessibility_shortcutchooser_toprow_tutorial_dialog_title, composer5, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer5, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 5:
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (composer6.shouldExecute((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1398841426, iIntValue6, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ComposableSingletons$TopRowKeyTutorialDialogContentKt.lambda$-1398841426.<anonymous> (TopRowKeyTutorialDialogContent.kt:51)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.accessibility_shortcutchooser_toprow_tutorial_dialog_content, composer6, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer6, 0, 0, 262142);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer6.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (composer7.shouldExecute((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(943575916, iIntValue7, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ComposableSingletons$TopRowKeyTutorialDialogContentKt.lambda$943575916.<anonymous> (TopRowKeyTutorialDialogContent.kt:58)");
                    }
                    IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_qs_category_accessibility, composer7, 0), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(32.0f)), 0L, composer7, 440, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer7.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
