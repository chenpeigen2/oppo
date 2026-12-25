package com.android.wm.shell.compatui.letterbox;

import android.content.Context;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxCommandHandler_Factory implements Factory {
    private final Provider contextProvider;
    private final Provider letterboxConfigurationProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;

    private LetterboxCommandHandler_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.letterboxConfigurationProvider = provider4;
    }

    public static LetterboxCommandHandler_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new LetterboxCommandHandler_Factory(provider, provider2, provider3, provider4);
    }

    public static LetterboxCommandHandler newInstance(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, LetterboxConfiguration letterboxConfiguration) {
        return new LetterboxCommandHandler(context, shellInit, shellCommandHandler, letterboxConfiguration);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxCommandHandler get() {
        return newInstance((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (LetterboxConfiguration) this.letterboxConfigurationProvider.get());
    }
}
