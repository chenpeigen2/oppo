package com.oplus.systemui.statusbar.seeding;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingPluginManager$SeedlingHost$startActivityInKeyGuardShow$postKeyguardAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Intent $intent;
    public /* synthetic */ int $userId;
    public /* synthetic */ SeedlingPluginManager.SeedlingHost this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        try {
            this.this$0.getContext().startActivityAsUser(this.$intent, new UserHandle(this.$userId));
            return false;
        } catch (ActivityNotFoundException unused) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, "SeedlingPluginManager", "Activity not found after dismiss keyguard", null, 8);
            return false;
        }
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return false;
    }
}
