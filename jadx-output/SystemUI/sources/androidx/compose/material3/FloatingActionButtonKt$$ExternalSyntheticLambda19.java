package androidx.compose.material3;

import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FloatingActionButtonKt$$ExternalSyntheticLambda19 implements Function2 {
    public /* synthetic */ long f$0;
    public /* synthetic */ TextStyle f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Function2 f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = this.f$0;
        TextStyle textStyle = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        Function2 function2 = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1779603465, iIntValue, -1, "androidx.compose.material3.FloatingActionButton.<anonymous> (FloatingActionButton.kt:181)");
            }
            FloatingActionButtonKt$$ExternalSyntheticLambda23 floatingActionButtonKt$$ExternalSyntheticLambda23 = new FloatingActionButtonKt$$ExternalSyntheticLambda23();
            floatingActionButtonKt$$ExternalSyntheticLambda23.f$0 = f;
            floatingActionButtonKt$$ExternalSyntheticLambda23.f$1 = f2;
            floatingActionButtonKt$$ExternalSyntheticLambda23.f$2 = function2;
            VarHandle.storeStoreFence();
            ProvideContentColorTextStyleKt.m1934ProvideContentColorTextStyle3JVO9M(j, textStyle, ComposableLambdaKt.rememberComposableLambda(-1767363041, true, floatingActionButtonKt$$ExternalSyntheticLambda23, composer, 54), composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
