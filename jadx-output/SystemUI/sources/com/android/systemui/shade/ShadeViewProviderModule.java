package com.android.systemui.shade;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.keyguard.logging.ScrimLogger;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthRippleView;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel;
import com.android.systemui.privacy.AbstractOngoingPrivacyChip;
import com.android.systemui.scene.ui.view.SceneJankMonitor;
import com.android.systemui.scene.ui.view.SceneTransitionLatencyMonitor;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.scene.ui.view.WindowRootViewKeyEventHandler;
import com.android.systemui.scene.ui.viewmodel.SceneContainerViewModel;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.NotificationInsetsController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.TapAgainView;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import javax.inject.Provider;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ShadeViewProviderModule {
    public static final String CAPSULE_MASK_VIEW = "capsule_mask_view";
    public static final Companion Companion = new Companion();
    public static final String IMMERSED_MASK_VIEW = "immersed_mask_view";
    public static final String LOW_LIGHT_CONTAINER = "low_light_animation_container";
    public static final String SHADE_HEADER = "large_screen_shade_header";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AuthRippleView providesAuthRippleView(NotificationShadeWindowView notificationShadeWindowView) {
            return (AuthRippleView) notificationShadeWindowView.requireViewById(R.id.auth_ripple);
        }

        public final CombinedShadeHeadersConstraintManager providesCombinedShadeHeadersConstraintManager() {
            return CombinedShadeHeadersConstraintManagerImpl.INSTANCE;
        }

        public final KeyguardRootView providesKeyguardRootView(NotificationShadeWindowView notificationShadeWindowView) {
            KeyguardRootView keyguardRootView = (KeyguardRootView) notificationShadeWindowView.requireViewById(R.id.keyguard_root_view);
            keyguardRootView.getClass();
            int childCount = keyguardRootView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = keyguardRootView.getChildAt(i);
                if (childAt.getId() == -1) {
                    Log.e("ShadeViewProviderModule", "no id: " + childAt);
                    childAt.setId(View.generateViewId());
                }
            }
            return keyguardRootView;
        }

        public final LightRevealScrim providesLightRevealScrim(NotificationShadeWindowView notificationShadeWindowView, ScrimLogger scrimLogger) {
            LightRevealScrim lightRevealScrim = (LightRevealScrim) notificationShadeWindowView.requireViewById(R.id.light_reveal_scrim);
            lightRevealScrim.setScrimLogger(scrimLogger);
            return lightRevealScrim;
        }

        public final FrameLayout providesLowLightAnimationContainer(NotificationShadeWindowView notificationShadeWindowView) {
            return (FrameLayout) notificationShadeWindowView.requireViewById(R.id.low_light_animation_container);
        }

        public final NotificationPanelView providesNotificationPanelView(NotificationShadeWindowView notificationShadeWindowView) {
            return (NotificationPanelView) notificationShadeWindowView.requireViewById(R.id.notification_panel);
        }

        public final NotificationShadeWindowView providesNotificationShadeWindowView(WindowRootView windowRootView) {
            return (NotificationShadeWindowView) windowRootView;
        }

        public final NotificationStackScrollLayout providesNotificationStackScrollLayout(NotificationShadeWindowView notificationShadeWindowView) {
            return (NotificationStackScrollLayout) notificationShadeWindowView.requireViewById(R.id.notification_stack_scroller);
        }

        public final NotificationsQuickSettingsContainer providesNotificationsQuickSettingsContainer(NotificationShadeWindowView notificationShadeWindowView) {
            return (NotificationsQuickSettingsContainer) notificationShadeWindowView.requireViewById(R.id.notification_container_parent);
        }

        public final AbstractOngoingPrivacyChip providesOngoingPrivacyChip(View view) {
            return (AbstractOngoingPrivacyChip) view.requireViewById(R.id.privacy_chip);
        }

        public final SharedNotificationContainer providesSharedNotificationContainer(NotificationShadeWindowView notificationShadeWindowView) {
            return (SharedNotificationContainer) notificationShadeWindowView.requireViewById(R.id.shared_notification_container);
        }

        public final StatusIconContainer providesStatusIconContainer(View view) {
            return (StatusIconContainer) view.requireViewById(R.id.statusIcons);
        }

        public final TapAgainView providesTapAgainView(NotificationPanelView notificationPanelView) {
            return (TapAgainView) notificationPanelView.requireViewById(R.id.shade_falsing_tap_again);
        }

        @SuppressLint({"InflateParams"})
        public final WindowRootView providesWindowRootView(LayoutInflater layoutInflater, SceneContainerViewModel.Factory factory, Provider provider, Provider provider2, Provider provider3, NotificationInsetsController notificationInsetsController, Provider provider4, SceneJankMonitor.Factory factory2, SceneTransitionLatencyMonitor sceneTransitionLatencyMonitor, WindowRootViewKeyEventHandler windowRootViewKeyEventHandler, TintedIconManager.Factory factory3, AuthRippleScrimViewModel.Factory factory4) {
            WindowRootView windowRootView = (WindowRootView) layoutInflater.inflate(R.layout.super_notification_shade, (ViewGroup) null);
            if (windowRootView != null) {
                return windowRootView;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Window root view could not be properly inflated");
            return null;
        }
    }
}
