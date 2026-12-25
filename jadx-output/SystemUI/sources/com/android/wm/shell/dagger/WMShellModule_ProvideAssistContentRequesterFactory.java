package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAssistContentRequesterFactory implements Factory {
    private final Provider bgExecutorProvider;
    private final Provider contextProvider;
    private final Provider shellExecutorProvider;

    private WMShellModule_ProvideAssistContentRequesterFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.shellExecutorProvider = provider2;
        this.bgExecutorProvider = provider3;
    }

    public static WMShellModule_ProvideAssistContentRequesterFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideAssistContentRequesterFactory(provider, provider2, provider3);
    }

    public static AssistContentRequester provideAssistContentRequester(Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        AssistContentRequester assistContentRequesterProvideAssistContentRequester = WMShellModule.provideAssistContentRequester(context, shellExecutor, shellExecutor2);
        assistContentRequesterProvideAssistContentRequester.getClass();
        return assistContentRequesterProvideAssistContentRequester;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AssistContentRequester get() {
        return provideAssistContentRequester((Context) this.contextProvider.get(), (ShellExecutor) this.shellExecutorProvider.get(), (ShellExecutor) this.bgExecutorProvider.get());
    }
}
