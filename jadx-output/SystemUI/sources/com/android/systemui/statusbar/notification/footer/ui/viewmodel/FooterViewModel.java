package com.android.systemui.statusbar.notification.footer.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.util.ui.AnimatedValueKt;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FooterViewModel {
    private final FooterButtonViewModel clearAllButton;
    private final Flow clearAllButtonVisible;
    private final Flow historyButtonVisible;
    private final StateFlow isBlurSupported;
    private final FooterButtonViewModel manageOrHistoryButton;
    private final Lazy manageOrHistoryButtonClick$delegate;
    private final Flow manageOrHistoryButtonText;
    private final FooterMessageViewModel message;
    private final Flow settingsButtonVisible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        FooterViewModel create();
    }

    public FooterViewModel(ActiveNotificationsInteractor activeNotificationsInteractor, NotificationSettingsInteractor notificationSettingsInteractor, SeenNotificationsInteractor seenNotificationsInteractor, ShadeInteractor shadeInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
        FooterMessageViewModel footerMessageViewModel = new FooterMessageViewModel(R.string.unlock_to_see_notif_text, R.drawable.ic_friction_lock_closed, seenNotificationsInteractor.getHasFilteredOutSeenNotifications());
        this.message = footerMessageViewModel;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowCombine(activeNotificationsInteractor.getHasClearableNotifications(), footerMessageViewModel.isVisible(), new FooterViewModel$clearAllButtonVisible$1(3, null)));
        this.clearAllButtonVisible = flowDistinctUntilChanged;
        this.clearAllButton = new FooterButtonViewModel(FlowKt.flowOf(Integer.valueOf(R.string.clear_all_notifications_text)), FlowKt.flowOf(Integer.valueOf(R.string.accessibility_clear_all)), AnimatedValueKt.toAnimatedValueFlow(com.android.systemui.util.kotlin.FlowKt.sample(flowDistinctUntilChanged, FlowKt.onStart(FlowKt.combine(shadeInteractor.isShadeFullyExpanded(), shadeInteractor.isShadeTouchable(), FooterViewModel$clearAllButton$3.INSTANCE), new FooterViewModel$clearAllButton$4(2, null)), new FooterViewModel$clearAllButton$5(3, null))));
        Flow flowIsVisible = footerMessageViewModel.isVisible();
        FooterViewModel$special$$inlined$map$1 footerViewModel$special$$inlined$map$1 = new FooterViewModel$special$$inlined$map$1(0);
        footerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsVisible;
        VarHandle.storeStoreFence();
        this.settingsButtonVisible = footerViewModel$special$$inlined$map$1;
        Flow flowIsVisible2 = footerMessageViewModel.isVisible();
        FooterViewModel$special$$inlined$map$1 footerViewModel$special$$inlined$map$12 = new FooterViewModel$special$$inlined$map$1(2);
        footerViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowIsVisible2;
        VarHandle.storeStoreFence();
        this.historyButtonVisible = footerViewModel$special$$inlined$map$12;
        FooterViewModel$$ExternalSyntheticLambda0 footerViewModel$$ExternalSyntheticLambda0 = new FooterViewModel$$ExternalSyntheticLambda0();
        footerViewModel$$ExternalSyntheticLambda0.f$0 = notificationSettingsInteractor;
        VarHandle.storeStoreFence();
        this.manageOrHistoryButtonClick$delegate = LazyKt__LazyJVMKt.lazy(footerViewModel$$ExternalSyntheticLambda0);
        this.isBlurSupported = windowRootViewBlurInteractor.isBlurCurrentlySupported();
        Flow flowIsNotificationHistoryEnabled = notificationSettingsInteractor.isNotificationHistoryEnabled();
        FooterViewModel$special$$inlined$map$1 footerViewModel$special$$inlined$map$13 = new FooterViewModel$special$$inlined$map$1(3);
        footerViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowIsNotificationHistoryEnabled;
        VarHandle.storeStoreFence();
        this.manageOrHistoryButtonText = footerViewModel$special$$inlined$map$13;
        Flow flowIsVisible3 = footerMessageViewModel.isVisible();
        FooterViewModel$special$$inlined$map$1 footerViewModel$special$$inlined$map$14 = new FooterViewModel$special$$inlined$map$1(4);
        footerViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = flowIsVisible3;
        VarHandle.storeStoreFence();
        this.manageOrHistoryButton = new FooterButtonViewModel(footerViewModel$special$$inlined$map$13, footerViewModel$special$$inlined$map$13, footerViewModel$special$$inlined$map$14);
    }

    public final FooterButtonViewModel getClearAllButton() {
        return this.clearAllButton;
    }

    public final Flow getHistoryButtonVisible() {
        return this.historyButtonVisible;
    }

    public final FooterButtonViewModel getManageOrHistoryButton() {
        return this.manageOrHistoryButton;
    }

    public final Flow getManageOrHistoryButtonClick() {
        return (Flow) this.manageOrHistoryButtonClick$delegate.getValue();
    }

    public final FooterMessageViewModel getMessage() {
        return this.message;
    }

    public final Flow getSettingsButtonVisible() {
        return this.settingsButtonVisible;
    }

    public final StateFlow isBlurSupported() {
        return this.isBlurSupported;
    }
}
