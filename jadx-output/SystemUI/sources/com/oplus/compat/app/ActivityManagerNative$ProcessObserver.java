package com.oplus.compat.app;

import android.app.IProcessObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
class ActivityManagerNative$ProcessObserver extends IProcessObserver.Stub {
    private final IProcessObserverNative mObserver;

    public ActivityManagerNative$ProcessObserver(IProcessObserverNative iProcessObserverNative) {
    }

    public void onForegroundActivitiesChanged(int i, int i2, boolean z) {
    }

    public void onForegroundServicesChanged(int i, int i2, int i3) {
    }

    public void onProcessDied(int i, int i2) {
    }
}
