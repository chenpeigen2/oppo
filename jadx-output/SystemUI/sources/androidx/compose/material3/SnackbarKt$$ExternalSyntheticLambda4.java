package androidx.compose.material3;

import androidx.compose.material3.tokens.SnackbarTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnackbarKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ long f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Function2 function2 = this.f$1;
        Function2 function22 = this.f$2;
        Function2 function23 = this.f$3;
        long j = this.f$4;
        long j2 = this.f$5;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1343524879, iIntValue, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:119)");
            }
            SnackbarTokens snackbarTokens = SnackbarTokens.INSTANCE;
            TextStyle value = TypographyKt.getValue(snackbarTokens.getSupportingTextFont(), composer, 6);
            TextStyle value2 = TypographyKt.getValue(snackbarTokens.getActionLabelTextFont(), composer, 6);
            ProvidedValue providedValueProvides = TextKt.getLocalTextStyle().provides(value);
            SnackbarKt$$ExternalSyntheticLambda10 snackbarKt$$ExternalSyntheticLambda10 = new SnackbarKt$$ExternalSyntheticLambda10();
            snackbarKt$$ExternalSyntheticLambda10.f$0 = z;
            snackbarKt$$ExternalSyntheticLambda10.f$1 = function2;
            snackbarKt$$ExternalSyntheticLambda10.f$2 = function22;
            snackbarKt$$ExternalSyntheticLambda10.f$3 = function23;
            snackbarKt$$ExternalSyntheticLambda10.f$4 = value2;
            snackbarKt$$ExternalSyntheticLambda10.f$5 = j;
            snackbarKt$$ExternalSyntheticLambda10.f$6 = j2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(969655473, true, snackbarKt$$ExternalSyntheticLambda10, composer, 54), composer, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
