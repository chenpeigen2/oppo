package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import com.android.systemui.qs.ui.compose.BorderOnFocusKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ EditModeButtonViewModel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EditModeButtonViewModel editModeButtonViewModel = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(849137812, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButton.<anonymous>.<anonymous> (EditModeButton.kt:148)");
            }
            boolean zChangedInstance = composer.changedInstance(editModeButtonViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                EditModeButtonKt$EditModeButton$2$6$1$1 editModeButtonKt$EditModeButton$2$6$1$1 = new EditModeButtonKt$EditModeButton$2$6$1$1(0, editModeButtonViewModel, EditModeButtonViewModel.class, "onButtonClick", "onButtonClick()V", 0);
                composer.updateRememberedValue(editModeButtonKt$EditModeButton$2$6$1$1);
                objRememberedValue = editModeButtonKt$EditModeButton$2$6$1$1;
            }
            IconButtonKt.IconButton((Function0) ((KFunction) objRememberedValue), BorderOnFocusKt.m6558borderOnFocusTIErZ5U$default(SysuiTestTagKt.sysuiResTag(Modifier.Companion, "qs_edit_mode_button"), MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1185getSecondary0d7_KjU(), CornerSizeKt.m634CornerSize0680j_4(Dp.m4514constructorimpl(24.0f)), 0.0f, 0.0f, 28), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) RoundedCornerShapeKt.RoundedCornerShape(CornerSizeKt.m634CornerSize0680j_4(Dp.m4514constructorimpl(28.0f))), ComposableSingletons$EditModeButtonKt.INSTANCE.getLambda$2035914546$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composer, 1572864, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
