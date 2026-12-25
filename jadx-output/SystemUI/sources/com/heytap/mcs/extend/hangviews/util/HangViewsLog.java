package com.heytap.mcs.extend.hangviews.util;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.heytap.mcs.extend.hangviews.GroupNotificationApi;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HangViewsLog {
    public static volatile GroupNotificationApi.CallBack logCallBack;

    public static void d(String str) {
        if (logCallBack != null) {
            logCallBack.onMcsLog(3, HangViewsConstants.LOG_TAG, str);
        }
    }

    public static void e(String str, Throwable th) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, OplusKeyguardSimInputViewController.LINE_BREAKS);
        sbM16m.append(Log.getStackTraceString(th));
        String string = sbM16m.toString();
        if (logCallBack != null) {
            logCallBack.onMcsLog(6, HangViewsConstants.LOG_TAG, string);
        } else {
            Log.e(HangViewsConstants.LOG_TAG, string);
        }
    }

    public static void w(String str) {
        if (logCallBack != null) {
            logCallBack.onMcsLog(5, HangViewsConstants.LOG_TAG, str);
        }
    }
}
