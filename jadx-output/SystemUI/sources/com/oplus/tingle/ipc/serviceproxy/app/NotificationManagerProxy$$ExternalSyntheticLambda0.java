package com.oplus.tingle.ipc.serviceproxy.app;

import android.app.INotificationManager;
import android.content.Context;
import android.text.TextUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationManagerProxy$$ExternalSyntheticLambda0 implements InvocationHandler {
    public /* synthetic */ NotificationManagerProxy f$0;
    public /* synthetic */ Context f$1;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        NotificationManagerProxy notificationManagerProxy = this.f$0;
        Context context = this.f$1;
        boolean zEquals = TextUtils.equals((CharSequence) notificationManagerProxy.mLocalKey.get(), Thread.currentThread().getName());
        Object obj2 = notificationManagerProxy.mOriginalService;
        if (!zEquals) {
            return method.invoke(obj2, objArr);
        }
        notificationManagerProxy.resetServiceCache(context, obj2);
        notificationManagerProxy.mLocalKey.remove();
        return method.invoke(INotificationManager.Stub.asInterface(notificationManagerProxy.mSlaveBinder), objArr);
    }
}
