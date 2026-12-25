package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideUserProfilesContextsFactory implements Factory {
    private final Provider contextProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;

    private WMShellModule_ProvideUserProfilesContextsFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.shellControllerProvider = provider2;
        this.shellInitProvider = provider3;
    }

    public static WMShellModule_ProvideUserProfilesContextsFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideUserProfilesContextsFactory(provider, provider2, provider3);
    }

    public static UserProfileContexts provideUserProfilesContexts(Context context, ShellController shellController, ShellInit shellInit) {
        UserProfileContexts userProfileContextsProvideUserProfilesContexts = WMShellModule.provideUserProfilesContexts(context, shellController, shellInit);
        userProfileContextsProvideUserProfilesContexts.getClass();
        return userProfileContextsProvideUserProfilesContexts;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public UserProfileContexts get() {
        return provideUserProfilesContexts((Context) this.contextProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
