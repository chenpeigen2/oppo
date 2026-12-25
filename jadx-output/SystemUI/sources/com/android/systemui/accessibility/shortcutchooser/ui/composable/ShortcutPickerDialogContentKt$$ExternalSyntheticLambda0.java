package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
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
public final /* synthetic */ class ShortcutPickerDialogContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function0 f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposableLambda composableLambdaRememberComposableLambda;
        boolean z = this.f$0;
        Function0 function0 = this.f$1;
        List list = this.f$2;
        Function1 function1 = this.f$3;
        Function0 function02 = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i = 0;
        int i2 = 1;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(797333724, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutPickerDialogContent.<anonymous> (ShortcutPickerDialogContent.kt:51)");
            }
            if (z) {
                composer.startReplaceGroup(-2094539199);
                ShortcutPickerDialogContentKt$$ExternalSyntheticLambda2 shortcutPickerDialogContentKt$$ExternalSyntheticLambda2 = new ShortcutPickerDialogContentKt$$ExternalSyntheticLambda2(i);
                shortcutPickerDialogContentKt$$ExternalSyntheticLambda2.f$0 = function0;
                VarHandle.storeStoreFence();
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1562566988, true, shortcutPickerDialogContentKt$$ExternalSyntheticLambda2, composer, 54);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2094158054);
                composer.endReplaceGroup();
                composableLambdaRememberComposableLambda = null;
            }
            ComposableLambda composableLambda = composableLambdaRememberComposableLambda;
            float fM4514constructorimpl = Dp.m4514constructorimpl(18.0f);
            Function2 lambda$2054197630$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = ComposableSingletons$ShortcutPickerDialogContentKt.INSTANCE.getLambda$2054197630$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            ShortcutPickerDialogContentKt$$ExternalSyntheticLambda3 shortcutPickerDialogContentKt$$ExternalSyntheticLambda3 = new ShortcutPickerDialogContentKt$$ExternalSyntheticLambda3();
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda3.f$0 = list;
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda3.f$1 = function1;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1659793791, true, shortcutPickerDialogContentKt$$ExternalSyntheticLambda3, composer, 54);
            ShortcutPickerDialogContentKt$$ExternalSyntheticLambda2 shortcutPickerDialogContentKt$$ExternalSyntheticLambda22 = new ShortcutPickerDialogContentKt$$ExternalSyntheticLambda2(i2);
            shortcutPickerDialogContentKt$$ExternalSyntheticLambda22.f$0 = function02;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m4933AlertDialogContentHXNGIdc(lambda$2054197630$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, composableLambdaRememberComposableLambda2, null, null, ComposableLambdaKt.rememberComposableLambda(476582274, true, shortcutPickerDialogContentKt$$ExternalSyntheticLambda22, composer, 54), composableLambda, null, 0.0f, fM4514constructorimpl, composer, 100687926, 204);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
