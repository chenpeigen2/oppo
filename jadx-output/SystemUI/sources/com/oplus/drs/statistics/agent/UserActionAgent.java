package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.UserActionBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.drs.statistics.util.TimeInfoUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class UserActionAgent {
    public static void recordUserAction(Context context, String str, int i, int i2) {
        SimplerRouter.getInstance().addTrackEvent(context, str, new UserActionBean(context, i, TimeInfoUtil.getFormatHour(), i2));
    }
}
