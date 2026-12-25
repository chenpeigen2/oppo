package com.coui.appcompat.animation.util;

import android.util.Log;
import com.oplus.os.OplusBuild;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIAnimationVersionUtil {
    public static final COUIAnimationVersionUtil INSTANCE = new COUIAnimationVersionUtil();
    public static int OSVersionCode = -1;
    private static final String TAG = "COUIAnimationVersionUtil";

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

    public static final int getSDKSubVersion() {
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
