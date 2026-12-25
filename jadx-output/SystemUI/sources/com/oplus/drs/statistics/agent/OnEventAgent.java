package com.oplus.drs.statistics.agent;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.statistics.data.AppLogBean;
import com.oplus.drs.statistics.data.DynamicEventBean;
import com.oplus.drs.statistics.data.StaticEventBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.drs.statistics.storage.PreferenceHandler;
import com.oplus.drs.statistics.util.LogUtil;
import com.oplus.drs.statistics.util.TimeInfoUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OnEventAgent {
    public static JSONObject getDynamicEventObject(int i, String str, Map<String, String> map, Map<String, String> map2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statID", i);
            jSONObject.put("clientTime", str);
            if (map != null && map.size() != 0) {
                try {
                    for (String str2 : map.keySet()) {
                        jSONObject.put(str2, map.get(str2));
                    }
                } catch (Exception e) {
                    LogUtil.e("OnEventAgent", e.toString());
                }
            }
            getKVEventInfo(jSONObject, map2);
        } catch (Exception e2) {
            LogUtil.e("OnEventAgent", e2.toString());
        }
        return jSONObject;
    }

    public static JSONObject getEventObject(String str, String str2, int i, String str3, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("eventID", str);
            jSONObject.put("eventCount", i);
            jSONObject.put("eventTime", str3);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("eventTag", str2);
            }
            if (j != 0) {
                jSONObject.put("duration", j);
            }
            return jSONObject;
        } catch (Exception e) {
            LogUtil.e("OnEventAgent", e.toString());
            return jSONObject;
        }
    }

    public static void getKVEventInfo(JSONObject jSONObject, Map map) throws JSONException {
        if (map == null || map.size() == 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            for (String str : map.keySet()) {
                jSONObject2.put(str, map.get(str));
            }
            String strReplaceAll = jSONObject2.toString().replaceAll("\"", "");
            jSONObject.put("eventInfo", strReplaceAll.substring(1, strReplaceAll.length() - 1));
        } catch (Exception e) {
            LogUtil.e("OnEventAgent", e.toString());
        }
    }

    public static JSONObject getKVEventObject(String str, Map<String, String> map, String str2, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("eventID", str);
            jSONObject.put("eventTime", str2);
            if (j > 0) {
                jSONObject.put("duration", j);
            }
            if (map != null && map.size() > 0) {
                for (String str3 : map.keySet()) {
                    jSONObject.put(str3, map.get(str3));
                }
            }
            return jSONObject;
        } catch (Exception e) {
            LogUtil.e("OnEventAgent", e.toString());
            return jSONObject;
        }
    }

    public static JSONObject getStaticLogObject(int i, String str, String str2, String str3, String str4, Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statID", i);
            jSONObject.put("clientTime", str);
            jSONObject.put("setID", str2);
            jSONObject.put("setValue", str3);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("remark", str4);
            }
            getKVEventInfo(jSONObject, map);
            return jSONObject;
        } catch (Exception e) {
            LogUtil.e("OnEventAgent", e.toString());
            return jSONObject;
        }
    }

    public static void onDynamicEvent(Context context, String str, int i, int i2, Map<String, String> map, Map<String, String> map2) {
        recordDynamicEvent(context, str, i, i2, TimeInfoUtil.getFormatTime(), map, map2);
    }

    public static void onEvent(Context context, String str, String str2, String str3, int i, long j) {
        recordEvent(context, str, str2, str3, i, TimeInfoUtil.getFormatTime(), j);
    }

    public static void onEventEnd(Context context, String str, String str2, String str3) {
        recordEventEnd(context, str, str2, str3, TimeInfoUtil.getCurrentTime());
    }

    public static void onEventStart(Context context, String str, String str2, String str3) {
        PreferenceHandler.setEventStart(TimeInfoUtil.getCurrentTime(), str, str2, str3);
    }

    public static void onKVEvent(Context context, String str, String str2, Map<String, String> map, long j) {
        recordKVEvent(context, str, str2, map, TimeInfoUtil.getFormatTime(), j);
    }

    public static void onKVEventEnd(Context context, String str, String str2, String str3) {
        recordKVEventEnd(context, str, str2, str3, TimeInfoUtil.getCurrentTime());
    }

    public static void onKVEventStart(Context context, String str, String str2, Map<String, String> map, String str3) {
        long currentTime = TimeInfoUtil.getCurrentTime();
        PreferenceHandler.setKVEventStart(str, str2, getKVEventObject(str2, map, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(currentTime)), currentTime).toString(), str3);
    }

    public static void onStaticEvent(Context context, String str, int i, int i2, String str2, String str3, String str4, Map<String, String> map) {
        recordStaticLog(context, str, i, i2, TimeInfoUtil.getFormatTime(), str2, str3, str4, map);
    }

    public static void recordAppLog(Context context, String str, String str2, JSONObject jSONObject) {
        SimplerRouter.getInstance().addTrackEvent(context, str, new AppLogBean(context, str2, jSONObject.toString()));
    }

    public static void recordDynamicEvent(Context context, String str, int i, int i2, String str2, Map<String, String> map, Map<String, String> map2) {
        SimplerRouter.getInstance().addTrackEvent(context, str, new DynamicEventBean(context, i, getDynamicEventObject(i2, str2, map, map2).toString()));
    }

    public static void recordEvent(Context context, String str, String str2, String str3, int i, String str4, long j) {
        recordAppLog(context, str, "event", getEventObject(str2, str3, i, str4, j));
    }

    public static void recordEventEnd(Context context, String str, String str2, String str3, long j) {
        try {
            long j2 = PreferenceHandler.sMemoryPref.getLong("event.start" + str2 + "_" + str3 + "_" + str, 0L);
            String str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j2));
            long j3 = j - j2;
            if (j3 <= 604800000 && j3 >= 0) {
                recordAppLog(context, str, "event", getEventObject(str2, str3, 1, str4, j3));
                PreferenceHandler.setEventStart(0L, str, str2, str3);
                return;
            }
            PreferenceHandler.setEventStart(0L, str, str2, str3);
        } catch (Exception e) {
            LogUtil.e("OnEventAgent", e.toString());
        }
    }

    public static void recordKVEvent(Context context, String str, String str2, Map<String, String> map, String str3, long j) {
        recordAppLog(context, str, "ekv", getKVEventObject(str2, map, str3, j));
    }

    public static void recordKVEventEnd(Context context, String str, String str2, String str3, long j) throws JSONException {
        try {
            String string = PreferenceHandler.sMemoryPref.getString("kv.start" + str2 + "_" + str3 + "_" + str, "");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            long j2 = j - jSONObject.getLong("duration");
            if (j2 <= 604800000 && j2 >= 0) {
                jSONObject.put("duration", j2);
                recordAppLog(context, str, "ekv", jSONObject);
                PreferenceHandler.setKVEventStart(str, str2, "", str3);
                return;
            }
            PreferenceHandler.setKVEventStart(str, str2, "", str3);
        } catch (Exception e) {
            LogUtil.e("OnEventAgent", e.toString());
        }
    }

    public static void recordStaticLog(Context context, String str, int i, int i2, String str2, String str3, String str4, String str5, Map<String, String> map) {
        SimplerRouter.getInstance().addTrackEvent(context, str, new StaticEventBean(context, i, getStaticLogObject(i2, str2, str3, str4, str5, map).toString()));
    }
}
