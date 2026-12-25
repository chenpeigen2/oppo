package com.android.settingslib.users;

import android.app.AppGlobals;
import android.content.pm.IPackageManager;
import android.content.pm.PackageManager;
import android.os.UserHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
class AppCopyHelper$Injector {
    public IPackageManager getIPackageManager() {
        return AppGlobals.getPackageManager();
    }

    public PackageManager getPackageManager() {
        throw null;
    }

    public UserHandle getUser() {
        return null;
    }
}
