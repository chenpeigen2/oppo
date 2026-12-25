package com.oplusos.systemui.notification.logger;

import android.os.Handler;
import android.os.Looper;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.Dependency;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusNotificationLogger {
    public static final Handler LOG_HANDLER = new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER));

    static {
        GaussMotionRecord.getsInstance();
    }

    public static void logAodMediaPanel(String str, String str2) {
        LogUtil.i("Media", str, "AOD_MEDIA_PANEL-->".concat(str2));
    }

    public static void logAodMediaPanelNormal(String str, String str2) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d("Media", str, "AOD_MEDIA_PANEL-->".concat(str2));
        }
    }

    public static void logCoverMediaPanel(String str, String str2) {
        LogUtil.i(LogUtil.TAG_NOTIFICATION, str, "COVER_MEDIA_PANEL-->".concat(str2));
    }

    public static void logDevicePanel(String str, String str2) {
        LogUtil.i(LogUtil.TAG_QS, str, "DEVICE_PANEL-->".concat(str2));
    }

    public static void logFullScreenBannerNotShow(String str) {
        LogUtil.i(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->log: ".concat(str));
    }

    public static void logMediaPanel(String str, String str2) {
        LogUtil.i("Media", str, "MEDIA_PANEL-->".concat(str2));
    }

    public static void logMediaPanelDebug(String str, Callable callable) {
        if (LogUtil.getNormalDebug()) {
            try {
                LogUtil.d("Media", str, "MEDIA_PANEL-->" + ((String) callable.call()));
            } catch (Exception e) {
                LogUtil.e("Media", str, e.getMessage());
            }
        }
    }

    public static void logMediaPanelNotShow(String str, String str2) {
        LogUtil.i(LogUtil.TAG_NOTIFICATION, str, "MEDIA_PANEL_TAG-->Media Panel invisible !! reason = ".concat(str2));
    }

    public static void logMediaSeedling(String str, String str2) {
        LogUtil.i("Media", str, "MEDIA_SEEDLING-->".concat(str2));
    }

    public static void logMediaSeedlingDebug(String str, Callable callable) {
        if (LogUtil.getNormalDebug()) {
            try {
                LogUtil.d("Media", str, "MEDIA_SEEDLING-->" + ((String) callable.call()));
            } catch (Exception e) {
                LogUtil.e("Media", str, e.getMessage());
            }
        }
    }

    public static void logNotificationClick(String str) {
        LogUtil.i(LogUtil.TAG_NOTIFICATION, "OplusNotificationLogger", "NOTIFICATION_CLICK-->".concat(str));
    }

    public static void logNotificationClickEffect(String str, String str2) {
        LogUtil.i(LogUtil.TAG_NOTIFICATION, str, "NOTIFICATION_CLICK_EFFECT-->".concat(str2));
    }

    public static void logNotificationZOOM(String str, String str2) {
        LogUtil.i(LogUtil.TAG_NOTIFICATION, str, "NOTIFICATION_ZOOM-->".concat(str2));
    }

    public static void logRegionBlur(boolean z, String str, String str2, String str3) {
        if (z && LogUtil.getNormalDebug()) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("REGION_LOG_TAG--> entry : ", str, " --> ", str2, " , mas --> ");
            sbM.append(str3);
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "OplusNotificationLogger", sbM.toString());
        }
    }

    public static void logToastState(String str, String str2, String str3, boolean z) {
        LogUtil.i(LogUtil.TAG_NOTIFICATION, "OplusNotificationLogger", FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("TOAST-->", z ? "showToast" : "hideToast", " , pkg = ", str2, ", uid = "), str, " , token = ", str3, " , content = no_need_print"));
    }
}
