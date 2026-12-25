package com.oplus.systemui.display.dagger;

import com.android.systemui.SysUICutoutProvider;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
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
import com.android.systemui.statusbar.gesture.StatusBarLongPressGestureDetector;
import com.android.systemui.statusbar.gesture.SwipeStatusBarAwayGestureHandler;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusReferenceSysUIDisplaySubcomponent extends ReferenceSysUIDisplaySubcomponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends ReferenceSysUIDisplaySubcomponent.Factory {
        @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent.Factory, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.Factory
        /* synthetic */ ReferenceSysUIDisplaySubcomponent create(int i);

        @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent.Factory, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.Factory
        /* synthetic */ SystemUIDisplaySubcomponent create(int i);

        @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent.Factory, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.Factory
        OplusReferenceSysUIDisplaySubcomponent create(int i);
    }

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ AvControlsChipInteractor getAvControlsChipInteractor();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ ConfigurationState getConfigurationState();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ DarkIconDispatcher getDarkIconDispatcher();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ DisableFlagsInteractor getDisableFlagsInteractor();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ CoroutineScope getDisplayAwareMainCoroutineScope();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ CoroutineScope getDisplayCoroutineScope();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ DisplayStateInteractor getDisplayStateInteractor();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ DisplayStateRepository getDisplayStateRepository();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent
    /* synthetic */ HomeStatusBarComponent.Factory getHomeStatusBarComponentFactory();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent
    /* synthetic */ HomeStatusBarViewBinder getHomeStatusBarViewBinder();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent
    /* synthetic */ HomeStatusBarViewModel.HomeStatusBarViewModelFactory getHomeStatusBarViewModelFactory();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ Set getLifecycleListeners();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ OngoingActivityChipsViewModel getOngoingActivityChipsViewModel();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ StatusBarConfigurationController getStatusBarConfigurationController();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ StatusBarContentInsetsProvider getStatusBarContentInsetsProvider();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ StatusBarIconRefreshInteractor getStatusBarIconRefreshInteractor();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent
    /* synthetic */ StatusBarLongPressGestureDetector getStatusBarLongPressGestureDetector();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ StatusBarModePerDisplayRepository getStatusBarModeRepo();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent
    /* synthetic */ StatusBarRootFactory getStatusBarRootFactory();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ StatusBarVisibilityInteractor getStatusBarVisibilityInteractor();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ StatusBarWindowStateController getStatusBarWindowStateController();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent
    /* synthetic */ StatusBarWindowStatePerDisplayRepository getStatusBarWindowStateRepository();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ SwipeStatusBarAwayGestureHandler getSwipeStatusBarAwayGestureHandler();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ SysUICutoutProvider getSysUICutoutProvider();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ SystemBarUtilsState getSystemBarUtilsState();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ SystemStatusAnimationScheduler getSystemStatusAnimationScheduler();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ SystemStatusEventAnimationInteractor getSystemStatusEventAnimationInteractor();

    @Override // com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent
    /* synthetic */ SysuiDarkIconDispatcher getSysuiDarkIconDispatcher();
}
