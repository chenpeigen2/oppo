package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class AppChoiceScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AppChoiceScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState.EditField.Apps r16, kotlin.jvm.functions.Function0 r17, androidx.compose.runtime.Composer r18, int r19) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.AppChoiceScreenKt.AppChoiceScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState$EditField$Apps, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void AppIcon(AppModel appModel, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(384067599);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(appModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(384067599, i3, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.AppIcon (AppChoiceScreen.kt:67)");
            }
            ImageKt.Image(DrawablePainterKt.rememberDrawablePainter(appModel.getIcon(), composerStartRestartGroup, 0), (String) null, ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 56, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AppChoiceScreenKt$$ExternalSyntheticLambda5 appChoiceScreenKt$$ExternalSyntheticLambda5 = new AppChoiceScreenKt$$ExternalSyntheticLambda5();
            appChoiceScreenKt$$ExternalSyntheticLambda5.f$0 = appModel;
            appChoiceScreenKt$$ExternalSyntheticLambda5.f$1 = modifier;
            appChoiceScreenKt$$ExternalSyntheticLambda5.f$2 = i;
            appChoiceScreenKt$$ExternalSyntheticLambda5.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(appChoiceScreenKt$$ExternalSyntheticLambda5);
        }
    }
}
