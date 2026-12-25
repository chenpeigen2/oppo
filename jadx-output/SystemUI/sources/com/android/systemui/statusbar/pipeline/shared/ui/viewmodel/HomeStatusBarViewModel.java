package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.graphics.RectF;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel;
import com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.ChipsVisibilityModel;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.SystemStatusIconBlocklistInteractor;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface HomeStatusBarViewModel extends Activatable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface HomeStatusBarViewModelFactory {
        HomeStatusBarViewModel create();
    }

    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    AppHandlesViewModel.Factory getAppHandlesViewModelFactory();

    Flow getAreNotificationsLightsOut();

    IsAreaDark getAreaDark();

    Flow getAreaTint();

    Flow getContentArea();

    boolean getHasStatusBarNotifications();

    Flow getIconBlockList();

    StateFlow getMediaProjectionStopDialogDueToCallEndedState();

    ChipsVisibilityModel getOngoingActivityChips();

    StatusBarOperatorNameViewModel getOperatorNameViewModel();

    List<QuickActionChipModel> getPopupChips();

    Flow getShouldShowOperatorNameView();

    StatusBarBoundsViewModel.Factory getStatusBarBoundsViewModelFactory();

    StateFlow getSystemInfoCombinedVis();

    SystemStatusIconBlocklistInteractor getSystemStatusIconBlockListInteractor();

    SystemStatusIconsViewModel.Factory getSystemStatusIconsViewModelFactory();

    Flow getTransitionFromLockscreenToDreamStartedEvent();

    BatteryViewModel.BasedOnUserSetting.Factory getUnifiedBatteryViewModel();

    boolean getUseDesktopStatusBar();

    Flow isClockVisible();

    StateFlow isHomeStatusBarAllowed();

    Flow isNotificationIconContainerVisible();

    StateFlow isTransitioningFromLockscreenToOccluded();

    void onChipBoundsChanged(String str, RectF rectF);
}
