package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.drs.statistics.DataOverSizeException;
import com.oplus.drs.statistics.util.CastUtil;
import com.oplus.drs.statistics.util.LogUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class CommonBatchBean extends CommonBean {
    private static final String MAP_LIST = "mapList";
    private static final int SINGLE_DATA_MAX_LENGTH = 262144;
    private static final String TAG = "CommonBatchBean";

    public CommonBatchBean(Context context) {
        super(context);
    }

    @Override // com.oplus.drs.statistics.data.CommonBean, com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return 1010;
    }

    public void setLogMap(List<Map<String, String>> list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator<Map<String, String>> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(CastUtil.map2JsonObject(it.next()));
            }
        }
        String string = jSONArray.toString();
        if (string.length() < 262144) {
            this.mLogMap = string;
            addTrackInfo(MAP_LIST, string);
            return;
        }
        String str = "DataOverSizeException :" + getAppId() + ", " + getLogTag() + ", " + getEventID();
        LogUtil.w(TAG, str);
        throw new DataOverSizeException(str);
    }

    public CommonBatchBean(Context context, String str, String str2, String str3) {
        super(context, str, str2, str3);
    }
}
