package com.android.systemui.statusbar.notification.collection.render;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BundleBarnKt {
    private static final String TAG = "BundleBarn";

    public static final void HeaderComposeViewContent(ExpandableNotificationRow expandableNotificationRow, Function0 function0, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2095904776);
        int i2 = i | (composerStartRestartGroup.changedInstance(expandableNotificationRow) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? 32 : 16);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2095904776, i2, -1, "com.android.systemui.statusbar.notification.collection.render.HeaderComposeViewContent (BundleBarn.kt:191)");
            }
            BundleBarnKt$$ExternalSyntheticLambda0 bundleBarnKt$$ExternalSyntheticLambda0 = new BundleBarnKt$$ExternalSyntheticLambda0(i3);
            bundleBarnKt$$ExternalSyntheticLambda0.f$0 = function0;
            bundleBarnKt$$ExternalSyntheticLambda0.f$1 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(388084862, true, bundleBarnKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleBarnKt$$ExternalSyntheticLambda0 bundleBarnKt$$ExternalSyntheticLambda02 = new BundleBarnKt$$ExternalSyntheticLambda0(i4);
            bundleBarnKt$$ExternalSyntheticLambda02.f$1 = expandableNotificationRow;
            bundleBarnKt$$ExternalSyntheticLambda02.f$0 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleBarnKt$$ExternalSyntheticLambda02);
        }
    }
}
