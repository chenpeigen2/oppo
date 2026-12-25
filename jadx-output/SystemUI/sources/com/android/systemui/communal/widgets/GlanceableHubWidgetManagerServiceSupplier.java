package com.android.systemui.communal.widgets;

import android.content.Context;
import com.android.server.servicewatcher.ServiceWatcher;
import com.android.systemui.settings.UserTracker;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubWidgetManagerServiceSupplier implements ServiceWatcher.ServiceSupplier, UserTracker.Callback {
    private final Executor bgExecutor;
    private final Context context;
    private ServiceWatcher.ServiceChangedListener listener;
    public boolean userAboutToSwitch;
    private final UserTracker userTracker;

    public GlanceableHubWidgetManagerServiceSupplier(Context context, Executor executor, UserTracker userTracker) {
        this.context = context;
        this.bgExecutor = executor;
        this.userTracker = userTracker;
    }

    public void alertUnstableService(String str) {
    }

    public GlanceableHubWidgetManagerServiceInfo getServiceInfo() {
        return new GlanceableHubWidgetManagerServiceInfo(this.context, this.userTracker.getUserHandle());
    }

    public final boolean hasMatchingService() {
        return !this.userAboutToSwitch && this.userTracker.getUserInfo().isMain();
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onBeforeUserSwitching(int i) {
        this.userAboutToSwitch = true;
        ServiceWatcher.ServiceChangedListener serviceChangedListener = this.listener;
        if (serviceChangedListener != null) {
            serviceChangedListener.onServiceChanged();
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public void onUserChanged(int i, Context context) {
        this.userAboutToSwitch = false;
        ServiceWatcher.ServiceChangedListener serviceChangedListener = this.listener;
        if (serviceChangedListener != null) {
            serviceChangedListener.onServiceChanged();
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    public void register(ServiceWatcher.ServiceChangedListener serviceChangedListener) {
        this.listener = serviceChangedListener;
        this.userTracker.addCallback(this, this.bgExecutor);
    }

    public final void unregister() {
        this.listener = null;
        this.userTracker.removeCallback(this);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }
}
