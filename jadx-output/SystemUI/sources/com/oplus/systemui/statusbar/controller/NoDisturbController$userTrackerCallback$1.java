package com.oplus.systemui.statusbar.controller;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.statusbar.controller.NoDisturbController;
import com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NoDisturbController$userTrackerCallback$1 implements UserTracker.Callback {
    public /* synthetic */ NoDisturbController this$0;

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
        NoDisturbController noDisturbController = this.this$0;
        NoDisturbController.Callback callback = noDisturbController.callback;
        if (callback != null) {
            noDisturbController.updateNoDisturbStatus();
            ((OplusPhoneStatusBarPolicyExImpl.AnonymousClass1) callback).updateSettingblockBannerrIcon(noDisturbController.checkBlockBannerStatus());
        }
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
