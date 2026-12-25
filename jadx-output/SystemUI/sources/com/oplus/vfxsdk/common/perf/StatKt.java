package com.oplus.vfxsdk.common.perf;

import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import com.oplus.utrace.lib.HLogConst;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class StatKt {
    public static final JSONObject toJson(AnimStat animStat) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(EarphoneController.COLUMN_NAME, animStat.getName());
        jSONObject.put(HLogConst.KEY_START_TIME, animStat.getStartTime());
        jSONObject.put(HLogConst.KEY_END_TIME, animStat.getEndTime());
        jSONObject.put("duration", animStat.getDuration());
        return jSONObject;
    }

    public static final JSONObject toJson(ImgStat imgStat) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(EarphoneController.COLUMN_NAME, imgStat.getName());
        jSONObject.put("fileSize", imgStat.getFileSize());
        jSONObject.put("mediaType", imgStat.getMediaType());
        jSONObject.put("loadTime", imgStat.getLoadTime());
        return jSONObject;
    }
}
