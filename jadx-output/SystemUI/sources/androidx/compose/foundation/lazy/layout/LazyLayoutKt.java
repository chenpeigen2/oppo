package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyLayoutKt {
    public static final void LazyLayout(Function0 function0, Modifier modifier, LazyLayoutPrefetchState lazyLayoutPrefetchState, LazyLayoutMeasurePolicy lazyLayoutMeasurePolicy, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1055276397);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(lazyLayoutPrefetchState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? composerStartRestartGroup.changed(lazyLayoutMeasurePolicy) : composerStartRestartGroup.changedInstance(lazyLayoutMeasurePolicy) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (i5 != 0) {
                lazyLayoutPrefetchState = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1055276397, i3, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:111)");
            }
            State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function0, composerStartRestartGroup, i3 & 14);
            LazyLayoutKt$$ExternalSyntheticLambda0 lazyLayoutKt$$ExternalSyntheticLambda0 = new LazyLayoutKt$$ExternalSyntheticLambda0();
            lazyLayoutKt$$ExternalSyntheticLambda0.f$0 = lazyLayoutPrefetchState;
            lazyLayoutKt$$ExternalSyntheticLambda0.f$1 = modifier;
            lazyLayoutKt$$ExternalSyntheticLambda0.f$2 = lazyLayoutMeasurePolicy;
            lazyLayoutKt$$ExternalSyntheticLambda0.f$3 = stateRememberUpdatedState;
            VarHandle.storeStoreFence();
            LazySaveableStateHolderKt.LazySaveableStateHolderProvider(ComposableLambdaKt.rememberComposableLambda(-933153643, true, lazyLayoutKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LazyLayoutKt$$ExternalSyntheticLambda1 lazyLayoutKt$$ExternalSyntheticLambda1 = new LazyLayoutKt$$ExternalSyntheticLambda1();
            lazyLayoutKt$$ExternalSyntheticLambda1.f$0 = function0;
            lazyLayoutKt$$ExternalSyntheticLambda1.f$1 = modifier;
            lazyLayoutKt$$ExternalSyntheticLambda1.f$2 = lazyLayoutPrefetchState;
            lazyLayoutKt$$ExternalSyntheticLambda1.f$3 = lazyLayoutMeasurePolicy;
            lazyLayoutKt$$ExternalSyntheticLambda1.f$4 = i;
            lazyLayoutKt$$ExternalSyntheticLambda1.f$5 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lazyLayoutKt$$ExternalSyntheticLambda1);
        }
    }
}
