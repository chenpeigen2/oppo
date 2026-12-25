package com.oplus.systemui.statusbar.notification.util;

import android.content.Context;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil$$ExternalSyntheticLambda3;
import com.oplus.systemui.statusbar.util.OplusBatchTrack;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewStatisticUtil {
    public static final ViewStatisticUtil INSTANCE = new ViewStatisticUtil();

    public static final void clearAllButtonClicked(Context context, String str) {
        Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadManager threadManager = ThreadManager.getInstance();
        NotificationStatisticUtil$$ExternalSyntheticLambda3 notificationStatisticUtil$$ExternalSyntheticLambda3 = new NotificationStatisticUtil$$ExternalSyntheticLambda3(0);
        notificationStatisticUtil$$ExternalSyntheticLambda3.f$0 = jCurrentTimeMillis;
        VarHandle.storeStoreFence();
        threadManager.postInThread(notificationStatisticUtil$$ExternalSyntheticLambda3);
        HashMap map = new HashMap();
        map.put("event_screen_orientation", NotificationStatisticUtil.getScreenOrientation(context));
        map.put("event_time", NotificationStatisticUtil.getEventTime());
        map.put("notifications_count", str);
        OplusBatchTrack.onCommon(context, "20082", "clear_all_notifications_batch", map);
    }
}
