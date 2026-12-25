package com.oplus.compatui;

import android.content.Context;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Slog;
import com.oplus.compactwindow.OplusCompactWindowInfo;
import com.oplus.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusCompatDcsUtils {
    private static final String COMPATIBLE_MODE_APPID = "20126";
    private static final String COMPATIBLE_MODE_CATEGORY = "compat_mode_setting";
    public static final String COMPATIBLE_MODE_DIALOG_CONFIRM_RESULT_CANCEL = "0";
    public static final String COMPATIBLE_MODE_DIALOG_CONFIRM_RESULT_CHECKED_AND_CANCEL = "2";
    public static final String COMPATIBLE_MODE_DIALOG_CONFIRM_RESULT_CHECKED_AND_RESTART = "3";
    public static final String COMPATIBLE_MODE_DIALOG_CONFIRM_RESULT_NO_DIALOG_AND_RESTART = "4";
    public static final String COMPATIBLE_MODE_DIALOG_CONFIRM_RESULT_RESTART = "1";
    public static final String COMPATIBLE_MODE_FULL_CONFIRM_RESTORE = "0";
    public static final String COMPATIBLE_MODE_FULL_CONFIRM_SETTINGS = "1";
    private static final String COMPATIBLE_MODE_FULL_WINDOW_CONFIRM = "compat_mode_full_window_confirm";
    private static final String COMPATIBLE_MODE_OPERATE = "compat_mode_operate";
    private static final String COMPATIBLE_MODE_OPERATE_DCS = "operate";
    public static final String COMPATIBLE_MODE_OPERATE_FULL = "3";
    public static final String COMPATIBLE_MODE_OPERATE_LEFT = "1";
    public static final String COMPATIBLE_MODE_OPERATE_RIGHT = "2";
    private static final String COMPATIBLE_MODE_PACKAGE_NAME_DCS = "pkg";
    private static final String COMPATIBLE_MODE_RESTART_CONFIRM_DCS = "restart_confirm";
    public static final boolean DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String TAG = "OplusCompatDcsUtils";

    private static void logD(String str) {
        if (DEBUG_PANIC) {
            Slog.d(TAG, str);
        }
    }

    public static void reportCompatibleDcs(Context context, OplusCompactWindowInfo oplusCompactWindowInfo, String str) {
        String str2;
        HashMap map = new HashMap();
        if (oplusCompactWindowInfo != null) {
            str2 = oplusCompactWindowInfo.compactPkg;
            map.put("pkg", str2);
        } else {
            str2 = "";
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(COMPATIBLE_MODE_OPERATE_DCS, str);
        try {
            OplusTrackProxyUtil.onCommonWindowManager(context, COMPATIBLE_MODE_APPID, COMPATIBLE_MODE_CATEGORY, COMPATIBLE_MODE_OPERATE, map);
            logD("reportCompatibleDcs pkg:" + str2 + ",operate:" + str);
        } catch (NoSuchMethodError unused) {
            Slog.e(TAG, "OplusTrack no method onCommon!!");
        }
    }

    public static void reportCompatibleDcs(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            OplusTrackProxyUtil.onCommonWindowManager(context, COMPATIBLE_MODE_APPID, COMPATIBLE_MODE_CATEGORY, COMPATIBLE_MODE_FULL_WINDOW_CONFIRM, OplusCompatDcsUtils$$ExternalSyntheticOutline0.m("pkg", str, COMPATIBLE_MODE_RESTART_CONFIRM_DCS, str2));
            logD("reportCompatibleDcs pkg:" + str + ",restart_confirm:" + str2);
        } catch (NoSuchMethodError unused) {
            Slog.e(TAG, "OplusTrack no method onCommon!!");
        }
    }
}
