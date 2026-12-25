package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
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
public final /* synthetic */ class NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function0 f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        List list = this.f$1;
        String str = this.f$2;
        Function1 function1 = this.f$3;
        Function0 function0 = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1280568748, iIntValue, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.NavBarMoreOptionsDialogContent.<anonymous> (NavBarMoreOptionsDialogContent.kt:46)");
            }
            float fM4514constructorimpl = Dp.m4514constructorimpl(18.0f);
            Function2 function2M5447xbde1dad9 = ComposableSingletons$NavBarMoreOptionsDialogContentKt.INSTANCE.m5447xbde1dad9();
            NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda2 navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda2 = new NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda2();
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda2.f$0 = list;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda2.f$1 = str;
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda2.f$2 = function1;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1312891255, true, navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda2, composer, 54);
            NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda3 navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda3 = new NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda3();
            navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda3.f$0 = function0;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m4933AlertDialogContentHXNGIdc(function2M5447xbde1dad9, composableLambdaRememberComposableLambda, modifier, null, ComposableLambdaKt.rememberComposableLambda(1913980922, true, navBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda3, composer, 54), null, null, 0.0f, fM4514constructorimpl, composer, 100687926, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
