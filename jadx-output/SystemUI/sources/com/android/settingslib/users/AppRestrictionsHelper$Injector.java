package com.android.settingslib.users;

import android.app.AppGlobals;
import android.content.Context;
import android.content.pm.IPackageManager;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.view.inputmethod.InputMethodInfo;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
class AppRestrictionsHelper$Injector {
    public Context getContext() {
        return null;
    }

    public IPackageManager getIPackageManager() {
        return AppGlobals.getPackageManager();
    }

    public List<InputMethodInfo> getInputMethodList() {
        throw null;
    }

    public PackageManager getPackageManager() {
        throw null;
    }

    public UserHandle getUser() {
        return null;
    }

    public UserManager getUserManager() {
        throw null;
    }
}
