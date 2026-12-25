package com.android.systemui.display.dagger;

import com.android.systemui.SysUICutoutProvider;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.display.data.repository.DisplayStateRepository;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.disableflags.domain.interactor.DisableFlagsInteractor;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractor;
import com.android.systemui.statusbar.events.SystemStatusAnimationScheduler;
import com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor;
import com.android.systemui.statusbar.gesture.SwipeStatusBarAwayGestureHandler;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SystemUIDisplaySubcomponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SystemUIDisplaySubcomponent create(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LifecycleListener {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final LifecycleListener NOP = new SystemUIDisplaySubcomponent$LifecycleListener$Companion$NOP$1();

            public final LifecycleListener getNOP() {
                return NOP;
            }
        }

        default void start() {
        }

        default void stop() {
        }
    }

    AvControlsChipInteractor getAvControlsChipInteractor();

    ConfigurationState getConfigurationState();

    DarkIconDispatcher getDarkIconDispatcher();

    DisableFlagsInteractor getDisableFlagsInteractor();

    CoroutineScope getDisplayAwareMainCoroutineScope();

    CoroutineScope getDisplayCoroutineScope();

    DisplayStateInteractor getDisplayStateInteractor();

    DisplayStateRepository getDisplayStateRepository();

    Set<LifecycleListener> getLifecycleListeners();

    OngoingActivityChipsViewModel getOngoingActivityChipsViewModel();

    StatusBarConfigurationController getStatusBarConfigurationController();

    StatusBarContentInsetsProvider getStatusBarContentInsetsProvider();

    StatusBarIconRefreshInteractor getStatusBarIconRefreshInteractor();

    StatusBarModePerDisplayRepository getStatusBarModeRepo();

    StatusBarVisibilityInteractor getStatusBarVisibilityInteractor();

    StatusBarWindowStateController getStatusBarWindowStateController();

    SwipeStatusBarAwayGestureHandler getSwipeStatusBarAwayGestureHandler();

    SysUICutoutProvider getSysUICutoutProvider();

    SystemBarUtilsState getSystemBarUtilsState();

    SystemStatusAnimationScheduler getSystemStatusAnimationScheduler();

    SystemStatusEventAnimationInteractor getSystemStatusEventAnimationInteractor();

    SysuiDarkIconDispatcher getSysuiDarkIconDispatcher();
}
