package com.oplus.systemui.notification.envelope;

import android.content.Context;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class EnvelopeStatisticUtil {
    public static void collectEnvelopeAutoOpen(Context context, int i, String str, EnvelopeHelper envelopeHelper) {
        if (envelopeHelper.getAutoOpenStatus() == 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("auto_open_status", String.valueOf(i));
        if (i != 1) {
            map.put("failed_reason", str);
        }
        map.put("envelope_sound_enable", String.valueOf(envelopeHelper.getSoundStatus()));
        if (LogUtil.getNormalDebug()) {
            for (Map.Entry entry : map.entrySet()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "EnvelopeStatisticUtil", "key =" + ((String) entry.getKey()) + " value = " + ((String) entry.getValue()));
            }
        }
        OplusTrackProxyUtil.onCommon(context, "20082", "receive_envelope_with_auto_open", map);
    }
}
