package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToolbarKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = this.f$0;
        Function0 function0 = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(11919705, iIntValue, -1, "com.android.systemui.screencapture.common.ui.compose.Toolbar.<anonymous> (Toolbar.kt:54)");
            }
            ToolbarKt$$ExternalSyntheticLambda2 toolbarKt$$ExternalSyntheticLambda2 = new ToolbarKt$$ExternalSyntheticLambda2();
            toolbarKt$$ExternalSyntheticLambda2.f$0 = function0;
            toolbarKt$$ExternalSyntheticLambda2.f$1 = str;
            VarHandle.storeStoreFence();
            StyledTooltipKt.StyledTooltip(str, ComposableLambdaKt.rememberComposableLambda(531496949, true, toolbarKt$$ExternalSyntheticLambda2, composer, 54), composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
