package com.oplus.synergynotificationsdk.icdf;

import android.content.Context;
import android.util.Log;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.bean.PeerAgent;
import io.grpc.oaf.ServiceJobProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerProvider extends ServiceJobProvider {
    public static final Companion Companion = new Companion();
    public static final String DEFAULT_SERVICE_IMPL = "com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl";
    public static final String TAG = "IcdfNotificationManagerProvider-SDK";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void getInstance(Context context, BaseJobAgent.RequestAgentCallback requestAgentCallback) {
            ServiceJobProvider.getInstance(context, IcdfNotificationManagerProvider.class.getName(), requestAgentCallback);
        }
    }

    public IcdfNotificationManagerProvider(Context context) {
        super(context, TAG, 104);
    }

    public static final void getInstance(Context context, BaseJobAgent.RequestAgentCallback requestAgentCallback) {
        Companion.getInstance(context, requestAgentCallback);
    }

    @Override // io.grpc.oaf.ServiceJobProvider
    public boolean onConnectionRequest(PeerAgent peerAgent) {
        Log.d(TAG, "onConnectionRequest");
        return true;
    }

    @Override // io.grpc.oaf.ServiceJobProvider
    public String readServiceImpl() {
        Log.d(TAG, "readServiceImpl");
        return DEFAULT_SERVICE_IMPL;
    }
}
