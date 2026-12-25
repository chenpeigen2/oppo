package com.android.systemui.keyguard.data.repository;

import android.os.IRemoteCallback;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardServiceShowLockscreenRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ShowLockscreenRepository";
    private final ArrayList<ShowLockscreenCallback> showLockscreenCallbacks = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public final void addShowLockscreenCallback(int i, IRemoteCallback iRemoteCallback) {
        synchronized (this.showLockscreenCallbacks) {
            this.showLockscreenCallbacks.add(new ShowLockscreenCallback(i, iRemoteCallback));
        }
    }

    public final ArrayList<ShowLockscreenCallback> getShowLockscreenCallbacks() {
        return this.showLockscreenCallbacks;
    }
}
