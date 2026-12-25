package com.oplus.keyguard.utils;

import android.content.Context;
import android.hardware.display.DisplayManager;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardUtils$Companion$ensureScreenWhListenersRegistered$1$2 implements DisplayManager.DisplayListener {
    public /* synthetic */ Context $appContext;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            KgdLogUtil.i("KeyguardUtils", "onDisplayChanged DEFAULT_DISPLAY, updateScreenWH");
            KeyguardUtils.Companion companion = KeyguardUtils.Companion;
            Context context = this.$appContext;
            context.getClass();
            companion.updateScreenWH(context);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
