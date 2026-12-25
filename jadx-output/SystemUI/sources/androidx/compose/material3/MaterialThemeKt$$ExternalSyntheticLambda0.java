package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class MaterialThemeKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Typography f$0;
    public /* synthetic */ Function2 f$1;

    public /* synthetic */ MaterialThemeKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        char c = 1;
        switch (this.$r8$classId) {
            case 0:
                Typography typography = this.f$0;
                Function2 function2 = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1750539308, iIntValue, -1, "androidx.compose.material3.MaterialTheme.<anonymous> (MaterialTheme.kt:112)");
                    }
                    MaterialThemeKt$$ExternalSyntheticLambda0 materialThemeKt$$ExternalSyntheticLambda0 = new MaterialThemeKt$$ExternalSyntheticLambda0(c == true ? 1 : 0);
                    materialThemeKt$$ExternalSyntheticLambda0.f$0 = typography;
                    materialThemeKt$$ExternalSyntheticLambda0.f$1 = function2;
                    VarHandle.storeStoreFence();
                    PrecisionPointer_androidKt.EnsurePrecisionPointerListenersRegistered(ComposableLambdaKt.rememberComposableLambda(-241536773, true, materialThemeKt$$ExternalSyntheticLambda0, composer, 54), composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Typography typography2 = this.f$0;
                Function2 function22 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-241536773, iIntValue2, -1, "androidx.compose.material3.MaterialTheme.<anonymous>.<anonymous> (MaterialTheme.kt:113)");
                    }
                    TextKt.ProvideTextStyle(typography2.getBodyLarge(), function22, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
