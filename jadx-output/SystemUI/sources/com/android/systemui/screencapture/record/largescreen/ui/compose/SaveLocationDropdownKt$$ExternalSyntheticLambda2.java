package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.IconKt;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SaveLocationDropdownKt$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ PreCaptureToolbarViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Composer composer;
        PreCaptureToolbarViewModel preCaptureToolbarViewModel = this.f$0;
        RowScope rowScope = (RowScope) obj;
        Composer composer2 = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer2.changed(rowScope) ? 4 : 2;
        }
        int i = 0;
        if (composer2.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1472851179, iIntValue, -1, "com.android.systemui.screencapture.record.largescreen.ui.compose.SaveLocationDropdown.<anonymous>.<anonymous> (SaveLocationDropdown.kt:89)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, companion, 1.0f, false, 2, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            float fM4514constructorimpl = Dp.m4514constructorimpl(12.0f);
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.m385spacedByD5KLDUw(fM4514constructorimpl, companion2.getCenterHorizontally()), companion2.getCenterVertically(), composer2, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Icon.Loaded loaded = (Icon.Loaded) LoadIconKt.loadIcon(preCaptureToolbarViewModel, R.drawable.ic_screen_capture_folder, null, composer2, 384).getValue();
            if (loaded == null) {
                composer2.startReplaceGroup(-798708406);
                composer2.endReplaceGroup();
                composer = composer2;
            } else {
                composer2.startReplaceGroup(-798708405);
                composer = composer2;
                IconKt.m5562IconFNF3uiM(loaded, PaddingKt.m464padding3ABfNKs(SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(32.0f)), Dp.m4514constructorimpl(4.0f)), 0L, composer, 48, 4);
                composer.endReplaceGroup();
            }
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default2);
            Function0 constructor2 = companion3.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography(composer, 0).getLabelMedium();
            SaveLocationDropdownKt$$ExternalSyntheticLambda10 saveLocationDropdownKt$$ExternalSyntheticLambda10 = new SaveLocationDropdownKt$$ExternalSyntheticLambda10(i);
            saveLocationDropdownKt$$ExternalSyntheticLambda10.f$0 = preCaptureToolbarViewModel;
            VarHandle.storeStoreFence();
            TextKt.ProvideTextStyle(labelMedium, ComposableLambdaKt.rememberComposableLambda(1054243626, true, saveLocationDropdownKt$$ExternalSyntheticLambda10, composer, 54), composer, 48);
            composer.endNode();
            Icon.Loaded loaded2 = (Icon.Loaded) LoadIconKt.loadIcon(preCaptureToolbarViewModel, R.drawable.ic_arrow_down_24dp, null, composer, 384).getValue();
            if (loaded2 == null) {
                composer.startReplaceGroup(-797865671);
            } else {
                composer.startReplaceGroup(-797865670);
                IconKt.m5562IconFNF3uiM(loaded2, null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
