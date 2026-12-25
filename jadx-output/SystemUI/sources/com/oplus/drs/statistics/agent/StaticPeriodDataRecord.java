package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.PeriodDataBean;
import com.oplus.drs.statistics.data.SettingKeyBean;
import com.oplus.drs.statistics.data.SettingKeyDataBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.drs.statistics.util.LogUtil;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class StaticPeriodDataRecord extends BaseAgent {
    public static JSONArray list2JsonObject(List<SettingKeyBean> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            try {
                for (SettingKeyBean settingKeyBean : list) {
                    if (settingKeyBean != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(SettingKeyBean.SETTING_KEY, settingKeyBean.getSettingKey());
                        jSONObject.put(SettingKeyBean.HTTP_POST_KEY, settingKeyBean.getHttpPostKey());
                        jSONObject.put(SettingKeyBean.METHOD_NAME, settingKeyBean.getMethodName());
                        jSONObject.put(SettingKeyBean.DEFAULE_VALUE, settingKeyBean.getDefaultValue());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e) {
                LogUtil.e("StaticPeriodDataRecord", e.toString());
            }
        }
        return jSONArray;
    }

    public static void updateData(Context context, String str, PeriodDataBean periodDataBean) {
        SimplerRouter.getInstance().addTrackEvent(context, str, periodDataBean);
    }

    public static void updateSettingKey(Context context, String str, SettingKeyDataBean settingKeyDataBean) {
        SimplerRouter.getInstance().addTrackEvent(context, str, settingKeyDataBean);
    }

    public static void updateSettingKeyList(Context context, String str, SettingKeyDataBean settingKeyDataBean) {
        SimplerRouter.getInstance().addTrackEvent(context, str, settingKeyDataBean);
    }
}
