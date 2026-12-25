package com.android.systemui.dreams.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSwitcherDialogDelegate$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ DreamSwitcherDialogDelegate f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DreamSwitcherDialogDelegate dreamSwitcherDialogDelegate = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(487324401, iIntValue, -1, "com.android.systemui.dreams.ui.DreamSwitcherDialogDelegate.createDialog.<anonymous> (DreamSwitcherDialogDelegate.kt:47)");
        }
        DreamSwitcherDialogDelegate$$ExternalSyntheticLambda1 dreamSwitcherDialogDelegate$$ExternalSyntheticLambda1 = new DreamSwitcherDialogDelegate$$ExternalSyntheticLambda1();
        dreamSwitcherDialogDelegate$$ExternalSyntheticLambda1.f$0 = dreamSwitcherDialogDelegate;
        VarHandle.storeStoreFence();
        PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-2084896025, true, dreamSwitcherDialogDelegate$$ExternalSyntheticLambda1, composer, 54), composer, 48, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
