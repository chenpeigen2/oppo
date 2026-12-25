package com.oplus.systemui.recents;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SecondaryHomeServiceExImpl$userChangedCallback$1 implements UserTracker.Callback {
    public /* synthetic */ SecondaryHomeServiceExImpl this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanged(int i, Context context) {
        super.onUserChanged(i, context);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanging(int i, Context context, Runnable runnable) {
        SecondaryHomeServiceExImpl secondaryHomeServiceExImpl = this.this$0;
        secondaryHomeServiceExImpl.connectionBackoffAttempts = 0;
        secondaryHomeServiceExImpl.latchForOnUserChanging = runnable;
        secondaryHomeServiceExImpl.internalConnectToCurrentUser$1("User changed");
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }
}
