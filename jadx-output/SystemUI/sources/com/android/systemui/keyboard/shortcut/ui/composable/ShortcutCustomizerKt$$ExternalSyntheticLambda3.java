package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Object f$5;

    public /* synthetic */ ShortcutCustomizerKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                ShortcutCustomizationUiState.AddShortcutDialog addShortcutDialog = (ShortcutCustomizationUiState.AddShortcutDialog) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                Function0 function0 = this.f$3;
                Function0 function02 = this.f$4;
                Function0 function03 = (Function0) this.f$5;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1430624194, iIntValue, -1, "com.android.systemui.keyboard.shortcut.ui.composable.AddShortcutDialog.<anonymous> (ShortcutCustomizer.kt:125)");
                    }
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getCenterHorizontally(), composer, 48);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
                    ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                    Function0 constructor = companion.getConstructor();
                    if (composer.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                    Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                    ShortcutCustomizerKt.Title(composer, 0, addShortcutDialog.getShortcutLabel());
                    ShortcutCustomizerKt.Description(composer, 0, StringResources_androidKt.stringResource(R.string.shortcut_customize_mode_add_shortcut_description, composer, 0));
                    ShortcutCustomizerKt.PromptShortcutModifier(SizeKt.m508sizeInqDBjuR0$default(PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, 0.0f, Dp.m4514constructorimpl(24.0f), 0.0f, 0.0f, 13, null), Dp.m4514constructorimpl(131.0f), Dp.m4514constructorimpl(48.0f), 0.0f, 0.0f, 12), addShortcutDialog.getDefaultCustomShortcutModifierKey(), composer, 6);
                    ShortcutCustomizerKt.SelectedKeyCombinationContainer(addShortcutDialog.getErrorMessage().length() > 0, function1, addShortcutDialog.getPressedKeys(), addShortcutDialog.getPressedKeysDescription(), function0, function02, composer, 0);
                    ShortcutCustomizerKt.ErrorMessageContainer(composer, 0, addShortcutDialog.getErrorMessage());
                    ShortcutCustomizerKt.DialogButtons(function03, !addShortcutDialog.getPressedKeys().isEmpty(), function0, StringResources_androidKt.stringResource(R.string.shortcut_helper_customize_dialog_set_shortcut_button_label, composer, 0), composer, 0, 0);
                    composer.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                Modifier modifier2 = this.f$0;
                String str = (String) this.f$1;
                String str2 = (String) this.f$2;
                Function0 function04 = this.f$3;
                Function0 function05 = this.f$4;
                String str3 = (String) this.f$5;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1373274575, iIntValue2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ConfirmationDialog.<anonymous> (ShortcutCustomizer.kt:204)");
                    }
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer2, 0);
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifier2);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                    Function0 constructor2 = companion2.getConstructor();
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composer2);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy2, composerM2598constructorimpl2, currentCompositionLocalMap2);
                    Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                    ShortcutCustomizerKt.Title(composer2, 0, str);
                    ShortcutCustomizerKt.Description(composer2, 0, str2);
                    ShortcutCustomizerKt.DialogButtons(function04, false, function05, str3, composer2, 0, 2);
                    composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
