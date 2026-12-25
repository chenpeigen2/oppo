package com.oplus.systemui.statusbar.seeding;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingPluginManager$SeedlingHost$startPendingIntentInKeyGuardShow$postKeyguardAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ PendingIntent $pendingIntent;
    public /* synthetic */ SeedlingPluginManager.SeedlingHost this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setSplashScreenStyle(0);
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityLaunchAllowed(true);
            this.$pendingIntent.send(this.this$0.getContext(), 0, null, null, null, null, activityOptionsMakeBasic.toBundle());
            return false;
        } catch (PendingIntent.CanceledException e) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, "SeedlingPluginManager", "Sending intent failed: " + e, null, 8);
            return false;
        }
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return false;
    }
}
