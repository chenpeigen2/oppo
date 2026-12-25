package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.content.res.Resources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.AlwaysOnDisplayNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.util.ui.AnimatedValue;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AodNotificationIconsSection extends KeyguardSection {
    private final ConfigurationState configurationState;
    private final Context context;
    private final StatusBarIconViewBindingFailureTracker iconBindingFailureTracker;
    public NotificationIconContainer nic;
    private final AlwaysOnDisplayNotificationIconViewStore nicAodIconViewStore;
    private final NotificationIconContainerAlwaysOnDisplayViewModel nicAodViewModel;
    private DisposableHandle nicBindingDisposable;
    private final KeyguardRootViewModel rootViewModel;
    private final ShadeModeInteractor shadeModeInteractor;
    private final SystemBarUtilsState systemBarUtilsState;

    public AodNotificationIconsSection(Context context, ConfigurationState configurationState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, AlwaysOnDisplayNotificationIconViewStore alwaysOnDisplayNotificationIconViewStore, SystemBarUtilsState systemBarUtilsState, KeyguardRootViewModel keyguardRootViewModel, ShadeModeInteractor shadeModeInteractor) {
        this.context = context;
        this.configurationState = configurationState;
        this.iconBindingFailureTracker = statusBarIconViewBindingFailureTracker;
        this.nicAodViewModel = notificationIconContainerAlwaysOnDisplayViewModel;
        this.nicAodIconViewStore = alwaysOnDisplayNotificationIconViewStore;
        this.systemBarUtilsState = systemBarUtilsState;
        this.rootViewModel = keyguardRootViewModel;
        this.shadeModeInteractor = shadeModeInteractor;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void addViews(ConstraintLayout constraintLayout) {
        NotificationIconContainer notificationIconContainer = new NotificationIconContainer(this.context, null);
        notificationIconContainer.setId(R.id.aod_notification_icon_container);
        notificationIconContainer.setPaddingRelative(notificationIconContainer.getResources().getDimensionPixelSize(R.dimen.below_clock_padding_start_icons), 0, notificationIconContainer.getResources().getDimensionPixelOffset(R.dimen.shelf_icon_container_padding), 0);
        notificationIconContainer.setVisibility(4);
        this.nic = notificationIconContainer;
        constraintLayout.addView(notificationIconContainer);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void applyConstraints(ConstraintSet constraintSet) throws Resources.NotFoundException {
        Object value;
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_status_view_bottom_margin);
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal);
        int dimensionPixelSize3 = this.context.getResources().getDimensionPixelSize(R.dimen.notification_shelf_height);
        AnimatedValue animatedValue = (AnimatedValue) this.rootViewModel.isNotifIconContainerVisible().getValue();
        boolean zBooleanValue = ((Boolean) this.shadeModeInteractor.isFullWidthShade().getValue()).booleanValue();
        constraintSet.connect(R.id.aod_notification_icon_container, 3, AodPromotedNotificationSection.Companion.getViewId(), 4, dimensionPixelSize);
        constraintSet.setGoneMargin(R.id.aod_notification_icon_container, 4, dimensionPixelSize);
        if (animatedValue instanceof AnimatedValue.Animating) {
            value = ((AnimatedValue.Animating) animatedValue).getValue();
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
        }
        constraintSet.setVisibility(R.id.aod_notification_icon_container, ((Boolean) value).booleanValue() ? 0 : 8);
        if (zBooleanValue) {
            constraintSet.connect(R.id.aod_notification_icon_container, 6, 0, 6, dimensionPixelSize2);
        }
        constraintSet.connect(R.id.aod_notification_icon_container, 7, 0, 7, dimensionPixelSize2);
        constraintSet.constrainHeight(R.id.aod_notification_icon_container, dimensionPixelSize3);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void bindData(ConstraintLayout constraintLayout) {
        DisposableHandle disposableHandle = this.nicBindingDisposable;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        NotificationIconContainer notificationIconContainer = this.nic;
        if (notificationIconContainer == null) {
            notificationIconContainer = null;
        }
        this.nicBindingDisposable = NotificationIconContainerViewBinder.bindWhileAttached(notificationIconContainer, this.nicAodViewModel, this.configurationState, this.systemBarUtilsState, this.iconBindingFailureTracker, this.nicAodIconViewStore);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public void removeViews(ConstraintLayout constraintLayout) {
        ExtensionsKt.removeView(constraintLayout, R.id.aod_notification_icon_container);
        DisposableHandle disposableHandle = this.nicBindingDisposable;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
    }
}
