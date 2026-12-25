package com.oplus.systemui.notification.lockscreen.lightos;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EmptyLightOSControllerImpl implements CapsuleLightOSController {
    @Override // com.oplus.systemui.notification.lockscreen.lightos.CapsuleLightOSController
    public final void init() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleListOSManager-->EmptyLightOSControllerImpl:Init");
        }
    }
}
