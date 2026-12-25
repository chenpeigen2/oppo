package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleEducationController;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider;
import com.android.wm.shell.bubbles.logging.BubbleLogger;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvideBubbleDataFactory implements Factory {
    private final Provider appInfoProvider;
    private final Provider bgExecutorProvider;
    private final Provider contextProvider;
    private final Provider educationControllerProvider;
    private final Provider loggerProvider;
    private final Provider mainExecutorProvider;
    private final Provider positionerProvider;

    private BubbleModule_ProvideBubbleDataFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.contextProvider = provider;
        this.loggerProvider = provider2;
        this.positionerProvider = provider3;
        this.educationControllerProvider = provider4;
        this.appInfoProvider = provider5;
        this.mainExecutorProvider = provider6;
        this.bgExecutorProvider = provider7;
    }

    public static BubbleModule_ProvideBubbleDataFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new BubbleModule_ProvideBubbleDataFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static BubbleData provideBubbleData(Context context, BubbleLogger bubbleLogger, BubblePositioner bubblePositioner, BubbleEducationController bubbleEducationController, BubbleAppInfoProvider bubbleAppInfoProvider, ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        BubbleData bubbleDataProvideBubbleData = BubbleModule.provideBubbleData(context, bubbleLogger, bubblePositioner, bubbleEducationController, bubbleAppInfoProvider, shellExecutor, shellExecutor2);
        bubbleDataProvideBubbleData.getClass();
        return bubbleDataProvideBubbleData;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubbleData get() {
        return provideBubbleData((Context) this.contextProvider.get(), (BubbleLogger) this.loggerProvider.get(), (BubblePositioner) this.positionerProvider.get(), (BubbleEducationController) this.educationControllerProvider.get(), (BubbleAppInfoProvider) this.appInfoProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (ShellExecutor) this.bgExecutorProvider.get());
    }
}
