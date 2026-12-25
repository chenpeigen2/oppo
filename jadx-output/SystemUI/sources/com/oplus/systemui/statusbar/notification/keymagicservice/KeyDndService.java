package com.oplus.systemui.statusbar.notification.keymagicservice;

import android.os.Looper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyDndService extends KeyBaseService {
    public static final Companion Companion = new Companion();
    private static final String TAG = "keyDndService";
    private final KeyDndController keyDndController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public KeyDndService(KeyDndController keyDndController, Looper looper) {
        super(looper, keyDndController);
        this.keyDndController = keyDndController;
    }
}
