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
public final /* synthetic */ class TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;

    public /* synthetic */ TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda2(int i) {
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
                        ComposerKt.traceEventStart(2114784587, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.TopRowKeyTutorialDialogContent.<anonymous>.<anonymous> (TopRowKeyTutorialDialogContent.kt:73)");
                    }
                    PlatformButtonsKt.PlatformButton(function0, TestTagKt.testTag(Modifier.Companion, "add_features_button"), false, null, null, null, ComposableSingletons$TopRowKeyTutorialDialogContentKt.INSTANCE.m5453x6f639ab7(), composer, 1572912, 60);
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
                        ComposerKt.traceEventStart(-1008974038, iIntValue2, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.TopRowKeyTutorialDialogContent.<anonymous>.<anonymous> (TopRowKeyTutorialDialogContent.kt:65)");
                    }
                    PlatformButtonsKt.PlatformOutlinedButton(function02, TestTagKt.testTag(Modifier.Companion, "cancel_button"), false, null, null, ComposableSingletons$TopRowKeyTutorialDialogContentKt.INSTANCE.m5451xe077f5d3(), composer2, 196656, 28);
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
