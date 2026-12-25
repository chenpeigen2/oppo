package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class EditModeButtonKt {
    public static final void EditModeButton(EditModeButtonViewModel editModeButtonViewModel, Modifier modifier, boolean z, Composer composer, int i, int i2) {
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        EditModeButtonKt$$ExternalSyntheticLambda0 editModeButtonKt$$ExternalSyntheticLambda0;
        Composer composerStartRestartGroup = composer.startRestartGroup(1454905719);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(editModeButtonViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (i5 != 0) {
                z = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1454905719, i3, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButton (EditModeButton.kt:75)");
            }
            if (!editModeButtonViewModel.isEditButtonVisible()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    editModeButtonKt$$ExternalSyntheticLambda0 = new EditModeButtonKt$$ExternalSyntheticLambda0(0);
                    editModeButtonKt$$ExternalSyntheticLambda0.f$0 = editModeButtonViewModel;
                    editModeButtonKt$$ExternalSyntheticLambda0.f$1 = modifier;
                    editModeButtonKt$$ExternalSyntheticLambda0.f$2 = z;
                    editModeButtonKt$$ExternalSyntheticLambda0.f$3 = i;
                    editModeButtonKt$$ExternalSyntheticLambda0.f$4 = i2;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(editModeButtonKt$$ExternalSyntheticLambda0);
                }
                return;
            }
            ProvidedValue providedValueProvides = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU()));
            EditModeButtonKt$$ExternalSyntheticLambda1 editModeButtonKt$$ExternalSyntheticLambda1 = new EditModeButtonKt$$ExternalSyntheticLambda1();
            editModeButtonKt$$ExternalSyntheticLambda1.f$0 = z;
            editModeButtonKt$$ExternalSyntheticLambda1.f$1 = editModeButtonViewModel;
            editModeButtonKt$$ExternalSyntheticLambda1.f$2 = modifier;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(949956151, true, editModeButtonKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            editModeButtonKt$$ExternalSyntheticLambda0 = new EditModeButtonKt$$ExternalSyntheticLambda0(1);
            editModeButtonKt$$ExternalSyntheticLambda0.f$0 = editModeButtonViewModel;
            editModeButtonKt$$ExternalSyntheticLambda0.f$1 = modifier;
            editModeButtonKt$$ExternalSyntheticLambda0.f$2 = z;
            editModeButtonKt$$ExternalSyntheticLambda0.f$3 = i;
            editModeButtonKt$$ExternalSyntheticLambda0.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editModeButtonKt$$ExternalSyntheticLambda0);
        }
    }
}
