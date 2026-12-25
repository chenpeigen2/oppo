package com.oplus.systemui.separate;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.data.repository.HomeStatusBarComponentsRepository;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.blur.OplusNotificationTiltShiftBlurContainer;
import com.oplus.systemui.notification.blur.OplusNotificationTiltShiftBlurController;
import com.oplus.systemui.qs.widget.OplusQSClock;
import com.oplus.systemui.qs.widget.OplusQSDateView;
import com.oplus.systemui.seamless.FakeType;
import com.oplus.systemui.seamless.OplusFakeViewProvider;
import com.oplus.systemui.seamless.widget.StatusBarFakeFrame;
import com.oplus.systemui.separate.SeparatePanelAnimation;
import com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManager;
import com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda1;
import com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManagerImpl;
import com.oplus.systemui.statusbar.seeding.IScaledAncestorView;
import com.oplus.systemui.statusbar.seeding.ScaleChangedListener;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSimpleQSFakeController implements ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String SETTINGS_KEY = "display_density_index_manual";
    private static final String TAG = "OplusSimpleQSFakeController";
    public float clockScaleFactor;
    private final ConfigurationController configurationController;
    private final Context context;
    private final OplusSimpleQSFakeController$elementShowStateChangeListener$1 elementShowStateChangeListener;
    public float extraSimpleQSFootTYFractionMapping;
    private FrameLayout fakeCarrierContainer;
    private FrameLayout fakeClockViewContainer;
    private FrameLayout fakeDynamicIconsContainer;
    private FrameLayout fakeNotificationContainer;
    private FrameLayout fakeStatusBarIconsContainer;
    public float fakeToClockTranslationX;
    public float fakeToClockTranslationY;
    public float fakeToDateViewTranslationX;
    public float fakeToDateViewTranslationY;
    public float fakeToEndStatusBarTranslationX;
    public float fakeToEndStatusBarTranslationY;
    public float fakeToNotificationTranslationX;
    private final PanelAnimationEx.ExpandedFractionChangeListener fractionChangeListener;
    private final HomeStatusBarComponentsRepository homeStatusBarComponentsRepository;
    public boolean isFakeClockGone;
    public boolean isLargeDisplay;
    private final View.OnLayoutChangeListener layoutChangedListener;
    private final LogBuffer logBuffer;
    public float nitzTranslationX;
    private final Lazy notificationShadeWindowViewController;
    private ViewGroup oplusButtonContainer;
    private ViewGroup oplusButtonContainerParent;
    private final OplusFakeViewProvider oplusFakeViewProvider;
    private ViewGroup oplusHeaderContainer;
    private ViewGroup oplusQSFakeContainer;
    private ViewGroup oplusQSFakeFixedContainer;
    private View oplusQSFrame;
    private OplusQSSimpleHeader oplusQSSimpleHeader;
    private ViewGroup oplusSimpleQsContainer;
    private ViewGroup oplusStatusBarIconContainer;
    private ViewGroup oplusSubHeader;
    private final PanelAnimationEx panelAnimationEx;
    public float panelThreshold;
    private final PanelAnimationEx.PanelTranslationYChangeListener panelTranslationYChangeListener;
    public float qsSettingsButtonViewTranslationX;
    public float qsSettingsButtonViewTranslationY;
    private final Lazy separateNotificationAndQSEx;
    public boolean shouldShowFirstElement;
    public boolean shouldShowFixedElement;
    private final SysuiStatusBarStateController statusBarStateController;
    private final View.OnLayoutChangeListener statusIconsLayoutListener;
    public float statusbarClockPadding;
    public float systemFontScale;
    private final ScaleChangedListener systemIconsScaleChangedListener;
    private final Lazy tiltShiftBlurController;
    private final NotificationPanelChildAppearAnimationManager appearAnimationManager = NotificationPanelChildAppearAnimationManager.Companion.create(true);
    public boolean isUpdateFakeViewLocation = true;
    public boolean updateExtraSimpleQSFootTYFraction = true;
    public float lastExtraFootFractionTemp = Float.NaN;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static Unit $r8$lambda$1xfwNsF4p8YYMupnamCa8Cgizmg(OplusSimpleQSFakeController oplusSimpleQSFakeController, float f) {
        FrameLayout frameLayout = oplusSimpleQSFakeController.fakeClockViewContainer;
        if (frameLayout != null) {
            frameLayout.setTransitionAlpha(f);
        }
        FrameLayout frameLayout2 = oplusSimpleQSFakeController.fakeStatusBarIconsContainer;
        if (frameLayout2 != null) {
            frameLayout2.setTransitionAlpha(f);
        }
        FrameLayout frameLayout3 = oplusSimpleQSFakeController.fakeDynamicIconsContainer;
        if (frameLayout3 != null) {
            frameLayout3.setTransitionAlpha(f);
        }
        FrameLayout frameLayout4 = oplusSimpleQSFakeController.fakeNotificationContainer;
        if (frameLayout4 != null) {
            frameLayout4.setTransitionAlpha(f);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$ME_AiNyFMpdfsPQVV9YmpTXHR2w(OplusSimpleQSFakeController oplusSimpleQSFakeController, float f) {
        FrameLayout frameLayout;
        if (oplusSimpleQSFakeController.oplusFakeViewProvider.getSimpleFakeView(FakeType.FAKE_CARRIER).shouldAnimation() && (frameLayout = oplusSimpleQSFakeController.fakeCarrierContainer) != null) {
            frameLayout.setTransitionAlpha(f);
        }
        if (oplusSimpleQSFakeController.isNotSupportSeamlessTransfer()) {
            FrameLayout frameLayout2 = oplusSimpleQSFakeController.fakeClockViewContainer;
            if (frameLayout2 != null) {
                frameLayout2.setTransitionAlpha(f);
            }
            FrameLayout frameLayout3 = oplusSimpleQSFakeController.fakeStatusBarIconsContainer;
            if (frameLayout3 != null) {
                frameLayout3.setTransitionAlpha(f);
            }
            FrameLayout frameLayout4 = oplusSimpleQSFakeController.fakeDynamicIconsContainer;
            if (frameLayout4 != null) {
                frameLayout4.setTransitionAlpha(f);
            }
            FrameLayout frameLayout5 = oplusSimpleQSFakeController.fakeNotificationContainer;
            if (frameLayout5 != null) {
                frameLayout5.setTransitionAlpha(f);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$O2f1BykaRjBeM_NuJCmRgYOj2SY(OplusSimpleQSFakeController oplusSimpleQSFakeController, float f) {
        FrameLayout frameLayout;
        if (oplusSimpleQSFakeController.oplusFakeViewProvider.getSimpleFakeView(FakeType.FAKE_CARRIER).shouldAnimation() && (frameLayout = oplusSimpleQSFakeController.fakeCarrierContainer) != null) {
            frameLayout.setTransitionAlpha(f);
        }
        if (oplusSimpleQSFakeController.isNotSupportSeamlessTransfer()) {
            FrameLayout frameLayout2 = oplusSimpleQSFakeController.fakeClockViewContainer;
            if (frameLayout2 != null) {
                frameLayout2.setTransitionAlpha(f);
            }
            FrameLayout frameLayout3 = oplusSimpleQSFakeController.fakeStatusBarIconsContainer;
            if (frameLayout3 != null) {
                frameLayout3.setTransitionAlpha(f);
            }
            FrameLayout frameLayout4 = oplusSimpleQSFakeController.fakeDynamicIconsContainer;
            if (frameLayout4 != null) {
                frameLayout4.setTransitionAlpha(f);
            }
            FrameLayout frameLayout5 = oplusSimpleQSFakeController.fakeNotificationContainer;
            if (frameLayout5 != null) {
                frameLayout5.setTransitionAlpha(f);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$WmYaoVf8c5ZNLJtbdtxQpsd7jbE(OplusSimpleQSFakeController oplusSimpleQSFakeController, float f) {
        FrameLayout frameLayout = oplusSimpleQSFakeController.fakeClockViewContainer;
        if (frameLayout != null) {
            frameLayout.setTransitionAlpha(f);
        }
        FrameLayout frameLayout2 = oplusSimpleQSFakeController.fakeStatusBarIconsContainer;
        if (frameLayout2 != null) {
            frameLayout2.setTransitionAlpha(f);
        }
        FrameLayout frameLayout3 = oplusSimpleQSFakeController.fakeDynamicIconsContainer;
        if (frameLayout3 != null) {
            frameLayout3.setTransitionAlpha(f);
        }
        FrameLayout frameLayout4 = oplusSimpleQSFakeController.fakeNotificationContainer;
        if (frameLayout4 != null) {
            frameLayout4.setTransitionAlpha(f);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$iBfVNmV1JR6Nqi55jaCBN9T_XR8(OplusSimpleQSFakeController oplusSimpleQSFakeController, boolean z) {
        View view = oplusSimpleQSFakeController.oplusQSFrame;
        if (z) {
            if (view != null) {
                view.setTranslationZ(1.0f);
            }
        } else if (view != null) {
            view.setTranslationZ(0.0f);
        }
        return Unit.INSTANCE;
    }

    public OplusSimpleQSFakeController(Context context, PanelAnimationEx panelAnimationEx, SysuiStatusBarStateController sysuiStatusBarStateController, HomeStatusBarComponentsRepository homeStatusBarComponentsRepository, OplusFakeViewProvider oplusFakeViewProvider, ConfigurationController configurationController, Lazy lazy, Lazy lazy2, Lazy lazy3, LogBuffer logBuffer) {
        this.context = context;
        this.panelAnimationEx = panelAnimationEx;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.homeStatusBarComponentsRepository = homeStatusBarComponentsRepository;
        this.oplusFakeViewProvider = oplusFakeViewProvider;
        this.configurationController = configurationController;
        this.separateNotificationAndQSEx = lazy;
        this.notificationShadeWindowViewController = lazy2;
        this.tiltShiftBlurController = lazy3;
        this.logBuffer = logBuffer;
        OplusSimpleQSFakeController$panelTranslationYChangeListener$1 oplusSimpleQSFakeController$panelTranslationYChangeListener$1 = new OplusSimpleQSFakeController$panelTranslationYChangeListener$1();
        oplusSimpleQSFakeController$panelTranslationYChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.panelTranslationYChangeListener = oplusSimpleQSFakeController$panelTranslationYChangeListener$1;
        OplusSimpleQSFakeController$layoutChangedListener$1 oplusSimpleQSFakeController$layoutChangedListener$1 = new OplusSimpleQSFakeController$layoutChangedListener$1(0);
        oplusSimpleQSFakeController$layoutChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutChangedListener = oplusSimpleQSFakeController$layoutChangedListener$1;
        OplusSimpleQSFakeController$fractionChangeListener$1 oplusSimpleQSFakeController$fractionChangeListener$1 = new OplusSimpleQSFakeController$fractionChangeListener$1();
        oplusSimpleQSFakeController$fractionChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.fractionChangeListener = oplusSimpleQSFakeController$fractionChangeListener$1;
        OplusSimpleQSFakeController$elementShowStateChangeListener$1 oplusSimpleQSFakeController$elementShowStateChangeListener$1 = new OplusSimpleQSFakeController$elementShowStateChangeListener$1();
        oplusSimpleQSFakeController$elementShowStateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.elementShowStateChangeListener = oplusSimpleQSFakeController$elementShowStateChangeListener$1;
        OplusSimpleQSFakeController$systemIconsScaleChangedListener$1 oplusSimpleQSFakeController$systemIconsScaleChangedListener$1 = new OplusSimpleQSFakeController$systemIconsScaleChangedListener$1();
        oplusSimpleQSFakeController$systemIconsScaleChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.systemIconsScaleChangedListener = oplusSimpleQSFakeController$systemIconsScaleChangedListener$1;
        OplusSimpleQSFakeController$layoutChangedListener$1 oplusSimpleQSFakeController$layoutChangedListener$12 = new OplusSimpleQSFakeController$layoutChangedListener$1(1);
        oplusSimpleQSFakeController$layoutChangedListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusIconsLayoutListener = oplusSimpleQSFakeController$layoutChangedListener$12;
        configurationController.addCallback(this);
    }

    public static final boolean access$isShadeLockState(OplusSimpleQSFakeController oplusSimpleQSFakeController) {
        return oplusSimpleQSFakeController.statusBarStateController.getCurrentOrUpcomingState() == 2;
    }

    public static final void access$resetQsViewsExpandLocation(OplusSimpleQSFakeController oplusSimpleQSFakeController) {
        ViewGroup nITZContainer;
        ViewGroup nITZContainer2;
        ImageView settingsButton;
        ImageView settingsButton2;
        OplusQSDateView dateView;
        OplusQSDateView dateView2;
        OplusQSClock clockView;
        OplusQSClock clockView2;
        OplusQSSimpleHeader oplusQSSimpleHeader = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader != null && (clockView2 = oplusQSSimpleHeader.getClockView()) != null) {
            clockView2.setTranslationX(0.0f);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader2 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader2 != null && (clockView = oplusQSSimpleHeader2.getClockView()) != null) {
            clockView.setTranslationY(0.0f);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader3 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader3 != null && (dateView2 = oplusQSSimpleHeader3.getDateView()) != null) {
            dateView2.setTranslationX(0.0f);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader4 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader4 != null && (dateView = oplusQSSimpleHeader4.getDateView()) != null) {
            dateView.setTranslationY(0.0f);
        }
        ViewGroup viewGroup = oplusSimpleQSFakeController.oplusStatusBarIconContainer;
        if (viewGroup != null) {
            viewGroup.setTranslationX(0.0f);
        }
        ViewGroup viewGroup2 = oplusSimpleQSFakeController.oplusStatusBarIconContainer;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(0.0f);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader5 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader5 != null && (settingsButton2 = oplusQSSimpleHeader5.getSettingsButton()) != null) {
            settingsButton2.setTranslationX(0.0f);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader6 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader6 != null && (settingsButton = oplusQSSimpleHeader6.getSettingsButton()) != null) {
            settingsButton.setTranslationY(0.0f);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader7 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader7 != null && (nITZContainer2 = oplusQSSimpleHeader7.getNITZContainer()) != null) {
            nITZContainer2.setTranslationX(0.0f);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader8 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader8 != null && (nITZContainer = oplusQSSimpleHeader8.getNITZContainer()) != null) {
            nITZContainer.setTranslationY(0.0f);
        }
        oplusSimpleQSFakeController.updateQSClockScale(1.0f);
    }

    public static final void access$resetfakeViewsStartLocation(OplusSimpleQSFakeController oplusSimpleQSFakeController) {
        FrameLayout frameLayout = oplusSimpleQSFakeController.fakeClockViewContainer;
        if (frameLayout != null) {
            frameLayout.setTranslationX(0.0f);
        }
        FrameLayout frameLayout2 = oplusSimpleQSFakeController.fakeClockViewContainer;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(0.0f);
        }
        FrameLayout frameLayout3 = oplusSimpleQSFakeController.fakeNotificationContainer;
        if (frameLayout3 != null) {
            frameLayout3.setTranslationX(0.0f);
        }
        FrameLayout frameLayout4 = oplusSimpleQSFakeController.fakeNotificationContainer;
        if (frameLayout4 != null) {
            frameLayout4.setTranslationY(0.0f);
        }
        FrameLayout frameLayout5 = oplusSimpleQSFakeController.fakeDynamicIconsContainer;
        if (frameLayout5 != null) {
            frameLayout5.setTranslationX(0.0f);
        }
        FrameLayout frameLayout6 = oplusSimpleQSFakeController.fakeStatusBarIconsContainer;
        if (frameLayout6 != null) {
            frameLayout6.setTranslationX(0.0f);
        }
        FrameLayout frameLayout7 = oplusSimpleQSFakeController.fakeStatusBarIconsContainer;
        if (frameLayout7 != null) {
            frameLayout7.setTranslationY(0.0f);
        }
        oplusSimpleQSFakeController.updateFakeClockScale(0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$updateExtraSimpleQSFootTranslationY(com.oplus.systemui.separate.OplusSimpleQSFakeController r5, float r6) {
        /*
            com.android.systemui.panelanimation.PanelAnimationEx r0 = r5.panelAnimationEx
            boolean r0 = r0.isFirstElementShowing()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L19
            com.oplus.systemui.separate.SeparatePanelAnimation$Companion r0 = com.oplus.systemui.separate.SeparatePanelAnimation.Companion
            float r0 = r0.getExtraSimpleQSFootTranslationY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L17
            r5.resetExtraTakeOverCondition()
        L17:
            r0 = r1
            goto L43
        L19:
            com.oplus.systemui.separate.SeparatePanelAnimation$Companion r0 = com.oplus.systemui.separate.SeparatePanelAnimation.Companion
            float r3 = r0.getExtraSimpleQSFootTranslationY()
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 <= 0) goto L39
            float r3 = r5.lastExtraFootFractionTemp
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L39
            float r3 = r5.lastExtraFootFractionTemp
            r4 = 998445679(0x3b83126f, float:0.004)
            float r3 = r3 + r4
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L39
            r5.resetExtraTakeOverCondition()
            goto L17
        L39:
            float r0 = r0.getExtraSimpleQSFootTranslationY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L42
            goto L17
        L42:
            r0 = 1
        L43:
            r5.lastExtraFootFractionTemp = r6
            if (r0 != 0) goto L48
            goto L6a
        L48:
            boolean r0 = r5.updateExtraSimpleQSFootTYFraction
            if (r0 == 0) goto L59
            r5.updateExtraSimpleQSFootTYFraction = r1
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L53
            goto L57
        L53:
            r0 = 1065353216(0x3f800000, float:1.0)
            float r2 = r0 / r6
        L57:
            r5.extraSimpleQSFootTYFractionMapping = r2
        L59:
            com.oplus.systemui.separate.OplusQSSimpleHeader r0 = r5.oplusQSSimpleHeader
            if (r0 == 0) goto L6a
            com.oplus.systemui.separate.SeparatePanelAnimation$Companion r1 = com.oplus.systemui.separate.SeparatePanelAnimation.Companion
            float r1 = r1.getExtraSimpleQSFootTranslationY()
            float r1 = r1 * r6
            float r5 = r5.extraSimpleQSFootTYFractionMapping
            float r1 = r1 * r5
            r0.setTranslationY(r1)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusSimpleQSFakeController.access$updateExtraSimpleQSFootTranslationY(com.oplus.systemui.separate.OplusSimpleQSFakeController, float):void");
    }

    public static final void access$updateFakeFraction(OplusSimpleQSFakeController oplusSimpleQSFakeController) {
        int i = 0;
        int i2 = 1;
        boolean z = oplusSimpleQSFakeController.statusBarStateController.getState() == 1;
        boolean z2 = oplusSimpleQSFakeController.shouldShowFirstElement;
        boolean z3 = oplusSimpleQSFakeController.shouldShowFixedElement;
        oplusSimpleQSFakeController.shouldShowFirstElement = oplusSimpleQSFakeController.panelAnimationEx.isFirstElementShowing() && !z;
        oplusSimpleQSFakeController.shouldShowFixedElement = oplusSimpleQSFakeController.panelAnimationEx.isFixedElementShowing() && !z;
        if (z2 != oplusSimpleQSFakeController.shouldShowFirstElement) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("updateFakeFraction, shouldShowFirstElement: ", "OplusSimpleQSFakeController-->", "SystemUi--Notification", oplusSimpleQSFakeController.shouldShowFirstElement);
            }
            FrameLayout frameLayout = oplusSimpleQSFakeController.fakeClockViewContainer;
            if (frameLayout != null) {
                boolean z4 = oplusSimpleQSFakeController.shouldShowFirstElement;
                if (!oplusSimpleQSFakeController.isNotSupportSeamlessTransfer()) {
                    if (z4) {
                        oplusSimpleQSFakeController.resetExtraTakeOverCondition();
                        NotificationPanelChildAppearAnimationManager notificationPanelChildAppearAnimationManager = oplusSimpleQSFakeController.appearAnimationManager;
                        OplusSimpleQSFakeController$$ExternalSyntheticLambda1 oplusSimpleQSFakeController$$ExternalSyntheticLambda1 = new OplusSimpleQSFakeController$$ExternalSyntheticLambda1(3);
                        oplusSimpleQSFakeController$$ExternalSyntheticLambda1.f$0 = oplusSimpleQSFakeController;
                        VarHandle.storeStoreFence();
                        NotificationPanelChildAppearAnimationManager.hide$default(notificationPanelChildAppearAnimationManager, frameLayout, true, 0, 0.0f, oplusSimpleQSFakeController$$ExternalSyntheticLambda1, 56);
                    } else {
                        SeparatePanelAnimation.Companion companion = SeparatePanelAnimation.Companion;
                        OplusQSSimpleHeader oplusQSSimpleHeader = oplusSimpleQSFakeController.oplusQSSimpleHeader;
                        companion.setExtraSimpleQSFootTranslationY(oplusQSSimpleHeader != null ? oplusQSSimpleHeader.getTranslationY() : 0.0f);
                        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, Protection$$ExternalSyntheticOutline0.m(companion.getExtraSimpleQSFootTranslationY(), "show fake view, set extraSimpleQSFootTranslationY: "), null, 8);
                        NotificationPanelChildAppearAnimationManager notificationPanelChildAppearAnimationManager2 = oplusSimpleQSFakeController.appearAnimationManager;
                        OplusSimpleQSFakeController$$ExternalSyntheticLambda1 oplusSimpleQSFakeController$$ExternalSyntheticLambda12 = new OplusSimpleQSFakeController$$ExternalSyntheticLambda1(2);
                        oplusSimpleQSFakeController$$ExternalSyntheticLambda12.f$0 = oplusSimpleQSFakeController;
                        VarHandle.storeStoreFence();
                        ((NotificationPanelChildAppearAnimationManagerImpl) notificationPanelChildAppearAnimationManager2).show(frameLayout, true, 0L, 0, (120 & 16) != 0 ? false : true, (120 & 32) != 0 ? 0.0f : 0.0f, new NotificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda1(), oplusSimpleQSFakeController$$ExternalSyntheticLambda12);
                    }
                }
            }
        }
        if (z3 != oplusSimpleQSFakeController.shouldShowFixedElement) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("updateFakeFraction, shouldShowFixedElement: ", "OplusSimpleQSFakeController-->", "SystemUi--Notification", oplusSimpleQSFakeController.shouldShowFixedElement);
            }
            FrameLayout frameLayout2 = oplusSimpleQSFakeController.fakeCarrierContainer;
            if (frameLayout2 != null) {
                boolean z5 = oplusSimpleQSFakeController.shouldShowFixedElement;
                if (oplusSimpleQSFakeController.isNotSupportSeamlessTransfer() || oplusSimpleQSFakeController.oplusFakeViewProvider.getSimpleFakeView(FakeType.FAKE_CARRIER).shouldAnimation()) {
                    NotificationPanelChildAppearAnimationManager notificationPanelChildAppearAnimationManager3 = oplusSimpleQSFakeController.appearAnimationManager;
                    if (z5) {
                        OplusSimpleQSFakeController$$ExternalSyntheticLambda1 oplusSimpleQSFakeController$$ExternalSyntheticLambda13 = new OplusSimpleQSFakeController$$ExternalSyntheticLambda1(i2);
                        oplusSimpleQSFakeController$$ExternalSyntheticLambda13.f$0 = oplusSimpleQSFakeController;
                        VarHandle.storeStoreFence();
                        NotificationPanelChildAppearAnimationManager.hide$default(notificationPanelChildAppearAnimationManager3, frameLayout2, true, 0, 0.0f, oplusSimpleQSFakeController$$ExternalSyntheticLambda13, 56);
                        return;
                    }
                    OplusSimpleQSFakeController$$ExternalSyntheticLambda1 oplusSimpleQSFakeController$$ExternalSyntheticLambda14 = new OplusSimpleQSFakeController$$ExternalSyntheticLambda1(i);
                    oplusSimpleQSFakeController$$ExternalSyntheticLambda14.f$0 = oplusSimpleQSFakeController;
                    VarHandle.storeStoreFence();
                    ((NotificationPanelChildAppearAnimationManagerImpl) notificationPanelChildAppearAnimationManager3).show(frameLayout2, true, 0L, 0, (120 & 16) != 0 ? false : true, (120 & 32) != 0 ? 0.0f : 0.0f, new NotificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda1(), oplusSimpleQSFakeController$$ExternalSyntheticLambda14);
                }
            }
        }
    }

    public static final void access$updateFakeSimpleQSTranslation(OplusSimpleQSFakeController oplusSimpleQSFakeController, float f) {
        FrameLayout frameLayout = oplusSimpleQSFakeController.fakeClockViewContainer;
        if (frameLayout != null) {
            frameLayout.setTranslationX((-oplusSimpleQSFakeController.fakeToClockTranslationX) * f);
        }
        FrameLayout frameLayout2 = oplusSimpleQSFakeController.fakeClockViewContainer;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(oplusSimpleQSFakeController.fakeToClockTranslationY * f);
        }
        FrameLayout frameLayout3 = oplusSimpleQSFakeController.fakeNotificationContainer;
        if (frameLayout3 != null) {
            frameLayout3.setTranslationX((-oplusSimpleQSFakeController.fakeToNotificationTranslationX) * f);
        }
        FrameLayout frameLayout4 = oplusSimpleQSFakeController.fakeNotificationContainer;
        if (frameLayout4 != null) {
            frameLayout4.setTranslationY(oplusSimpleQSFakeController.fakeToClockTranslationY * f);
        }
        FrameLayout frameLayout5 = oplusSimpleQSFakeController.fakeDynamicIconsContainer;
        if (frameLayout5 != null) {
            frameLayout5.setTranslationX((-oplusSimpleQSFakeController.fakeToEndStatusBarTranslationX) * f);
        }
        FrameLayout frameLayout6 = oplusSimpleQSFakeController.fakeStatusBarIconsContainer;
        if (frameLayout6 != null) {
            frameLayout6.setTranslationX((-oplusSimpleQSFakeController.fakeToEndStatusBarTranslationX) * f);
        }
        FrameLayout frameLayout7 = oplusSimpleQSFakeController.fakeStatusBarIconsContainer;
        if (frameLayout7 != null) {
            frameLayout7.setTranslationY(f * oplusSimpleQSFakeController.fakeToEndStatusBarTranslationY);
        }
    }

    public static final void access$updateFakeToStatusBarTranslation(OplusSimpleQSFakeController oplusSimpleQSFakeController) {
        String str;
        String str2;
        float left;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        float left2;
        ImageView settingsButton;
        OplusQSClock clockView;
        ViewGroup nITZContainer;
        OplusQSClock clockView2;
        OplusQSDateView dateView;
        OplusQSClock clockView3;
        oplusSimpleQSFakeController.updateFakeElementLoc();
        oplusSimpleQSFakeController.updateClockPivot$1();
        StatusBarFakeFrame simpleFakeView = oplusSimpleQSFakeController.oplusFakeViewProvider.getSimpleFakeView(FakeType.FAKE_CLOCK);
        StatusBarFakeFrame simpleFakeView2 = oplusSimpleQSFakeController.oplusFakeViewProvider.getSimpleFakeView(FakeType.FAKE_SYSTEM_ICON);
        StatusBarFakeFrame simpleFakeView3 = oplusSimpleQSFakeController.oplusFakeViewProvider.getSimpleFakeView(FakeType.FAKE_NOTIFICATION);
        float fFloatValue = DeviceUtil.isRtl() ? (simpleFakeView.getRealStatusElementParams().getFirst().floatValue() + simpleFakeView.getRealStatusElementLocX()) - oplusSimpleQSFakeController.statusbarClockPadding : oplusSimpleQSFakeController.statusbarClockPadding + simpleFakeView.getRealStatusElementLocX();
        float left3 = oplusSimpleQSFakeController.oplusButtonContainer != null ? r4.getLeft() : 0.0f;
        float left4 = oplusSimpleQSFakeController.oplusButtonContainerParent != null ? r7.getLeft() : 0.0f;
        float left5 = oplusSimpleQSFakeController.oplusSimpleQsContainer != null ? r8.getLeft() : 0.0f;
        float left6 = oplusSimpleQSFakeController.oplusQSSimpleHeader != null ? r9.getLeft() : 0.0f;
        float left7 = oplusSimpleQSFakeController.oplusQSFrame != null ? r10.getLeft() : 0.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        float left8 = (oplusQSSimpleHeader == null || (clockView3 = oplusQSSimpleHeader.getClockView()) == null) ? 0.0f : DeviceUtil.isRtl() ? clockView3.getLeft() + left3 + left4 + left5 + left6 + left7 + clockView3.getWidth() : clockView3.getLeft() + left3 + left4 + left5 + left6 + left7;
        float f = left6;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("statusBarClockXLocation :", fFloatValue, " ,statusbarClockPadding :", oplusSimpleQSFakeController.statusbarClockPadding, " ,qsClockXLocation :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, left8, " ,settingButtonContainerLeft :", left3, " ,oplusButtonContainerParentLeft :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, left4, " ,qsContainerLeft :", left5, " ,qsSimpleHeaderLeft :");
            str = "SystemUi--Notification";
            Log.d(str, KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, f, " ,qsFrameLeft :", left7, "OplusSimpleQSFakeController-->"));
        } else {
            str = "SystemUi--Notification";
        }
        oplusSimpleQSFakeController.fakeToClockTranslationX = fFloatValue - left8;
        oplusSimpleQSFakeController.fakeToClockTranslationY = oplusSimpleQSFakeController.getClockTranslationY();
        float fFloatValue2 = DeviceUtil.isRtl() ? (simpleFakeView.getRealStatusElementParams().getFirst().floatValue() + simpleFakeView.getRealStatusElementLocX()) - oplusSimpleQSFakeController.statusbarClockPadding : oplusSimpleQSFakeController.statusbarClockPadding + simpleFakeView.getRealStatusElementLocX();
        float left9 = oplusSimpleQSFakeController.oplusButtonContainer != null ? r5.getLeft() : 0.0f;
        float left10 = oplusSimpleQSFakeController.oplusButtonContainerParent != null ? r8.getLeft() : 0.0f;
        float left11 = oplusSimpleQSFakeController.oplusSimpleQsContainer != null ? r9.getLeft() : 0.0f;
        float left12 = oplusSimpleQSFakeController.oplusQSSimpleHeader != null ? r10.getLeft() : 0.0f;
        float left13 = oplusSimpleQSFakeController.oplusQSFrame != null ? r12.getLeft() : 0.0f;
        String str11 = str;
        OplusQSSimpleHeader oplusQSSimpleHeader2 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        float left14 = (oplusQSSimpleHeader2 == null || (dateView = oplusQSSimpleHeader2.getDateView()) == null) ? 0.0f : DeviceUtil.isRtl() ? dateView.getLeft() + left9 + left10 + left11 + left12 + left13 + dateView.getWidth() : dateView.getLeft() + left9 + left10 + left11 + left12 + left13;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM2 = MonoSpline$$ExternalSyntheticOutline0.m("statusBarClockXLocation :", fFloatValue2, " ,statusbarClockPadding :", oplusSimpleQSFakeController.statusbarClockPadding, " ,dateViewXLocation :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM2, left14, " ,settingButtonContainerLeft :", left9, " ,oplusButtonContainerParentLeft :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM2, left10, " ,qsContainerLeft :", left11, " ,qsSimpleHeaderLeft :");
            str2 = str11;
            Log.d(str2, KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM2, left12, " ,qsFrameLeft :", left13, "OplusSimpleQSFakeController-->"));
        } else {
            str2 = str11;
        }
        oplusSimpleQSFakeController.fakeToDateViewTranslationX = fFloatValue2 - left14;
        oplusSimpleQSFakeController.fakeToDateViewTranslationY = oplusSimpleQSFakeController.getDateViewTranslationY();
        float fFloatValue3 = DeviceUtil.isRtl() ? simpleFakeView3.getRealStatusElementParams().getFirst().floatValue() + simpleFakeView3.getRealStatusElementLocX() : simpleFakeView3.getRealStatusElementLocX();
        float left15 = oplusSimpleQSFakeController.oplusButtonContainer != null ? r4.getLeft() : 0.0f;
        float left16 = oplusSimpleQSFakeController.oplusButtonContainerParent != null ? r8.getLeft() : 0.0f;
        float left17 = oplusSimpleQSFakeController.oplusSimpleQsContainer != null ? r9.getLeft() : 0.0f;
        float left18 = oplusSimpleQSFakeController.oplusQSSimpleHeader != null ? r10.getLeft() : 0.0f;
        float left19 = oplusSimpleQSFakeController.oplusQSFrame != null ? r12.getLeft() : 0.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader3 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader3 == null || (clockView2 = oplusQSSimpleHeader3.getClockView()) == null) {
            left = 0.0f;
        } else {
            left = (DeviceUtil.isRtl() ? clockView2.getLeft() : clockView2.getWidth() + clockView2.getLeft()) + left15 + left16 + left17 + left18 + left19;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            str4 = " ,qsSimpleHeaderLeft :";
            str3 = " ,oplusButtonContainerParentLeft :";
            str5 = " ,qsContainerLeft :";
            StringBuilder sbM3 = MonoSpline$$ExternalSyntheticOutline0.m("startStatusBarXLocation ", fFloatValue3, ",clockViewXLocation :", left, ",settingButtonContainerLeft:");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM3, left15, ",oplusButtonContainerParentLeft:", left16, ",qsContainerLeft:");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM3, left17, ",qsSimpleHeaderLeft:", left18, ",qsFrameLeft:");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM3, left19, "OplusSimpleQSFakeController-->", str2);
        } else {
            str3 = " ,oplusButtonContainerParentLeft :";
            str4 = " ,qsSimpleHeaderLeft :";
            str5 = " ,qsContainerLeft :";
        }
        oplusSimpleQSFakeController.fakeToNotificationTranslationX = fFloatValue3 - left;
        float realStatusElementLocX = com.oplus.systemui.qs.base.util.DeviceUtil.isRtl() ? simpleFakeView2.getRealStatusElementLocX() : simpleFakeView2.getRealStatusElementLocX() + simpleFakeView2.getRealStatusElementParams().getFirst().floatValue();
        float left20 = oplusSimpleQSFakeController.oplusSubHeader != null ? r6.getLeft() : 0.0f;
        float left21 = oplusSimpleQSFakeController.oplusHeaderContainer != null ? r7.getLeft() : 0.0f;
        float left22 = oplusSimpleQSFakeController.oplusSimpleQsContainer != null ? r8.getLeft() : 0.0f;
        float left23 = oplusSimpleQSFakeController.oplusQSSimpleHeader != null ? r9.getLeft() : 0.0f;
        float left24 = oplusSimpleQSFakeController.oplusQSFrame != null ? r10.getLeft() : 0.0f;
        float left25 = oplusSimpleQSFakeController.oplusStatusBarIconContainer != null ? com.oplus.systemui.qs.base.util.DeviceUtil.isRtl() ? r12.getLeft() + left20 + left21 + left22 + left23 + left24 : r12.getWidth() + r12.getLeft() + left20 + left21 + left22 + left23 + left24 : 0.0f;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String str12 = str2;
            StringBuilder sbM4 = MonoSpline$$ExternalSyntheticOutline0.m("endStatusBarIconsXLocation :", realStatusElementLocX, ",qsEndStatusbarIconsXLocation :", left25, "subHeaderLeft :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM4, left20, "headerContainerLeft :", left21, "qsContainerLeft :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM4, left22, "qsSimpleHeaderLeft :", left23, "qsFrameLeft :");
            str6 = str12;
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM4, left24, "OplusSimpleQSFakeController-->", str6);
        } else {
            str6 = str2;
        }
        oplusSimpleQSFakeController.fakeToEndStatusBarTranslationX = realStatusElementLocX - left25;
        oplusSimpleQSFakeController.fakeToEndStatusBarTranslationY = oplusSimpleQSFakeController.getEndStatusBarTranslationY();
        float fFloatValue4 = DeviceUtil.isRtl() ? (simpleFakeView.getRealStatusElementParams().getFirst().floatValue() + simpleFakeView.getRealStatusElementLocX()) - oplusSimpleQSFakeController.statusbarClockPadding : oplusSimpleQSFakeController.statusbarClockPadding + simpleFakeView.getRealStatusElementLocX();
        float left26 = oplusSimpleQSFakeController.oplusButtonContainer != null ? r4.getLeft() : 0.0f;
        float left27 = oplusSimpleQSFakeController.oplusButtonContainerParent != null ? r8.getLeft() : 0.0f;
        float left28 = oplusSimpleQSFakeController.oplusSimpleQsContainer != null ? r9.getLeft() : 0.0f;
        float left29 = oplusSimpleQSFakeController.oplusQSSimpleHeader != null ? r10.getLeft() : 0.0f;
        float left30 = oplusSimpleQSFakeController.oplusQSFrame != null ? r12.getLeft() : 0.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader4 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        float left31 = (oplusQSSimpleHeader4 == null || (nITZContainer = oplusQSSimpleHeader4.getNITZContainer()) == null) ? 0.0f : DeviceUtil.isRtl() ? nITZContainer.getLeft() + left26 + left27 + left28 + left29 + left30 + nITZContainer.getWidth() : nITZContainer.getLeft() + left26 + left27 + left28 + left29 + left30;
        OplusQSSimpleHeader oplusQSSimpleHeader5 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        float left32 = (oplusQSSimpleHeader5 == null || (clockView = oplusQSSimpleHeader5.getClockView()) == null) ? 0.0f : DeviceUtil.isRtl() ? clockView.getLeft() + left26 + left27 + left28 + left29 + left30 + clockView.getWidth() : clockView.getLeft() + left26 + left27 + left28 + left29 + left30;
        float f2 = left32 - left31;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            str8 = "headerContainerLeft :";
            str10 = "qsContainerLeft :";
            str7 = "endStatusBarIconsXLocation :";
            str9 = "subHeaderLeft :";
            StringBuilder sbM5 = MonoSpline$$ExternalSyntheticOutline0.m("statusBarClockXLocation :", fFloatValue4, " ,statusbarClockPadding :", oplusSimpleQSFakeController.statusbarClockPadding, " ,qsNITZXLocation :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM5, left31, " ,clockXLocation :", left32, " ,settingButtonContainerLeft :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM5, left26, str3, left27, str5);
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM5, left28, str4, left29, " ,qsFrameLeft :");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM5, left30, "OplusSimpleQSFakeController-->", str6);
        } else {
            str7 = "endStatusBarIconsXLocation :";
            str8 = "headerContainerLeft :";
            str9 = "subHeaderLeft :";
            str10 = "qsContainerLeft :";
        }
        oplusSimpleQSFakeController.nitzTranslationX = (fFloatValue4 - left31) - f2;
        float realStatusElementLocX2 = com.oplus.systemui.qs.base.util.DeviceUtil.isRtl() ? simpleFakeView2.getRealStatusElementLocX() : simpleFakeView2.getRealStatusElementLocX() + simpleFakeView2.getRealStatusElementParams().getFirst().floatValue();
        float left33 = oplusSimpleQSFakeController.oplusSubHeader != null ? r1.getLeft() : 0.0f;
        float left34 = oplusSimpleQSFakeController.oplusHeaderContainer != null ? r2.getLeft() : 0.0f;
        float left35 = oplusSimpleQSFakeController.oplusSimpleQsContainer != null ? r4.getLeft() : 0.0f;
        float left36 = oplusSimpleQSFakeController.oplusQSSimpleHeader != null ? r7.getLeft() : 0.0f;
        float left37 = oplusSimpleQSFakeController.oplusQSFrame != null ? r8.getLeft() : 0.0f;
        float left38 = oplusSimpleQSFakeController.oplusStatusBarIconContainer != null ? com.oplus.systemui.qs.base.util.DeviceUtil.isRtl() ? r9.getLeft() + left33 + left34 + left35 + left36 + left37 : r9.getWidth() + r9.getLeft() + left33 + left34 + left35 + left36 + left37 : 0.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader6 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader6 == null || (settingsButton = oplusQSSimpleHeader6.getSettingsButton()) == null) {
            left2 = 0.0f;
        } else {
            left2 = com.oplus.systemui.qs.base.util.DeviceUtil.isRtl() ? settingsButton.getLeft() + left33 + left34 + left35 + left36 + left37 : settingsButton.getLeft() + left33 + left34 + left35 + left36 + left37 + settingsButton.getWidth();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM6 = MonoSpline$$ExternalSyntheticOutline0.m(str7, realStatusElementLocX2, ",qsEndStatusbarIconsXLocation :", left38, str9);
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM6, left33, str8, left34, str10);
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM6, left35, "qsSimpleHeaderLeft :", left36, "qsFrameLeft :");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM6, left37, "OplusSimpleQSFakeController-->", str6);
        }
        oplusSimpleQSFakeController.qsSettingsButtonViewTranslationX = realStatusElementLocX2 - left2;
        oplusSimpleQSFakeController.qsSettingsButtonViewTranslationY = oplusSimpleQSFakeController.getSettingsButtonViewTranslationY();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            float f3 = oplusSimpleQSFakeController.fakeToClockTranslationX;
            float f4 = oplusSimpleQSFakeController.fakeToClockTranslationY;
            float f5 = oplusSimpleQSFakeController.fakeToDateViewTranslationX;
            float f6 = oplusSimpleQSFakeController.fakeToDateViewTranslationY;
            float f7 = oplusSimpleQSFakeController.fakeToNotificationTranslationX;
            float f8 = oplusSimpleQSFakeController.fakeToEndStatusBarTranslationX;
            float f9 = oplusSimpleQSFakeController.fakeToEndStatusBarTranslationY;
            float f10 = oplusSimpleQSFakeController.qsSettingsButtonViewTranslationX;
            float f11 = oplusSimpleQSFakeController.qsSettingsButtonViewTranslationY;
            StringBuilder sbM7 = MonoSpline$$ExternalSyntheticOutline0.m("updateFakeToStatusBarTranslation fakeToClockTranslationX: ", f3, ", fakeToClockTranslationY: ", f4, ", fakeToDateViewTranslationX: ");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM7, f5, ", fakeToDateViewTranslationY: ", f6, ", fakeToNotificationTranslationX: ");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM7, f7, ", fakeToEndStatusBarTranslationX:", f8, ", fakeToEndStatusBarTranslationY:");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM7, f9, ", qsSettingsButtonViewTranslationX:", f10, ", qsSettingsButtonViewTranslationY:");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM7, f11, "OplusSimpleQSFakeController-->", str6);
        }
    }

    public static final void access$updateSimpleQSTranslation(OplusSimpleQSFakeController oplusSimpleQSFakeController, float f) {
        ImageView settingsButton;
        ImageView settingsButton2;
        ViewGroup nITZContainer;
        ViewGroup nITZContainer2;
        OplusQSDateView dateView;
        OplusQSDateView dateView2;
        OplusQSClock clockView;
        OplusQSClock clockView2;
        OplusQSSimpleHeader oplusQSSimpleHeader = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader != null && (clockView2 = oplusQSSimpleHeader.getClockView()) != null) {
            clockView2.setTranslationX((1.0f - f) * oplusSimpleQSFakeController.fakeToClockTranslationX);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader2 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader2 != null && (clockView = oplusQSSimpleHeader2.getClockView()) != null) {
            clockView.setTranslationY((1.0f - f) * (-oplusSimpleQSFakeController.fakeToClockTranslationY));
        }
        OplusQSSimpleHeader oplusQSSimpleHeader3 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader3 != null && (dateView2 = oplusQSSimpleHeader3.getDateView()) != null) {
            dateView2.setTranslationX((1.0f - f) * oplusSimpleQSFakeController.fakeToDateViewTranslationX);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader4 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader4 != null && (dateView = oplusQSSimpleHeader4.getDateView()) != null) {
            dateView.setTranslationY((1.0f - f) * (-oplusSimpleQSFakeController.fakeToDateViewTranslationY));
        }
        ViewGroup viewGroup = oplusSimpleQSFakeController.oplusStatusBarIconContainer;
        if (viewGroup != null) {
            viewGroup.setTranslationX((1.0f - f) * oplusSimpleQSFakeController.fakeToEndStatusBarTranslationX);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader5 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader5 != null && (nITZContainer2 = oplusQSSimpleHeader5.getNITZContainer()) != null) {
            nITZContainer2.setTranslationY((1.0f - f) * (-60.0f));
        }
        OplusQSSimpleHeader oplusQSSimpleHeader6 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader6 != null && (nITZContainer = oplusQSSimpleHeader6.getNITZContainer()) != null) {
            nITZContainer.setTranslationX((1.0f - f) * oplusSimpleQSFakeController.nitzTranslationX);
        }
        ViewGroup viewGroup2 = oplusSimpleQSFakeController.oplusStatusBarIconContainer;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY((1.0f - f) * (-oplusSimpleQSFakeController.fakeToEndStatusBarTranslationY));
        }
        OplusQSSimpleHeader oplusQSSimpleHeader7 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader7 != null && (settingsButton2 = oplusQSSimpleHeader7.getSettingsButton()) != null) {
            settingsButton2.setTranslationX((1.0f - f) * oplusSimpleQSFakeController.qsSettingsButtonViewTranslationX);
        }
        OplusQSSimpleHeader oplusQSSimpleHeader8 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader8 == null || (settingsButton = oplusQSSimpleHeader8.getSettingsButton()) == null) {
            return;
        }
        settingsButton.setTranslationY((1.0f - f) * 2.0f * (-oplusSimpleQSFakeController.qsSettingsButtonViewTranslationY));
    }

    private final float getClockTranslationY() {
        OplusQSClock clockView;
        OplusQSClock clockView2;
        float top = this.oplusSimpleQsContainer != null ? r0.getTop() : 0.0f;
        float top2 = this.oplusQSSimpleHeader != null ? r2.getTop() : 0.0f;
        float top3 = this.oplusQSFrame != null ? r3.getTop() : 0.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader = this.oplusQSSimpleHeader;
        float top4 = (oplusQSSimpleHeader == null || (clockView2 = oplusQSSimpleHeader.getClockView()) == null) ? 0.0f : clockView2.getTop();
        float top5 = this.oplusButtonContainer != null ? r5.getTop() : 0.0f;
        float top6 = this.oplusButtonContainerParent != null ? r6.getTop() : 0.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader2 = this.oplusQSSimpleHeader;
        int height = (oplusQSSimpleHeader2 == null || (clockView = oplusQSSimpleHeader2.getClockView()) == null) ? 0 : clockView.getHeight() / 2;
        float f = height + top4 + top5 + top6 + top + top2 + top3;
        float statusBarMidToQsPanelTopHeight = getStatusBarMidToQsPanelTopHeight();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("qsClockMidToTop ", f, ",qsStatusBarMidToTop :", statusBarMidToQsPanelTopHeight, "qsClockMidHeight :");
            IconProvider$$ExternalSyntheticOutline0.m(top4, height, "qsClockTop :", "settingButtonContainerTop :", sbM);
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, top5, "oplusButtonContainerParentTop :", top6, "qsContainerTop :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, top, "qsSimpleHeaderTop :", top2, "qsFrameTop :");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, top3, "OplusSimpleQSFakeController-->", "SystemUi--Notification");
        }
        return f - statusBarMidToQsPanelTopHeight;
    }

    private final float getDateViewTranslationY() {
        OplusQSDateView dateView;
        OplusQSDateView dateView2;
        float top = this.oplusSimpleQsContainer != null ? r0.getTop() : 0.0f;
        float top2 = this.oplusQSSimpleHeader != null ? r2.getTop() : 0.0f;
        float top3 = this.oplusQSFrame != null ? r3.getTop() : 0.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader = this.oplusQSSimpleHeader;
        float top4 = (oplusQSSimpleHeader == null || (dateView2 = oplusQSSimpleHeader.getDateView()) == null) ? 0.0f : dateView2.getTop();
        OplusQSSimpleHeader oplusQSSimpleHeader2 = this.oplusQSSimpleHeader;
        int height = (oplusQSSimpleHeader2 == null || (dateView = oplusQSSimpleHeader2.getDateView()) == null) ? 0 : dateView.getHeight() / 2;
        float top5 = this.oplusButtonContainer != null ? r7.getTop() : 0.0f;
        float top6 = this.oplusButtonContainerParent != null ? r8.getTop() : 0.0f;
        ViewGroup viewGroup = this.oplusStatusBarIconContainer;
        int height2 = viewGroup != null ? viewGroup.getHeight() : 0;
        float f = height + top4 + top5 + top6 + top + top2 + top3;
        float statusBarMidToQsPanelTopHeight = getStatusBarMidToQsPanelTopHeight();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("qsClockMidToTop ", f, ",qsStatusBarMidToTop :", statusBarMidToQsPanelTopHeight, "qsDateViewMidHeight :");
            IconProvider$$ExternalSyntheticOutline0.m(top4, height, "qsDateViewTop :", "settingButtonContainerTop :", sbM);
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, top5, "oplusButtonContainerParentTop :", top6, "qsContainerTop :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, top, "qsSimpleHeaderTop :", top2, "qsFrameTop :");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, top3, "OplusSimpleQSFakeController-->", "SystemUi--Notification");
        }
        return (f - statusBarMidToQsPanelTopHeight) + height2;
    }

    private final float getEndStatusBarTranslationY() {
        float f = 0.0f;
        float height = this.oplusButtonContainerParent != null ? r0.getHeight() : 0.0f;
        float top = this.oplusButtonContainerParent != null ? r2.getTop() : 0.0f;
        ViewGroup viewGroup = this.oplusButtonContainerParent;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            f = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("buttonContainerParentHeight: ", height, "OplusSimpleQSFakeController-->", "SystemUi--Notification");
        }
        return height + top + f;
    }

    private final float getSettingsButtonViewTranslationY() {
        ImageView settingsButton;
        ImageView settingsButton2;
        float top = this.oplusSimpleQsContainer != null ? r0.getTop() : 0.0f;
        float top2 = this.oplusQSSimpleHeader != null ? r2.getTop() : 0.0f;
        float top3 = this.oplusQSFrame != null ? r3.getTop() : 0.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader = this.oplusQSSimpleHeader;
        float top4 = (oplusQSSimpleHeader == null || (settingsButton2 = oplusQSSimpleHeader.getSettingsButton()) == null) ? 0.0f : settingsButton2.getTop();
        OplusQSSimpleHeader oplusQSSimpleHeader2 = this.oplusQSSimpleHeader;
        int height = (oplusQSSimpleHeader2 == null || (settingsButton = oplusQSSimpleHeader2.getSettingsButton()) == null) ? 0 : settingsButton.getHeight() / 2;
        float top5 = this.oplusButtonContainer != null ? r7.getTop() : 0.0f;
        float top6 = this.oplusButtonContainerParent != null ? r8.getTop() : 0.0f;
        ViewGroup viewGroup = this.oplusStatusBarIconContainer;
        int height2 = viewGroup != null ? viewGroup.getHeight() : 0;
        float f = height + top4 + top5 + top6 + top + top2 + top3;
        float statusBarMidToQsPanelTopHeight = getStatusBarMidToQsPanelTopHeight();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("qsClockMidToTop ", f, ",qsStatusBarMidToTop :", statusBarMidToQsPanelTopHeight, "qsSettingsButtonViewMidHeight :");
            IconProvider$$ExternalSyntheticOutline0.m(top4, height, "qsSettingsButtonViewTop :", "settingButtonContainerTop :", sbM);
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, top5, "oplusButtonContainerParentTop :", top6, "qsContainerTop :");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, top, "qsSimpleHeaderTop :", top2, "qsFrameTop :");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, top3, "OplusSimpleQSFakeController-->", "SystemUi--Notification");
        }
        return (f - statusBarMidToQsPanelTopHeight) + height2;
    }

    private final float getStatusBarMidToQsPanelTopHeight() {
        float top = this.oplusSimpleQsContainer != null ? r0.getTop() : 0.0f;
        float top2 = this.oplusQSSimpleHeader != null ? r2.getTop() : 0.0f;
        float top3 = this.oplusQSFrame != null ? r3.getTop() : 0.0f;
        ViewGroup viewGroup = this.oplusStatusBarIconContainer;
        return (viewGroup != null ? viewGroup.getHeight() / 2 : 0) + (this.oplusStatusBarIconContainer != null ? r5.getTop() : 0.0f) + (this.oplusSubHeader != null ? r6.getTop() : 0.0f) + top + top2 + top3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFakeViewLocationUpdateFlag(boolean z) {
        this.isUpdateFakeViewLocation = z;
    }

    public static void updateContainerMarginAndHeight(View view, int i, int i2, String str) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        int i3 = layoutParams2.topMargin;
        int i4 = layoutParams2.height;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, Fragment$5$$ExternalSyntheticOutline0.m(ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "fake updateMarginTop, reason: ", str, ", newMarginTop: ", " currentMarginTop: "), i3, i2, ", headerHeight: "), null, 8);
        if (i3 == i && i4 == i2) {
            return;
        }
        layoutParams2.topMargin = i;
        layoutParams2.height = i2;
        view.setLayoutParams(layoutParams2);
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    public final ViewGroup getQSFakeContainer() {
        return this.oplusQSFakeContainer;
    }

    public final View getStatusIcons() {
        return this.oplusStatusBarIconContainer;
    }

    public final void hideQsFakeContainer(String str, boolean z) {
        ViewGroup viewGroup;
        if (z && (viewGroup = this.oplusQSFakeContainer) != null) {
            viewGroup.setVisibility(4);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("updateQsFakeContainerVisible -- hide:", " from ", str, z, "OplusSimpleQSFakeController-->"));
        }
    }

    public final void initFakeContainLocation() {
        boolean z;
        float f = -this.panelAnimationEx.getThresholdForTranslationY();
        this.panelThreshold = f;
        ViewGroup viewGroup = this.oplusQSFakeFixedContainer;
        if (viewGroup != null) {
            viewGroup.setTranslationY(f);
        }
        ViewGroup viewGroup2 = this.oplusQSFakeContainer;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(this.panelThreshold);
        }
        StatusBarFakeFrame simpleFakeView = this.oplusFakeViewProvider.getSimpleFakeView(FakeType.FAKE_CLOCK);
        StatusBarFakeFrame simpleFakeView2 = this.oplusFakeViewProvider.getSimpleFakeView(FakeType.FAKE_NOTIFICATION);
        float realStatusElementLocX = simpleFakeView.getRealStatusElementLocX();
        float realStatusElementLocX2 = simpleFakeView2.getRealStatusElementLocX();
        if (!com.oplus.systemui.qs.base.util.DeviceUtil.isRtl()) {
            z = simpleFakeView2.getRealStatusElementLocX() == simpleFakeView.getRealStatusElementLocX();
            this.isFakeClockGone = z;
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("initFakeContainLocation, isFakeViewGone: ", z, " fakeClockLocX: ", realStatusElementLocX, ", fakeNotificationLocX: ");
            sbM.append(realStatusElementLocX2);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
            return;
        }
        z = simpleFakeView2.getRealStatusElementParams().getFirst().floatValue() + realStatusElementLocX2 == simpleFakeView.getRealStatusElementParams().getFirst().floatValue() + realStatusElementLocX;
        this.isFakeClockGone = z;
        Integer first = simpleFakeView.getRealStatusElementParams().getFirst();
        Integer first2 = simpleFakeView2.getRealStatusElementParams().getFirst();
        StringBuilder sbM2 = NotificationPanelViewController$$ExternalSyntheticOutline0.m("initFakeContainLocation, is rtl, isFakeViewGone: ", z, " fakeClockLocX: ", realStatusElementLocX, ", fakeClockWidth: ");
        sbM2.append(first);
        sbM2.append(", fakeNotificationLocX: ");
        sbM2.append(realStatusElementLocX2);
        sbM2.append(",fakeNotificationWidth: ");
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(sbM2, first2, " "), null, 8);
    }

    public final void initView(View view) {
        OplusNotificationTiltShiftBlurController oplusNotificationTiltShiftBlurController;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusSimpleQSFakeController-->qsFake initView");
        }
        this.systemFontScale = Resources.getSystem().getConfiguration().fontScale;
        this.clockScaleFactor = this.context.getResources().getFloat(R.dimen.oplus_simple_qs_clock_scale_factor);
        refreshLargeDisplayState();
        this.statusbarClockPadding = this.context.getResources().getDimension(R.dimen.status_bar_left_clock_starting_padding);
        this.oplusQSFrame = ((NotificationShadeWindowViewController) this.notificationShadeWindowViewController.get()).getView().findViewById(R.id.qs_frame);
        this.oplusQSSimpleHeader = (OplusQSSimpleHeader) view.requireViewById(R.id.simple_qs_footer);
        this.oplusSimpleQsContainer = (ViewGroup) view.requireViewById(R.id.simple_qs_container);
        this.oplusHeaderContainer = (ViewGroup) view.requireViewById(R.id.header_container);
        this.oplusSubHeader = (ViewGroup) view.requireViewById(R.id.header);
        this.oplusStatusBarIconContainer = (ViewGroup) view.requireViewById(R.id.quick_qs_status_icons);
        this.oplusButtonContainer = (ViewGroup) view.requireViewById(R.id.settings_button_container);
        this.oplusButtonContainerParent = (ViewGroup) view.requireViewById(R.id.button_container_parent);
        OplusQSSimpleHeader oplusQSSimpleHeader = this.oplusQSSimpleHeader;
        this.oplusQSFakeContainer = oplusQSSimpleHeader != null ? (ViewGroup) oplusQSSimpleHeader.requireViewById(R.id.simple_qs_fake_status_layout) : null;
        OplusQSSimpleHeader oplusQSSimpleHeader2 = this.oplusQSSimpleHeader;
        this.oplusQSFakeFixedContainer = oplusQSSimpleHeader2 != null ? (ViewGroup) oplusQSSimpleHeader2.requireViewById(R.id.simple_qs_fixed_fake_status_layout) : null;
        ViewGroup viewGroup = this.oplusQSFakeContainer;
        this.fakeStatusBarIconsContainer = viewGroup != null ? (FrameLayout) viewGroup.requireViewById(R.id.simple_qs_fake_statusbar_icons_container) : null;
        ViewGroup viewGroup2 = this.oplusQSFakeContainer;
        this.fakeClockViewContainer = viewGroup2 != null ? (FrameLayout) viewGroup2.requireViewById(R.id.oplus_fake_clock_container) : null;
        ViewGroup viewGroup3 = this.oplusQSFakeContainer;
        this.fakeNotificationContainer = viewGroup3 != null ? (FrameLayout) viewGroup3.requireViewById(R.id.oplus_fake_notification_container) : null;
        ViewGroup viewGroup4 = this.oplusQSFakeContainer;
        this.fakeDynamicIconsContainer = viewGroup4 != null ? (FrameLayout) viewGroup4.requireViewById(R.id.simple_qs_fake_dynamic_container) : null;
        ViewGroup viewGroup5 = this.oplusQSFakeFixedContainer;
        this.fakeCarrierContainer = viewGroup5 != null ? (FrameLayout) viewGroup5.requireViewById(R.id.oplus_fake_carrier_container) : null;
        OplusFakeViewProvider oplusFakeViewProvider = this.oplusFakeViewProvider;
        FakeType fakeType = FakeType.FAKE_SYSTEM_ICON;
        ViewParent parent = oplusFakeViewProvider.getSimpleFakeView(fakeType).getParent();
        ViewGroup viewGroup6 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup6 != null) {
            viewGroup6.removeView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType));
        }
        OplusFakeViewProvider oplusFakeViewProvider2 = this.oplusFakeViewProvider;
        FakeType fakeType2 = FakeType.FAKE_PRIVACY;
        ViewParent parent2 = oplusFakeViewProvider2.getSimpleFakeView(fakeType2).getParent();
        ViewGroup viewGroup7 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup7 != null) {
            viewGroup7.removeView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType2));
        }
        OplusFakeViewProvider oplusFakeViewProvider3 = this.oplusFakeViewProvider;
        FakeType fakeType3 = FakeType.FAKE_CLOCK;
        ViewParent parent3 = oplusFakeViewProvider3.getSimpleFakeView(fakeType3).getParent();
        ViewGroup viewGroup8 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
        if (viewGroup8 != null) {
            viewGroup8.removeView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType3));
        }
        OplusFakeViewProvider oplusFakeViewProvider4 = this.oplusFakeViewProvider;
        FakeType fakeType4 = FakeType.FAKE_NOTIFICATION;
        ViewParent parent4 = oplusFakeViewProvider4.getSimpleFakeView(fakeType4).getParent();
        ViewGroup viewGroup9 = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
        if (viewGroup9 != null) {
            viewGroup9.removeView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType4));
        }
        OplusFakeViewProvider oplusFakeViewProvider5 = this.oplusFakeViewProvider;
        FakeType fakeType5 = FakeType.FAKE_CARRIER;
        ViewParent parent5 = oplusFakeViewProvider5.getSimpleFakeView(fakeType5).getParent();
        ViewGroup viewGroup10 = parent5 instanceof ViewGroup ? (ViewGroup) parent5 : null;
        if (viewGroup10 != null) {
            viewGroup10.removeView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType5));
        }
        FrameLayout frameLayout = this.fakeCarrierContainer;
        if (frameLayout != null) {
            frameLayout.addView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType5));
        }
        FrameLayout frameLayout2 = this.fakeDynamicIconsContainer;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType2));
        }
        FrameLayout frameLayout3 = this.fakeNotificationContainer;
        if (frameLayout3 != null) {
            frameLayout3.addView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType4));
        }
        FrameLayout frameLayout4 = this.fakeStatusBarIconsContainer;
        if (frameLayout4 != null) {
            frameLayout4.addView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType));
        }
        FrameLayout frameLayout5 = this.fakeClockViewContainer;
        if (frameLayout5 != null) {
            frameLayout5.addView(this.oplusFakeViewProvider.getSimpleFakeView(fakeType3));
        }
        setFakeViewLocationUpdateFlag(true);
        OplusNotificationTiltShiftBlurContainer oplusNotificationTiltShiftBlurContainer = (OplusNotificationTiltShiftBlurContainer) ((NotificationShadeWindowViewController) this.notificationShadeWindowViewController.get()).getView().findViewById(R.id.tilt_shift_blur_container);
        OplusLockIconView oplusLockIconView = (OplusLockIconView) ((NotificationShadeWindowViewController) this.notificationShadeWindowViewController.get()).getView().findViewById(R.id.lock_icon_view);
        if (oplusNotificationTiltShiftBlurContainer == null || oplusLockIconView == null || (oplusNotificationTiltShiftBlurController = (OplusNotificationTiltShiftBlurController) this.tiltShiftBlurController.get()) == null) {
            return;
        }
        OplusSimpleQSFakeController$$ExternalSyntheticLambda0 oplusSimpleQSFakeController$$ExternalSyntheticLambda0 = new OplusSimpleQSFakeController$$ExternalSyntheticLambda0();
        oplusSimpleQSFakeController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        oplusNotificationTiltShiftBlurController.bind(oplusNotificationTiltShiftBlurContainer, oplusLockIconView, oplusSimpleQSFakeController$$ExternalSyntheticLambda0);
    }

    public final boolean isNotSupportSeamlessTransfer() {
        if (this.context.getResources().getConfiguration().orientation != 2) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isTablet();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusSimpleQSFakeController-->onConfigChanged isUpdateFakeViewLocation:true");
        }
        refreshLargeDisplayState();
        setFakeViewLocationUpdateFlag(true);
    }

    public final void onDestroy() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusSimpleQSFakeController-->onDestroy");
        }
        if (this.panelAnimationEx.getUseLayeredAnimation()) {
            this.panelAnimationEx.getTranslationYValue().removeCallback(this.panelTranslationYChangeListener);
            this.panelAnimationEx.getPanelExpandFraction().removeCallback(this.fractionChangeListener);
            this.panelAnimationEx.getElementShowState().removeCallback(this.elementShowStateChangeListener);
        }
        View statusIcons = getStatusIcons();
        if (statusIcons != null) {
            statusIcons.removeOnLayoutChangeListener(this.statusIconsLayoutListener);
        }
        HomeStatusBarComponent homeStatusBarComponent = (HomeStatusBarComponent) ((Map) this.homeStatusBarComponentsRepository.getComponentsByDisplayId().getValue()).get(0);
        PhoneStatusBarView phoneStatusBarView = homeStatusBarComponent != null ? homeStatusBarComponent.getPhoneStatusBarView() : null;
        View viewFindViewById = phoneStatusBarView != null ? phoneStatusBarView.findViewById(R.id.status_bar_end_side_content) : null;
        IScaledAncestorView iScaledAncestorView = viewFindViewById instanceof IScaledAncestorView ? (IScaledAncestorView) viewFindViewById : null;
        if (iScaledAncestorView != null) {
            iScaledAncestorView.removeScaleChangedListener(this.systemIconsScaleChangedListener);
        }
        ViewGroup simpleQsFrame = ((NotificationShadeWindowViewController) this.notificationShadeWindowViewController.get()).getSimpleQsFrame();
        if (simpleQsFrame != null) {
            simpleQsFrame.removeOnLayoutChangeListener(this.layoutChangedListener);
        }
        ((OplusNotificationTiltShiftBlurController) this.tiltShiftBlurController.get()).unbind();
        View view = this.oplusQSFrame;
        if (view != null) {
            view.setTranslationZ(0.0f);
        }
    }

    public final void onViewCreated(View view) {
        initView(view);
        if (this.panelAnimationEx.getUseLayeredAnimation()) {
            this.panelAnimationEx.getTranslationYValue().addCallback(this.panelTranslationYChangeListener);
            this.panelAnimationEx.getPanelExpandFraction().addCallback(this.fractionChangeListener);
            this.panelAnimationEx.getElementShowState().addCallback(this.elementShowStateChangeListener);
        }
        View statusIcons = getStatusIcons();
        if (statusIcons != null) {
            statusIcons.addOnLayoutChangeListener(this.statusIconsLayoutListener);
        }
        HomeStatusBarComponent homeStatusBarComponent = (HomeStatusBarComponent) ((Map) this.homeStatusBarComponentsRepository.getComponentsByDisplayId().getValue()).get(0);
        PhoneStatusBarView phoneStatusBarView = homeStatusBarComponent != null ? homeStatusBarComponent.getPhoneStatusBarView() : null;
        View viewFindViewById = phoneStatusBarView != null ? phoneStatusBarView.findViewById(R.id.status_bar_end_side_content) : null;
        IScaledAncestorView iScaledAncestorView = viewFindViewById instanceof IScaledAncestorView ? (IScaledAncestorView) viewFindViewById : null;
        if (iScaledAncestorView != null) {
            iScaledAncestorView.addScaleChangedListener(this.systemIconsScaleChangedListener);
        }
        ViewGroup simpleQsFrame = ((NotificationShadeWindowViewController) this.notificationShadeWindowViewController.get()).getSimpleQsFrame();
        if (simpleQsFrame != null) {
            simpleQsFrame.addOnLayoutChangeListener(this.layoutChangedListener);
        }
        hideQsFakeContainer("onViewCreated", true);
    }

    public final void refreshLargeDisplayState() {
        int i = Settings.System.getInt(this.context.getContentResolver(), SETTINGS_KEY, -1);
        KeyguardFeatureOption.INSTANCE.getClass();
        boolean z = false;
        if (!KeyguardFeatureOption.isScreenResolutionSwitchSupport() ? i >= 2 : i >= 4) {
            z = true;
        }
        this.isLargeDisplay = z;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", MobileInputLogger$$ExternalSyntheticOutline0.m("refreshLargeDisplayState index=", i, ", isLargeDisplay=", "OplusSimpleQSFakeController-->", this.isLargeDisplay));
        }
    }

    public final void resetAllViewsTransitionAlpha(float f) {
        OplusQSDateView dateView;
        ViewGroup nITZContainer;
        ViewGroup statusIconsContainer;
        ImageView settingsButton;
        OplusQSDateView dateView2;
        OplusQSClock clockView;
        OplusQSDateView dateView3;
        ViewGroup nITZContainer2;
        ViewGroup statusIconsContainer2;
        ImageView settingsButton2;
        OplusQSDateView dateView4;
        OplusQSClock clockView2;
        if (f == 1.0f) {
            OplusQSSimpleHeader oplusQSSimpleHeader = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader != null && (clockView2 = oplusQSSimpleHeader.getClockView()) != null) {
                clockView2.setTransitionAlpha(1.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader2 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader2 != null && (dateView4 = oplusQSSimpleHeader2.getDateView()) != null) {
                dateView4.setTransitionAlpha(1.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader3 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader3 != null && (settingsButton2 = oplusQSSimpleHeader3.getSettingsButton()) != null) {
                settingsButton2.setTransitionAlpha(1.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader4 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader4 != null && (statusIconsContainer2 = oplusQSSimpleHeader4.getStatusIconsContainer()) != null) {
                statusIconsContainer2.setTransitionAlpha(1.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader5 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader5 != null && (nITZContainer2 = oplusQSSimpleHeader5.getNITZContainer()) != null) {
                nITZContainer2.setTransitionAlpha(1.0f);
            }
            FrameLayout frameLayout = this.fakeStatusBarIconsContainer;
            if (frameLayout != null) {
                frameLayout.setTransitionAlpha(0.0f);
            }
            FrameLayout frameLayout2 = this.fakeClockViewContainer;
            if (frameLayout2 != null) {
                frameLayout2.setTransitionAlpha(0.0f);
            }
            FrameLayout frameLayout3 = this.fakeCarrierContainer;
            if (frameLayout3 != null) {
                frameLayout3.setTransitionAlpha(0.0f);
            }
            FrameLayout frameLayout4 = this.fakeNotificationContainer;
            if (frameLayout4 != null) {
                frameLayout4.setTransitionAlpha(0.0f);
            }
            FrameLayout frameLayout5 = this.fakeDynamicIconsContainer;
            if (frameLayout5 != null) {
                frameLayout5.setTransitionAlpha(0.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader6 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader6 == null || (dateView3 = oplusQSSimpleHeader6.getDateView()) == null) {
                return;
            }
            dateView3.setSelected(true);
            return;
        }
        if (f == 0.0f) {
            OplusQSSimpleHeader oplusQSSimpleHeader7 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader7 != null && (clockView = oplusQSSimpleHeader7.getClockView()) != null) {
                clockView.setTransitionAlpha(0.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader8 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader8 != null && (dateView2 = oplusQSSimpleHeader8.getDateView()) != null) {
                dateView2.setTransitionAlpha(0.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader9 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader9 != null && (settingsButton = oplusQSSimpleHeader9.getSettingsButton()) != null) {
                settingsButton.setTransitionAlpha(0.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader10 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader10 != null && (statusIconsContainer = oplusQSSimpleHeader10.getStatusIconsContainer()) != null) {
                statusIconsContainer.setTransitionAlpha(0.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader11 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader11 != null && (nITZContainer = oplusQSSimpleHeader11.getNITZContainer()) != null) {
                nITZContainer.setTransitionAlpha(0.0f);
            }
            FrameLayout frameLayout6 = this.fakeStatusBarIconsContainer;
            if (frameLayout6 != null) {
                frameLayout6.setTransitionAlpha(1.0f);
            }
            FrameLayout frameLayout7 = this.fakeClockViewContainer;
            if (frameLayout7 != null) {
                frameLayout7.setTransitionAlpha(1.0f);
            }
            FrameLayout frameLayout8 = this.fakeCarrierContainer;
            if (frameLayout8 != null) {
                frameLayout8.setTransitionAlpha(1.0f);
            }
            FrameLayout frameLayout9 = this.fakeNotificationContainer;
            if (frameLayout9 != null) {
                frameLayout9.setTransitionAlpha(1.0f);
            }
            FrameLayout frameLayout10 = this.fakeDynamicIconsContainer;
            if (frameLayout10 != null) {
                frameLayout10.setTransitionAlpha(1.0f);
            }
            OplusQSSimpleHeader oplusQSSimpleHeader12 = this.oplusQSSimpleHeader;
            if (oplusQSSimpleHeader12 == null || (dateView = oplusQSSimpleHeader12.getDateView()) == null) {
                return;
            }
            dateView.setSelected(false);
        }
    }

    public final void resetExtraTakeOverCondition() {
        this.updateExtraSimpleQSFootTYFraction = true;
        SeparatePanelAnimation.Companion.setExtraSimpleQSFootTranslationY(0.0f);
    }

    public final void updateClockPivot$1() {
        OplusQSClock clockView;
        OplusQSClock clockView2;
        OplusQSClock clockView3;
        OplusQSClock clockView4;
        OplusQSSimpleHeader oplusQSSimpleHeader = this.oplusQSSimpleHeader;
        float baseline = (oplusQSSimpleHeader == null || (clockView4 = oplusQSSimpleHeader.getClockView()) == null) ? 0.0f : clockView4.getBaseline();
        if (((int) baseline) == -1) {
            return;
        }
        float height = this.fakeClockViewContainer != null ? r2.getHeight() : 0.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader2 = this.oplusQSSimpleHeader;
        float height2 = (oplusQSSimpleHeader2 == null || (clockView3 = oplusQSSimpleHeader2.getClockView()) == null) ? 0.0f : clockView3.getHeight();
        float f = (height - height2) / 2.0f;
        OplusQSSimpleHeader oplusQSSimpleHeader3 = this.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader3 != null && (clockView2 = oplusQSSimpleHeader3.getClockView()) != null) {
            clockView2.setPivotX(DeviceUtil.isRtl() ? clockView2.getWidth() : 0.0f);
            clockView2.setPivotY(baseline);
        }
        FrameLayout frameLayout = this.fakeClockViewContainer;
        if (frameLayout != null) {
            frameLayout.setPivotX(DeviceUtil.isRtl() ? frameLayout.getWidth() - this.statusbarClockPadding : this.statusbarClockPadding);
            frameLayout.setPivotY(baseline + f);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sb = new StringBuilder("OplusSimpleQSFakeController-->");
            OplusQSSimpleHeader oplusQSSimpleHeader4 = this.oplusQSSimpleHeader;
            Float fValueOf = (oplusQSSimpleHeader4 == null || (clockView = oplusQSSimpleHeader4.getClockView()) == null) ? null : Float.valueOf(clockView.getPivotX());
            FrameLayout frameLayout2 = this.fakeClockViewContainer;
            Float fValueOf2 = frameLayout2 != null ? Float.valueOf(frameLayout2.getPivotX()) : null;
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("updateClockPivot qsClockPivotY: ", baseline, ", qsClockPivotOffset: ", f, ", qsClockHeight: ");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, height2, ", statusBarClockHeight: ", height, "qsClock pivotX: ");
            sbM.append(fValueOf);
            sbM.append(", fakeClock pivotX: ");
            sbM.append(fValueOf2);
            sb.append(sbM.toString());
            Log.d("SystemUi--Notification", sb.toString());
        }
    }

    public final void updateFakeClockScale(float f) {
        float f2 = (((this.clockScaleFactor + this.systemFontScale) - 1.0f) * f) + 1.0f;
        if (this.isLargeDisplay && f2 > 3.0f) {
            f2 = 3.0f;
        }
        FrameLayout frameLayout = this.fakeClockViewContainer;
        if (frameLayout != null) {
            frameLayout.setScaleX(f2);
            frameLayout.setScaleY(f2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x021b A[PHI: r7
  0x021b: PHI (r7v23 int) = (r7v22 int), (r7v35 int) binds: [B:123:0x024d, B:114:0x0214] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058 A[PHI: r3
  0x0058: PHI (r3v6 int) = (r3v5 int), (r3v21 int) binds: [B:22:0x0073, B:13:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce A[PHI: r4
  0x00ce: PHI (r4v15 int) = (r4v14 int), (r4v29 int) binds: [B:47:0x00e9, B:38:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a7 A[PHI: r7
  0x01a7: PHI (r7v12 int) = (r7v11 int), (r7v40 int) binds: [B:99:0x01d9, B:90:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateFakeElementLoc() {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusSimpleQSFakeController.updateFakeElementLoc():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:3:0x0002 A[PHI: r4
  0x0002: PHI (r4v11 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v5 java.lang.Integer) binds: [B:2:0x0000, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateFakeMarginTop(java.lang.String r3, java.lang.Integer r4) throws android.content.res.Resources.NotFoundException {
        /*
            r2 = this;
            if (r4 == 0) goto L7
        L2:
            int r4 = r4.intValue()
            goto L29
        L7:
            java.lang.Class<com.android.systemui.shade.OplusSeparateNotificationAndQSEx> r4 = com.android.systemui.shade.OplusSeparateNotificationAndQSEx.class
            com.android.systemui.DependencyEx r0 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r4 = r0.getDependency(r4)
            com.android.systemui.shade.OplusSeparateNotificationAndQSEx r4 = (com.android.systemui.shade.OplusSeparateNotificationAndQSEx) r4
            if (r4 == 0) goto L18
            java.lang.Integer r4 = r4.getStatusBarTopSpacing()
            goto L19
        L18:
            r4 = 0
        L19:
            if (r4 == 0) goto L1c
            goto L2
        L1c:
            android.content.Context r4 = r2.context
            android.content.res.Resources r4 = r4.getResources()
            r0 = 2131170616(0x7f071538, float:1.7955595E38)
            int r4 = r4.getDimensionPixelSize(r0)
        L29:
            r0 = 2131170613(0x7f071535, float:1.795559E38)
            android.content.Context r1 = r2.context
            int r0 = com.oplus.systemui.qs.res.domain.util.ResourcesUtilKt.lockDpi(r0, r1)
            android.view.ViewGroup r1 = r2.oplusQSFakeContainer
            updateContainerMarginAndHeight(r1, r4, r0, r3)
            android.view.ViewGroup r2 = r2.oplusQSFakeFixedContainer
            updateContainerMarginAndHeight(r2, r4, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusSimpleQSFakeController.updateFakeMarginTop(java.lang.String, java.lang.Integer):void");
    }

    public final void updateQSClockScale(float f) {
        OplusQSClock clockView;
        float f2 = (((this.clockScaleFactor + this.systemFontScale) - 1.0f) * f) + 1.0f;
        if (this.isLargeDisplay && f2 > 3.0f) {
            f2 = 3.0f;
        }
        OplusQSSimpleHeader oplusQSSimpleHeader = this.oplusQSSimpleHeader;
        if (oplusQSSimpleHeader == null || (clockView = oplusQSSimpleHeader.getClockView()) == null) {
            return;
        }
        clockView.setScaleX(f2);
        clockView.setScaleY(f2);
    }

    public final void updateQSFakeFixedContainerTy(float f) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.oplusQSFakeFixedContainer;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(this.panelThreshold - f);
        }
        if (!isNotSupportSeamlessTransfer() || (viewGroup = this.oplusQSFakeContainer) == null) {
            return;
        }
        viewGroup.setTranslationY(this.panelThreshold - f);
    }

    public final void updateQsSimpleHeaderHeight(int i) {
        ((OplusNotificationTiltShiftBlurController) this.tiltShiftBlurController.get()).updateQsSimpleHeaderHeight(i);
    }
}
