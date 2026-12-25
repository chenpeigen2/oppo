package com.oplus.systemui.statusbar.notification.power;

import android.content.Context;
import android.content.DialogInterface;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusPowerNotificationWarnings$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public /* synthetic */ Context f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Context context = this.f$0;
        HashMap map = new HashMap();
        map.put("user_action", String.valueOf(false));
        OplusTrackProxyUtil.onCommon(context, "20082", "super_save_power_mode_action", map, 2);
    }
}
