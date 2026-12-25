package com.oplus.systemui.statusbar.seeding;

import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingPluginManager$SeedlingHost$startTaskInKeyGuardShow$postKeyguardAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Intent $baseIntent;
    public /* synthetic */ int $taskId;
    public /* synthetic */ int $userId;
    public /* synthetic */ SeedlingPluginManager.SeedlingHost this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        Intent intent;
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setSplashScreenStyle(0);
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityLaunchAllowed(true);
            ActivityManagerWrapper activityManagerWrapper = ActivityManagerWrapper.getInstance();
            int i = this.$taskId;
            activityManagerWrapper.getClass();
            if (ActivityManagerWrapper.startActivityFromRecents(activityOptionsMakeBasic, i) || (intent = this.$baseIntent) == null) {
                return false;
            }
            this.this$0.getContext().startActivityAsUser(intent, new UserHandle(this.$userId));
            return false;
        } catch (ActivityNotFoundException e) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, "SeedlingPluginManager", " startTask failed: " + e, null, 8);
            return false;
        }
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return false;
    }
}
