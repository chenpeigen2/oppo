package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.dialog.AlertDialogContentKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Function0 function02 = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i = 0;
        int i2 = 1;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-720437583, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.TopRowKeyTutorialDialogContent.<anonymous> (TopRowKeyTutorialDialogContent.kt:42)");
            }
            ComposableSingletons$TopRowKeyTutorialDialogContentKt composableSingletons$TopRowKeyTutorialDialogContentKt = ComposableSingletons$TopRowKeyTutorialDialogContentKt.INSTANCE;
            Function2 lambda$1724917199$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = composableSingletons$TopRowKeyTutorialDialogContentKt.getLambda$1724917199$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            Function2 function2M5452x45ef1217 = composableSingletons$TopRowKeyTutorialDialogContentKt.m5452x45ef1217();
            Function2 lambda$943575916$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = composableSingletons$TopRowKeyTutorialDialogContentKt.getLambda$943575916$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda2 topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda2 = new TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda2(i);
            topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda2.f$0 = function0;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2114784587, true, topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda2, composer, 54);
            TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda2 topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda22 = new TopRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda2(i2);
            topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda22.f$0 = function02;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m4933AlertDialogContentHXNGIdc(lambda$1724917199$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, function2M5452x45ef1217, null, lambda$943575916$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-1008974038, true, topRowKeyTutorialDialogContentKt$$ExternalSyntheticLambda22, composer, 54), null, 0.0f, 0.0f, composer, 224310, 452);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
