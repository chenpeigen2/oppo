package com.android.systemui.qs.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class QuickSettingsShadeOverlayKt {
    /* JADX WARN: Removed duplicated region for block: B:44:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void QuickSettingsContainer(com.android.compose.animation.scene.ContentScope r19, com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel r20, com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel r21, androidx.compose.ui.Modifier r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlayKt.QuickSettingsContainer(com.android.compose.animation.scene.ContentScope, com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel, com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b3  */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void QuickSettingsLayout(com.android.compose.animation.scene.ContentScope r33, com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel r34, com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel.Factory r35, com.android.systemui.development.ui.viewmodel.BuildNumberViewModel.Factory r36, boolean r37, com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel r38, com.android.systemui.qs.tiles.dialog.AudioDetailsViewModel.Factory r39, androidx.compose.ui.Modifier r40, androidx.compose.runtime.Composer r41, int r42) {
        /*
            Method dump skipped, instructions count: 1877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlayKt.QuickSettingsLayout(com.android.compose.animation.scene.ContentScope, com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel, com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$Factory, com.android.systemui.development.ui.viewmodel.BuildNumberViewModel$Factory, boolean, com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel, com.android.systemui.qs.tiles.dialog.AudioDetailsViewModel$Factory, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: VerticalSeparator-8Feqmps, reason: not valid java name */
    public static final void m6551VerticalSeparator8Feqmps(float f, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(962337674);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(962337674, i2, -1, "com.android.systemui.qs.ui.composable.VerticalSeparator (QuickSettingsShadeOverlay.kt:508)");
            }
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(Modifier.Companion, f), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda16 quickSettingsShadeOverlayKt$$ExternalSyntheticLambda16 = new QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda16();
            quickSettingsShadeOverlayKt$$ExternalSyntheticLambda16.f$0 = f;
            quickSettingsShadeOverlayKt$$ExternalSyntheticLambda16.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(quickSettingsShadeOverlayKt$$ExternalSyntheticLambda16);
        }
    }
}
