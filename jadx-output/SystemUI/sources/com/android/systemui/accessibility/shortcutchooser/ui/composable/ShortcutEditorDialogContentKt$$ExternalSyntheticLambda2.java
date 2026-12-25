package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import android.content.res.Resources;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl$$ExternalSyntheticOutline0;
import com.android.internal.accessibility.util.ShortcutUtils;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutEditorDialogContentKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        String strStringResource;
        int i = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-89354223, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutEditorDialogContent.<anonymous>.<anonymous> (ShortcutEditorDialogContent.kt:45)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-727628608, 0, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.getDialogTitleString (ShortcutEditorDialogContent.kt:71)");
            }
            if (i == 128) {
                strStringResource = SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(composer, 828582481, R.string.accessibility_shortcutchooser_toprow_editor_dialog_title, composer, 0);
            } else {
                composer.startReplaceGroup(828586099);
                strStringResource = StringResources_androidKt.stringResource(R.string.accessibility_shortcutchooser_editor_dialog_title, new Object[]{StringResources_androidKt.stringResource(ShortcutUtils.typeToString(i), composer, 0)}, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m1734TextNvy7gAk(strStringResource, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4457getStarte0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 48, 0, 261116);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
