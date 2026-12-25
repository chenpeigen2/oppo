package com.oplus.epona.interceptor;

import com.oplus.epona.Epona;
import com.oplus.epona.Interceptor;
import com.oplus.epona.Request;
import com.oplus.epona.internal.RealInterceptorChain;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CallProviderInterceptor implements Interceptor {
    @Override // com.oplus.epona.Interceptor
    public final void intercept(RealInterceptorChain realInterceptorChain) {
        Request request = realInterceptorChain.mRequest;
        String componentName = request.getComponentName();
        request.getCallerPackageName();
        Epona.findProviderComponent(componentName);
        realInterceptorChain.proceed();
    }
}
