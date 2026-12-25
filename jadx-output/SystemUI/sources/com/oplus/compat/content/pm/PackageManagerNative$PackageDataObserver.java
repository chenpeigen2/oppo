package com.oplus.compat.content.pm;

import android.content.pm.IPackageDataObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
class PackageManagerNative$PackageDataObserver extends IPackageDataObserver.Stub {
    private final IPackageDataObserverNative mObserver;

    private PackageManagerNative$PackageDataObserver(IPackageDataObserverNative iPackageDataObserverNative) {
    }

    public void onRemoveCompleted(String str, boolean z) {
    }
}
