package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.clock.ui.viewmodel.ClockViewModel;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.headline.ui.compose.Headline;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModel;
import com.android.systemui.notification.NotificationIconAreaBinder;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder;
import com.android.systemui.statusbar.phone.ui.DarkIconManager;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.policy.ShouldShowForDisplay;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarRootFactory {
    private final ClockViewModel.Factory clockViewModelFactory;
    private final DarkIconDispatcher darkIconDispatcher;
    private final DarkIconManager.Factory darkIconManagerFactory;
    private final SystemStatusEventAnimationInteractor eventAnimationInteractor;
    private final Headline headlineComposer;
    private final HeadlineViewModel.Factory headlineViewModelFactory;
    private final HomeStatusBarViewBinder homeStatusBarViewBinder;
    private final HomeStatusBarViewModel.HomeStatusBarViewModelFactory homeStatusBarViewModelFactory;
    private final StatusBarIconController iconController;
    private final ConnectedDisplaysStatusBarNotificationIconViewStore.Factory iconViewStoreFactory;
    private final NotificationIconContainerStatusBarViewBinder notificationIconsBinder;
    private final NotificationIconAreaBinder oplusNotificationIconsBinder;
    private final WindowRootView shadeWindowRootView;
    private final ShouldShowForDisplay shouldShowForDisplay;
    private final StatusBarRegionSamplingViewModel.Factory statusBarRegionSamplingViewModelFactory;
    private final TintedIconManager.Factory tintedIconManagerFactory;

    public static Unit $r8$lambda$z1WiOS5vwT_BaHDZyXahRmpuXR0(ViewGroup viewGroup, StatusBarRootFactory statusBarRootFactory, Function1 function1, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(674910212, i, -1, "com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory.create.<anonymous>.<anonymous>.<anonymous> (StatusBarRoot.kt:167)");
            }
            StatusBarRootKt.StatusBarRoot(viewGroup, statusBarRootFactory.shadeWindowRootView, statusBarRootFactory.homeStatusBarViewModelFactory, statusBarRootFactory.homeStatusBarViewBinder, statusBarRootFactory.notificationIconsBinder, statusBarRootFactory.shouldShowForDisplay, statusBarRootFactory.oplusNotificationIconsBinder, statusBarRootFactory.iconViewStoreFactory, statusBarRootFactory.clockViewModelFactory, statusBarRootFactory.darkIconManagerFactory, statusBarRootFactory.tintedIconManagerFactory, statusBarRootFactory.headlineViewModelFactory, statusBarRootFactory.headlineComposer, statusBarRootFactory.iconController, statusBarRootFactory.darkIconDispatcher, statusBarRootFactory.eventAnimationInteractor, statusBarRootFactory.statusBarRegionSamplingViewModelFactory, function1, SysuiTestTagKt.sysUiResTagContainer(Modifier.Companion), composer, 0, 100663296, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public StatusBarRootFactory(NotificationIconContainerStatusBarViewBinder notificationIconContainerStatusBarViewBinder, ShouldShowForDisplay shouldShowForDisplay, NotificationIconAreaBinder notificationIconAreaBinder, ConnectedDisplaysStatusBarNotificationIconViewStore.Factory factory, ClockViewModel.Factory factory2, DarkIconManager.Factory factory3, TintedIconManager.Factory factory4, Headline headline, StatusBarIconController statusBarIconController, SystemStatusEventAnimationInteractor systemStatusEventAnimationInteractor, DarkIconDispatcher darkIconDispatcher, HomeStatusBarViewBinder homeStatusBarViewBinder, HomeStatusBarViewModel.HomeStatusBarViewModelFactory homeStatusBarViewModelFactory, HeadlineViewModel.Factory factory5, StatusBarRegionSamplingViewModel.Factory factory6, WindowRootView windowRootView) {
        this.notificationIconsBinder = notificationIconContainerStatusBarViewBinder;
        this.shouldShowForDisplay = shouldShowForDisplay;
        this.oplusNotificationIconsBinder = notificationIconAreaBinder;
        this.iconViewStoreFactory = factory;
        this.clockViewModelFactory = factory2;
        this.darkIconManagerFactory = factory3;
        this.tintedIconManagerFactory = factory4;
        this.headlineComposer = headline;
        this.iconController = statusBarIconController;
        this.eventAnimationInteractor = systemStatusEventAnimationInteractor;
        this.darkIconDispatcher = darkIconDispatcher;
        this.homeStatusBarViewBinder = homeStatusBarViewBinder;
        this.homeStatusBarViewModelFactory = homeStatusBarViewModelFactory;
        this.headlineViewModelFactory = factory5;
        this.statusBarRegionSamplingViewModelFactory = factory6;
        this.shadeWindowRootView = windowRootView;
    }

    public final ComposeView create(ViewGroup viewGroup, Function1 function1) {
        ComposeView composeView = new ComposeView(viewGroup.getContext(), null, 0, 6, null);
        StatusBarRootFactory$$ExternalSyntheticLambda0 statusBarRootFactory$$ExternalSyntheticLambda0 = new StatusBarRootFactory$$ExternalSyntheticLambda0(0);
        statusBarRootFactory$$ExternalSyntheticLambda0.f$0 = viewGroup;
        statusBarRootFactory$$ExternalSyntheticLambda0.f$1 = this;
        statusBarRootFactory$$ExternalSyntheticLambda0.f$2 = function1;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-2143652422, true, statusBarRootFactory$$ExternalSyntheticLambda0));
        return composeView;
    }
}
