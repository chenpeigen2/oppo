package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.R;
import com.android.systemui.clock.ui.viewmodel.ClockViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.notification.NotificationIconAreaBinder;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.DarkIconManager;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarIconBlockListBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarTouchExclusionRegionBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SystemStatusIconsLayoutHelper;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.statusbar.policy.ShouldShowForDisplay;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarRootKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ ViewGroup f$0;
    public /* synthetic */ ShouldShowForDisplay f$1;
    public /* synthetic */ NotificationIconAreaBinder f$10;
    public /* synthetic */ NotificationIconContainerStatusBarViewBinder f$11;
    public /* synthetic */ StatusBarRegionSamplingViewModel.Factory f$12;
    public /* synthetic */ HomeStatusBarViewBinder f$13;
    public /* synthetic */ SystemStatusEventAnimationInteractor f$14;
    public /* synthetic */ Function1 f$15;
    public /* synthetic */ ClockViewModel.Factory f$2;
    public /* synthetic */ HomeStatusBarViewModel f$3;
    public /* synthetic */ NotificationIconContainerViewBinder.IconViewStore f$4;
    public /* synthetic */ AppHandlesViewModel f$5;
    public /* synthetic */ Ref$ObjectRef f$6;
    public /* synthetic */ DarkIconManager.Factory f$7;
    public /* synthetic */ DarkIconDispatcher f$8;
    public /* synthetic */ StatusBarIconController f$9;

    /* JADX WARN: Type inference failed for: r4v4, types: [T, kotlinx.coroutines.DisposableHandle] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewGroup viewGroup = this.f$0;
        ShouldShowForDisplay shouldShowForDisplay = this.f$1;
        ClockViewModel.Factory factory = this.f$2;
        HomeStatusBarViewModel homeStatusBarViewModel = this.f$3;
        NotificationIconContainerViewBinder.IconViewStore iconViewStore = this.f$4;
        AppHandlesViewModel appHandlesViewModel = this.f$5;
        Ref$ObjectRef ref$ObjectRef = this.f$6;
        DarkIconManager.Factory factory2 = this.f$7;
        DarkIconDispatcher darkIconDispatcher = this.f$8;
        StatusBarIconController statusBarIconController = this.f$9;
        NotificationIconAreaBinder notificationIconAreaBinder = this.f$10;
        NotificationIconContainerStatusBarViewBinder notificationIconContainerStatusBarViewBinder = this.f$11;
        StatusBarRegionSamplingViewModel.Factory factory3 = this.f$12;
        HomeStatusBarViewBinder homeStatusBarViewBinder = this.f$13;
        SystemStatusEventAnimationInteractor systemStatusEventAnimationInteractor = this.f$14;
        Function1 function1 = this.f$15;
        Context context = (Context) obj;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        PhoneStatusBarView phoneStatusBarView = (PhoneStatusBarView) layoutInflaterFrom.inflate(R.layout.status_bar, viewGroup, false);
        LinearLayout linearLayout = (LinearLayout) phoneStatusBarView.requireViewById(R.id.status_bar_start_side_except_heads_up);
        View viewRequireViewById = phoneStatusBarView.requireViewById(R.id.status_bar_start_side_container);
        Clock clock = (Clock) phoneStatusBarView.requireViewById(R.id.clock);
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        shouldShowForDisplay.getShowDate();
        composeView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        StatusBarRootKt$$ExternalSyntheticLambda6 statusBarRootKt$$ExternalSyntheticLambda6 = new StatusBarRootKt$$ExternalSyntheticLambda6();
        statusBarRootKt$$ExternalSyntheticLambda6.f$0 = homeStatusBarViewModel;
        statusBarRootKt$$ExternalSyntheticLambda6.f$1 = viewRequireViewById;
        statusBarRootKt$$ExternalSyntheticLambda6.f$2 = clock;
        statusBarRootKt$$ExternalSyntheticLambda6.f$4 = factory;
        statusBarRootKt$$ExternalSyntheticLambda6.f$5 = context;
        statusBarRootKt$$ExternalSyntheticLambda6.f$6 = appHandlesViewModel;
        statusBarRootKt$$ExternalSyntheticLambda6.f$7 = iconViewStore;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(873248091, true, statusBarRootKt$$ExternalSyntheticLambda6));
        linearLayout.addView(composeView, linearLayout.indexOfChild(linearLayout.findViewById(R.id.notification_icon_area)));
        ref$ObjectRef.element = HomeStatusBarTouchExclusionRegionBinder.INSTANCE.bind(phoneStatusBarView, appHandlesViewModel);
        phoneStatusBarView.requireViewById(R.id.ongoing_activity_chip_primary).setVisibility(8);
        ViewGroup viewGroup2 = (ViewGroup) phoneStatusBarView.requireViewById(R.id.notification_icon_area);
        layoutInflaterFrom.inflate(R.layout.notification_icon_area, viewGroup2, true);
        NotificationIconContainer notificationIconContainer = (NotificationIconContainer) phoneStatusBarView.requireViewById(R.id.notificationIcons);
        StatusIconContainer statusIconContainer = (StatusIconContainer) phoneStatusBarView.requireViewById(R.id.statusIcons);
        HomeStatusBarIconBlockListBinder.INSTANCE.bind(statusIconContainer, factory2.create(statusIconContainer, StatusBarLocation.HOME, darkIconDispatcher), homeStatusBarViewModel.getIconBlockList(), statusBarIconController);
        SystemStatusIconsLayoutHelper.configurePaddingForNewStatusBarIcons((LinearLayout) phoneStatusBarView.requireViewById(R.id.statusIcons));
        if (shouldShowForDisplay.getShowNotify() && notificationIconAreaBinder.bindWhileAttached(viewGroup2, context.getDisplayId()) == null) {
            notificationIconContainerStatusBarViewBinder.bindWhileAttached(notificationIconContainer, context.getDisplayId());
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(phoneStatusBarView, null, new StatusBarRootKt$bindRegionSamplingViewModel$1(phoneStatusBarView, factory3, context.getDisplayId(), null), 3);
        homeStatusBarViewBinder.bind(context.getDisplayId(), phoneStatusBarView, homeStatusBarViewModel, new StatusBarRootKt$StatusBarRoot$3$1$1(1, systemStatusEventAnimationInteractor, SystemStatusEventAnimationInteractor.class, "animateStatusBarContentForChipEnter", "animateStatusBarContentForChipEnter(Landroid/view/View;)V", 0), new StatusBarRootKt$StatusBarRoot$3$1$2(1, systemStatusEventAnimationInteractor, SystemStatusEventAnimationInteractor.class, "animateStatusBarContentForChipExit", "animateStatusBarContentForChipExit(Landroid/view/View;)V", 0), null);
        function1.invoke(phoneStatusBarView);
        return phoneStatusBarView;
    }
}
