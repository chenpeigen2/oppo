package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.settings.UserTracker;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1 implements UserTracker.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ UserVisibleAppsRepository this$0;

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
        ChannelExt channelExt = ChannelExt.INSTANCE;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        UserVisibleAppsRepository userVisibleAppsRepository = this.this$0;
        channelExt.trySendWithFailureLogging(producerScope, userVisibleAppsRepository.launcherApps.getActivityList(null, userVisibleAppsRepository.userTracker.getUserHandle()), UserVisibleAppsRepository.TAG, UserVisibleAppsRepository.ON_USER_CHANGED);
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
