package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnackbarKt$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ TextStyle f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ long f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Function2 function2 = this.f$1;
        Function2 function22 = this.f$2;
        Function2 function23 = this.f$3;
        TextStyle textStyle = this.f$4;
        long j = this.f$5;
        long j2 = this.f$6;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(969655473, iIntValue, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:122)");
            }
            if (!z || function2 == null) {
                composer.startReplaceGroup(-168956728);
                composer.startReplaceGroup(-942207887);
                SnackbarKt.m1635LegacyOneRowSnackbarkKq0p4A(function22, function2, function23, textStyle, j, j2, composer, 0);
                composer.endReplaceGroup();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-168989686);
                composer.startReplaceGroup(-943213248);
                SnackbarKt.m1634LegacyNewLineButtonSnackbarkKq0p4A(function22, function2, function23, textStyle, j, j2, composer, 0);
                composer.endReplaceGroup();
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
