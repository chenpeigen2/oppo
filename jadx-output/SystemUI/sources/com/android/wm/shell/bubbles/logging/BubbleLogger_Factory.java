package com.android.wm.shell.bubbles.logging;

import com.android.internal.logging.UiEventLogger;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleLogger_Factory implements Factory {
    private final Provider uiEventLoggerProvider;

    private BubbleLogger_Factory(Provider provider) {
        this.uiEventLoggerProvider = provider;
    }

    public static BubbleLogger_Factory create(Provider provider) {
        return new BubbleLogger_Factory(provider);
    }

    public static BubbleLogger newInstance(UiEventLogger uiEventLogger) {
        return new BubbleLogger(uiEventLogger);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubbleLogger get() {
        return newInstance((UiEventLogger) this.uiEventLoggerProvider.get());
    }
}
