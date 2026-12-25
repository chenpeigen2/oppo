package com.android.systemui.dagger;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PluginModule_ProvideSysuiDarkIconDispatcherFactory implements Factory {
    public static SysuiDarkIconDispatcher provideSysuiDarkIconDispatcher(PerDisplayRepository perDisplayRepository) {
        SysuiDarkIconDispatcher sysuiDarkIconDispatcherProvideSysuiDarkIconDispatcher = PluginModule.provideSysuiDarkIconDispatcher(perDisplayRepository);
        sysuiDarkIconDispatcherProvideSysuiDarkIconDispatcher.getClass();
        return sysuiDarkIconDispatcherProvideSysuiDarkIconDispatcher;
    }
}
