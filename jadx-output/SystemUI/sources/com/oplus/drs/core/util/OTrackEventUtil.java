package com.oplus.drs.core.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OTrackEventUtil {
    public static List jsonArrayToList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    arrayList.add(jsonObjectToMap((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    arrayList.add(jsonArrayToList((JSONArray) obj));
                } else {
                    arrayList.add(obj);
                }
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    public static Map jsonObjectToMap(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object obj = jSONObject.get(next);
                    if (obj instanceof JSONObject) {
                        map.put(next, jsonObjectToMap((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        map.put(next, jsonArrayToList((JSONArray) obj));
                    } else {
                        map.put(next, obj);
                    }
                } catch (JSONException unused) {
                }
            }
        }
        return map;
    }

    public static JSONArray listToJsonArray(List list) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Map) {
                jSONArray.put(mapToJsonObject((Map) obj));
            } else if (obj instanceof List) {
                jSONArray.put(listToJsonArray((List) obj));
            } else if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                jSONArray.put(obj);
            } else {
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    public static JSONObject mapToJsonObject(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                Object value = entry.getValue();
                if (value instanceof Map) {
                    jSONObject.put((String) entry.getKey(), mapToJsonObject((Map) value));
                } else if (value instanceof List) {
                    jSONObject.put((String) entry.getKey(), listToJsonArray((List) value));
                } else if ((value instanceof JSONObject) || (value instanceof JSONArray)) {
                    jSONObject.put((String) entry.getKey(), value);
                } else {
                    jSONObject.put((String) entry.getKey(), value);
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }
}
