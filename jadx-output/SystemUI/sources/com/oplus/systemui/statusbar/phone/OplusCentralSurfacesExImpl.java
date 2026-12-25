package com.oplus.systemui.statusbar.phone;

import android.app.Fragment;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.activity.data.repository.ActivityIntentRepository;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyInstance;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.anim.IOplusPanelKeyguardAnimController;
import com.android.systemui.keyguard.anim.IOplusWallpaperAnimController;
import com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.PluginDependencyProvider;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.statusbar.SysUiStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.power.shared.model.WakefulnessState;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.deprecated.QSFragmentLegacy;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationLaunchAnimatorControllerProvider;
import com.android.systemui.statusbar.notification.collection.NotificationCenterManagerEx;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilderEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.OplusCentralSurfacesEx;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.phone.StartInKeyGuardShowParams;
import com.android.systemui.statusbar.phone.StartInKeyGuardShowTypeMethods;
import com.android.systemui.statusbar.phone.StatusBarHideIconsForBouncerManager;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.android.systemui.statusbar.phone.UbiquitousClickAfterDismissedParams;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.startingsurface.SplashscreenContentDrawer;
import com.android.wm.shell.startingsurface.StartingSurface;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.utils.AodCustomizeKeyguardSwitchObserver;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.keyguard.anim.OplusKgdAnimParams;
import com.oplus.systemui.navigationbar.gesture.sidegesture.EventInterceptInjectHelper;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpAnimator;
import com.oplus.systemui.notification.lockscreen.launch.CapsuleLaunchAnimatorControllerProvider;
import com.oplus.systemui.notification.lockscreen.launch.CapsuleTransitionAnimatorController;
import com.oplus.systemui.notification.notificationcenter.NotificationCenterManager;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuNotificationActions;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuTrack;
import com.oplus.systemui.oplusplugin.OplusPluginDependencyProvider;
import com.oplus.systemui.separate.OplusSimpleQSFragment;
import com.oplus.systemui.statusbar.SysUiStateControllerImpl;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogController;
import com.oplus.systemui.statusbar.seeding.OplusSeedlingCardController;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplus.systemui.statusbar.util.StatusBarHelper;
import com.oplus.systemui.utils.Util;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.util.OpUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusCentralSurfacesExImpl extends OplusCentralSurfacesEx implements StartInKeyGuardShowTypeMethods {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusCentralSurfacesExI";
    private ActivityIntentHelper activityIntentHelper;
    private final ActivityStarter activityStarter;
    private final Lazy capsuleLaunchAnimatorControllerProvider;
    private CentralSurfaces centralSurfaces;
    private final Context context;
    private final Lazy flavorManager;
    private final Lazy headsUpAnimator;
    private final KeyguardStateController keyguardStateController;
    private final Lazy keyguardViewMediatorExImpl;
    private final Lazy keyguardViewMediatorLazy;
    private final NotificationLockscreenUserManager lockScreenUserManager;
    public int mDoubleTapPowerApp;
    private final ContentObserver mDoubleTapPowerObserver;
    private final ActivityIntentHelper notifActivityIntentHelper;
    private NotificationActivityStarter notificationActivityStarter;
    private final Lazy notificationCenterManagerEx;
    private final Lazy notificationSectionsManager;
    private final Lazy notificationTopDialogControllerLazy;
    private final Lazy oplusPanelKeyguardAnimController;
    private final OplusPluginDependencyProvider oplusPluginDependencyProvider;
    private final Lazy oplusSeedlingCardController;
    private final Lazy oplusWallpaperAnimController;
    private final Lazy overlayMenuNotificationActionsLazy;
    private final Lazy overlayMenuSessionLazy;
    private final PluginDependencyProvider pluginDependencyProvider;
    private final Lazy powerInteractor;
    private final ShadeController shadeController;
    private final ShadeListBuilderEx shadeListBuilderEx;
    public boolean shouldBeKeyguard;
    private final SysUiStateControllerImpl sysUiStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.OplusCentralSurfacesExImpl$onCentralSurfacesStartComplete$1, reason: invalid class name */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ CentralSurfaces $centralSurfaces;
        public /* synthetic */ OplusCentralSurfacesExImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardGoingAwayChanged() {
            KgdLogUtil.i(OplusCentralSurfacesExImpl.TAG, "onKeyguardGoingAwayChanged->updateScrimController");
            CentralSurfaces centralSurfaces = this.$centralSurfaces;
            OplusCentralSurfacesExImpl$onCentralSurfacesStartComplete$1$onKeyguardGoingAwayChanged$1 oplusCentralSurfacesExImpl$onCentralSurfacesStartComplete$1$onKeyguardGoingAwayChanged$1 = new OplusCentralSurfacesExImpl$onCentralSurfacesStartComplete$1$onKeyguardGoingAwayChanged$1();
            oplusCentralSurfacesExImpl$onCentralSurfacesStartComplete$1$onKeyguardGoingAwayChanged$1.$centralSurfaces = centralSurfaces;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(oplusCentralSurfacesExImpl$onCentralSurfacesStartComplete$1$onKeyguardGoingAwayChanged$1);
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onPrimaryBouncerShowingChanged() {
            StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = this.$centralSurfaces.getStatusBarHideIconsForBouncerManager();
            if (statusBarHideIconsForBouncerManager != null) {
                statusBarHideIconsForBouncerManager.setBouncerShowingAndTriggerUpdate(((KeyguardStateControllerImpl) this.this$0.keyguardStateController).mPrimaryBouncerShowing);
            }
        }
    }

    public OplusCentralSurfacesExImpl(Context context, KeyguardStateController keyguardStateController, NotificationLockscreenUserManager notificationLockscreenUserManager, Lazy lazy, Lazy lazy2, Lazy lazy3, ActivityStarter activityStarter, Lazy lazy4, Lazy lazy5, ShadeListBuilderEx shadeListBuilderEx, ShadeController shadeController, Lazy lazy6, PluginDependencyProvider pluginDependencyProvider, OplusPluginDependencyProvider oplusPluginDependencyProvider, SysUiStateControllerImpl sysUiStateControllerImpl, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, Lazy lazy12, Lazy lazy13, Lazy lazy14, ActivityIntentHelper activityIntentHelper) {
        this.context = context;
        this.keyguardStateController = keyguardStateController;
        this.lockScreenUserManager = notificationLockscreenUserManager;
        this.notificationCenterManagerEx = lazy;
        this.overlayMenuSessionLazy = lazy2;
        this.overlayMenuNotificationActionsLazy = lazy3;
        this.activityStarter = activityStarter;
        this.notificationSectionsManager = lazy4;
        this.flavorManager = lazy5;
        this.shadeListBuilderEx = shadeListBuilderEx;
        this.shadeController = shadeController;
        this.notificationTopDialogControllerLazy = lazy6;
        this.pluginDependencyProvider = pluginDependencyProvider;
        this.oplusPluginDependencyProvider = oplusPluginDependencyProvider;
        this.sysUiStateController = sysUiStateControllerImpl;
        this.oplusPanelKeyguardAnimController = lazy7;
        this.oplusWallpaperAnimController = lazy8;
        this.keyguardViewMediatorLazy = lazy9;
        this.headsUpAnimator = lazy10;
        this.oplusSeedlingCardController = lazy11;
        this.powerInteractor = lazy12;
        this.keyguardViewMediatorExImpl = lazy13;
        this.capsuleLaunchAnimatorControllerProvider = lazy14;
        this.notifActivityIntentHelper = activityIntentHelper;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.mDoubleTapPowerObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.statusbar.phone.OplusCentralSurfacesExImpl$mDoubleTapPowerObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                int intForUser = Settings.Secure.getIntForUser(this.this$0.context.getContentResolver(), "double_tap_power_button_value", 0, -2);
                Log.i("OplusCentralSurfacesExI", "DoubleTapPower: app=" + intForUser);
                this.this$0.mDoubleTapPowerApp = intForUser;
            }
        };
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public final void collapseShadePanel() {
        this.shadeController.animateCollapseShade(0);
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public QS createDefaultQSFragment(FragmentService fragmentService, NotificationShadeWindowView notificationShadeWindowView, boolean z) {
        if (z) {
            FragmentHostManager fragmentHostManager = fragmentService.getFragmentHostManager(notificationShadeWindowView);
            ComponentCallbacks2 componentCallbacks2Instantiate = fragmentHostManager.mPlugins.instantiate(fragmentHostManager.mContext, OplusSimpleQSFragment.class.getName(), null);
            componentCallbacks2Instantiate.getClass();
            return (QS) componentCallbacks2Instantiate;
        }
        FragmentHostManager fragmentHostManager2 = fragmentService.getFragmentHostManager(notificationShadeWindowView);
        ComponentCallbacks2 componentCallbacks2Instantiate2 = fragmentHostManager2.mPlugins.instantiate(fragmentHostManager2.mContext, QSFragmentLegacy.class.getName(), null);
        componentCallbacks2Instantiate2.getClass();
        return (QS) componentCallbacks2Instantiate2;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public void dismissSettingsPanel(String str) {
        ((OverlayMenuSessionController) this.overlayMenuSessionLazy.get()).requestHide(str, !((KeyguardViewMediator) this.keyguardViewMediatorLazy.get()).mGoingToSleep, null);
        ((OverlayMenuNotificationActions) this.overlayMenuNotificationActionsLazy.get()).dismissDialog(str);
        ((NotificationTopDialogController) this.notificationTopDialogControllerLazy.get()).dismissDialog(str);
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public ActivityTransitionAnimator.Controller getAnimatorController(ExpandableNotificationRow expandableNotificationRow, NotificationLaunchAnimatorControllerProvider notificationLaunchAnimatorControllerProvider) {
        CapsuleTransitionAnimatorController animatorController;
        if (expandableNotificationRow.mExpandableViewEx.getCapsuleProgress() == 1.0f && (animatorController = ((CapsuleLaunchAnimatorControllerProvider) this.capsuleLaunchAnimatorControllerProvider.get()).getAnimatorController(expandableNotificationRow, (Runnable) null)) != null) {
            return animatorController;
        }
        if (expandableNotificationRow.isChildInGroup() && !expandableNotificationRow.mPinnedStatus.isPinned() && !expandableNotificationRow.isHeadsUpState()) {
            ExpandableNotificationRow notificationParent = expandableNotificationRow.getNotificationParent();
            if (notificationParent.mPinnedStatus.isPinned() && notificationParent.isHeadsUpState()) {
                return notificationLaunchAnimatorControllerProvider.getAnimatorController(notificationParent, null);
            }
        }
        return notificationLaunchAnimatorControllerProvider.getAnimatorController(expandableNotificationRow, null);
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public int getBackgroundColor(TaskInfo taskInfo, Optional<StartingSurface> optional) {
        int backgroundColor;
        if (optional.isPresent()) {
            backgroundColor = optional.get().getBackgroundColor(taskInfo);
        } else {
            Log.w("CentralSurfaces", "No starting surface, defaulting to SystemBGColor");
            backgroundColor = SplashscreenContentDrawer.getSystemBGColor();
        }
        return OplusCentralSurfacesExImplKt.refactSplashscreenBgColor(this.context, backgroundColor);
    }

    public final CentralSurfaces getCentralSurfaces() {
        return this.centralSurfaces;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public Intent getDoubleTapPowerOpAppIntent(int i, int i2) {
        int i3;
        PackageManager packageManager = this.context.getPackageManager();
        Intent intent = null;
        if (i == 1 && (i3 = this.mDoubleTapPowerApp) != 0) {
            if (i3 == 1) {
                intent = new Intent("coloros.wallet.intent.action.OPEN");
                intent.setFlags(268468224);
            } else if (i3 == 2 && Util.isPackageInstalledAsUser(this.context, Util.ALEXA_PKG, 0, i2)) {
                List list = OpUtils.PACKAGE_LISTENERS;
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isExpRegion()) {
                    Log.d(TAG, "launch alexa");
                    Intent intent2 = new Intent();
                    intent2.setAction(Util.ALEXA_ACTION);
                    intent2.setPackage(Util.ALEXA_PKG);
                    if (intent2.resolveActivity(packageManager) == null) {
                        Log.i(TAG, "getLaunchIntent of alexa");
                        intent2 = packageManager.getLaunchIntentForPackage(Util.ALEXA_PKG);
                    }
                    intent = intent2;
                    if (intent != null) {
                        intent.putExtra("isAlexa", true);
                    }
                }
            }
            Log.i(TAG, "DoubleTapPower: getDoubleTapPowerOpAppIntent " + this.mDoubleTapPowerApp + ", " + intent);
        }
        return intent;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public boolean getIsPanelShowing() {
        OverlayMenuSessionController overlayMenuSessionController = (OverlayMenuSessionController) this.overlayMenuSessionLazy.get();
        if (overlayMenuSessionController.isShowing(OverlayMenuTrack.CUSTOM)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusCentralSurfacesExI-->getIsPanelShowing: isSeedlingPopupMenuShowing");
            }
            return true;
        }
        if (!overlayMenuSessionController.isShowing(OverlayMenuTrack.NOTIFICATION)) {
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusCentralSurfacesExI-->getIsPanelShowing: isNotificationPopupMenuShowing");
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public boolean getShouldBeKeyguard() {
        return this.shouldBeKeyguard;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public void initKeyguard(NotificationShadeWindowViewController notificationShadeWindowViewController, NotificationPanelViewController notificationPanelViewController) {
        OplusKgdAnimParams.INSTANCE.initOliveLink(this.context);
        ((IOplusPanelKeyguardAnimController) this.oplusPanelKeyguardAnimController.get()).init(notificationPanelViewController);
        ((IOplusWallpaperAnimController) this.oplusWallpaperAnimController.get()).init(notificationPanelViewController);
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public final boolean isCustomizeKgdSwitchOFF() {
        AodCustomizeKeyguardSwitchObserver.Companion.getClass();
        return AodCustomizeKeyguardSwitchObserver.isCustomizeKgdSwitchOFF;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public final boolean isInBackGesture() {
        return ((EventInterceptInjectHelper) EventInterceptInjectHelper.INSTANCE.get()).isInGesture();
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public final boolean isInterceptScrimToUnlock() {
        boolean z = ((KeyguardStateControllerImpl) this.keyguardStateController).mKeyguardGoingAway;
        boolean oplusKeyguardGoingAway = ((OplusKeyguardViewMediatorExImpl) this.keyguardViewMediatorExImpl.get()).getOplusKeyguardGoingAway();
        boolean z2 = ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing;
        boolean z3 = z2 && ((KeyguardViewMediator) this.keyguardViewMediatorLazy.get()).mWakeAndUnlocking && ((KeyguardStateControllerImpl) this.keyguardStateController).mOccluded;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" isWakingUnlockToOcclude=", "OplusCentralSurfacesExI-->", TextFieldImplKt$$ExternalSyntheticOutline0.m("isInterceptScrimToUnlock isKeyguardGoingAway=", " isOplusKeyguardGoingAway=", " isShowing=", z, oplusKeyguardGoingAway), z2, z3));
        }
        return z2 && (z || oplusKeyguardGoingAway || z3);
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public final boolean isPanoramicAodInShowWhenFpUnlock() {
        return KeyguardRapidUnlockUtils.Companion.getInstance().isPanoramicAodFpUnlock;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isShowOverLockscreen(java.lang.Object r4, boolean r5) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof android.content.Intent
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L25
            com.android.systemui.statusbar.policy.KeyguardStateController r5 = r3.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r5 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r5
            boolean r5 = r5.mShowing
            if (r5 == 0) goto L5e
            com.android.systemui.ActivityIntentHelper r5 = r3.activityIntentHelper
            if (r5 == 0) goto L5e
            android.content.Intent r4 = (android.content.Intent) r4
            com.android.systemui.statusbar.NotificationLockscreenUserManager r3 = r3.lockScreenUserManager
            int r3 = r3.getCurrentUserId()
            android.content.pm.ActivityInfo r3 = r5.getTargetActivityInfo(r4, r3, r1)
            boolean r3 = com.android.systemui.activity.data.repository.ActivityIntentRepository.wouldActivityInfoShowOverLockscreen(r3)
            if (r3 != r2) goto L5e
            goto L5d
        L25:
            boolean r0 = r4 instanceof android.app.PendingIntent
            if (r0 == 0) goto L46
            com.android.systemui.statusbar.policy.KeyguardStateController r0 = r3.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r0 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r0
            boolean r0 = r0.mShowing
            if (r0 == 0) goto L5e
            if (r5 != 0) goto L5d
            com.android.systemui.ActivityIntentHelper r5 = r3.activityIntentHelper
            if (r5 == 0) goto L5e
            android.app.PendingIntent r4 = (android.app.PendingIntent) r4
            com.android.systemui.statusbar.NotificationLockscreenUserManager r3 = r3.lockScreenUserManager
            int r3 = r3.getCurrentUserId()
            boolean r3 = r5.wouldPendingShowOverLockscreen(r3, r4)
            if (r3 != r2) goto L5e
            goto L5d
        L46:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 == 0) goto L5e
            com.android.systemui.statusbar.policy.KeyguardStateController r3 = r3.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r3 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r3
            boolean r3 = r3.mShowing
            if (r3 == 0) goto L5e
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r4 = -1
            if (r3 == r4) goto L5e
            if (r5 == 0) goto L5e
        L5d:
            return r2
        L5e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.OplusCentralSurfacesExImpl.isShowOverLockscreen(java.lang.Object, boolean):boolean");
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public boolean isTransitionInterrupt(ShadeSurface shadeSurface) {
        if (shadeSurface instanceof NotificationPanelViewController) {
            return NotificationExtFlag.OPLUS_HEADSUP ? ((HeadsUpAnimator) this.headsUpAnimator.get()).getIsNeedInterceptZoom() : ((NotificationPanelViewController) shadeSurface).getExt().getIsNeedInterceptZoom();
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public final boolean isWakingFromFingerprintButNotUnlocking(boolean z) {
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        boolean z2 = false;
        if (!companion.isPanoramicAodEnable(this.context) && !companion.isWorkShopAodEnable(this.context)) {
            return false;
        }
        if (!z) {
            WakefulnessModel wakefulnessModel = (WakefulnessModel) ((PowerInteractor) this.powerInteractor.get()).getDetailedWakefulness().getValue();
            if (wakefulnessModel.getInternalWakefulnessState() == WakefulnessState.STARTING_TO_WAKE && wakefulnessModel.getLastWakeReason() == WakeSleepReason.OTHER && wakefulnessModel.getLastWakeReason().getPowerManagerWakeReason() == 98) {
                z2 = true;
            }
        }
        if (z2 && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusCentralSurfacesExI-->isWakingFromFingerprintButNotUnlocking = true");
        }
        return z2;
    }

    public final boolean loopStartActivity(Context context, Iterator<? extends Intent> it, String str) {
        ActivityIntentHelper activityIntentHelper;
        if (!it.hasNext()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusCentralSurfacesExI-->loopStartActivity, iterator has no next");
            }
            return false;
        }
        try {
            Intent next = it.next();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sb = new StringBuilder("OplusCentralSurfacesExI-->");
                sb.append("loopStartActivity, intent.action: " + (next != null ? next.getAction() : ""));
                Log.d("SystemUi--Notification", sb.toString());
            }
            boolean z = ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing && next != null && (activityIntentHelper = this.activityIntentHelper) != null && ActivityIntentRepository.wouldActivityInfoShowOverLockscreen(activityIntentHelper.getTargetActivityInfo(next, this.lockScreenUserManager.getCurrentUserId(), false));
            OplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1 oplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1 = new OplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1();
            oplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1.this$0 = this;
            oplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1.$intent = next;
            oplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1.$iterator = it;
            oplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1.$showOverLockscreen = z;
            VarHandle.storeStoreFence();
            if (z) {
                ((OplusSeedlingCardController) this.oplusSeedlingCardController.get()).setShowActivityOverLockscreen(true);
                oplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1.onDismiss();
            } else {
                this.activityStarter.dismissKeyguardThenExecute(oplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1, null, false);
            }
            if (str != null) {
                NotificationStatisticUtil.ubiquitousNotificationClick(context, str);
                return true;
            }
        } catch (Exception e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                String string = e.toString();
                Log.d("SystemUi--Notification", "OplusCentralSurfacesExI-->".concat(string != null ? string : ""));
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public void onCentralSurfacesStartComplete(CentralSurfaces centralSurfaces, ActivityIntentHelper activityIntentHelper, NotificationActivityStarter notificationActivityStarter, NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationPanelViewController notificationPanelViewController) {
        this.centralSurfaces = centralSurfaces;
        this.activityIntentHelper = activityIntentHelper;
        this.notificationActivityStarter = notificationActivityStarter;
        ((NotificationCenterManager) ((NotificationCenterManagerEx) this.notificationCenterManagerEx.get())).onCentralSurfacesStartComplete();
        this.pluginDependencyProvider.allowPluginDependency(SysUiStateController.class, this.sysUiStateController);
        this.oplusPluginDependencyProvider.allowPluginDependency(SysUiStateController.class, this.sysUiStateController);
        this.mDoubleTapPowerObserver.onChange(true);
        this.context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("double_tap_power_button_value"), true, this.mDoubleTapPowerObserver, -1);
        this.shadeListBuilderEx.setNotificationPanelViewController(notificationPanelViewController);
        StatusBarHelper.Companion.getInstance(this.context).registerCurrentTypefaceObserver();
        OplusKeyboardShortcutsDependencyInstance.INSTANCE.getOplusKeyboardShortcutsInstance().getKeyboardShortcutsGuideEx().initialize();
        KeyguardStateController keyguardStateController = this.keyguardStateController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$centralSurfaces = centralSurfaces;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public final void onScreenTurnedOff(boolean z) {
        if (z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "CentralSurfaces-->instantly collapse the shade when screen turned off");
            }
            this.shadeController.collapseShade(false);
        }
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public void onStatusBarViewUpdated(PhoneStatusBarView phoneStatusBarView, PhoneStatusBarViewController phoneStatusBarViewController, PhoneStatusBarTransitions phoneStatusBarTransitions) {
        ((OplusFlavorManager) this.flavorManager.get()).getMiniCapsuleManager().injectStatusBarView(phoneStatusBarView);
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public void setBrightnessMirrorController(Fragment fragment, MirrorController mirrorController) {
        QSFragmentLegacy qSFragmentLegacy = fragment instanceof QSFragmentLegacy ? (QSFragmentLegacy) fragment : null;
        if (qSFragmentLegacy != null) {
            qSFragmentLegacy.setBrightnessMirrorController(mirrorController);
        }
    }

    public final void setCentralSurfaces(CentralSurfaces centralSurfaces) {
        this.centralSurfaces = centralSurfaces;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public void setShouldBeKeyguard(boolean z) {
        this.shouldBeKeyguard = z;
    }

    @Override // com.android.systemui.statusbar.phone.OplusCentralSurfacesEx
    public final boolean shouldDeferHideKeyguardForRemoteAppOpen() {
        OplusKgdTransitionAnimationController oplusKgdTransitionAnimationController;
        OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = (OplusKeyguardViewMediatorExImpl) this.keyguardViewMediatorExImpl.get();
        if (oplusKeyguardViewMediatorExImpl == null || (oplusKgdTransitionAnimationController = oplusKeyguardViewMediatorExImpl.getOplusKgdTransitionAnimationController()) == null) {
            return false;
        }
        return oplusKgdTransitionAnimationController.shouldDeferHideKeyguardForRemoteAppOpen();
    }

    @Override // com.android.systemui.statusbar.phone.StartInKeyGuardShowTypeMethods
    public boolean startInKeyGuardShow(StartInKeyGuardShowParams startInKeyGuardShowParams) {
        try {
            if (startInKeyGuardShowParams instanceof StartInKeyGuardShowParams.StartIntentInKeyGuardShowParam) {
                return startIntentInKeyGuardShow(((StartInKeyGuardShowParams.StartIntentInKeyGuardShowParam) startInKeyGuardShowParams).getIterator(), ((StartInKeyGuardShowParams.StartIntentInKeyGuardShowParam) startInKeyGuardShowParams).getSeedServiceId(), ((StartInKeyGuardShowParams.StartIntentInKeyGuardShowParam) startInKeyGuardShowParams).getOverLockscreen(), ((StartInKeyGuardShowParams.StartIntentInKeyGuardShowParam) startInKeyGuardShowParams).getOverrideTransition());
            }
            if (startInKeyGuardShowParams instanceof StartInKeyGuardShowParams.StartPendingIntentInKeyGuardShowParam) {
                String seedServiceId = ((StartInKeyGuardShowParams.StartPendingIntentInKeyGuardShowParam) startInKeyGuardShowParams).getSeedServiceId();
                PendingIntent pendingIntent = ((StartInKeyGuardShowParams.StartPendingIntentInKeyGuardShowParam) startInKeyGuardShowParams).getPendingIntent();
                boolean overLockscreen = ((StartInKeyGuardShowParams.StartPendingIntentInKeyGuardShowParam) startInKeyGuardShowParams).getOverLockscreen();
                boolean overrideTransition = ((StartInKeyGuardShowParams.StartPendingIntentInKeyGuardShowParam) startInKeyGuardShowParams).getOverrideTransition();
                boolean zIsShowOverLockscreen = isShowOverLockscreen(pendingIntent, overLockscreen);
                startTypeAction(new UbiquitousClickAfterDismissedParams.UbiquitousClickPendingIntentParam(zIsShowOverLockscreen, pendingIntent, overrideTransition, seedServiceId), zIsShowOverLockscreen, seedServiceId);
                return true;
            }
            if (!(startInKeyGuardShowParams instanceof StartInKeyGuardShowParams.StartTaskIdInKeyGuardShowParam)) {
                throw new NoWhenBranchMatchedException();
            }
            String seedServiceId2 = ((StartInKeyGuardShowParams.StartTaskIdInKeyGuardShowParam) startInKeyGuardShowParams).getSeedServiceId();
            int taskId = ((StartInKeyGuardShowParams.StartTaskIdInKeyGuardShowParam) startInKeyGuardShowParams).getTaskId();
            Intent baseIntent = ((StartInKeyGuardShowParams.StartTaskIdInKeyGuardShowParam) startInKeyGuardShowParams).getBaseIntent();
            boolean overLockscreen2 = ((StartInKeyGuardShowParams.StartTaskIdInKeyGuardShowParam) startInKeyGuardShowParams).getOverLockscreen();
            boolean overrideTransition2 = ((StartInKeyGuardShowParams.StartTaskIdInKeyGuardShowParam) startInKeyGuardShowParams).getOverrideTransition();
            boolean zIsShowOverLockscreen2 = isShowOverLockscreen(Integer.valueOf(taskId), overLockscreen2);
            startTypeAction(new UbiquitousClickAfterDismissedParams.UbiquitousClickTaskIdParam(zIsShowOverLockscreen2, taskId, baseIntent, overrideTransition2, seedServiceId2), zIsShowOverLockscreen2, seedServiceId2);
            return true;
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, e.toString(), null, 8);
            return true;
        }
    }

    public final boolean startIntentInKeyGuardShow(Iterator it, String str, boolean z, boolean z2) {
        if (!it.hasNext()) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                return false;
            }
            Log.d("SystemUi--Notification", "OplusCentralSurfacesExI-->startInKeyGuardShow, iterator has no next");
            return false;
        }
        Intent intent = (Intent) it.next();
        boolean zIsShowOverLockscreen = isShowOverLockscreen(intent, z);
        NotificationActivityStarter notificationActivityStarter = this.notificationActivityStarter;
        if (notificationActivityStarter instanceof StatusBarNotificationActivityStarter) {
            startTypeAction(new UbiquitousClickAfterDismissedParams.UbiquitousClickIntentParam(intent, it, zIsShowOverLockscreen, (StatusBarNotificationActivityStarter) notificationActivityStarter, z2, str), zIsShowOverLockscreen, str);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c A[PHI: r4
  0x002c: PHI (r4v11 boolean) = (r4v4 boolean), (r4v6 boolean), (r4v16 boolean) binds: [B:29:0x007f, B:18:0x005a, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startTypeAction(com.android.systemui.statusbar.phone.UbiquitousClickAfterDismissedParams r9, boolean r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.OplusCentralSurfacesExImpl.startTypeAction(com.android.systemui.statusbar.phone.UbiquitousClickAfterDismissedParams, boolean, java.lang.String):void");
    }
}
