package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideGenericLinksParserFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopConfigProvider;
    private final Provider mainExecutorProvider;

    private WMShellModule_ProvideGenericLinksParserFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.mainExecutorProvider = provider2;
        this.desktopConfigProvider = provider3;
    }

    public static WMShellModule_ProvideGenericLinksParserFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideGenericLinksParserFactory(provider, provider2, provider3);
    }

    public static AppToWebGenericLinksParser provideGenericLinksParser(Context context, ShellExecutor shellExecutor, DesktopConfig desktopConfig) {
        AppToWebGenericLinksParser appToWebGenericLinksParserProvideGenericLinksParser = WMShellModule.provideGenericLinksParser(context, shellExecutor, desktopConfig);
        appToWebGenericLinksParserProvideGenericLinksParser.getClass();
        return appToWebGenericLinksParserProvideGenericLinksParser;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppToWebGenericLinksParser get() {
        return provideGenericLinksParser((Context) this.contextProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (DesktopConfig) this.desktopConfigProvider.get());
    }
}
