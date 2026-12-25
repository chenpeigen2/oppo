package com.heytap.mcs.extend.hangviews.history;

import android.content.Context;
import android.content.SharedPreferences;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.heytap.mcs.extend.hangviews.util.HangViewsLog;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HangViewsHistoryStore {
    public final Map historyByPackage;
    public final SharedPreferences preferences;
    public final Map showingByGroupKey = new LinkedHashMap();

    public HangViewsHistoryStore(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.historyByPackage = linkedHashMap;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(HangViewsConstants.PREF_HISTORY, 0);
        this.preferences = sharedPreferences;
        linkedHashMap.clear();
        String string = sharedPreferences.getString(HangViewsConstants.PREF_KEY_RECORDS, "");
        if (string != null && !string.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("packageName", "");
                        if (!strOptString.isEmpty()) {
                            GroupNotificationHistoryInfo groupNotificationHistoryInfo = new GroupNotificationHistoryInfo();
                            groupNotificationHistoryInfo.latestShowTime = jSONObjectOptJSONObject.optLong("showTime", 0L);
                            int iOptInt = jSONObjectOptJSONObject.optInt("count", 0);
                            groupNotificationHistoryInfo.showCount = iOptInt;
                            if (groupNotificationHistoryInfo.latestShowTime != 0 && iOptInt > 0) {
                                this.historyByPackage.put(strOptString, groupNotificationHistoryInfo);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                HangViewsLog.e("load history failed", e);
            }
        }
        pruneHistory(System.currentTimeMillis());
    }

    public static boolean isSameNaturalDay(long j, long j2) {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance(TimeZone.getDefault());
        calendar2.setTimeInMillis(j2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public final synchronized GroupNotificationHangViewsShowInfo findByGroup(String str) {
        if (str == null) {
            return null;
        }
        return (GroupNotificationHangViewsShowInfo) this.showingByGroupKey.get(str);
    }

    public final void pruneHistory(long j) {
        Iterator it = this.historyByPackage.entrySet().iterator();
        while (it.hasNext()) {
            GroupNotificationHistoryInfo groupNotificationHistoryInfo = (GroupNotificationHistoryInfo) ((Map.Entry) it.next()).getValue();
            if (groupNotificationHistoryInfo != null) {
                long j2 = groupNotificationHistoryInfo.latestShowTime;
                if (j2 == 0 || !isSameNaturalDay(j2, j)) {
                }
            }
            it.remove();
        }
    }

    public final void recordShow(long j, String str) throws JSONException {
        if (str == null) {
            return;
        }
        GroupNotificationHistoryInfo groupNotificationHistoryInfo = (GroupNotificationHistoryInfo) this.historyByPackage.get(str);
        if (groupNotificationHistoryInfo == null) {
            groupNotificationHistoryInfo = new GroupNotificationHistoryInfo();
            this.historyByPackage.put(str, groupNotificationHistoryInfo);
        }
        long j2 = groupNotificationHistoryInfo.latestShowTime;
        if (j2 == 0 || !isSameNaturalDay(j2, j)) {
            groupNotificationHistoryInfo.latestShowTime = j;
            groupNotificationHistoryInfo.showCount = 1;
        } else {
            groupNotificationHistoryInfo.latestShowTime = j;
            groupNotificationHistoryInfo.showCount++;
        }
        pruneHistory(j);
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry entry : this.historyByPackage.entrySet()) {
                GroupNotificationHistoryInfo groupNotificationHistoryInfo2 = (GroupNotificationHistoryInfo) entry.getValue();
                if (groupNotificationHistoryInfo2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("packageName", entry.getKey() == null ? "" : entry.getKey());
                    jSONObject.put("showTime", groupNotificationHistoryInfo2.latestShowTime);
                    jSONObject.put("count", groupNotificationHistoryInfo2.showCount);
                    jSONArray.put(jSONObject);
                }
            }
            this.preferences.edit().putString(HangViewsConstants.PREF_KEY_RECORDS, jSONArray.toString()).apply();
        } catch (Exception e) {
            HangViewsLog.e("persist history failed", e);
        }
    }
}
