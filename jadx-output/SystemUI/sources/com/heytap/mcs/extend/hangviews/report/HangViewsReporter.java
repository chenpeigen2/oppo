package com.heytap.mcs.extend.hangviews.report;

import com.heytap.mcs.extend.hangviews.GroupNotificationApi;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.heytap.mcs.extend.hangviews.util.HangViewsLog;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HangViewsReporter {
    public static void report(GroupNotificationApi.CallBack callBack, String str, String str2, String str3, String str4, String str5) {
        if (callBack != null) {
            try {
                HashMap map = new HashMap();
                map.put(HangViewsConstants.REPORT_APP_PACKAGE_NAME, str2);
                map.put("group_key", str3);
                map.put("channel_id", str4);
                if (str5 != null) {
                    map.put(HangViewsConstants.REPORT_CLICK_POSITION, str5);
                }
                HangViewsLog.d("report appId=20082 type=" + str + " pkg=" + str2 + " groupKey=" + str3 + " channelId=" + str4 + " clickPosition=" + str5);
                callBack.onMcsDataReport("20082", str, map);
            } catch (Exception e) {
                HangViewsLog.e("report failed", e);
            }
        }
    }
}
