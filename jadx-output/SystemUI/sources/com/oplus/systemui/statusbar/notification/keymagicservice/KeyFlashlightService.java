package com.oplus.systemui.statusbar.notification.keymagicservice;

import android.os.Looper;
import com.android.systemui.statusbar.policy.FlashlightController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyFlashlightService extends KeyBaseService {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyFlashlightService";
    private final KeyFlashlightController flashlightController;
    private final FlashlightController flashlightControllerInit;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public KeyFlashlightService(Looper looper, KeyFlashlightController keyFlashlightController, FlashlightController flashlightController) {
        super(looper, keyFlashlightController);
        this.flashlightController = keyFlashlightController;
        this.flashlightControllerInit = flashlightController;
    }
}
