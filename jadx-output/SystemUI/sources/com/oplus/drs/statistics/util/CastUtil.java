package com.oplus.drs.statistics.util;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class CastUtil {
    public static JSONObject map2JsonObject(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            try {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
            } catch (Exception e) {
                LogUtil.e("CastUtil", e.toString());
            }
        }
        return jSONObject;
    }
}
