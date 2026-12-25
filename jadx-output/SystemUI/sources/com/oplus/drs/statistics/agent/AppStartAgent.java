package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.AppStartBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.drs.statistics.util.LogUtil;
import com.oplus.drs.statistics.util.TimeInfoUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AppStartAgent {
    public static void recordAppStart(Context context, String str) {
        LogUtil.i("AppStartAgent", "AppStart invoked");
        SimplerRouter.getInstance().addTrackEvent(context, str, new AppStartBean(context, TimeInfoUtil.getFormatTime()));
    }
}
