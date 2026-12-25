package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.drs.statistics.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class CommonAgent extends BaseAgent {
    public static void recordCommon(Context context, String str, CommonBean commonBean) {
        try {
            SimplerRouter.getInstance().addTrackEvent(context, str, commonBean);
        } catch (Throwable th) {
            LogUtil.e("CommonAgent", "recordCommon: addTrackEvent exception:" + th);
        }
    }
}
