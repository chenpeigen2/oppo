package com.oplus.keyguard.security.findphone;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class KeyguardFindPhoneStatistic {
    public static int getFindPhoneBroadcastSendCount(Context context) {
        if (context != null) {
            try {
                String string = context.getSharedPreferences("find_phone_lock_info", 0).getString("find_phone_send_count", "");
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFindPhoneStatistic", "FindPhoneBroad getFindPhoneBroadcastSendCount result = " + string);
                }
                if (!TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    if (System.currentTimeMillis() - jSONObject.optLong("firstTime") < 86400000) {
                        return jSONObject.optInt("count");
                    }
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences("find_phone_lock_info", 0).edit();
                    editorEdit.putString("find_phone_send_count", "");
                    editorEdit.apply();
                    return 0;
                }
            } catch (JSONException unused) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFindPhoneStatistic", "FindPhoneBroad getFindPhoneBroadcastSendCount error");
                }
            }
        }
        return 0;
    }
}
