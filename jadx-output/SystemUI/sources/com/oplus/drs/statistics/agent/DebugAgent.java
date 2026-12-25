package com.oplus.drs.statistics.agent;

import android.content.Context;
import com.oplus.drs.statistics.data.DebugBean;
import com.oplus.drs.statistics.record.SimplerRouter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DebugAgent {
    public static void setDebug(Context context, String str, boolean z) {
        SimplerRouter.getInstance().addTrackEvent(context, str, new DebugBean(context, z));
    }
}
