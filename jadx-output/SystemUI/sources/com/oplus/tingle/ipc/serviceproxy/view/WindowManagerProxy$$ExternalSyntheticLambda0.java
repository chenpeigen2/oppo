package com.oplus.tingle.ipc.serviceproxy.view;

import android.view.IWindowSession;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowManagerProxy$$ExternalSyntheticLambda0 implements InvocationHandler {
    public /* synthetic */ WindowManagerProxy f$0;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return method.invoke(IWindowSession.Stub.asInterface(this.f$0.mSlaveBinder), objArr);
    }
}
