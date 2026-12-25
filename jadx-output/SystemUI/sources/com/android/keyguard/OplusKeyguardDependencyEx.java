package com.android.keyguard;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.android.keyguard.covermanager.OplusCoverWindowManagerEx;
import com.android.keyguard.utils.OplusKeyguardGaiaManagerEx;
import com.android.keyguard.utils.OplusSwitchUserUtilEx;
import com.android.keyguard.wallpaper.OplusLockScreenWallpaper;
import com.android.keyguard.wallpaper.OplusPictorialEngineControllerEx;
import com.android.systemui.aod.OplusAodControllerEx;
import com.android.systemui.aod.OplusDozeServiceEx;
import com.android.systemui.aod.OplusPanoramicAODUIDeBurnInControllerEx;
import com.android.systemui.aod.OplusPanoramicAodStatControllerEx;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.biometrics.OplusBiometricViewCreateFactoryEx;
import com.android.systemui.biometrics.ui.binder.OplusPromptIconViewBinderEx;
import com.android.systemui.biometrics.ui.viewmodel.OplusPromptIconViewModelEx;
import com.android.systemui.biometrics.ui.viewmodel.OplusPromptViewModelEx;
import com.android.systemui.keyguard.KeyguardNotificationCapsuleInteractorEx;
import com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx;
import com.android.systemui.keyguard.KeyguardNotificationCapsuleViewObserver;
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
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusKeyguardDependencyEx {
    private final Lazy configurationController$delegate;
    private final KeyguardNearbyUnlockController keyguardNearbyUnlockController;
    private final Lazy keyguardStyleClockController$delegate;
    private final Lazy keyguardStyleWidgetUIController$delegate;
    private final Lazy notificationPanelViewControllerEx$delegate;
    private final Lazy oplusAodController$delegate;
    private final Lazy oplusBiometricAuthController$delegate;
    private final Lazy oplusBiometricUnlockController$delegate;
    private final Lazy oplusBiometricViewCreateFactory$delegate;
    private final Lazy oplusBlackScreenGestureControll$delegate;
    private final Lazy oplusCoverWindowManager$delegate;
    private final Lazy oplusDoubleClickSleep$delegate;
    private final Lazy oplusDozeService$delegate;
    private final IOplusKeyguardAppearAnimController oplusKeyguardAppearAnimController;
    private final Lazy oplusKeyguardBottomAreaController$delegate;
    private final Lazy oplusKeyguardBouncer$delegate;
    private final Lazy oplusKeyguardGaiaManager$delegate;
    private final Lazy oplusKeyguardNotificationCapsuleInteractor$delegate;
    private final Lazy oplusKeyguardSection$delegate;
    private final Lazy oplusKeyguardStyleBaseUIController$delegate;
    private final Lazy oplusKeyguardVerifyManager$delegate;
    private final Lazy oplusKeyguardVibratorHelper$delegate;
    private final OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx;
    private final Lazy oplusKgdImmersiveController$delegate;
    private final Lazy oplusLockIconViewController$delegate;
    private final Lazy oplusLockScreenWallpaperController$delegate;
    private final Lazy oplusPanoramicAODUIDeBurnController$delegate;
    private final Lazy oplusPanoramicAodStatController$delegate;
    private final Lazy oplusPictorialEngineController$delegate;
    private final Lazy oplusPreventMode$delegate;
    private final Lazy oplusPromptIconViewBinder$delegate;
    private final Lazy oplusPromptIconViewModel$delegate;
    private final Lazy oplusPromptViewModel$delegate;
    private final Lazy oplusSwitchUserUtil$delegate;
    public dagger.Lazy primaryBouncerInteractor;
    private final Lazy subFullscreenController$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.OplusKeyguardDependencyEx$createKeyguardNotificationCapsuleViewController$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements KeyguardNotificationCapsuleViewControllerEx {
        @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx
        public /* bridge */ /* synthetic */ RectF getPositionRegion() {
            return super.getPositionRegion();
        }

        @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx
        public /* bridge */ /* synthetic */ boolean handleTouchEvent(MotionEvent motionEvent) {
            return super.handleTouchEvent(motionEvent);
        }

        @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx
        public /* bridge */ /* synthetic */ boolean onIntercept(MotionEvent motionEvent) {
            return super.onIntercept(motionEvent);
        }

        @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx
        public /* bridge */ /* synthetic */ boolean registerObserver(KeyguardNotificationCapsuleViewObserver keyguardNotificationCapsuleViewObserver) {
            return super.registerObserver(keyguardNotificationCapsuleViewObserver);
        }

        @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx
        public /* bridge */ /* synthetic */ void setup(OplusKeyguardBottomAreaControllerEx oplusKeyguardBottomAreaControllerEx) {
            super.setup(oplusKeyguardBottomAreaControllerEx);
        }

        @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx
        public /* bridge */ /* synthetic */ boolean unRegisterObserver(KeyguardNotificationCapsuleViewObserver keyguardNotificationCapsuleViewObserver) {
            return super.unRegisterObserver(keyguardNotificationCapsuleViewObserver);
        }

        @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx
        public /* bridge */ /* synthetic */ Object updateKeyguardNotificationCapsuleView(Continuation continuation) {
            return super.updateKeyguardNotificationCapsuleView(continuation);
        }

        @Override // com.android.systemui.keyguard.KeyguardNotificationCapsuleViewControllerEx
        public /* bridge */ /* synthetic */ Object updateNotificationCapsuleGotoState(Continuation continuation) {
            return super.updateNotificationCapsuleGotoState(continuation);
        }
    }

    public OplusKeyguardDependencyEx(Context context) {
        final int i = 0;
        this.oplusBiometricAuthController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i2 = 1;
        this.oplusBiometricUnlockController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i3 = 12;
        this.oplusKeyguardVerifyManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i4 = 15;
        this.oplusAodController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i5 = 16;
        this.oplusPanoramicAODUIDeBurnController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i6 = 17;
        this.oplusDozeService$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i7 = 18;
        this.oplusPanoramicAodStatController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i8 = 19;
        this.oplusCoverWindowManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i9 = 2;
        OplusKeyguardDependencyEx$$ExternalSyntheticLambda10 oplusKeyguardDependencyEx$$ExternalSyntheticLambda10 = new OplusKeyguardDependencyEx$$ExternalSyntheticLambda10(i9);
        oplusKeyguardDependencyEx$$ExternalSyntheticLambda10.f$0 = context;
        VarHandle.storeStoreFence();
        this.oplusBiometricViewCreateFactory$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyEx$$ExternalSyntheticLambda10);
        final int i10 = 21;
        this.oplusBlackScreenGestureControll$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i11 = 9;
        this.oplusDoubleClickSleep$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i12 = 20;
        this.oplusLockScreenWallpaperController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i13 = 22;
        this.oplusSwitchUserUtil$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i14 = 23;
        this.oplusPreventMode$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i15 = 24;
        this.oplusKeyguardBottomAreaController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i16 = 25;
        this.oplusKeyguardNotificationCapsuleInteractor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i17 = 26;
        this.oplusPictorialEngineController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i17) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i18 = 27;
        this.oplusKeyguardBouncer$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i18) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i19 = 28;
        this.oplusKeyguardVibratorHelper$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i19) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        OplusKeyguardDependencyEx$$ExternalSyntheticLambda10 oplusKeyguardDependencyEx$$ExternalSyntheticLambda102 = new OplusKeyguardDependencyEx$$ExternalSyntheticLambda10(i);
        oplusKeyguardDependencyEx$$ExternalSyntheticLambda102.f$0 = context;
        VarHandle.storeStoreFence();
        this.configurationController$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyEx$$ExternalSyntheticLambda102);
        this.subFullscreenController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        this.keyguardNearbyUnlockController = new KeyguardNearbyUnlockController();
        this.oplusKeyguardViewMediatorEx = new OplusKeyguardViewMediatorEx();
        final int i20 = 3;
        this.keyguardStyleClockController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i20) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        OplusKeyguardDependencyEx$$ExternalSyntheticLambda10 oplusKeyguardDependencyEx$$ExternalSyntheticLambda103 = new OplusKeyguardDependencyEx$$ExternalSyntheticLambda10(i2);
        oplusKeyguardDependencyEx$$ExternalSyntheticLambda103.f$0 = context;
        VarHandle.storeStoreFence();
        this.notificationPanelViewControllerEx$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardDependencyEx$$ExternalSyntheticLambda103);
        final int i21 = 4;
        this.oplusKeyguardStyleBaseUIController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i21) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i22 = 5;
        this.keyguardStyleWidgetUIController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i22) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        this.oplusKeyguardAppearAnimController = new IOplusKeyguardAppearAnimController();
        final int i23 = 6;
        this.oplusLockIconViewController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i23) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i24 = 7;
        this.oplusKeyguardGaiaManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i24) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i25 = 8;
        this.oplusPromptIconViewModel$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i25) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i26 = 10;
        this.oplusPromptViewModel$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i26) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i27 = 11;
        this.oplusPromptIconViewBinder$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i27) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i28 = 13;
        this.oplusKeyguardSection$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i28) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
        final int i29 = 14;
        this.oplusKgdImmersiveController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.keyguard.OplusKeyguardDependencyEx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i29) {
                    case 0:
                        return new OplusBiometricAuthControllerEx();
                    case 1:
                        return new OplusBiometricUnlockControllerEx();
                    case 2:
                        return new IAodSubFullscreenController();
                    case 3:
                        return new OplusKeyguardDependencyEx$keyguardStyleClockController$2$1();
                    case 4:
                        return new OplusKeyguardDependencyEx$oplusKeyguardStyleBaseUIController$2$1();
                    case 5:
                        return new OplusKeyguardDependencyEx$keyguardStyleWidgetUIController$2$1();
                    case 6:
                        return new OplusLockIconViewControllerEx();
                    case 7:
                        return new OplusKeyguardGaiaManagerEx();
                    case 8:
                        return new OplusPromptIconViewModelEx();
                    case 9:
                        return new OplusDoubleClickSleepEx();
                    case 10:
                        return new OplusPromptViewModelEx();
                    case 11:
                        return new OplusPromptIconViewBinderEx();
                    case 12:
                        return new OplusKeyguardVerifyManagerEx();
                    case 13:
                        return new OplusKeyguardSectionEx();
                    case 14:
                        return new OplusKgdImmersiveControllerEx();
                    case 15:
                        return new OplusAodControllerEx();
                    case 16:
                        return new OplusPanoramicAODUIDeBurnInControllerEx();
                    case 17:
                        return new OplusDozeServiceEx();
                    case 18:
                        return new OplusPanoramicAodStatControllerEx();
                    case 19:
                        return new OplusCoverWindowManagerEx();
                    case 20:
                        return new OplusLockScreenWallpaper();
                    case 21:
                        return new OplusBlackScreenGestureControllEx();
                    case 22:
                        return new OplusSwitchUserUtilEx();
                    case 23:
                        return new OplusPreventModeEx();
                    case 24:
                        return new OplusKeyguardBottomAreaControllerEx();
                    case 25:
                        return new OplusKeyguardDependencyEx$oplusKeyguardNotificationCapsuleInteractor$2$1();
                    case 26:
                        return new OplusPictorialEngineControllerEx();
                    case 27:
                        return new OplusKeyguardBouncerEx();
                    default:
                        return new OplusKeyguardVibratorHelperEx();
                }
            }
        });
    }

    public OplusLockIconViewEx creatOplusLockIconView() {
        return new OplusLockIconViewEx();
    }

    public OplusSubAuthContainerViewEx creatOplusSubAuthContainerView() {
        return new OplusSubAuthContainerViewEx();
    }

    public KeyguardClockPositionAlgorithmEx createKeyguardClockPositionAlgorithmEx(KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm) {
        KeyguardClockPositionAlgorithmEx keyguardClockPositionAlgorithmEx = new KeyguardClockPositionAlgorithmEx();
        keyguardClockPositionAlgorithmEx.bind(keyguardClockPositionAlgorithm);
        return keyguardClockPositionAlgorithmEx;
    }

    public KeyguardNotificationCapsuleViewControllerEx createKeyguardNotificationCapsuleViewController(View view) {
        return new AnonymousClass1();
    }

    public OplusEmergencyButtonEx createOplusEmergencyButton() {
        return new OplusEmergencyButtonEx();
    }

    public OplusKeyguardQuickAffordanceInteractorEx createOplusKeyguardQuickAffordanceInteractor() {
        return new OplusKeyguardQuickAffordanceInteractorEx();
    }

    public ConfigurationController getConfigurationController() {
        return (ConfigurationController) this.configurationController$delegate.getValue();
    }

    public KeyguardNearbyUnlockController getKeyguardNearbyUnlockController() {
        return this.keyguardNearbyUnlockController;
    }

    public IKeyguardStyleClockController getKeyguardStyleClockController() {
        return (IKeyguardStyleClockController) this.keyguardStyleClockController$delegate.getValue();
    }

    public IKeyguardStyleWidgetUIController getKeyguardStyleWidgetUIController() {
        return (IKeyguardStyleWidgetUIController) this.keyguardStyleWidgetUIController$delegate.getValue();
    }

    public NotificationPanelViewControllerEx getNotificationPanelViewControllerEx() {
        return (NotificationPanelViewControllerEx) this.notificationPanelViewControllerEx$delegate.getValue();
    }

    public OplusAodControllerEx getOplusAodController() {
        return (OplusAodControllerEx) this.oplusAodController$delegate.getValue();
    }

    public OplusBiometricAuthControllerEx getOplusBiometricAuthController() {
        return (OplusBiometricAuthControllerEx) this.oplusBiometricAuthController$delegate.getValue();
    }

    public OplusBiometricUnlockControllerEx getOplusBiometricUnlockController() {
        return (OplusBiometricUnlockControllerEx) this.oplusBiometricUnlockController$delegate.getValue();
    }

    public OplusBiometricViewCreateFactoryEx getOplusBiometricViewCreateFactory() {
        return (OplusBiometricViewCreateFactoryEx) this.oplusBiometricViewCreateFactory$delegate.getValue();
    }

    public OplusBlackScreenGestureControllEx getOplusBlackScreenGestureControll() {
        return (OplusBlackScreenGestureControllEx) this.oplusBlackScreenGestureControll$delegate.getValue();
    }

    public OplusCoverWindowManagerEx getOplusCoverWindowManager() {
        return (OplusCoverWindowManagerEx) this.oplusCoverWindowManager$delegate.getValue();
    }

    public OplusDoubleClickSleepEx getOplusDoubleClickSleep() {
        return (OplusDoubleClickSleepEx) this.oplusDoubleClickSleep$delegate.getValue();
    }

    public OplusDozeServiceEx getOplusDozeService() {
        return (OplusDozeServiceEx) this.oplusDozeService$delegate.getValue();
    }

    public IOplusKeyguardAppearAnimController getOplusKeyguardAppearAnimController() {
        return this.oplusKeyguardAppearAnimController;
    }

    public OplusKeyguardBottomAreaControllerEx getOplusKeyguardBottomAreaController() {
        return (OplusKeyguardBottomAreaControllerEx) this.oplusKeyguardBottomAreaController$delegate.getValue();
    }

    public OplusKeyguardBouncerEx getOplusKeyguardBouncer() {
        return (OplusKeyguardBouncerEx) this.oplusKeyguardBouncer$delegate.getValue();
    }

    public OplusKeyguardGaiaManagerEx getOplusKeyguardGaiaManager() {
        return (OplusKeyguardGaiaManagerEx) this.oplusKeyguardGaiaManager$delegate.getValue();
    }

    public KeyguardNotificationCapsuleInteractorEx getOplusKeyguardNotificationCapsuleInteractor() {
        return (KeyguardNotificationCapsuleInteractorEx) this.oplusKeyguardNotificationCapsuleInteractor$delegate.getValue();
    }

    public OplusKeyguardSectionEx getOplusKeyguardSection() {
        return (OplusKeyguardSectionEx) this.oplusKeyguardSection$delegate.getValue();
    }

    public IOplusKeyguardStyleBaseUIController getOplusKeyguardStyleBaseUIController() {
        return (IOplusKeyguardStyleBaseUIController) this.oplusKeyguardStyleBaseUIController$delegate.getValue();
    }

    public OplusKeyguardVerifyManagerEx getOplusKeyguardVerifyManager() {
        return (OplusKeyguardVerifyManagerEx) this.oplusKeyguardVerifyManager$delegate.getValue();
    }

    public OplusKeyguardVibratorHelperEx getOplusKeyguardVibratorHelper() {
        return (OplusKeyguardVibratorHelperEx) this.oplusKeyguardVibratorHelper$delegate.getValue();
    }

    public OplusKeyguardViewMediatorEx getOplusKeyguardViewMediatorEx() {
        return this.oplusKeyguardViewMediatorEx;
    }

    public OplusKgdImmersiveControllerEx getOplusKgdImmersiveController() {
        return (OplusKgdImmersiveControllerEx) this.oplusKgdImmersiveController$delegate.getValue();
    }

    public OplusKgdMaskInteractorEx getOplusKgdMaskInteractor() {
        return null;
    }

    public OplusLockIconViewControllerEx getOplusLockIconViewController() {
        return (OplusLockIconViewControllerEx) this.oplusLockIconViewController$delegate.getValue();
    }

    public OplusLockScreenWallpaper getOplusLockScreenWallpaperController() {
        return (OplusLockScreenWallpaper) this.oplusLockScreenWallpaperController$delegate.getValue();
    }

    public OplusPanoramicAODUIDeBurnInControllerEx getOplusPanoramicAODUIDeBurnController() {
        return (OplusPanoramicAODUIDeBurnInControllerEx) this.oplusPanoramicAODUIDeBurnController$delegate.getValue();
    }

    public OplusPanoramicAodStatControllerEx getOplusPanoramicAodStatController() {
        return (OplusPanoramicAodStatControllerEx) this.oplusPanoramicAodStatController$delegate.getValue();
    }

    public OplusPictorialEngineControllerEx getOplusPictorialEngineController() {
        return (OplusPictorialEngineControllerEx) this.oplusPictorialEngineController$delegate.getValue();
    }

    public OplusPreventModeEx getOplusPreventMode() {
        return (OplusPreventModeEx) this.oplusPreventMode$delegate.getValue();
    }

    public OplusPromptIconViewBinderEx getOplusPromptIconViewBinder() {
        return (OplusPromptIconViewBinderEx) this.oplusPromptIconViewBinder$delegate.getValue();
    }

    public OplusPromptIconViewModelEx getOplusPromptIconViewModel() {
        return (OplusPromptIconViewModelEx) this.oplusPromptIconViewModel$delegate.getValue();
    }

    public OplusPromptViewModelEx getOplusPromptViewModel() {
        return (OplusPromptViewModelEx) this.oplusPromptViewModel$delegate.getValue();
    }

    public OplusSwitchUserUtilEx getOplusSwitchUserUtil() {
        return (OplusSwitchUserUtilEx) this.oplusSwitchUserUtil$delegate.getValue();
    }

    public final dagger.Lazy getPrimaryBouncerInteractor() {
        dagger.Lazy lazy = this.primaryBouncerInteractor;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    public IAodSubFullscreenController getSubFullscreenController() {
        return (IAodSubFullscreenController) this.subFullscreenController$delegate.getValue();
    }

    public final void setPrimaryBouncerInteractor(dagger.Lazy lazy) {
        this.primaryBouncerInteractor = lazy;
    }
}
