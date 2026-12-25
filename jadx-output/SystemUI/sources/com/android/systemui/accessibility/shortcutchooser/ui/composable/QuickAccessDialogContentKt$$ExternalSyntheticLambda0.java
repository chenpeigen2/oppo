package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.dialog.AlertDialogContentKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickAccessDialogContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        Function1 function1 = this.f$1;
        Function0 function0 = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1712393274, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.QuickAccessDialogContent.<anonymous> (QuickAccessDialogContent.kt:50)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.Companion, "quick_access_dialog");
            float fM4514constructorimpl = Dp.m4514constructorimpl(18.0f);
            ComposableSingletons$QuickAccessDialogContentKt composableSingletons$QuickAccessDialogContentKt = ComposableSingletons$QuickAccessDialogContentKt.INSTANCE;
            Function2 function2M5448xaab6c3ba = composableSingletons$QuickAccessDialogContentKt.m5448xaab6c3ba();
            QuickAccessDialogContentKt$$ExternalSyntheticLambda2 quickAccessDialogContentKt$$ExternalSyntheticLambda2 = new QuickAccessDialogContentKt$$ExternalSyntheticLambda2();
            quickAccessDialogContentKt$$ExternalSyntheticLambda2.f$0 = list;
            quickAccessDialogContentKt$$ExternalSyntheticLambda2.f$1 = function1;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1214571043, true, quickAccessDialogContentKt$$ExternalSyntheticLambda2, composer, 54);
            Function2 function2M5449xc3dbe8ed = composableSingletons$QuickAccessDialogContentKt.m5449xc3dbe8ed();
            QuickAccessDialogContentKt$$ExternalSyntheticLambda3 quickAccessDialogContentKt$$ExternalSyntheticLambda3 = new QuickAccessDialogContentKt$$ExternalSyntheticLambda3();
            quickAccessDialogContentKt$$ExternalSyntheticLambda3.f$0 = function0;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m4933AlertDialogContentHXNGIdc(function2M5448xaab6c3ba, composableLambdaRememberComposableLambda, modifierTestTag, function2M5449xc3dbe8ed, ComposableLambdaKt.rememberComposableLambda(-706816288, true, quickAccessDialogContentKt$$ExternalSyntheticLambda3, composer, 54), null, null, 0.0f, fM4514constructorimpl, composer, 100691382, 224);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
