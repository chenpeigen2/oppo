package com.oplus.tingle.ipc.serviceproxy.app;

import android.app.INotificationManager;
import android.app.NotificationManager;
import android.content.Context;
import com.oplus.tingle.ipc.SlaveBinder;
import com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Proxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationManagerProxy extends SystemServiceProxy {
    @Override // com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy
    public final void init(Context context) {
        INotificationManager service = NotificationManager.getService();
        this.mOriginalService = service;
        this.mSlaveBinder = new SlaveBinder(service.asBinder());
        NotificationManagerProxy$$ExternalSyntheticLambda0 notificationManagerProxy$$ExternalSyntheticLambda0 = new NotificationManagerProxy$$ExternalSyntheticLambda0();
        notificationManagerProxy$$ExternalSyntheticLambda0.f$0 = this;
        notificationManagerProxy$$ExternalSyntheticLambda0.f$1 = context;
        VarHandle.storeStoreFence();
        this.mProxy = (INotificationManager) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{INotificationManager.class}, notificationManagerProxy$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.tingle.ipc.serviceproxy.SystemServiceProxy
    public final void resetCacheInternal(Context context, Object obj) {
        int i = mirror.android.app.NotificationManager.$r8$clinit;
        throw null;
    }
}
