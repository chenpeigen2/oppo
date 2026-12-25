package platform.test.motion.compose.values;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LocalEnableMotionTestingKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final ProvidableCompositionLocal<Boolean> LocalEnableMotionTestValueCollection = CompositionLocalKt.staticCompositionLocalOf(new LocalEnableMotionTestingKt$$ExternalSyntheticLambda0());

    public static final void EnableMotionTestValueCollection(Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1265617072);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1265617072, i2, -1, "platform.test.motion.compose.values.EnableMotionTestValueCollection (LocalEnableMotionTesting.kt:30)");
            }
            ProvidedValue providedValueProvides = LocalEnableMotionTestValueCollection.provides(Boolean.TRUE);
            LocalEnableMotionTestingKt$$ExternalSyntheticLambda1 localEnableMotionTestingKt$$ExternalSyntheticLambda1 = new LocalEnableMotionTestingKt$$ExternalSyntheticLambda1();
            localEnableMotionTestingKt$$ExternalSyntheticLambda1.f$0 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1312295952, true, localEnableMotionTestingKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LocalEnableMotionTestingKt$$ExternalSyntheticLambda2 localEnableMotionTestingKt$$ExternalSyntheticLambda2 = new LocalEnableMotionTestingKt$$ExternalSyntheticLambda2();
            localEnableMotionTestingKt$$ExternalSyntheticLambda2.f$0 = function2;
            localEnableMotionTestingKt$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(localEnableMotionTestingKt$$ExternalSyntheticLambda2);
        }
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalEnableMotionTestValueCollection() {
        return LocalEnableMotionTestValueCollection;
    }

    public static final boolean isRunningMotionTest(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1627204280, i, -1, "platform.test.motion.compose.values.<get-isRunningMotionTest> (LocalEnableMotionTesting.kt:26)");
        }
        boolean zBooleanValue = ((Boolean) composer.consume(LocalEnableMotionTestValueCollection)).booleanValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return zBooleanValue;
    }
}
