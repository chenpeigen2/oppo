package com.oplus.epona.interceptor;

import android.os.RemoteException;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Epona;
import com.oplus.epona.IRemoteTransfer;
import com.oplus.epona.ITransferCallback;
import com.oplus.epona.Interceptor;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.epona.internal.RealInterceptorChain;
import com.oplus.epona.ipc.local.DefaultTransferController;
import com.oplus.utils.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class IPCInterceptor implements Interceptor {
    @Override // com.oplus.epona.Interceptor
    public final void intercept(RealInterceptorChain realInterceptorChain) {
        Request request = realInterceptorChain.mRequest;
        IRemoteTransfer iRemoteTransferAsInterface = IRemoteTransfer.Stub.asInterface(((DefaultTransferController) Epona.getTransferController()).fetch(request.getComponentName()));
        if (iRemoteTransferAsInterface == null) {
            realInterceptorChain.proceed();
            return;
        }
        final Call$Callback call$Callback = realInterceptorChain.mCallback;
        try {
            if (realInterceptorChain.mIsAsync) {
                iRemoteTransferAsInterface.asyncCall(request, new ITransferCallback.Stub() { // from class: com.oplus.epona.interceptor.IPCInterceptor.1
                    @Override // com.oplus.epona.ITransferCallback
                    public void onReceive(Response response) {
                        call$Callback.onReceive(response);
                    }
                });
            } else {
                call$Callback.onReceive(iRemoteTransferAsInterface.call(request));
            }
        } catch (RemoteException e) {
            Logger.e("Epona->IPCInterceptor", "fail to call %s#%s and exception is %s", request.getComponentName(), request.getActionName(), e.toString());
            call$Callback.onReceive(Response.defaultErrorResponse());
        }
    }
}
