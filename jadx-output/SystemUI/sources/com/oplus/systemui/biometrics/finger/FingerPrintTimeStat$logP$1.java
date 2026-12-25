package com.oplus.systemui.biometrics.finger;

import android.os.SystemProperties;
import android.util.Log;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FingerPrintTimeStat$logP$1 implements Runnable {
    public /* synthetic */ String $info;
    public /* synthetic */ int $reportType;
    public /* synthetic */ FingerPrintTimeStat this$0;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if ((this.$reportType == 2 && SystemProperties.getBoolean("persist.sys.janktracker.enable", false)) || (this.$reportType == 1 && SystemProperties.getBoolean("persist.sys.strictmode.LocalPerfMonitor", false))) {
            try {
                Class.forName("android.util.Log").getDeclaredMethod(HangViewsConstants.JSON_ITEM_PACKAGE, String.class, String.class).invoke(null, "Quality", this.$info);
            } catch (Exception e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "FingerPrintTimeStat-->".concat("logP Exception :" + e));
                }
            }
        }
    }
}
