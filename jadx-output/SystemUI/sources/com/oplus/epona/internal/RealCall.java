package com.oplus.epona.internal;

import android.util.Log;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Epona;
import com.oplus.epona.Interceptor;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.epona.ResponseCode;
import com.oplus.epona.Route;
import com.oplus.epona.interceptor.CallComponentInterceptor;
import com.oplus.epona.interceptor.CallProviderInterceptor;
import com.oplus.epona.interceptor.LaunchComponentInterceptor;
import com.oplus.epona.ipc.local.RemoteTransfer$$ExternalSyntheticLambda0;
import com.oplus.utils.Logger;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RealCall {
    public Request mRequest;
    public Route mRoute;
    public AtomicBoolean sExecuted;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AsyncCall implements Runnable {
        public RemoteTransfer$$ExternalSyntheticLambda0 mCallback;
        public /* synthetic */ RealCall this$0;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    this.this$0.proceedChain(this.mCallback, true);
                    this.this$0.mRoute.finished(this, true);
                } catch (Exception e) {
                    Logger.e("Epona->RealCall", "AsyncCall run failed and exception is %s", e.toString());
                    this.mCallback.onReceive(Response.defaultErrorResponse());
                    this.this$0.mRoute.finished(this, false);
                }
            } catch (Throwable th) {
                this.this$0.mRoute.finished(this, false);
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SyncCallback implements Call$Callback {
        public Response mResponse;

        public Response getResponse() {
            return this.mResponse;
        }

        @Override // com.oplus.epona.Call$Callback
        public final void onReceive(Response response) {
            this.mResponse = response;
        }
    }

    public final Response execute() {
        Route route = this.mRoute;
        if (this.sExecuted.getAndSet(true)) {
            if (Logger.sDEBUG) {
                Log.w("Epona->RealCall", "execute has been executed");
            }
            return Response.defaultErrorResponse();
        }
        try {
            try {
                route.getClass();
                SyncCallback syncCallback = new SyncCallback();
                syncCallback.mResponse = null;
                proceedChain(syncCallback, false);
                return syncCallback.getResponse();
            } catch (Exception e) {
                Logger.e("Epona->RealCall", "call has exception:" + e.toString() + ", message:" + e.getMessage(), new Object[0]);
                Response response = new Response(ResponseCode.FAILED.getCode(), e.getMessage());
                route.getClass();
                return response;
            }
        } catch (Throwable th) {
            route.getClass();
            throw th;
        }
    }

    public final void proceedChain(Call$Callback call$Callback, boolean z) {
        ArrayList arrayList = new ArrayList(Epona.getInterceptors());
        arrayList.add(new CallComponentInterceptor());
        arrayList.add(new CallProviderInterceptor());
        arrayList.add(new LaunchComponentInterceptor());
        arrayList.add(Epona.getIPCInterceptor());
        Request request = this.mRequest;
        if (arrayList.size() > 0) {
            ((Interceptor) arrayList.get(0)).intercept(new RealInterceptorChain(arrayList, 1, request, call$Callback, z));
            return;
        }
        call$Callback.onReceive(new Response(ResponseCode.FAILED.getCode(), request.getComponentName() + "#" + request.getActionName() + " cannot be proceeded"));
    }
}
