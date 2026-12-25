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
public final /* synthetic */ class ShortcutEditorDialogContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        List list = this.f$1;
        Function1 function1 = this.f$2;
        Function0 function0 = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1581609967, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutEditorDialogContent.<anonymous> (ShortcutEditorDialogContent.kt:43)");
            }
            ShortcutEditorDialogContentKt$$ExternalSyntheticLambda2 shortcutEditorDialogContentKt$$ExternalSyntheticLambda2 = new ShortcutEditorDialogContentKt$$ExternalSyntheticLambda2();
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda2.f$0 = i;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-89354223, true, shortcutEditorDialogContentKt$$ExternalSyntheticLambda2, composer, 54);
            ShortcutEditorDialogContentKt$$ExternalSyntheticLambda3 shortcutEditorDialogContentKt$$ExternalSyntheticLambda3 = new ShortcutEditorDialogContentKt$$ExternalSyntheticLambda3();
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda3.f$0 = list;
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda3.f$1 = function1;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-926149166, true, shortcutEditorDialogContentKt$$ExternalSyntheticLambda3, composer, 54);
            ShortcutEditorDialogContentKt$$ExternalSyntheticLambda4 shortcutEditorDialogContentKt$$ExternalSyntheticLambda4 = new ShortcutEditorDialogContentKt$$ExternalSyntheticLambda4();
            shortcutEditorDialogContentKt$$ExternalSyntheticLambda4.f$0 = function0;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m4933AlertDialogContentHXNGIdc(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, null, null, ComposableLambdaKt.rememberComposableLambda(858433301, true, shortcutEditorDialogContentKt$$ExternalSyntheticLambda4, composer, 54), null, null, 0.0f, Dp.m4514constructorimpl(18.0f), composer, 100687926, 236);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
