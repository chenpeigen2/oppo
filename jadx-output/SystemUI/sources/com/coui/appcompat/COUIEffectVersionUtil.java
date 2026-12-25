package com.coui.appcompat;

import android.util.Log;
import com.oplus.os.OplusBuild;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUIEffectVersionUtil {
    public static final COUIEffectVersionUtil INSTANCE = new COUIEffectVersionUtil();
    public static int OSVersionCode = -1;
    private static final String TAG = "COUIEffectVersionUtil";

    public static final boolean checkOPlusViewSubSDK(int i, int i2) {
        int oSVersionCode = getOSVersionCode();
        if (oSVersionCode <= i) {
            return oSVersionCode == i && INSTANCE.getSDKSubVersion() >= i2;
        }
        return true;
    }

    public static final int getOSVersionCode() {
        int i;
        int i2 = OSVersionCode;
        if (i2 != -1) {
            return i2;
        }
        try {
            i = OplusBuild.VERSION.SDK_VERSION;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message != null) {
                Log.e(TAG, "getOSVersionCode error: ".concat(message));
            }
            i = 0;
        }
        OSVersionCode = i;
        return i;
    }

    public static final boolean isMaterialVersion() {
        return checkOPlusViewSubSDK(40, 2);
    }

    public final int getSDKSubVersion() {
        try {
            return OplusBuild.VERSION.SDK_SUB_VERSION;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                return 0;
            }
            Log.e(TAG, "getSDKSubVersion error: ".concat(message));
            return 0;
        }
    }
}
