package com.oplus.epona.ipc.local;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.epona.Epona;
import com.oplus.epona.IRemoteTransfer;
import com.oplus.epona.ITransferCallback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.epona.Route;
import com.oplus.epona.internal.RealCall;
import com.oplus.utils.Logger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class RemoteTransfer extends IRemoteTransfer.Stub {
    private static final String TAG = "Epona->RemoteTransfer";
    private static volatile RemoteTransfer sInstance;

    private RemoteTransfer() {
    }

    public static RemoteTransfer getInstance() {
        if (sInstance == null) {
            synchronized (RemoteTransfer.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new RemoteTransfer();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$asyncCall$0(ITransferCallback iTransferCallback, Response response) {
        try {
            iTransferCallback.onReceive(response);
        } catch (RemoteException e) {
            Logger.e(TAG, "failed to asyncCall and exception is %s", e.toString());
        }
    }

    @Override // com.oplus.epona.IRemoteTransfer
    public void asyncCall(Request request, ITransferCallback iTransferCallback) {
        RealCall realCallNewCall = Epona.newCall(request);
        RemoteTransfer$$ExternalSyntheticLambda0 remoteTransfer$$ExternalSyntheticLambda0 = new RemoteTransfer$$ExternalSyntheticLambda0();
        remoteTransfer$$ExternalSyntheticLambda0.f$0 = iTransferCallback;
        VarHandle.storeStoreFence();
        RealCall.AsyncCall asyncCall = new RealCall.AsyncCall();
        asyncCall.this$0 = realCallNewCall;
        asyncCall.mCallback = remoteTransfer$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        if (realCallNewCall.sExecuted.getAndSet(true)) {
            if (Logger.sDEBUG) {
                Log.w("Epona->RealCall", "asyncExecute has been executed");
            }
            remoteTransfer$$ExternalSyntheticLambda0.onReceive(Response.defaultErrorResponse());
        }
        Route route = realCallNewCall.mRoute;
        synchronized (route) {
            try {
                if (route.mRunningAsyncCalls.size() < 64) {
                    route.mRunningAsyncCalls.add(asyncCall);
                    route.mExecutorService.execute(asyncCall);
                } else {
                    route.mReadyAsyncCalls.add(asyncCall);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.epona.IRemoteTransfer
    public Response call(Request request) {
        return Epona.newCall(request).execute();
    }

    @Override // com.oplus.epona.IRemoteTransfer.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        try {
            return super.onTransact(i, parcel, parcel2, i2);
        } catch (RuntimeException e) {
            Logger.e(TAG, "onTransact Exception: " + e.toString(), new Object[0]);
            throw e;
        }
    }
}
