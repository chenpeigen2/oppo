package com.android.wm.shell.dagger;

import android.app.IActivityTaskManager;
import android.content.Context;
import android.hardware.input.InputManager;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.QuitFocusedAppKeyGestureHandler;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler;
import com.android.wm.shell.transition.FocusTransitionObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideQuitFocusedAppKeyGestureHandlerFactory implements Factory {
    private final Provider activityTaskManagerServiceProvider;
    private final Provider contextProvider;
    private final Provider desktopModeKeyGestureHandlerProvider;
    private final Provider displayControllerProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider inputManagerProvider;
    private final Provider lockTaskChangeListenerProvider;
    private final Provider mainExecutorProvider;

    private WMShellModule_ProvideQuitFocusedAppKeyGestureHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.contextProvider = provider;
        this.inputManagerProvider = provider2;
        this.displayControllerProvider = provider3;
        this.lockTaskChangeListenerProvider = provider4;
        this.desktopModeKeyGestureHandlerProvider = provider5;
        this.activityTaskManagerServiceProvider = provider6;
        this.focusTransitionObserverProvider = provider7;
        this.mainExecutorProvider = provider8;
    }

    public static WMShellModule_ProvideQuitFocusedAppKeyGestureHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvideQuitFocusedAppKeyGestureHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static QuitFocusedAppKeyGestureHandler provideQuitFocusedAppKeyGestureHandler(Context context, InputManager inputManager, DisplayController displayController, LockTaskChangeListener lockTaskChangeListener, Optional<DesktopModeKeyGestureHandler> optional, IActivityTaskManager iActivityTaskManager, FocusTransitionObserver focusTransitionObserver, ShellExecutor shellExecutor) {
        QuitFocusedAppKeyGestureHandler quitFocusedAppKeyGestureHandlerProvideQuitFocusedAppKeyGestureHandler = WMShellModule.provideQuitFocusedAppKeyGestureHandler(context, inputManager, displayController, lockTaskChangeListener, optional, iActivityTaskManager, focusTransitionObserver, shellExecutor);
        quitFocusedAppKeyGestureHandlerProvideQuitFocusedAppKeyGestureHandler.getClass();
        return quitFocusedAppKeyGestureHandlerProvideQuitFocusedAppKeyGestureHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public QuitFocusedAppKeyGestureHandler get() {
        return provideQuitFocusedAppKeyGestureHandler((Context) this.contextProvider.get(), (InputManager) this.inputManagerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (LockTaskChangeListener) this.lockTaskChangeListenerProvider.get(), (Optional) this.desktopModeKeyGestureHandlerProvider.get(), (IActivityTaskManager) this.activityTaskManagerServiceProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get(), (ShellExecutor) this.mainExecutorProvider.get());
    }
}
