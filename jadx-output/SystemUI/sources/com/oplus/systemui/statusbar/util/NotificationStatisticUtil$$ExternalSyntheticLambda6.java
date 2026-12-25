package com.oplus.systemui.statusbar.util;

import android.content.Context;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationStatisticUtil$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Context f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f$0;
        String str = this.f$1;
        long j = this.f$2;
        Context context = this.f$3;
        HashMap map = new HashMap();
        map.put("panel_notification_count", String.valueOf(i));
        map.put("device_fold_state", str);
        map.put(OplusNotificationCommercializeControl.KEY_PANEL_EXPAND_TIME, String.valueOf(j));
        OplusTrackProxyUtil.onCommon(context, "20082", "notification_panel_show", map);
        return Unit.INSTANCE;
    }
}
