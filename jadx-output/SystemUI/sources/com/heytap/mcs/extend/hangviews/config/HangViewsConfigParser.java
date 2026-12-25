package com.heytap.mcs.extend.hangviews.config;

import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HangViewsConfigParser {
    public static GroupNotificationHangViewsItemConfig parseItem(JSONObject jSONObject) {
        GroupNotificationHangViewsItemConfig groupNotificationHangViewsItemConfig = new GroupNotificationHangViewsItemConfig();
        groupNotificationHangViewsItemConfig.newChannelWhitelist = new ArrayList();
        groupNotificationHangViewsItemConfig.newChannelBlacklist = new ArrayList();
        groupNotificationHangViewsItemConfig.packageName = jSONObject.optString(HangViewsConstants.JSON_ITEM_PACKAGE, "");
        groupNotificationHangViewsItemConfig.countOneDay = jSONObject.optInt(HangViewsConstants.JSON_ITEM_TOTAL_AMOUNT, 0);
        groupNotificationHangViewsItemConfig.duration = jSONObject.optInt(HangViewsConstants.JSON_ITEM_INTERVAL, 0);
        groupNotificationHangViewsItemConfig.minNumber = jSONObject.optInt(HangViewsConstants.JSON_ITEM_NUMBER, 0);
        groupNotificationHangViewsItemConfig.newChannelWhitelist = toStringList(jSONObject, HangViewsConstants.JSON_ITEM_WHITE);
        groupNotificationHangViewsItemConfig.newChannelBlacklist = toStringList(jSONObject, HangViewsConstants.JSON_ITEM_BLACK);
        groupNotificationHangViewsItemConfig.otherEnabled = jSONObject.optInt(HangViewsConstants.JSON_ITEM_OTHER, 0) == 1;
        return groupNotificationHangViewsItemConfig;
    }

    public static List toStringList(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strTrim = jSONArrayOptJSONArray.optString(i, "").trim();
                if (!strTrim.isEmpty()) {
                    arrayList.add(strTrim);
                }
            }
        }
        return arrayList;
    }
}
