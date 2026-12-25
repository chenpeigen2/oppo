package com.oplus.systemui.statusbar.util;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class MCSUtil {
    public static String getMcsCustomProperty(PackageManager packageManager, StatusBarNotification statusBarNotification, String str, String str2) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        if (statusBarNotification == null || packageManager == null) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "MCSUtil", "[getMcsCustomProperty]: sbn or pm is null, key:".concat(str2));
            return null;
        }
        try {
            if (isMCSPkg(statusBarNotification.getPackageName(), statusBarNotification.getOpPkg())) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo("com.android.systemui", 128);
                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                    boolean z = bundle.getBoolean(str, false);
                    Bundle bundle2 = statusBarNotification.getNotification().extras;
                    if (z && bundle2 != null && bundle2.containsKey(str2)) {
                        String string = bundle2.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            LogUtil.d(LogUtil.TAG_NOTIFICATION, "MCSUtil", "[getMcsCustomProperty]: customAppName: " + string + "_key:" + str2);
                            return string;
                        }
                    }
                }
                LogUtil.e(LogUtil.TAG_NOTIFICATION, "MCSUtil", "[getMcsCustomProperty]: appInfo is null or appInfo.metaData is null, key:".concat(str2));
                return null;
            }
            return null;
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "MCSUtil", "[getMcsCustomProperty]: " + e.getMessage() + "_key:" + str2);
            return null;
        }
    }

    public static boolean isMCSPkg(String str, String str2) {
        return "android".equals(str2) && !"android".equals(str);
    }

    public static void sendNotificationExposeDataMsc(Context context, List list) throws JSONException {
        Uri uri = Uri.parse("content://com.heytap.mcs.provider/track_event");
        ContentValues contentValues = new ContentValues();
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "MCSUtil", e.toString());
        }
        contentValues.put("notification_expose", jSONArray.toString());
        Uri uriInsert = context.getContentResolver().insert(uri, contentValues);
        if (uriInsert == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "MCSUtil", "Failed to insert: " + jSONArray.toString());
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "MCSUtil", "Insert successful! New record ID is:" + uriInsert.getLastPathSegment() + " info:" + jSONArray.toString());
        }
    }

    public static boolean isMCSPkg(StatusBarNotification statusBarNotification) {
        return isMCSPkg(statusBarNotification.getPackageName(), statusBarNotification.getOpPkg());
    }
}
