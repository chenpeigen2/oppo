package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PrecisionPointer_androidKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final ProvidableCompositionLocal<Boolean> LocalIsPrecisionPointerListenerRegistered = CompositionLocalKt.staticCompositionLocalOf(new PrecisionPointer_androidKt$$ExternalSyntheticLambda0());

    public static final void EnsurePrecisionPointerListenersRegistered(Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(442516910);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(442516910, i2, -1, "androidx.compose.material3.EnsurePrecisionPointerListenersRegistered (PrecisionPointer.android.kt:37)");
            }
            composerStartRestartGroup.startReplaceGroup(1766838549);
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1767392772);
            function2.invoke(composerStartRestartGroup, Integer.valueOf(i2 & 14));
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PrecisionPointer_androidKt$$ExternalSyntheticLambda1 precisionPointer_androidKt$$ExternalSyntheticLambda1 = new PrecisionPointer_androidKt$$ExternalSyntheticLambda1();
            precisionPointer_androidKt$$ExternalSyntheticLambda1.f$0 = function2;
            precisionPointer_androidKt$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(precisionPointer_androidKt$$ExternalSyntheticLambda1);
        }
    }
}
