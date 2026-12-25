package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.desktopmode.DesktopModeDragAndDropAnimatorHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopModeDragAndDropAnimatorHelperFactory implements Factory {
    private final Provider contextProvider;

    private WMShellModule_ProvideDesktopModeDragAndDropAnimatorHelperFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static WMShellModule_ProvideDesktopModeDragAndDropAnimatorHelperFactory create(Provider provider) {
        return new WMShellModule_ProvideDesktopModeDragAndDropAnimatorHelperFactory(provider);
    }

    public static DesktopModeDragAndDropAnimatorHelper provideDesktopModeDragAndDropAnimatorHelper(Context context) {
        DesktopModeDragAndDropAnimatorHelper desktopModeDragAndDropAnimatorHelperProvideDesktopModeDragAndDropAnimatorHelper = WMShellModule.provideDesktopModeDragAndDropAnimatorHelper(context);
        desktopModeDragAndDropAnimatorHelperProvideDesktopModeDragAndDropAnimatorHelper.getClass();
        return desktopModeDragAndDropAnimatorHelperProvideDesktopModeDragAndDropAnimatorHelper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeDragAndDropAnimatorHelper get() {
        return provideDesktopModeDragAndDropAnimatorHelper((Context) this.contextProvider.get());
    }
}
