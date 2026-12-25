package com.android.systemui.dagger;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PluginModule {
    public static DarkIconDispatcher provideDarkIconDispatcher(PerDisplayRepository perDisplayRepository) {
        return ((SystemUIDisplaySubcomponent) perDisplayRepository.get(0)).getDarkIconDispatcher();
    }

    public static SysuiDarkIconDispatcher provideSysuiDarkIconDispatcher(PerDisplayRepository perDisplayRepository) {
        return ((SystemUIDisplaySubcomponent) perDisplayRepository.get(0)).getSysuiDarkIconDispatcher();
    }
}
