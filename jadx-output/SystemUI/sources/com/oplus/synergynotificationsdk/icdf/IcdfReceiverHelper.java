package com.oplus.synergynotificationsdk.icdf;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.heytap.accessory.platform.RegisterUponInstallReceiver;
import com.heytap.accessory.platform.ServiceConnectionIndicationReceiver;
import com.heytap.accessory.stream.StreamConnReceiver;
import com.oplus.synergynotificationsdk.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class IcdfReceiverHelper {
    private static final String ACTION_REGISTER_AGENT = "com.heytap.accessory.action.REGISTER_AGENT";
    private static final String ACTION_SERVICE_CONNECTION_REQUESTED = "com.heytap.accessory.action.SERVICE_CONNECTION_REQUESTED";
    private static final String ACTION_STREAM_CONNECTION = "com.heytap.accessory.streamconnection";
    public static final IcdfReceiverHelper INSTANCE = new IcdfReceiverHelper();
    private static final String PERMISSION = "com.heytap.accessory.permission.NOTIFICATION";
    private static final String TAG = "IcdfReceiverHelper";

    public final void registerReceivers(Context context) {
        LogUtil.i(TAG, "registerReceivers");
        Handler handler = new Handler(Looper.getMainLooper());
        context.registerReceiver(new ServiceConnectionIndicationReceiver(), new IntentFilter("com.heytap.accessory.action.SERVICE_CONNECTION_REQUESTED"), PERMISSION, handler, 2);
        context.registerReceiver(new RegisterUponInstallReceiver(), new IntentFilter("com.heytap.accessory.action.REGISTER_AGENT"), PERMISSION, handler, 2);
        context.registerReceiver(new StreamConnReceiver(), new IntentFilter("com.heytap.accessory.streamconnection"), PERMISSION, handler, 2);
    }
}
