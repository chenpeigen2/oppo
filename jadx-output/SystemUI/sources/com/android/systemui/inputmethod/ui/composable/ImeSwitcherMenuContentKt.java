package com.android.systemui.inputmethod.ui.composable;

import android.R;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.PlatformButtonsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ImeSwitcherMenuContentKt {
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ImeSwitcherMenuContent(kotlin.jvm.functions.Function1 r19, kotlin.jvm.functions.Function0 r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.ui.composable.ImeSwitcherMenuContentKt.ImeSwitcherMenuContent(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void SettingsFooter(Function0 function0, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-331529479);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-331529479, i2, -1, "com.android.systemui.inputmethod.ui.composable.SettingsFooter (ImeSwitcherMenuContent.kt:118)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.mediasize_iso_a10, composerStartRestartGroup, 6);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.mediasize_iso_a0, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1831143645);
            Alignment centerEnd = Alignment.Companion.getCenterEnd();
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m468paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4514constructorimpl(8.0f), Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(16.0f), 1, null), "settings_footer");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(centerEnd, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Modifier modifierTestTag2 = TestTagKt.testTag(companion, "settings_button");
            ImeSwitcherMenuContentKt$$ExternalSyntheticLambda4 imeSwitcherMenuContentKt$$ExternalSyntheticLambda4 = new ImeSwitcherMenuContentKt$$ExternalSyntheticLambda4();
            imeSwitcherMenuContentKt$$ExternalSyntheticLambda4.f$0 = strStringResource;
            imeSwitcherMenuContentKt$$ExternalSyntheticLambda4.f$1 = strStringResource2;
            VarHandle.storeStoreFence();
            PlatformButtonsKt.PlatformOutlinedButton(function0, modifierTestTag2, false, null, null, ComposableLambdaKt.rememberComposableLambda(-2038944476, true, imeSwitcherMenuContentKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 196656, 28);
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ImeSwitcherMenuContentKt$$ExternalSyntheticLambda5 imeSwitcherMenuContentKt$$ExternalSyntheticLambda5 = new ImeSwitcherMenuContentKt$$ExternalSyntheticLambda5();
            imeSwitcherMenuContentKt$$ExternalSyntheticLambda5.f$0 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(imeSwitcherMenuContentKt$$ExternalSyntheticLambda5);
        }
    }
}
