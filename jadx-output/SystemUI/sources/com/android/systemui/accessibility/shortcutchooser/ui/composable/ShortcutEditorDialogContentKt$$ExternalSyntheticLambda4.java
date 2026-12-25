package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.android.compose.PlatformButtonsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutEditorDialogContentKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(858433301, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutEditorDialogContent.<anonymous>.<anonymous> (ShortcutEditorDialogContent.kt:57)");
            }
            PlatformButtonsKt.PlatformOutlinedButton(function0, TestTagKt.testTag(Modifier.Companion, "done_button"), false, null, null, ComposableSingletons$ShortcutEditorDialogContentKt.INSTANCE.getLambda$958387094$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composer, 196656, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
