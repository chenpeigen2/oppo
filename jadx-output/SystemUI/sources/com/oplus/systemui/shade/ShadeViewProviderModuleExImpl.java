package com.oplus.systemui.shade;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView;
import com.oplus.systemui.keyguard.ui.view.OplusKeyguardBottomAreaView;
import com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock;
import com.oplus.systemui.keyguard.view.OplusKgdImmersiveLockMaskView;
import com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic.PictorialEngineContainer;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout;
import com.oplus.systemui.keyguard.wallpaper.uiengine.KeyguardEngineContainer;
import com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveBgContainer;
import com.oplus.systemui.separate.OplusPanelViewPager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.keyguard.view.OplusKeyguardTipsView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ShadeViewProviderModuleExImpl {
    public static final Companion Companion = new Companion();
    public static final String KGD_BOTTOM_TIPS_HOST = "kgd_bottom_tips_host";
    private static final String TAG = "ShadeViewProviderModuleExImpl";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public final PictorialMessageView provideGLPictorialMessageView(FrameLayout frameLayout, NotificationShadeWindowView notificationShadeWindowView, PictorialMediator pictorialMediator) {
            PictorialMessageView shadeViewProviderModuleExImpl$Companion$createGonePictorialMessageView$1;
            PictorialBottomViewHelper pictorialBottomViewHelper;
            Context context = notificationShadeWindowView.getContext();
            PictorialFactory pictorialFactory = pictorialMediator.getPictorialFactory();
            if (pictorialFactory == null || (pictorialBottomViewHelper = pictorialFactory.getPictorialBottomViewHelper()) == null || (shadeViewProviderModuleExImpl$Companion$createGonePictorialMessageView$1 = pictorialBottomViewHelper.createPictorialMessageView(context)) == null) {
                context.getClass();
                shadeViewProviderModuleExImpl$Companion$createGonePictorialMessageView$1 = new ShadeViewProviderModuleExImpl$Companion$createGonePictorialMessageView$1(context);
                shadeViewProviderModuleExImpl$Companion$createGonePictorialMessageView$1.setVisibility(8);
                KgdLogUtil.w(ShadeViewProviderModuleExImpl.TAG, "PictorialFactory unavailable, GL tips will not show");
            }
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportOplusGLPictorial) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 80;
                shadeViewProviderModuleExImpl$Companion$createGonePictorialMessageView$1.setLayoutParams(layoutParams);
                shadeViewProviderModuleExImpl$Companion$createGonePictorialMessageView$1.setVisibility(8);
                frameLayout.addView(shadeViewProviderModuleExImpl$Companion$createGonePictorialMessageView$1, 0);
            }
            return shadeViewProviderModuleExImpl$Companion$createGonePictorialMessageView$1;
        }

        public final FrameLayout provideKgdBottomTipsHostContainer(NotificationShadeWindowView notificationShadeWindowView) {
            return (FrameLayout) notificationShadeWindowView.findViewById(R.id.keyguard_bottom_tips_host);
        }

        public final OplusPanelViewPager providePanelViewPager(NotificationShadeWindowView notificationShadeWindowView) {
            return (OplusPanelViewPager) notificationShadeWindowView.requireViewById(R.id.panel_view_pager);
        }

        public final OplusImmersiveBgContainer providerImmersiveBgContainer(NotificationPanelView notificationPanelView) {
            OplusImmersiveBgContainer oplusImmersiveBgContainer = (OplusImmersiveBgContainer) notificationPanelView.findViewById(R.id.oplus_capsule_immersive_bg_container);
            if (oplusImmersiveBgContainer != null) {
                return oplusImmersiveBgContainer;
            }
            return new OplusImmersiveBgContainer(notificationPanelView.getContext(), null, 0, 6, null);
        }

        public final OplusKeyguardBottomAreaView providerKeyguardBottomAreaView(NotificationPanelView notificationPanelView) {
            OplusKeyguardBottomAreaView oplusKeyguardBottomAreaView = (OplusKeyguardBottomAreaView) notificationPanelView.findViewById(R.id.keyguard_bottom_area);
            return oplusKeyguardBottomAreaView == null ? new OplusKeyguardBottomAreaView(notificationPanelView.getContext(), null, 0, 0, 14, null) : oplusKeyguardBottomAreaView;
        }

        public final KeyguardEngineContainer providerKeyguardEngineContainer(NotificationPanelView notificationPanelView) {
            KeyguardEngineContainer keyguardEngineContainer = (KeyguardEngineContainer) notificationPanelView.findViewById(R.id.keyguard_plugin_container);
            return keyguardEngineContainer == null ? new KeyguardEngineContainer(notificationPanelView.getContext()) : keyguardEngineContainer;
        }

        public final PictorialEngineContainer providerKeyguardPictorialContainer(NotificationShadeWindowView notificationShadeWindowView) {
            PictorialEngineContainer pictorialEngineContainer = new PictorialEngineContainer(notificationShadeWindowView.getContext());
            pictorialEngineContainer.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            return pictorialEngineContainer;
        }

        public final KeyguardSliderLayout providerKeyguardSliderLayout(NotificationPanelView notificationPanelView) {
            return (KeyguardSliderLayout) notificationPanelView.findViewById(R.id.keyguard_slider_layout);
        }

        public final CustomOplusKeyguardStyleClock providerKeyguardStyleClock(NotificationPanelView notificationPanelView) {
            CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = (CustomOplusKeyguardStyleClock) notificationPanelView.findViewById(R.id.keyguard_style_clock);
            return customOplusKeyguardStyleClock == null ? new CustomOplusKeyguardStyleClock(notificationPanelView.getContext(), null, 0, 6, null) : customOplusKeyguardStyleClock;
        }

        public final OplusKeyguardTipsView providerKeyguardTipsView(FrameLayout frameLayout, NotificationShadeWindowView notificationShadeWindowView) {
            OplusKeyguardTipsView oplusKeyguardTipsView = (OplusKeyguardTipsView) LayoutInflater.from(notificationShadeWindowView.getContext().getApplicationContext()).inflate(R.layout.kgd_oplus_tips_view, (ViewGroup) frameLayout, false);
            oplusKeyguardTipsView.setVisibility(8);
            frameLayout.addView(oplusKeyguardTipsView);
            return oplusKeyguardTipsView;
        }

        public final OplusKeyguardGradientMaskView providerKgdCapsuleMaskView(NotificationShadeWindowView notificationShadeWindowView) {
            OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView = (OplusKeyguardGradientMaskView) notificationShadeWindowView.findViewById(R.id.oplus_kgd_capsule_mask);
            if (oplusKeyguardGradientMaskView != null) {
                return oplusKeyguardGradientMaskView;
            }
            return new OplusKeyguardGradientMaskView(notificationShadeWindowView.getContext(), null, 0, 6, null);
        }

        public final OplusKeyguardGradientMaskView providerKgdImmersedMaskView(NotificationShadeWindowView notificationShadeWindowView) {
            OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView = (OplusKeyguardGradientMaskView) notificationShadeWindowView.findViewById(R.id.oplus_kgd_immersed_mask);
            if (oplusKeyguardGradientMaskView != null) {
                return oplusKeyguardGradientMaskView;
            }
            return new OplusKeyguardGradientMaskView(notificationShadeWindowView.getContext(), null, 0, 6, null);
        }

        public final OplusKgdImmersiveLockMaskView providerKgdImmersiveLockMaskView(NotificationShadeWindowView notificationShadeWindowView) {
            OplusKgdImmersiveLockMaskView oplusKgdImmersiveLockMaskView = (OplusKgdImmersiveLockMaskView) notificationShadeWindowView.findViewById(R.id.immersive_lock_mask_view);
            return oplusKgdImmersiveLockMaskView == null ? new OplusKgdImmersiveLockMaskView(notificationShadeWindowView.getContext(), null, 0, 6, null) : oplusKgdImmersiveLockMaskView;
        }

        public final OplusKgdImmersiveMaskView providerKgdImmersiveMaskView(NotificationShadeWindowView notificationShadeWindowView) {
            return new OplusKgdImmersiveMaskView(notificationShadeWindowView.getContext(), null, 6, 0);
        }

        public final View providesShadeHeaderView(NotificationShadeWindowView notificationShadeWindowView) {
            ViewStub viewStub = (ViewStub) notificationShadeWindowView.requireViewById(R.id.qs_header_stub);
            viewStub.setLayoutResource(R.layout.large_screen_shade_header);
            return viewStub.inflate();
        }
    }
}
