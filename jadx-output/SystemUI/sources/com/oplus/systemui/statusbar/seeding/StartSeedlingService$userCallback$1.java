package com.oplus.systemui.statusbar.seeding;

import android.content.Context;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.systemui.settings.UserTracker;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StartSeedlingService$userCallback$1 implements UserTracker.Callback {
    public /* synthetic */ StartSeedlingService this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        StartSeedlingService startSeedlingService = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "StartSeedlingService-->".concat("onUserChanged, serverMessenger=" + startSeedlingService.serverMessenger + ", lastContext=" + startSeedlingService.lastContext + ", userContext=" + context));
        }
        try {
            if (startSeedlingService.serverMessenger != null) {
                Context context2 = startSeedlingService.lastContext;
                if (context2 != null) {
                    context2.unbindService(startSeedlingService.conn);
                }
                startSeedlingService.serverMessenger = null;
            }
        } catch (IllegalArgumentException e) {
            LogUtil.e$default(LogUtil.TAG_COMMON, "StartSeedlingService", FileProvider$$ExternalSyntheticOutline0.m("unBindService: IllegalArgumentException error: ", e.getMessage()), null, 8);
        } catch (Exception e2) {
            LogUtil.e$default(LogUtil.TAG_COMMON, "StartSeedlingService", FileProvider$$ExternalSyntheticOutline0.m("unBindService: unexpected error: ", e2.getMessage()), null, 8);
        }
        startSeedlingService.mData.clear();
        startSeedlingService.lastContext = context;
        StartSeedlingService.bindService$default(context, startSeedlingService);
        super.onUserChanged(i, context);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
