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
public final /* synthetic */ class ShortcutPickerDialogContentKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;

    public /* synthetic */ ShortcutPickerDialogContentKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1562566988, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutPickerDialogContent.<anonymous>.<anonymous> (ShortcutPickerDialogContent.kt:67)");
                    }
                    PlatformButtonsKt.PlatformOutlinedButton(function0, TestTagKt.testTag(Modifier.Companion, "edit_button"), false, null, null, ComposableSingletons$ShortcutPickerDialogContentKt.INSTANCE.m5450xb6f36992(), composer, 196656, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Function0 function02 = this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(476582274, iIntValue2, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutPickerDialogContent.<anonymous>.<anonymous> (ShortcutPickerDialogContent.kt:78)");
                    }
                    PlatformButtonsKt.PlatformOutlinedButton(function02, TestTagKt.testTag(Modifier.Companion, "done_button"), false, null, null, ComposableSingletons$ShortcutPickerDialogContentKt.INSTANCE.getLambda$259049539$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composer2, 196656, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
