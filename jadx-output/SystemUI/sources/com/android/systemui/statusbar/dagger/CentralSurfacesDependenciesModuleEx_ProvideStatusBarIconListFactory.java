package com.android.systemui.statusbar.dagger;

import android.content.Context;
import com.android.systemui.statusbar.phone.ui.StatusBarIconList;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CentralSurfacesDependenciesModuleEx_ProvideStatusBarIconListFactory implements Factory {
    public static StatusBarIconList provideStatusBarIconList(Context context) {
        StatusBarIconList statusBarIconListProvideStatusBarIconList = CentralSurfacesDependenciesModuleEx.provideStatusBarIconList(context);
        statusBarIconListProvideStatusBarIconList.getClass();
        return statusBarIconListProvideStatusBarIconList;
    }
}
