package com.oplus.synergynotificationsdk.icdf;

import android.content.Context;
import com.oplus.providers.AppSettings;
import com.oplus.synergynotificationsdk.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationController {
    public static final IcdfNotificationController INSTANCE = new IcdfNotificationController();
    public static final String SMART_CONNECTION_NOTIFICATION_SYNC = "smart_connection_notification_sync";
    public static final String SMART_CONNECTION_NOTIFICATION_SYNC_PAD = "smart_connection_notification_sync_pad";
    private static final String TAG = "IcdfNotificationController";

    public static int getAppSettingsState(Context context, String str) {
        if (context != null) {
            int i = AppSettings.Secure.getInt(context.getContentResolver(), str, -1);
            LogUtil.d(TAG, "getSettingsState, gettingKey" + str + " , value = " + i);
            if (i == 0 || i == 1) {
                return i;
            }
        }
        return -1;
    }
}
