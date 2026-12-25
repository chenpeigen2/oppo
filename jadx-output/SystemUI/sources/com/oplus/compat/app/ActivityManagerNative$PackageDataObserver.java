package com.oplus.compat.app;

import android.content.pm.IPackageDataObserver;
import com.oplus.compat.content.pm.IPackageDataObserverNative;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
class ActivityManagerNative$PackageDataObserver extends IPackageDataObserver.Stub {
    private final IPackageDataObserverNative mObserverNative;

    public ActivityManagerNative$PackageDataObserver(IPackageDataObserverNative iPackageDataObserverNative) {
    }

    public void onRemoveCompleted(String str, boolean z) {
    }
}
