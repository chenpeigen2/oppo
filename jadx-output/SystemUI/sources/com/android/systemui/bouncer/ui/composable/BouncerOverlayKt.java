package com.android.systemui.bouncer.ui.composable;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BouncerOverlayKt {
    /* renamed from: Background-iJQMabo, reason: not valid java name */
    public static final void m5500BackgroundiJQMabo(int i, long j, Composer composer, Modifier modifier, boolean z) {
        Shape rectangleShape;
        Composer composerStartRestartGroup = composer.startRestartGroup(1109152370);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2) | (composerStartRestartGroup.changed(j) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1109152370, i2, -1, "com.android.systemui.bouncer.ui.composable.Background (BouncerOverlay.kt:156)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            if (z) {
                composerStartRestartGroup.startReplaceGroup(743546876);
                rectangleShape = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 0).getExtraLarge();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(743547392);
                composerStartRestartGroup.endReplaceGroup();
                rectangleShape = RectangleShapeKt.getRectangleShape();
            }
            BoxKt.Box(BackgroundKt.m138backgroundbw27NRU(modifierFillMaxSize$default, j, rectangleShape), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerOverlayKt$$ExternalSyntheticLambda2 bouncerOverlayKt$$ExternalSyntheticLambda2 = new BouncerOverlayKt$$ExternalSyntheticLambda2();
            bouncerOverlayKt$$ExternalSyntheticLambda2.f$0 = modifier;
            bouncerOverlayKt$$ExternalSyntheticLambda2.f$1 = j;
            bouncerOverlayKt$$ExternalSyntheticLambda2.f$2 = z;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerOverlayKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BouncerOverlay(com.android.compose.animation.scene.ContentScope r23, com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r24, com.android.systemui.statusbar.phone.SystemUIDialog.Factory r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerOverlayKt.BouncerOverlay(com.android.compose.animation.scene.ContentScope, com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel, com.android.systemui.statusbar.phone.SystemUIDialog$Factory, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
