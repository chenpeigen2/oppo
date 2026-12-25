package com.android.systemui.common.ui.compose;

import android.content.Context;
import android.os.UserHandle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SelectedUserAwareLocalContextKt {
    public static final void SelectedUserAwareLocalContext(int i, Function2 function2, Composer composer, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1759097232);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1759097232, i3, -1, "com.android.systemui.common.ui.compose.SelectedUserAwareLocalContext (SelectedUserAwareLocalContext.kt:44)");
            }
            ProvidedValue providedValueProvides = AndroidCompositionLocals_androidKt.getLocalContext().provides(((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())).createContextAsUser(UserHandle.of(i), 0));
            SelectedUserAwareLocalContextKt$$ExternalSyntheticLambda0 selectedUserAwareLocalContextKt$$ExternalSyntheticLambda0 = new SelectedUserAwareLocalContextKt$$ExternalSyntheticLambda0();
            selectedUserAwareLocalContextKt$$ExternalSyntheticLambda0.f$0 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1833866832, true, selectedUserAwareLocalContextKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SelectedUserAwareLocalContextKt$$ExternalSyntheticLambda1 selectedUserAwareLocalContextKt$$ExternalSyntheticLambda1 = new SelectedUserAwareLocalContextKt$$ExternalSyntheticLambda1();
            selectedUserAwareLocalContextKt$$ExternalSyntheticLambda1.f$0 = i;
            selectedUserAwareLocalContextKt$$ExternalSyntheticLambda1.f$1 = function2;
            selectedUserAwareLocalContextKt$$ExternalSyntheticLambda1.f$2 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(selectedUserAwareLocalContextKt$$ExternalSyntheticLambda1);
        }
    }
}
