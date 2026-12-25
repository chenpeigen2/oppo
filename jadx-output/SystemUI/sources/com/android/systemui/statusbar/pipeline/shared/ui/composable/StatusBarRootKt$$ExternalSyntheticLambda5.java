package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.clock.ui.viewmodel.ClockViewModel;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarRootKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ ViewGroup f$0;
    public /* synthetic */ WindowRootView f$1;
    public /* synthetic */ TintedIconManager.Factory f$10;
    public /* synthetic */ HeadlineViewModel.Factory f$11;
    public /* synthetic */ Headline f$12;
    public /* synthetic */ StatusBarIconController f$13;
    public /* synthetic */ DarkIconDispatcher f$14;
    public /* synthetic */ SystemStatusEventAnimationInteractor f$15;
    public /* synthetic */ StatusBarRegionSamplingViewModel.Factory f$16;
    public /* synthetic */ Function1 f$17;
    public /* synthetic */ Modifier f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ HomeStatusBarViewModel.HomeStatusBarViewModelFactory f$2;
    public /* synthetic */ int f$20;
    public /* synthetic */ int f$21;
    public /* synthetic */ HomeStatusBarViewBinder f$3;
    public /* synthetic */ NotificationIconContainerStatusBarViewBinder f$4;
    public /* synthetic */ ShouldShowForDisplay f$5;
    public /* synthetic */ NotificationIconAreaBinder f$6;
    public /* synthetic */ ConnectedDisplaysStatusBarNotificationIconViewStore.Factory f$7;
    public /* synthetic */ ClockViewModel.Factory f$8;
    public /* synthetic */ DarkIconManager.Factory f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ViewGroup viewGroup = this.f$0;
        WindowRootView windowRootView = this.f$1;
        HomeStatusBarViewModel.HomeStatusBarViewModelFactory homeStatusBarViewModelFactory = this.f$2;
        HomeStatusBarViewBinder homeStatusBarViewBinder = this.f$3;
        NotificationIconContainerStatusBarViewBinder notificationIconContainerStatusBarViewBinder = this.f$4;
        ShouldShowForDisplay shouldShowForDisplay = this.f$5;
        NotificationIconAreaBinder notificationIconAreaBinder = this.f$6;
        ConnectedDisplaysStatusBarNotificationIconViewStore.Factory factory = this.f$7;
        ClockViewModel.Factory factory2 = this.f$8;
        DarkIconManager.Factory factory3 = this.f$9;
        TintedIconManager.Factory factory4 = this.f$10;
        HeadlineViewModel.Factory factory5 = this.f$11;
        Headline headline = this.f$12;
        StatusBarIconController statusBarIconController = this.f$13;
        DarkIconDispatcher darkIconDispatcher = this.f$14;
        SystemStatusEventAnimationInteractor systemStatusEventAnimationInteractor = this.f$15;
        StatusBarRegionSamplingViewModel.Factory factory6 = this.f$16;
        Function1 function1 = this.f$17;
        Modifier modifier = this.f$18;
        int i = this.f$19;
        int i2 = this.f$20;
        int i3 = this.f$21;
        ((Integer) obj2).intValue();
        StatusBarRootKt.StatusBarRoot(viewGroup, windowRootView, homeStatusBarViewModelFactory, homeStatusBarViewBinder, notificationIconContainerStatusBarViewBinder, shouldShowForDisplay, notificationIconAreaBinder, factory, factory2, factory3, factory4, factory5, headline, statusBarIconController, darkIconDispatcher, systemStatusEventAnimationInteractor, factory6, function1, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
