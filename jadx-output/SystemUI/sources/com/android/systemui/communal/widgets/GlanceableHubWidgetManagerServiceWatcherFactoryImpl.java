package com.android.systemui.communal.widgets;

import android.content.Context;
import android.os.Handler;
import com.android.server.servicewatcher.ServiceWatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GlanceableHubWidgetManagerServiceWatcherFactoryImpl implements ServiceWatcherFactory {
    private final Context context;
    private final Handler handler;
    private final ServiceWatcher.ServiceSupplier<GlanceableHubWidgetManagerServiceInfo> supplier;

    public GlanceableHubWidgetManagerServiceWatcherFactoryImpl(Context context, Handler handler, ServiceWatcher.ServiceSupplier<GlanceableHubWidgetManagerServiceInfo> serviceSupplier) {
        this.context = context;
        this.handler = handler;
        this.supplier = serviceSupplier;
    }

    @Override // com.android.systemui.communal.widgets.ServiceWatcherFactory
    public ServiceWatcher create(ServiceWatcher.ServiceListener<GlanceableHubWidgetManagerServiceInfo> serviceListener) {
        return ServiceWatcher.create(this.context, this.handler, "GlanceableHubWidgetManagerService", this.supplier, serviceListener);
    }
}
