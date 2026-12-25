package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.graphics.RectF;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel;
import com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.ChipsVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.StatusBarOperatorNameViewModel;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.SystemStatusIconBlocklistInteractor;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusHomeStatusBarViewModel extends HomeStatusBarViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OplusHomeStatusBarViewModelFactory {
        OplusHomeStatusBarViewModel create(HomeStatusBarViewModel homeStatusBarViewModel);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel, com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    StateFlow getAnimationState();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ AppHandlesViewModel.Factory getAppHandlesViewModelFactory();

    Flow getAreNotificationIconsAllowed();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ Flow getAreNotificationsLightsOut();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ IsAreaDark getAreaDark();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ Flow getAreaTint();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ Flow getContentArea();

    MutableStateFlow getHasFullscreenPrivacyIcon();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ boolean getHasStatusBarNotifications();

    Flow getHideSecBySeeding();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ Flow getIconBlockList();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ StateFlow getMediaProjectionStopDialogDueToCallEndedState();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ ChipsVisibilityModel getOngoingActivityChips();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ StatusBarOperatorNameViewModel getOperatorNameViewModel();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ List getPopupChips();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ Flow getShouldShowOperatorNameView();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ StatusBarBoundsViewModel.Factory getStatusBarBoundsViewModelFactory();

    Flow getStatusBarClockShowSeconds();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ StateFlow getSystemInfoCombinedVis();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ SystemStatusIconBlocklistInteractor getSystemStatusIconBlockListInteractor();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ SystemStatusIconsViewModel.Factory getSystemStatusIconsViewModelFactory();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ Flow getTransitionFromLockscreenToDreamStartedEvent();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ BatteryViewModel.BasedOnUserSetting.Factory getUnifiedBatteryViewModel();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ boolean getUseDesktopStatusBar();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ Flow isClockVisible();

    Flow isClockVisibleWithSeedling();

    Flow isDynamicIconVisible();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ StateFlow isHomeStatusBarAllowed();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ Flow isNotificationIconContainerVisible();

    Flow isPromptViewVisible();

    Flow isSeedlingContainerVisible();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ StateFlow isTransitioningFromLockscreenToOccluded();

    void notifyClockLayoutAreasChanged(Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2);

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    /* synthetic */ void onChipBoundsChanged(String str, RectF rectF);
}
