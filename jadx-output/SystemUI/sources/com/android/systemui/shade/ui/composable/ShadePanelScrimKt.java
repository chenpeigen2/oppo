package com.android.systemui.shade.ui.composable;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.shade.ui.ShadeColors;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShadePanelScrimKt {
    public static final void ShadePanelScrim(ContentScope contentScope, boolean z, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(776025773);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(776025773, i3, -1, "com.android.systemui.shade.ui.composable.ShadePanelScrim (ShadePanelScrim.kt:32)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(contentScope.element(modifier, Shade$Elements.INSTANCE.getBackgroundScrim()), 0.0f, 1, null);
            int i5 = (i3 >> 3) & 14;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1510348604, i5, -1, "com.android.systemui.shade.ui.composable.scrimColor (ShadePanelScrim.kt:46)");
            }
            composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            long jColor = ColorKt.Color(ShadeColors.shadePanel((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()), z, true));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            SpacerKt.Spacer(BackgroundKt.m138backgroundbw27NRU(modifierFillMaxSize$default, jColor, RectangleShapeKt.getRectangleShape()), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShadePanelScrimKt$$ExternalSyntheticLambda0 shadePanelScrimKt$$ExternalSyntheticLambda0 = new ShadePanelScrimKt$$ExternalSyntheticLambda0();
            shadePanelScrimKt$$ExternalSyntheticLambda0.f$0 = contentScope;
            shadePanelScrimKt$$ExternalSyntheticLambda0.f$1 = z;
            shadePanelScrimKt$$ExternalSyntheticLambda0.f$2 = modifier;
            shadePanelScrimKt$$ExternalSyntheticLambda0.f$3 = i;
            shadePanelScrimKt$$ExternalSyntheticLambda0.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shadePanelScrimKt$$ExternalSyntheticLambda0);
        }
    }
}
