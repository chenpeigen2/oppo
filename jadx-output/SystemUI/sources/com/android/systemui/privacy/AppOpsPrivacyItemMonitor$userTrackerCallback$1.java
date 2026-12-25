package com.android.systemui.privacy;

import android.content.Context;
import com.android.systemui.privacy.AppOpsPrivacyItemMonitor;
import com.android.systemui.settings.UserTracker;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppOpsPrivacyItemMonitor$userTrackerCallback$1 implements UserTracker.Callback {
    public /* synthetic */ AppOpsPrivacyItemMonitor this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
        AppOpsPrivacyItemMonitor appOpsPrivacyItemMonitor = this.this$0;
        AppOpsPrivacyItemMonitor.Companion companion = AppOpsPrivacyItemMonitor.Companion;
        appOpsPrivacyItemMonitor.onCurrentProfilesChanged();
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        AppOpsPrivacyItemMonitor appOpsPrivacyItemMonitor = this.this$0;
        AppOpsPrivacyItemMonitor.Companion companion = AppOpsPrivacyItemMonitor.Companion;
        appOpsPrivacyItemMonitor.onCurrentProfilesChanged();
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
