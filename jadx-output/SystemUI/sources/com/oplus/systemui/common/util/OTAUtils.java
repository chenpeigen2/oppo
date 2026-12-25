package com.oplus.systemui.common.util;

import android.content.Context;
import android.content.pm.OplusPackageManager;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.ota.OplusSystemUpdateInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OTAUtils {
    public static final OTAUtils INSTANCE = new OTAUtils();
    private static final String TAG = "OTAUtils";

    public static final boolean isOTAUpgrade(Context context) {
        try {
            OplusSystemUpdateInfo systemUpdateInfo = OplusPackageManager.getOplusPackageManager(context).getSystemUpdateInfo();
            if (systemUpdateInfo.getUpdateType() != 1 && systemUpdateInfo.getUpdateType() != 3) {
                return false;
            }
            return systemUpdateInfo.isUpdateSucc();
        } catch (RemoteException e) {
            Log.e(TAG, "isOTAUpgrade RemoteException: " + e.getMessage());
            return false;
        } catch (SecurityException e2) {
            Log.e(TAG, "isOTAUpgrade SecurityException: " + e2.getMessage());
            return false;
        }
    }
}
