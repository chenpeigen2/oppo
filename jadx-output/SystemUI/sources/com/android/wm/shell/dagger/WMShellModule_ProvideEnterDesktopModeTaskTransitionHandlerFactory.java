package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.wm.shell.desktopmode.DesktopTasksLimiter;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideEnterDesktopModeTaskTransitionHandlerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopTasksLimiterProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider latencyTrackerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideEnterDesktopModeTaskTransitionHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.transitionsProvider = provider;
        this.contextProvider = provider2;
        this.desktopTasksLimiterProvider = provider3;
        this.interactionJankMonitorProvider = provider4;
        this.latencyTrackerProvider = provider5;
    }

    public static WMShellModule_ProvideEnterDesktopModeTaskTransitionHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellModule_ProvideEnterDesktopModeTaskTransitionHandlerFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static EnterDesktopTaskTransitionHandler provideEnterDesktopModeTaskTransitionHandler(Transitions transitions, Context context, Optional<DesktopTasksLimiter> optional, InteractionJankMonitor interactionJankMonitor, LatencyTracker latencyTracker) {
        EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandlerProvideEnterDesktopModeTaskTransitionHandler = WMShellModule.provideEnterDesktopModeTaskTransitionHandler(transitions, context, optional, interactionJankMonitor, latencyTracker);
        enterDesktopTaskTransitionHandlerProvideEnterDesktopModeTaskTransitionHandler.getClass();
        return enterDesktopTaskTransitionHandlerProvideEnterDesktopModeTaskTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public EnterDesktopTaskTransitionHandler get() {
        return provideEnterDesktopModeTaskTransitionHandler((Transitions) this.transitionsProvider.get(), (Context) this.contextProvider.get(), (Optional) this.desktopTasksLimiterProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get(), (LatencyTracker) this.latencyTrackerProvider.get());
    }
}
