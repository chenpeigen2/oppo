package com.oplus.keyguard.utils;

import android.content.Context;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardUtils$Companion$ensureScreenWhListenersRegistered$1$1 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ Context $appContext;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        KgdLogUtil.i("KeyguardUtils", "onDeviceStateChanged state=" + i + ", updateScreenWH");
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        Context context = this.$appContext;
        context.getClass();
        companion.updateScreenWH(context);
    }
}
