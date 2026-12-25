package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DefaultTooltipCaretShape;
import androidx.compose.material3.TooltipDefaults;
import androidx.compose.material3.TooltipKt;
import androidx.compose.material3.TooltipScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StyledTooltipKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ float f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ String f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        String str = this.f$3;
        TooltipScope tooltipScope = (TooltipScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1482388122, iIntValue, -1, "com.android.systemui.screencapture.common.ui.compose.StyledTooltip.<anonymous> (StyledTooltip.kt:44)");
        }
        DefaultTooltipCaretShape defaultTooltipCaretShapeCaretShape = TooltipDefaults.INSTANCE.caretShape();
        RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(360.0f));
        StyledTooltipKt$$ExternalSyntheticLambda2 styledTooltipKt$$ExternalSyntheticLambda2 = new StyledTooltipKt$$ExternalSyntheticLambda2();
        styledTooltipKt$$ExternalSyntheticLambda2.f$0 = str;
        styledTooltipKt$$ExternalSyntheticLambda2.f$1 = j;
        VarHandle.storeStoreFence();
        TooltipKt.m1856PlainTooltipgv3ox5I(tooltipScope, null, defaultTooltipCaretShapeCaretShape, f, roundedCornerShapeM637RoundedCornerShape0680j_4, j, j2, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1544753656, true, styledTooltipKt$$ExternalSyntheticLambda2, composer, 54), composer, (iIntValue & 14) | 805306368, 193);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
