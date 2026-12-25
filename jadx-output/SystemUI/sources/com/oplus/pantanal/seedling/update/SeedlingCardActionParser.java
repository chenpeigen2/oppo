package com.oplus.pantanal.seedling.update;

import com.oplus.pantanal.seedling.bean.SeedlingCardAction;
import com.oplus.pantanal.seedling.util.CardDataTranslaterKt;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingCardActionParser {
    public static final SeedlingCardActionParser INSTANCE = new SeedlingCardActionParser();
    private static final String TAG_ACTION = "action";
    private static final String TAG_CARD_ID = "cardId";
    private static final String TAG_CARD_TYPE = "cardType";
    private static final String TAG_HOST_ID = "hostId";
    private static final String TAG_PARAM = "param";

    public final SeedlingCardAction parse(JSONObject jSONObject) throws JSONException {
        int i = jSONObject.getInt(TAG_CARD_ID);
        int i2 = jSONObject.getInt(TAG_HOST_ID);
        int i3 = jSONObject.getInt("action");
        int i4 = jSONObject.getInt(TAG_CARD_TYPE);
        JSONObject jSONObject2 = jSONObject.has(TAG_PARAM) ? jSONObject.getJSONObject(TAG_PARAM) : new JSONObject();
        Iterator<String> itKeys = jSONObject2.keys();
        HashMap map = null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (map == null) {
                map = new HashMap();
            }
            next.getClass();
            map.put(next, jSONObject2.getString(next));
        }
        return new SeedlingCardAction(CardDataTranslaterKt.getWidgetId(i4, i, i2), i3, map);
    }
}
