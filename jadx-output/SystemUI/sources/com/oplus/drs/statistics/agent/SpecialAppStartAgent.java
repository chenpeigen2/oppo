package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.AppStartBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.drs.statistics.util.TimeInfoUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class SpecialAppStartAgent {
    public static void onSpecialAppStart(Context context, String str, int i) {
        AppStartBean appStartBean = new AppStartBean(context, TimeInfoUtil.getFormatTime());
        appStartBean.setAppId(String.valueOf(i));
        SimplerRouter.getInstance().addTrackEvent(context, str, appStartBean);
    }
}
