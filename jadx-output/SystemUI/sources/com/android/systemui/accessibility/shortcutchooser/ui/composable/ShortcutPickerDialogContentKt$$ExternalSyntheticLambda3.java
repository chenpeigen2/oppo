package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutPickerDialogContentKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        Function1 function1 = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1659793791, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutPickerDialogContent.<anonymous>.<anonymous> (ShortcutPickerDialogContent.kt:60)");
            }
            Modifier modifierM493heightInVpY3zN4$default = SizeKt.m493heightInVpY3zN4$default(Modifier.Companion, 0.0f, Dp.m4514constructorimpl(400.0f), 1, null);
            ShortcutPickerDialogContentKt$$ExternalSyntheticLambda5 shortcutPickerDialogContentKt$$ExternalSyntheticLambda5 = new ShortcutPickerDialogContentKt$$ExternalSyntheticLambda5();
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda5.f$0 = function1;
            VarHandle.storeStoreFence();
            ShortcutTargetsListKt.ShortcutTargetsList(list, modifierM493heightInVpY3zN4$default, ComposableLambdaKt.rememberComposableLambda(1835719095, true, shortcutPickerDialogContentKt$$ExternalSyntheticLambda5, composer, 54), composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
