package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DefaultTooltipCaretShape;
import androidx.compose.material3.TooltipDefaults;
import androidx.compose.material3.TooltipScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda1 implements Function3 {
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
            ComposerKt.traceEventStart(1900916045, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.Tooltip.<anonymous> (Tooltip.kt:75)");
        }
        DefaultTooltipCaretShape defaultTooltipCaretShapeCaretShape = TooltipDefaults.INSTANCE.caretShape();
        RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(PrimitiveResources_androidKt.dimensionResource(R.dimen.common_tile_default_active_icon_corner_radius, composer, 0));
        float fM4514constructorimpl = Dp.m4514constructorimpl(2.0f);
        TooltipKt$$ExternalSyntheticLambda4 tooltipKt$$ExternalSyntheticLambda4 = new TooltipKt$$ExternalSyntheticLambda4();
        tooltipKt$$ExternalSyntheticLambda4.f$0 = str;
        VarHandle.storeStoreFence();
        androidx.compose.material3.TooltipKt.m1856PlainTooltipgv3ox5I(tooltipScope, null, defaultTooltipCaretShapeCaretShape, f, roundedCornerShapeM637RoundedCornerShape0680j_4, j, j2, 0.0f, fM4514constructorimpl, ComposableLambdaKt.rememberComposableLambda(1424999611, true, tooltipKt$$ExternalSyntheticLambda4, composer, 54), composer, (iIntValue & 14) | 905969664, 65);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
