package com.oplus.keyguard;

import android.content.Context;
import com.android.keyguard.OplusDoubleClickSleepEx;
import com.android.keyguard.OplusEmergencyButtonEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusKeyguardVibratorHelperEx;
import com.android.keyguard.OplusLockIconViewControllerEx;
import com.android.keyguard.OplusLockIconViewEx;
import com.android.keyguard.covermanager.OplusCoverWindowManagerEx;
import com.android.keyguard.utils.OplusSwitchUserUtilEx;
import com.android.keyguard.wallpaper.OplusLockScreenWallpaper;
import com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx;
import com.android.systemui.aod.OplusAodControllerEx;
import com.android.systemui.aod.OplusDozeServiceEx;
import com.android.systemui.aod.OplusPanoramicAODUIDeBurnInControllerEx;
import com.android.systemui.aod.OplusPanoramicAodStatControllerEx;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.android.systemui.keyguard.OplusKeyguardBouncerEx;
import com.android.systemui.keyguard.OplusKeyguardSectionEx;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.OplusKgdImmersiveControllerEx;
import com.android.systemui.keyguard.OplusKgdMaskInteractorEx;
import com.android.systemui.keyguard.anim.IOplusKeyguardAppearAnimController;
import com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController;
import com.android.systemui.keyguard.clockstyle.IKeyguardStyleWidgetUIController;
import com.android.systemui.keyguard.clockstyle.IOplusKeyguardStyleBaseUIController;
import com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx;
import com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx;
import com.android.systemui.preventmode.OplusPreventModeEx;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithm;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithmEx;
import com.android.systemui.statusbar.phone.KeyguardNearbyUnlockController;
import com.android.systemui.statusbar.phone.OplusBiometricUnlockControllerEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.subdisplay.IAodSubFullscreenController;
import com.android.systemui.subdisplay.OplusSubAuthContainerViewEx;
import com.oplus.keyguard.covermanager.OplusCoverWindowManagerImpl;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.systemui.aod.OplusAodControllerExImpl;
import com.oplus.systemui.aod.OplusDozeServiceExImpl;
import com.oplus.systemui.aod.controller.PanoramicAODUIDeBurnInControllerImpl;
import com.oplus.systemui.aod.stat.controller.OplusPanoramicAodStatControllerImpl;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.OplusBiometricViewCreateFactoryExImpl;
import com.oplus.systemui.biometrics.ui.binder.OplusPromptIconViewBinderExImpl;
import com.oplus.systemui.biometrics.ui.viewmodel.OplusPromptIconViewModelExImpl;
import com.oplus.systemui.biometrics.ui.viewmodel.OplusPromptViewModelExImpl;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.OplusKeyguardBouncerExImpl;
import com.oplus.systemui.keyguard.OplusKeyguardSectionExImpl;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleWidgetUIControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor;
import com.oplus.systemui.keyguard.gaia.OplusKeyguardGaiaManagerExImpl;
import com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl;
import com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep;
import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.OplusPictorialEngineControllerExImpl;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import com.oplus.systemui.statusbar.phone.KeyguardClockPositionAlgorithmExImpl;
import com.oplus.systemui.statusbar.phone.KeyguardNearbyUnlockControllerImpl;
import com.oplus.systemui.statusbar.phone.OplusBiometricUnlockControllerExImpl;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplus.systemui.subdisplay.aod.fullscreen.AodSubFullscreenController;
import com.oplus.systemui.subdisplay.biometrics.OplusSubAuthContainerViewExImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardDependencyExImpl extends OplusKeyguardDependencyEx {
    private Lazy aodSubFullscreenControllerLazy;
    private final kotlin.Lazy configurationController$delegate;
    private Lazy configurationControllerLazy;
    private final Context context;
    private Lazy keyguardNearbyUnlockControllerImpl;
    private Lazy keyguardQuickAffordanceInteractor;
    private final kotlin.Lazy keyguardStyleClockController$delegate;
    private Lazy keyguardStyleClockControllerImpl;
    private final kotlin.Lazy keyguardStyleWidgetUIController$delegate;
    private final kotlin.Lazy notificationPanelViewControllerEx$delegate;
    private Lazy notificationPanelViewControllerExLazy;
    private final kotlin.Lazy oplusAodController$delegate;
    private Lazy oplusAodControllerEx;
    private final kotlin.Lazy oplusBiometricAuthController$delegate;
    private Lazy oplusBiometricAuthControllerEx;
    private final kotlin.Lazy oplusBiometricUnlockController$delegate;
    private Lazy oplusBiometricUnlockControllerEx;
    private final kotlin.Lazy oplusBiometricViewCreateFactory$delegate;
    private final kotlin.Lazy oplusBlackScreenGestureControll$delegate;
    private final kotlin.Lazy oplusCoverWindowManager$delegate;
    private Lazy oplusCoverWindowManagerEx;
    private final kotlin.Lazy oplusDoubleClickSleep$delegate;
    private Lazy oplusDoubleClickSleepEx;
    private final kotlin.Lazy oplusDozeService$delegate;
    private Lazy oplusDozeServiceEx;
    private Lazy oplusGaiaManagerEx;
    private Lazy oplusKeyguardAppearAnimControllerImpl;
    private final kotlin.Lazy oplusKeyguardBottomAreaController$delegate;
    private Lazy oplusKeyguardBottomAreaControllerEx;
    private final kotlin.Lazy oplusKeyguardBouncer$delegate;
    private final kotlin.Lazy oplusKeyguardGaiaManager$delegate;
    private final kotlin.Lazy oplusKeyguardSection$delegate;
    private Lazy oplusKeyguardSectionEx;
    private final kotlin.Lazy oplusKeyguardStyleBaseUIController$delegate;
    private Lazy oplusKeyguardStyleBaseUIControllerImpl;
    private Lazy oplusKeyguardStyleWidgetsControllerImpl;
    private final kotlin.Lazy oplusKeyguardVerifyManager$delegate;
    private Lazy oplusKeyguardVerifyManagerEx;
    private final kotlin.Lazy oplusKeyguardVibratorHelper$delegate;
    private Lazy oplusKeyguardVibratorHelperLazy;
    private final kotlin.Lazy oplusKeyguardViewMediatorEx$delegate;
    private Lazy oplusKeyguardViewMediatorExImpl;
    private final kotlin.Lazy oplusKgdImmersiveController$delegate;
    private Lazy oplusKgdImmersiveControllerEx;
    private Lazy oplusKgdMaskInteractorLazy;
    private final kotlin.Lazy oplusLockIconViewController$delegate;
    private Lazy oplusLockIconViewControllerExImpl;
    private final kotlin.Lazy oplusLockScreenWallpaperController$delegate;
    private Lazy oplusLockScreenWallpaperControllerEx;
    private final kotlin.Lazy oplusPanoramicAODUIDeBurnController$delegate;
    private Lazy oplusPanoramicAodControllerEx;
    private final kotlin.Lazy oplusPanoramicAodStatController$delegate;
    private Lazy oplusPanoramicAodStatControllerEx;
    private final kotlin.Lazy oplusPictorialEngineController$delegate;
    private final kotlin.Lazy oplusPreventMode$delegate;
    private Lazy oplusPreventModeEx;
    private final kotlin.Lazy oplusPromptIconViewBinder$delegate;
    private final kotlin.Lazy oplusPromptIconViewModel$delegate;
    private final kotlin.Lazy oplusPromptViewModel$delegate;
    private final kotlin.Lazy oplusSwitchUserUtil$delegate;
    private Lazy oplusSwitchUserUtilEx;
    private Lazy pictorialEngineController;
    private Lazy satellitePolicy;
    private final kotlin.Lazy subFullscreenController$delegate;

    public static OplusAodControllerEx $r8$lambda$1iugmx5oFnCTS_6EnGQFQfjW128(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusAodControllerExImpl oplusAodControllerExImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusAodControllerEx;
        return (lazy == null || (oplusAodControllerExImpl = (OplusAodControllerExImpl) lazy.get()) == null) ? super.getOplusAodController() : oplusAodControllerExImpl;
    }

    public static OplusKeyguardViewMediatorEx $r8$lambda$1j6foX8tpGoRSWNk71YzqueAIJA(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusKeyguardViewMediatorExImpl;
        return (lazy == null || (oplusKeyguardViewMediatorExImpl = (OplusKeyguardViewMediatorExImpl) lazy.get()) == null) ? super.getOplusKeyguardViewMediatorEx() : oplusKeyguardViewMediatorExImpl;
    }

    /* renamed from: $r8$lambda$26--tm9Df1uJGW_DQCFM3BDxsNc, reason: not valid java name */
    public static OplusLockScreenWallpaper m10070$r8$lambda$26tm9Df1uJGW_DQCFM3BDxsNc(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusLockScreenWallpaperControllerEx;
        return (lazy == null || (oplusLockScreenWallpaperController = (OplusLockScreenWallpaperController) lazy.get()) == null) ? super.getOplusLockScreenWallpaperController() : oplusLockScreenWallpaperController;
    }

    public static OplusPromptIconViewBinderExImpl $r8$lambda$4ta4VNQ279FqkwgNyJHLfnDsH0o(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        return new OplusPromptIconViewBinderExImpl(oplusKeyguardDependencyExImpl.context);
    }

    public static IAodSubFullscreenController $r8$lambda$8YQet_Kp_ejMhadq1PzL0jOLSp8(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        AodSubFullscreenController aodSubFullscreenController;
        Lazy lazy = oplusKeyguardDependencyExImpl.aodSubFullscreenControllerLazy;
        return (lazy == null || (aodSubFullscreenController = (AodSubFullscreenController) lazy.get()) == null) ? super.getSubFullscreenController() : aodSubFullscreenController;
    }

    public static OplusBiometricUnlockControllerEx $r8$lambda$9xXyYcStomhmANYGHRX4wJyd7SQ(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusBiometricUnlockControllerExImpl oplusBiometricUnlockControllerExImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusBiometricUnlockControllerEx;
        return (lazy == null || (oplusBiometricUnlockControllerExImpl = (OplusBiometricUnlockControllerExImpl) lazy.get()) == null) ? super.getOplusBiometricUnlockController() : oplusBiometricUnlockControllerExImpl;
    }

    /* renamed from: $r8$lambda$BD0gIPu8t-RFvgSb5vormcXjGuw, reason: not valid java name */
    public static OplusDozeServiceEx m10071$r8$lambda$BD0gIPu8tRFvgSb5vormcXjGuw(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusDozeServiceExImpl oplusDozeServiceExImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusDozeServiceEx;
        return (lazy == null || (oplusDozeServiceExImpl = (OplusDozeServiceExImpl) lazy.get()) == null) ? super.getOplusDozeService() : oplusDozeServiceExImpl;
    }

    public static OplusLockIconViewControllerEx $r8$lambda$BIfHqG9NV_FqMRTnDNieMcV7y5g(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusLockIconViewControllerExImpl;
        return (lazy == null || (oplusLockIconViewControllerExImpl = (OplusLockIconViewControllerExImpl) lazy.get()) == null) ? super.getOplusLockIconViewController() : oplusLockIconViewControllerExImpl;
    }

    public static OplusKeyguardSectionEx $r8$lambda$CkC68H7216B92TGBWNSiGndJoRY(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusKeyguardSectionExImpl oplusKeyguardSectionExImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusKeyguardSectionEx;
        return (lazy == null || (oplusKeyguardSectionExImpl = (OplusKeyguardSectionExImpl) lazy.get()) == null) ? super.getOplusKeyguardSection() : oplusKeyguardSectionExImpl;
    }

    /* renamed from: $r8$lambda$FT7A1q-b5GCF7vjEMIoiEhefI_o, reason: not valid java name */
    public static OplusPanoramicAodStatControllerEx m10072$r8$lambda$FT7A1qb5GCF7vjEMIoiEhefI_o(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusPanoramicAodStatControllerImpl oplusPanoramicAodStatControllerImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusPanoramicAodStatControllerEx;
        return (lazy == null || (oplusPanoramicAodStatControllerImpl = (OplusPanoramicAodStatControllerImpl) lazy.get()) == null) ? super.getOplusPanoramicAodStatController() : oplusPanoramicAodStatControllerImpl;
    }

    public static IKeyguardStyleClockController $r8$lambda$HkkOSGQ5UATMV0Uz0UQuLQduF5c(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.keyguardStyleClockControllerImpl;
        return (lazy == null || (keyguardStyleClockControllerImpl = (KeyguardStyleClockControllerImpl) lazy.get()) == null) ? super.getKeyguardStyleClockController() : keyguardStyleClockControllerImpl;
    }

    /* renamed from: $r8$lambda$IUNEIj_ZM2AWIgHN-Wth8Vrf5_w, reason: not valid java name */
    public static OplusKeyguardBottomAreaControllerEx m10073$r8$lambda$IUNEIj_ZM2AWIgHNWth8Vrf5_w(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusKeyguardBottomAreaControllerEx;
        return (lazy == null || (oplusKeyguardBottomAreaController = (OplusKeyguardBottomAreaController) lazy.get()) == null) ? super.getOplusKeyguardBottomAreaController() : oplusKeyguardBottomAreaController;
    }

    /* renamed from: $r8$lambda$I__ANr6x-x4GCzdMbkAd96kgbRc, reason: not valid java name */
    public static IOplusKeyguardStyleBaseUIController m10074$r8$lambda$I__ANr6xx4GCzdMbkAd96kgbRc(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusKeyguardStyleBaseUIControllerImpl;
        return (lazy == null || (oplusKeyguardStyleBaseUIControllerImpl = (OplusKeyguardStyleBaseUIControllerImpl) lazy.get()) == null) ? super.getOplusKeyguardStyleBaseUIController() : oplusKeyguardStyleBaseUIControllerImpl;
    }

    public static OplusDoubleClickSleepEx $r8$lambda$JVxlkYra24FqHV6ObCGeCxCoipo(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusDoubleClickSleep oplusDoubleClickSleep;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusDoubleClickSleepEx;
        return (lazy == null || (oplusDoubleClickSleep = (OplusDoubleClickSleep) lazy.get()) == null) ? super.getOplusDoubleClickSleep() : oplusDoubleClickSleep;
    }

    public static OplusKgdImmersiveControllerEx $r8$lambda$O3RkScf6ZnIXOJzZRHdiL88I8tg(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusKgdImmersiveController oplusKgdImmersiveController;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusKgdImmersiveControllerEx;
        return (lazy == null || (oplusKgdImmersiveController = (OplusKgdImmersiveController) lazy.get()) == null) ? super.getOplusKgdImmersiveController() : oplusKgdImmersiveController;
    }

    public static OplusKeyguardBouncerExImpl $r8$lambda$PtJOdZM5ZiCRQet1rxCW7NiQ9H4(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        return new OplusKeyguardBouncerExImpl(oplusKeyguardDependencyExImpl.context);
    }

    /* renamed from: $r8$lambda$U3LD-LQwyI-O1c4kjitnNdOCLOg, reason: not valid java name */
    public static NotificationPanelViewControllerEx m10075$r8$lambda$U3LDLQwyIO1c4kjitnNdOCLOg(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        NotificationPanelViewControllerEx notificationPanelViewControllerEx;
        Lazy lazy = oplusKeyguardDependencyExImpl.notificationPanelViewControllerExLazy;
        return (lazy == null || (notificationPanelViewControllerEx = (NotificationPanelViewControllerEx) lazy.get()) == null) ? super.getNotificationPanelViewControllerEx() : notificationPanelViewControllerEx;
    }

    public static OplusKeyguardVerifyManagerEx $r8$lambda$VRdmR_VHRFFvx9huoRqPh1OBIl8(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusKeyguardVerifyManagerEx;
        return (lazy == null || (oplusKeyguardVerifyManagerExImpl = (OplusKeyguardVerifyManagerExImpl) lazy.get()) == null) ? super.getOplusKeyguardVerifyManager() : oplusKeyguardVerifyManagerExImpl;
    }

    public static OplusKeyguardVibratorHelperEx $r8$lambda$VStFcYYABddo9dIk3zoHOS1CtcI(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusKeyguardVibratorHelper oplusKeyguardVibratorHelper;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusKeyguardVibratorHelperLazy;
        return (lazy == null || (oplusKeyguardVibratorHelper = (OplusKeyguardVibratorHelper) lazy.get()) == null) ? super.getOplusKeyguardVibratorHelper() : oplusKeyguardVibratorHelper;
    }

    public static OplusBiometricAuthControllerEx $r8$lambda$WgQjB52WKyLQrg0hrllB2hlFunM(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusBiometricAuthController oplusBiometricAuthController;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusBiometricAuthControllerEx;
        return (lazy == null || (oplusBiometricAuthController = (OplusBiometricAuthController) lazy.get()) == null) ? super.getOplusBiometricAuthController() : oplusBiometricAuthController;
    }

    public static OplusPanoramicAODUIDeBurnInControllerEx $r8$lambda$YmG3_2PNu1Ib5jyawmo7HU5ptfU(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        PanoramicAODUIDeBurnInControllerImpl panoramicAODUIDeBurnInControllerImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusPanoramicAodControllerEx;
        return (lazy == null || (panoramicAODUIDeBurnInControllerImpl = (PanoramicAODUIDeBurnInControllerImpl) lazy.get()) == null) ? super.getOplusPanoramicAODUIDeBurnController() : panoramicAODUIDeBurnInControllerImpl;
    }

    public static OplusBiometricViewCreateFactoryExImpl $r8$lambda$a_C5uNQgPOcIZSbbedbkTIay4x4(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        return new OplusBiometricViewCreateFactoryExImpl(oplusKeyguardDependencyExImpl.context);
    }

    public static OplusKeyguardGaiaManagerExImpl $r8$lambda$blj9eNheNl2vulZON8fzGxsQ4hA(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        return new OplusKeyguardGaiaManagerExImpl(oplusKeyguardDependencyExImpl.context);
    }

    public static OplusPictorialEngineControllerEx $r8$lambda$efMF_OU6FFrG_IzG9fuE_8iqI1Q(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusPictorialEngineControllerExImpl oplusPictorialEngineControllerExImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.pictorialEngineController;
        return (lazy == null || (oplusPictorialEngineControllerExImpl = (OplusPictorialEngineControllerExImpl) lazy.get()) == null) ? super.getOplusPictorialEngineController() : oplusPictorialEngineControllerExImpl;
    }

    public static OplusPreventModeEx $r8$lambda$fULb4JpPBQQY3CWCLOSgdFbInC4(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusPreventModeEx oplusPreventModeEx;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusPreventModeEx;
        return (lazy == null || (oplusPreventModeEx = (OplusPreventModeEx) lazy.get()) == null) ? super.getOplusPreventMode() : oplusPreventModeEx;
    }

    public static OplusCoverWindowManagerEx $r8$lambda$ixLGb8ra2PE3wzwpxXjY0tJEu4s(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusCoverWindowManagerImpl oplusCoverWindowManagerImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusCoverWindowManagerEx;
        return (lazy == null || (oplusCoverWindowManagerImpl = (OplusCoverWindowManagerImpl) lazy.get()) == null) ? super.getOplusCoverWindowManager() : oplusCoverWindowManagerImpl;
    }

    public static IKeyguardStyleWidgetUIController $r8$lambda$kI5wPnHbCXFjzWajHhFt4XriMRk(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIControllerImpl;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusKeyguardStyleWidgetsControllerImpl;
        return (lazy == null || (keyguardStyleWidgetUIControllerImpl = (KeyguardStyleWidgetUIControllerImpl) lazy.get()) == null) ? super.getKeyguardStyleWidgetUIController() : keyguardStyleWidgetUIControllerImpl;
    }

    public static ConfigurationController $r8$lambda$oeHVl5BQotX9v_79fDEGhBcgEPE(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        ConfigurationController configurationController;
        Lazy lazy = oplusKeyguardDependencyExImpl.configurationControllerLazy;
        return (lazy == null || (configurationController = (ConfigurationController) lazy.get()) == null) ? super.getConfigurationController() : configurationController;
    }

    public static OplusSwitchUserUtilEx $r8$lambda$r8EpLlDdjRt2E2ZmqJykDYl3h6U(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        OplusSwitchUserUtil oplusSwitchUserUtil;
        Lazy lazy = oplusKeyguardDependencyExImpl.oplusSwitchUserUtilEx;
        return (lazy == null || (oplusSwitchUserUtil = (OplusSwitchUserUtil) lazy.get()) == null) ? super.getOplusSwitchUserUtil() : oplusSwitchUserUtil;
    }

    public static OplusPromptIconViewModelExImpl $r8$lambda$xFqKxVAslMXBm69BkPuEehYVO6s(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        return new OplusPromptIconViewModelExImpl(oplusKeyguardDependencyExImpl.context);
    }

    /* renamed from: $r8$lambda$yjeLCeEQcLIpovorErF581jgP-4, reason: not valid java name */
    public static OplusPromptViewModelExImpl m10076$r8$lambda$yjeLCeEQcLIpovorErF581jgP4(OplusKeyguardDependencyExImpl oplusKeyguardDependencyExImpl) {
        return new OplusPromptViewModelExImpl(oplusKeyguardDependencyExImpl.context);
    }

    public OplusKeyguardDependencyExImpl(Context context) {
        super(context);
        this.context = context;
        int i = 0;
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(i);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusBiometricAuthController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda02 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(2);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusBiometricUnlockController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda02);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda03 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(14);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKeyguardVerifyManager$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda03);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda04 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(17);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusLockIconViewController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda04);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda05 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(18);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKeyguardBouncer$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda05);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda06 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(19);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusSwitchUserUtil$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda06);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda07 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(20);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKeyguardViewMediatorEx$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda07);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda08 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(21);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda08.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStyleClockController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda08);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda09 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(22);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda09.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationPanelViewControllerEx$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda09);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda010 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(23);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda010.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKeyguardStyleBaseUIController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda010);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda011 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(11);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda011.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStyleWidgetUIController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda011);
        this.oplusBlackScreenGestureControll$delegate = LazyKt__LazyJVMKt.lazy(new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda2());
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda012 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(24);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda012.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusDoubleClickSleep$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda012);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda013 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(25);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda013.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusLockScreenWallpaperController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda013);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda014 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(26);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda014.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusPreventMode$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda014);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda015 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(27);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda015.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKeyguardVibratorHelper$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda015);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda016 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(28);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda016.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusCoverWindowManager$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda016);
        int i2 = 1;
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda9 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda9 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda9(i2);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        this.configurationController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda9);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda9 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda92 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda9(i);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda92.f$0 = this;
        VarHandle.storeStoreFence();
        this.subFullscreenController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda92);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda017 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(i2);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda017.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusDozeService$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda017);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda018 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(3);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda018.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusPanoramicAodStatController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda018);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda019 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(4);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda019.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusAodController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda019);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda020 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(5);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda020.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusPanoramicAODUIDeBurnController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda020);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda021 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(6);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda021.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusBiometricViewCreateFactory$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda021);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda022 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(7);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda022.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKeyguardBottomAreaController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda022);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda023 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(8);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda023.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKeyguardGaiaManager$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda023);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda024 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(9);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda024.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusPictorialEngineController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda024);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda025 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(10);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda025.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusPromptIconViewModel$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda025);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda026 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(12);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda026.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusPromptViewModel$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda026);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda027 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(13);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda027.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusPromptIconViewBinder$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda027);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda028 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(15);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda028.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKeyguardSection$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda028);
        OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0 oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda029 = new OplusKeyguardDependencyExImpl$$ExternalSyntheticLambda0(16);
        oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda029.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKgdImmersiveController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyExImpl$$ExternalSyntheticLambda029);
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusLockIconViewEx creatOplusLockIconView() {
        return new OplusLockIconViewExImpl();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusSubAuthContainerViewEx creatOplusSubAuthContainerView() {
        return new OplusSubAuthContainerViewExImpl(this.context);
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public KeyguardClockPositionAlgorithmEx createKeyguardClockPositionAlgorithmEx(KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm) {
        KeyguardClockPositionAlgorithmExImpl keyguardClockPositionAlgorithmExImpl = new KeyguardClockPositionAlgorithmExImpl();
        keyguardClockPositionAlgorithmExImpl.bind(keyguardClockPositionAlgorithm);
        return keyguardClockPositionAlgorithmExImpl;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusEmergencyButtonEx createOplusEmergencyButton() {
        Context context = this.context;
        Lazy lazy = this.satellitePolicy;
        return new OplusEmergencyButtonExImpl(context, lazy != null ? (SatellitePolicy) lazy.get() : null);
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKeyguardQuickAffordanceInteractorEx createOplusKeyguardQuickAffordanceInteractor() {
        OplusKeyguardQuickAffordanceInteractor oplusKeyguardQuickAffordanceInteractor;
        Lazy lazy = this.keyguardQuickAffordanceInteractor;
        return (lazy == null || (oplusKeyguardQuickAffordanceInteractor = (OplusKeyguardQuickAffordanceInteractor) lazy.get()) == null) ? super.createOplusKeyguardQuickAffordanceInteractor() : oplusKeyguardQuickAffordanceInteractor;
    }

    public final Lazy getAodSubFullscreenControllerLazy() {
        return this.aodSubFullscreenControllerLazy;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public ConfigurationController getConfigurationController() {
        return (ConfigurationController) this.configurationController$delegate.getValue();
    }

    public final Lazy getConfigurationControllerLazy() {
        return this.configurationControllerLazy;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public KeyguardNearbyUnlockController getKeyguardNearbyUnlockController() {
        KeyguardNearbyUnlockControllerImpl keyguardNearbyUnlockControllerImpl;
        Lazy lazy = this.keyguardNearbyUnlockControllerImpl;
        return (lazy == null || (keyguardNearbyUnlockControllerImpl = (KeyguardNearbyUnlockControllerImpl) lazy.get()) == null) ? super.getKeyguardNearbyUnlockController() : keyguardNearbyUnlockControllerImpl;
    }

    public final Lazy getKeyguardNearbyUnlockControllerImpl() {
        return this.keyguardNearbyUnlockControllerImpl;
    }

    public final Lazy getKeyguardQuickAffordanceInteractor() {
        return this.keyguardQuickAffordanceInteractor;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public IKeyguardStyleClockController getKeyguardStyleClockController() {
        return (IKeyguardStyleClockController) this.keyguardStyleClockController$delegate.getValue();
    }

    public final Lazy getKeyguardStyleClockControllerImpl() {
        return this.keyguardStyleClockControllerImpl;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public IKeyguardStyleWidgetUIController getKeyguardStyleWidgetUIController() {
        return (IKeyguardStyleWidgetUIController) this.keyguardStyleWidgetUIController$delegate.getValue();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public NotificationPanelViewControllerEx getNotificationPanelViewControllerEx() {
        return (NotificationPanelViewControllerEx) this.notificationPanelViewControllerEx$delegate.getValue();
    }

    public final Lazy getNotificationPanelViewControllerExLazy() {
        return this.notificationPanelViewControllerExLazy;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusAodControllerEx getOplusAodController() {
        return (OplusAodControllerEx) this.oplusAodController$delegate.getValue();
    }

    public final Lazy getOplusAodControllerEx() {
        return this.oplusAodControllerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusBiometricAuthControllerEx getOplusBiometricAuthController() {
        return (OplusBiometricAuthControllerEx) this.oplusBiometricAuthController$delegate.getValue();
    }

    public final Lazy getOplusBiometricAuthControllerEx() {
        return this.oplusBiometricAuthControllerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusBiometricUnlockControllerEx getOplusBiometricUnlockController() {
        return (OplusBiometricUnlockControllerEx) this.oplusBiometricUnlockController$delegate.getValue();
    }

    public final Lazy getOplusBiometricUnlockControllerEx() {
        return this.oplusBiometricUnlockControllerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusBiometricViewCreateFactoryExImpl getOplusBiometricViewCreateFactory() {
        return (OplusBiometricViewCreateFactoryExImpl) this.oplusBiometricViewCreateFactory$delegate.getValue();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusBlackScreenGestureControllExImpl getOplusBlackScreenGestureControll() {
        return (OplusBlackScreenGestureControllExImpl) this.oplusBlackScreenGestureControll$delegate.getValue();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusCoverWindowManagerEx getOplusCoverWindowManager() {
        return (OplusCoverWindowManagerEx) this.oplusCoverWindowManager$delegate.getValue();
    }

    public final Lazy getOplusCoverWindowManagerEx() {
        return this.oplusCoverWindowManagerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusDoubleClickSleepEx getOplusDoubleClickSleep() {
        return (OplusDoubleClickSleepEx) this.oplusDoubleClickSleep$delegate.getValue();
    }

    public final Lazy getOplusDoubleClickSleepEx() {
        return this.oplusDoubleClickSleepEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusDozeServiceEx getOplusDozeService() {
        return (OplusDozeServiceEx) this.oplusDozeService$delegate.getValue();
    }

    public final Lazy getOplusDozeServiceEx() {
        return this.oplusDozeServiceEx;
    }

    public final Lazy getOplusGaiaManagerEx() {
        return this.oplusGaiaManagerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public IOplusKeyguardAppearAnimController getOplusKeyguardAppearAnimController() {
        OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl;
        Lazy lazy = this.oplusKeyguardAppearAnimControllerImpl;
        return (lazy == null || (oplusKeyguardAppearAnimControllerImpl = (OplusKeyguardAppearAnimControllerImpl) lazy.get()) == null) ? super.getOplusKeyguardAppearAnimController() : oplusKeyguardAppearAnimControllerImpl;
    }

    public final Lazy getOplusKeyguardAppearAnimControllerImpl() {
        return this.oplusKeyguardAppearAnimControllerImpl;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKeyguardBottomAreaControllerEx getOplusKeyguardBottomAreaController() {
        return (OplusKeyguardBottomAreaControllerEx) this.oplusKeyguardBottomAreaController$delegate.getValue();
    }

    public final Lazy getOplusKeyguardBottomAreaControllerEx() {
        return this.oplusKeyguardBottomAreaControllerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKeyguardBouncerEx getOplusKeyguardBouncer() {
        return (OplusKeyguardBouncerEx) this.oplusKeyguardBouncer$delegate.getValue();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKeyguardGaiaManagerExImpl getOplusKeyguardGaiaManager() {
        return (OplusKeyguardGaiaManagerExImpl) this.oplusKeyguardGaiaManager$delegate.getValue();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKeyguardSectionEx getOplusKeyguardSection() {
        return (OplusKeyguardSectionEx) this.oplusKeyguardSection$delegate.getValue();
    }

    public final Lazy getOplusKeyguardSectionEx() {
        return this.oplusKeyguardSectionEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public IOplusKeyguardStyleBaseUIController getOplusKeyguardStyleBaseUIController() {
        return (IOplusKeyguardStyleBaseUIController) this.oplusKeyguardStyleBaseUIController$delegate.getValue();
    }

    public final Lazy getOplusKeyguardStyleBaseUIControllerImpl() {
        return this.oplusKeyguardStyleBaseUIControllerImpl;
    }

    public final Lazy getOplusKeyguardStyleWidgetsControllerImpl() {
        return this.oplusKeyguardStyleWidgetsControllerImpl;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKeyguardVerifyManagerEx getOplusKeyguardVerifyManager() {
        return (OplusKeyguardVerifyManagerEx) this.oplusKeyguardVerifyManager$delegate.getValue();
    }

    public final Lazy getOplusKeyguardVerifyManagerEx() {
        return this.oplusKeyguardVerifyManagerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKeyguardVibratorHelperEx getOplusKeyguardVibratorHelper() {
        return (OplusKeyguardVibratorHelperEx) this.oplusKeyguardVibratorHelper$delegate.getValue();
    }

    public final Lazy getOplusKeyguardVibratorHelperLazy() {
        return this.oplusKeyguardVibratorHelperLazy;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKeyguardViewMediatorEx getOplusKeyguardViewMediatorEx() {
        return (OplusKeyguardViewMediatorEx) this.oplusKeyguardViewMediatorEx$delegate.getValue();
    }

    public final Lazy getOplusKeyguardViewMediatorExImpl() {
        return this.oplusKeyguardViewMediatorExImpl;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKgdImmersiveControllerEx getOplusKgdImmersiveController() {
        return (OplusKgdImmersiveControllerEx) this.oplusKgdImmersiveController$delegate.getValue();
    }

    public final Lazy getOplusKgdImmersiveControllerEx() {
        return this.oplusKgdImmersiveControllerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusKgdMaskInteractorEx getOplusKgdMaskInteractor() {
        Lazy lazy = this.oplusKgdMaskInteractorLazy;
        if (lazy != null) {
            return (OplusKgdMaskInteractor) lazy.get();
        }
        return null;
    }

    public final Lazy getOplusKgdMaskInteractorLazy() {
        return this.oplusKgdMaskInteractorLazy;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusLockIconViewControllerEx getOplusLockIconViewController() {
        return (OplusLockIconViewControllerEx) this.oplusLockIconViewController$delegate.getValue();
    }

    public final Lazy getOplusLockIconViewControllerExImpl() {
        return this.oplusLockIconViewControllerExImpl;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusLockScreenWallpaper getOplusLockScreenWallpaperController() {
        return (OplusLockScreenWallpaper) this.oplusLockScreenWallpaperController$delegate.getValue();
    }

    public final Lazy getOplusLockScreenWallpaperControllerEx() {
        return this.oplusLockScreenWallpaperControllerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusPanoramicAODUIDeBurnInControllerEx getOplusPanoramicAODUIDeBurnController() {
        return (OplusPanoramicAODUIDeBurnInControllerEx) this.oplusPanoramicAODUIDeBurnController$delegate.getValue();
    }

    public final Lazy getOplusPanoramicAodControllerEx() {
        return this.oplusPanoramicAodControllerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusPanoramicAodStatControllerEx getOplusPanoramicAodStatController() {
        return (OplusPanoramicAodStatControllerEx) this.oplusPanoramicAodStatController$delegate.getValue();
    }

    public final Lazy getOplusPanoramicAodStatControllerEx() {
        return this.oplusPanoramicAodStatControllerEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusPictorialEngineControllerEx getOplusPictorialEngineController() {
        return (OplusPictorialEngineControllerEx) this.oplusPictorialEngineController$delegate.getValue();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusPreventModeEx getOplusPreventMode() {
        return (OplusPreventModeEx) this.oplusPreventMode$delegate.getValue();
    }

    public final Lazy getOplusPreventModeEx() {
        return this.oplusPreventModeEx;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusPromptIconViewBinderExImpl getOplusPromptIconViewBinder() {
        return (OplusPromptIconViewBinderExImpl) this.oplusPromptIconViewBinder$delegate.getValue();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusPromptIconViewModelExImpl getOplusPromptIconViewModel() {
        return (OplusPromptIconViewModelExImpl) this.oplusPromptIconViewModel$delegate.getValue();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusPromptViewModelExImpl getOplusPromptViewModel() {
        return (OplusPromptViewModelExImpl) this.oplusPromptViewModel$delegate.getValue();
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public OplusSwitchUserUtilEx getOplusSwitchUserUtil() {
        return (OplusSwitchUserUtilEx) this.oplusSwitchUserUtil$delegate.getValue();
    }

    public final Lazy getOplusSwitchUserUtilEx() {
        return this.oplusSwitchUserUtilEx;
    }

    public final Lazy getPictorialEngineController() {
        return this.pictorialEngineController;
    }

    public final Lazy getSatellitePolicy() {
        return this.satellitePolicy;
    }

    @Override // com.android.keyguard.OplusKeyguardDependencyEx
    public IAodSubFullscreenController getSubFullscreenController() {
        return (IAodSubFullscreenController) this.subFullscreenController$delegate.getValue();
    }

    public final void setAodSubFullscreenControllerLazy(Lazy lazy) {
        this.aodSubFullscreenControllerLazy = lazy;
    }

    public final void setConfigurationControllerLazy(Lazy lazy) {
        this.configurationControllerLazy = lazy;
    }

    public final void setKeyguardNearbyUnlockControllerImpl(Lazy lazy) {
        this.keyguardNearbyUnlockControllerImpl = lazy;
    }

    public final void setKeyguardQuickAffordanceInteractor(Lazy lazy) {
        this.keyguardQuickAffordanceInteractor = lazy;
    }

    public final void setKeyguardStyleClockControllerImpl(Lazy lazy) {
        this.keyguardStyleClockControllerImpl = lazy;
    }

    public final void setNotificationPanelViewControllerExLazy(Lazy lazy) {
        this.notificationPanelViewControllerExLazy = lazy;
    }

    public final void setOplusAodControllerEx(Lazy lazy) {
        this.oplusAodControllerEx = lazy;
    }

    public final void setOplusBiometricAuthControllerEx(Lazy lazy) {
        this.oplusBiometricAuthControllerEx = lazy;
    }

    public final void setOplusBiometricUnlockControllerEx(Lazy lazy) {
        this.oplusBiometricUnlockControllerEx = lazy;
    }

    public final void setOplusCoverWindowManagerEx(Lazy lazy) {
        this.oplusCoverWindowManagerEx = lazy;
    }

    public final void setOplusDoubleClickSleepEx(Lazy lazy) {
        this.oplusDoubleClickSleepEx = lazy;
    }

    public final void setOplusDozeServiceEx(Lazy lazy) {
        this.oplusDozeServiceEx = lazy;
    }

    public final void setOplusGaiaManagerEx(Lazy lazy) {
        this.oplusGaiaManagerEx = lazy;
    }

    public final void setOplusKeyguardAppearAnimControllerImpl(Lazy lazy) {
        this.oplusKeyguardAppearAnimControllerImpl = lazy;
    }

    public final void setOplusKeyguardBottomAreaControllerEx(Lazy lazy) {
        this.oplusKeyguardBottomAreaControllerEx = lazy;
    }

    public final void setOplusKeyguardSectionEx(Lazy lazy) {
        this.oplusKeyguardSectionEx = lazy;
    }

    public final void setOplusKeyguardStyleBaseUIControllerImpl(Lazy lazy) {
        this.oplusKeyguardStyleBaseUIControllerImpl = lazy;
    }

    public final void setOplusKeyguardStyleWidgetsControllerImpl(Lazy lazy) {
        this.oplusKeyguardStyleWidgetsControllerImpl = lazy;
    }

    public final void setOplusKeyguardVerifyManagerEx(Lazy lazy) {
        this.oplusKeyguardVerifyManagerEx = lazy;
    }

    public final void setOplusKeyguardVibratorHelperLazy(Lazy lazy) {
        this.oplusKeyguardVibratorHelperLazy = lazy;
    }

    public final void setOplusKeyguardViewMediatorExImpl(Lazy lazy) {
        this.oplusKeyguardViewMediatorExImpl = lazy;
    }

    public final void setOplusKgdImmersiveControllerEx(Lazy lazy) {
        this.oplusKgdImmersiveControllerEx = lazy;
    }

    public final void setOplusKgdMaskInteractorLazy(Lazy lazy) {
        this.oplusKgdMaskInteractorLazy = lazy;
    }

    public final void setOplusLockIconViewControllerExImpl(Lazy lazy) {
        this.oplusLockIconViewControllerExImpl = lazy;
    }

    public final void setOplusLockScreenWallpaperControllerEx(Lazy lazy) {
        this.oplusLockScreenWallpaperControllerEx = lazy;
    }

    public final void setOplusPanoramicAodControllerEx(Lazy lazy) {
        this.oplusPanoramicAodControllerEx = lazy;
    }

    public final void setOplusPanoramicAodStatControllerEx(Lazy lazy) {
        this.oplusPanoramicAodStatControllerEx = lazy;
    }

    public final void setOplusPreventModeEx(Lazy lazy) {
        this.oplusPreventModeEx = lazy;
    }

    public final void setOplusSwitchUserUtilEx(Lazy lazy) {
        this.oplusSwitchUserUtilEx = lazy;
    }

    public final void setPictorialEngineController(Lazy lazy) {
        this.pictorialEngineController = lazy;
    }

    public final void setSatellitePolicy(Lazy lazy) {
        this.satellitePolicy = lazy;
    }
}
