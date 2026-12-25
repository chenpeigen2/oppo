package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ButtonGroupDefaults$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = this.f$0;
        TooltipScope tooltipScope = (TooltipScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? composer.changed(tooltipScope) : composer.changedInstance(tooltipScope) ? 4 : 2;
        }
        int i = 1;
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1592749658, iIntValue, -1, "androidx.compose.material3.ButtonGroupDefaults.OverflowIndicator.<anonymous> (ButtonGroup.kt:421)");
            }
            ButtonGroupDefaults$$ExternalSyntheticLambda4 buttonGroupDefaults$$ExternalSyntheticLambda4 = new ButtonGroupDefaults$$ExternalSyntheticLambda4(i);
            buttonGroupDefaults$$ExternalSyntheticLambda4.f$0 = str;
            VarHandle.storeStoreFence();
            TooltipKt.m1856PlainTooltipgv3ox5I(tooltipScope, null, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1424127112, true, buttonGroupDefaults$$ExternalSyntheticLambda4, composer, 54), composer, (iIntValue & 14) | 805306368, 255);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
