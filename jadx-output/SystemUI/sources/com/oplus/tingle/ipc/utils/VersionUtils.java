package com.oplus.tingle.ipc.utils;

import android.util.Log;
import com.oplus.os.OplusBuild;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class VersionUtils {
    public static synchronized boolean isOsVersion11_3() {
        try {
        } catch (Throwable th) {
            String str = "Get OsVersion Exception : " + th.toString();
            if (Logger.sDEBUG) {
                Log.d("Tingle->".concat("VersionUtils"), str);
            }
            return false;
        }
        return OplusBuild.getOplusOSVERSION() >= 22;
    }
}
