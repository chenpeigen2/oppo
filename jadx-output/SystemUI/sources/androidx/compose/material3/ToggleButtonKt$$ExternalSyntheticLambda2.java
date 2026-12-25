package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ToggleButtonKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ long f$0;
    public /* synthetic */ PaddingValues f$1;
    public /* synthetic */ Function3 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = this.f$0;
        PaddingValues paddingValues = this.f$1;
        Function3 function3 = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1671845632, iIntValue, -1, "androidx.compose.material3.ToggleButton.<anonymous> (ToggleButton.kt:147)");
            }
            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge();
            ToggleButtonKt$$ExternalSyntheticLambda6 toggleButtonKt$$ExternalSyntheticLambda6 = new ToggleButtonKt$$ExternalSyntheticLambda6();
            toggleButtonKt$$ExternalSyntheticLambda6.f$0 = paddingValues;
            toggleButtonKt$$ExternalSyntheticLambda6.f$1 = function3;
            VarHandle.storeStoreFence();
            ProvideContentColorTextStyleKt.m1934ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(1921972184, true, toggleButtonKt$$ExternalSyntheticLambda6, composer, 54), composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
