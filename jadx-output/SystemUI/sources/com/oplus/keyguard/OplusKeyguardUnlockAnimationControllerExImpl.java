package com.oplus.keyguard;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.TaskInfo;
import android.app.TaskInfoAddon;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.OplusNetworkingControlManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Log;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.ViewGroup;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.animation.OplusSmoothCornerRadiusUtil;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.shade.ShadeStateListener;
import com.android.systemui.shared.system.PackageManagerWrapper;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ScrimState;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.AsyncAnimJankTracker;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.app.OplusWindowInfo;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.posteffect.Blur;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.controller.WorkshopAodUnlockController;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.keyguard.anim.OplusKgdAnimParams;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleWidgetUIControllerImpl;
import com.oplus.systemui.keyguard.observer.LauncherOverlaySceneObserver;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;
import com.oplus.systemui.statusbar.SysUiStateControllerImpl;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplus.systemui.statusbar.phone.ScrimControllerExImp;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.transition.OplusAnimationController;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.wallpaperserver.WallpaperSignalController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import oplus.util.IOplusGcSupressionExt;
import system.ext.loader.core.ExtLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardUnlockAnimationControllerExImpl extends OplusKeyguardUnlockAnimationControllerEx {
    private static final String CARD_STORE_CLASS_NAME = "com.oplus.assistantscreen.card.store.ui.CardStoreActivity";
    public static final Companion Companion = new Companion();
    private static final String LOG_TAG_SWIPE_UNLOCK_BOUNCE = "[SwipeUnlockBounce]";
    private static final String LOG_TAG_UNLOCK_TARGET = "[UnlockTarget]";
    private static final String QUICK_APP_NETWORK_SETTING_URI = "quickapp://network/setting";
    private static final String QUICK_APP_PKG_NAME = "com.nearme.instant.platform";
    private static final String SEARCH_HOME_PACKAGE_NAME = "com.heytap.quicksearchbox";
    private static final String SP_KEY_QUICK_APP_NETWORK_SETTING_STARTED = "sp.quickapp_started";
    public static final String TAG = "OplusKeyguardUnlockAnimationControlExImpl";
    private static final String ZEN_SPACE_PACKAGE = "com.oneplus.brickmode";
    public volatile boolean blurPreemptiveStateOnlyInPanoramicAod;
    private volatile COUISpringAnimation bounceSpringAnim;
    private final Lazy context;
    private OplusUnlockAnimRule curUnlockAnimRule;
    public volatile float currentBounceScale;
    private Runnable deferredWallpaperAlphaReapplyRunnable;
    public volatile boolean gcSuppressedForUnlockAnim;
    public boolean initUnlockAnimTracker;
    public boolean isRemovedHighlight;
    private final Lazy keyguardStateControllerImpl;
    private final Lazy keyguardStyleWidgetUIControllerImpl;
    private final Lazy keyguardUnlockAnimationController;
    private final Lazy keyguardUpdateMonitor;
    private final Lazy keyguardViewControllerLazy;
    private final Lazy keyguardViewMediator;
    public boolean needResumeShadeWhenPlayUnlockAnimation;
    private final Lazy npvc;
    private final Lazy nswc;
    private final Lazy oneShotAnimControllerLazy;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final Lazy oplusKeyguardViewMediator;
    private final Lazy oplusKgdMaskInteractor;
    private final Lazy oplusLockScreenWallpaperController;
    private final Lazy oplusPanelKeyguardAnimControllerImpl;
    private final Lazy oplusWallpaperAnimControllerImpl;
    private final kotlin.Lazy powerManager$delegate;
    private final Lazy primaryBouncerInteractor;
    private final Lazy scrimControllerExImp;
    public float shadeAlpha;
    private final Lazy shadeBlurUtils;
    private final Lazy shadeExpansionStateManager;
    public boolean shouldEarlyExit;
    private final Lazy statusBarKeyguardViewManager;
    private final Lazy statusBarStateController;
    private final kotlin.Lazy surfaceRoundedCornerRadius$delegate;
    public volatile float swipeUnlockBounceCornerRadius;
    private final Rect swipeUnlockBounceCropRect;
    private volatile SurfaceControl swipeUnlockBounceLockWallpaperSc;
    private final Lazy sysUiStateControllerImpl;
    public volatile float unlockSwipeVelocity;
    private final Lazy workshopAodUnlockController;
    private final IOplusGcSupressionExt oplusGcSupressionExt = (IOplusGcSupressionExt) ExtLoader.create(IOplusGcSupressionExt.class);
    private Integer currentPanelState = 0;
    private final kotlin.Lazy isSupportKeyguardUnlockAnimation$delegate = LazyKt__LazyJVMKt.lazy(new OplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda2());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 implements ShadeStateListener, FunctionAdapter {
        public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl $tmp0;

        public final boolean equals(Object obj) {
            if ((obj instanceof ShadeStateListener) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, this.$tmp0, OplusKeyguardUnlockAnimationControllerExImpl.class, "onPanelStateChanged", "onPanelStateChanged(I)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // com.android.systemui.shade.ShadeStateListener
        public final void onPanelStateChanged(int i) {
            OplusKeyguardUnlockAnimationControllerExImpl.access$onPanelStateChanged(this.$tmp0, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl$onSurfaceBehindEntryAnimationStart$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Object $keyguardUnlockAnimationController;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object objM10817constructorimpl;
            switch (this.$r8$classId) {
                case 0:
                    ((OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class))).requestUnlockAnimBoost(((OplusKeyguardViewMediatorEx) this.this$0.oplusKeyguardViewMediator.get()).oneShotAnimRunning() ? 900 : (int) ((KeyguardUnlockAnimationController) this.$keyguardUnlockAnimationController).getSurfaceBehindEntryAnimator().getDuration());
                    break;
                case 1:
                    KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "surfaceBehindEntryAnimatorStartInit - animatorStart");
                    ValueAnimator surfaceBehindEntryAnimator = ((KeyguardUnlockAnimationController) this.$keyguardUnlockAnimationController).getSurfaceBehindEntryAnimator();
                    OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl = this.this$0;
                    if (!oplusKeyguardUnlockAnimationControllerExImpl.initUnlockAnimTracker) {
                        AsyncAnimJankTracker.Companion companion = AsyncAnimJankTracker.Companion;
                        surfaceBehindEntryAnimator.getClass();
                        companion.bindAsyncAnimJankTracker(surfaceBehindEntryAnimator, FlexibleUtils.ZOOM_TO_CANVAS_STATE_FULL_VERTICAL, "unlock_anim");
                        oplusKeyguardUnlockAnimationControllerExImpl.initUnlockAnimTracker = true;
                    }
                    surfaceBehindEntryAnimator.start();
                    break;
                default:
                    KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "startQuickAppWindowIfNeed startActivity");
                    try {
                        ((Context) this.this$0.context.get()).startActivityAsUser((Intent) this.$keyguardUnlockAnimationController, UserHandle.CURRENT);
                        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                    if (thM10818exceptionOrNullimpl != null) {
                        KeyguardVFXController$$ExternalSyntheticOutline0.m("startQuickAppWindowIfNeed start err: ", OplusKeyguardUnlockAnimationControllerExImpl.TAG, thM10818exceptionOrNullimpl);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl$reloadSimPinLockedDelay$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC19721 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl this$0;

        public /* synthetic */ RunnableC19721(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object objM10817constructorimpl;
            NetworkCapabilities networkCapabilities;
            int i = 3;
            switch (this.$r8$classId) {
                case 0:
                    ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).doKeyguardLocked(null, true);
                    break;
                case 1:
                    OplusUnlockAnimRule curUnlockAnimRule = this.this$0.getCurUnlockAnimRule();
                    if (curUnlockAnimRule != null && curUnlockAnimRule.getSwipeUnlockBounce()) {
                        KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "[SwipeUnlockBounce] re-apply wallpaper alpha=0 after triggerKeyguardUnlockByNoAnimEvent");
                        this.this$0.applySwipeUnlockBounceWallpaperAlpha(true);
                        break;
                    }
                    break;
                case 2:
                    OplusKeyguardUnlockAnimationControllerExImpl.access$tryToEarlyKeyguardExit(this.this$0);
                    break;
                case 3:
                    OplusKeyguardUnlockAnimationControllerExImpl.access$setShadeLeashAlpha(this.this$0, true);
                    break;
                case 4:
                    OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl = this.this$0;
                    RunnableC19721 runnableC19721 = new RunnableC19721(i);
                    runnableC19721.this$0 = oplusKeyguardUnlockAnimationControllerExImpl;
                    VarHandle.storeStoreFence();
                    if (!OplusAODMaskAnimController.Companion.getInstance((Context) oplusKeyguardUnlockAnimationControllerExImpl.context.get()).runReshowShadeAfterMaskDrawn(runnableC19721)) {
                        runnableC19721.run();
                        break;
                    }
                    break;
                case 5:
                    OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl2 = this.this$0;
                    try {
                        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
                        if (companion.getBooleanSpValues((Context) oplusKeyguardUnlockAnimationControllerExImpl2.context.get(), OplusKeyguardUnlockAnimationControllerExImpl.SP_KEY_QUICK_APP_NETWORK_SETTING_STARTED, false)) {
                            KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "startQuickAppWindowIfNeed hasStarted");
                        } else {
                            ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) oplusKeyguardUnlockAnimationControllerExImpl2.context.get()).getSystemService("connectivity");
                            Network activeNetwork = connectivityManager.getActiveNetwork();
                            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(3))) {
                                KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "startQuickAppWindowIfNeed network is not available");
                            } else {
                                int packageUidAsUser = ((Context) oplusKeyguardUnlockAnimationControllerExImpl2.context.get()).getPackageManager().getPackageUidAsUser("com.nearme.instant.platform", FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR, KeyguardUpdateMonitor.getCurrentUser());
                                KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "startQuickAppWindowIfNeed uid: " + packageUidAsUser);
                                if (packageUidAsUser != 0) {
                                    int uidPolicy = OplusNetworkingControlManager.getOplusNetworkingControlManager().getUidPolicy(packageUidAsUser);
                                    KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "startQuickAppWindowIfNeed network net: " + uidPolicy);
                                    if (uidPolicy != 0) {
                                        Intent uri = Intent.parseUri(OplusKeyguardUnlockAnimationControllerExImpl.QUICK_APP_NETWORK_SETTING_URI, 0);
                                        uri.setPackage("com.nearme.instant.platform");
                                        uri.addFlags(335544320);
                                        ResolveInfo resolveInfoResolveActivity = ((Context) oplusKeyguardUnlockAnimationControllerExImpl2.context.get()).getPackageManager().resolveActivity(uri, 1);
                                        KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "startQuickAppWindowIfNeed resolveInfo=" + resolveInfoResolveActivity);
                                        if (resolveInfoResolveActivity != null) {
                                            Handler mainThreadHandler = ((Context) oplusKeyguardUnlockAnimationControllerExImpl2.context.get()).getMainThreadHandler();
                                            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2);
                                            anonymousClass2.this$0 = oplusKeyguardUnlockAnimationControllerExImpl2;
                                            anonymousClass2.$keyguardUnlockAnimationController = uri;
                                            VarHandle.storeStoreFence();
                                            mainThreadHandler.postDelayed(anonymousClass2, 200L);
                                            companion.setBooleanSpValues((Context) oplusKeyguardUnlockAnimationControllerExImpl2.context.get(), OplusKeyguardUnlockAnimationControllerExImpl.SP_KEY_QUICK_APP_NETWORK_SETTING_STARTED, true);
                                        }
                                    }
                                }
                            }
                        }
                        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                    if (thM10818exceptionOrNullimpl != null) {
                        KeyguardVFXController$$ExternalSyntheticOutline0.m("startQuickAppWindowIfNeed err: ", OplusKeyguardUnlockAnimationControllerExImpl.TAG, thM10818exceptionOrNullimpl);
                        break;
                    }
                    break;
                default:
                    SurfaceControl surfaceControl = this.this$0.swipeUnlockBounceLockWallpaperSc;
                    if (surfaceControl != null && surfaceControl.isValid() && this.this$0.bounceSpringAnim != null) {
                        KgdLogUtil.i(OplusKeyguardUnlockAnimationControllerExImpl.TAG, "[SwipeUnlockBounce] deferred re-apply wallpaper alpha=0");
                        this.this$0.applySwipeUnlockBounceWallpaperAlpha(true);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl$setBlurPreemptive$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC19731 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ boolean $isBlur;
        public /* synthetic */ OplusKeyguardUnlockAnimationControllerExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.$isBlur || SmoothTransitionController.Companion.isPanoramicAodEnable(this.$context)) {
                this.this$0.blurPreemptiveStateOnlyInPanoramicAod = this.$isBlur;
            }
            boolean z = this.$isBlur;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("setBlurPreemptive=", "OplusKeyguardUnlockAnimationControlExImpl-->", "SystemUi--Keyguard", z);
            }
            Blur.setBlurPreemptive(this.$context, this.$isBlur);
        }
    }

    public static PowerManager $r8$lambda$7OG2skzIrM6gVdCsTafOyWunbPE(OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl) {
        return (PowerManager) ((Context) oplusKeyguardUnlockAnimationControllerExImpl.context.get()).getSystemService(PowerManager.class);
    }

    /* renamed from: $r8$lambda$TrDu_Y6hDihNn50qMWL-qprJQak, reason: not valid java name */
    public static float m10077$r8$lambda$TrDu_Y6hDihNn50qMWLqprJQak(OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl) {
        return ((Context) oplusKeyguardUnlockAnimationControllerExImpl.context.get()).getResources().getDisplayMetrics().density * 22.0f;
    }

    public OplusKeyguardUnlockAnimationControllerExImpl(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, Lazy lazy12, Lazy lazy13, Lazy lazy14, Lazy lazy15, Lazy lazy16, Lazy lazy17, Lazy lazy18, Lazy lazy19, Lazy lazy20, Lazy lazy21, Lazy lazy22, Lazy lazy23, Lazy lazy24) {
        this.context = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.keyguardViewControllerLazy = lazy3;
        this.keyguardViewMediator = lazy4;
        this.shadeExpansionStateManager = lazy5;
        this.nswc = lazy6;
        this.oplusPanelKeyguardAnimControllerImpl = lazy7;
        this.oplusWallpaperAnimControllerImpl = lazy8;
        this.oplusKeyguardViewMediator = lazy9;
        this.shadeBlurUtils = lazy10;
        this.primaryBouncerInteractor = lazy11;
        this.statusBarStateController = lazy12;
        this.scrimControllerExImp = lazy13;
        this.oplusLockScreenWallpaperController = lazy14;
        this.oplusKgdMaskInteractor = lazy15;
        this.npvc = lazy16;
        this.keyguardStateControllerImpl = lazy17;
        this.keyguardUpdateMonitor = lazy18;
        this.keyguardUnlockAnimationController = lazy19;
        this.statusBarKeyguardViewManager = lazy20;
        this.keyguardStyleWidgetUIControllerImpl = lazy21;
        this.sysUiStateControllerImpl = lazy22;
        this.oneShotAnimControllerLazy = lazy23;
        this.workshopAodUnlockController = lazy24;
        OplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda3 oplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda3 = new OplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda3(0);
        oplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.powerManager$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda3);
        this.shadeAlpha = 1.0f;
        this.currentBounceScale = 1.0f;
        this.swipeUnlockBounceCropRect = new Rect();
        OplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda3 oplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda32 = new OplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda3(1);
        oplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        this.surfaceRoundedCornerRadius$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardUnlockAnimationControllerExImpl$$ExternalSyntheticLambda32);
        ShadeExpansionStateManager shadeExpansionStateManager = (ShadeExpansionStateManager) lazy5.get();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        shadeExpansionStateManager.addStateListener(anonymousClass1);
    }

    public static final void access$onPanelStateChanged(OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl, int i) {
        Integer num = oplusKeyguardUnlockAnimationControllerExImpl.currentPanelState;
        if ((num != null && i == num.intValue()) || i != 2) {
            return;
        }
        oplusKeyguardUnlockAnimationControllerExImpl.currentPanelState = Integer.valueOf(i);
    }

    public static final void access$setShadeLeashAlpha(OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl, boolean z) {
        oplusKeyguardUnlockAnimationControllerExImpl.getClass();
        if (!z) {
            setShadeLeashAlpha$applyAlpha(oplusKeyguardUnlockAnimationControllerExImpl, z);
            return;
        }
        Choreographer choreographer = Choreographer.getInstance();
        OplusKeyguardUnlockAnimationControllerExImpl$setShadeLeashAlpha$1 oplusKeyguardUnlockAnimationControllerExImpl$setShadeLeashAlpha$1 = new OplusKeyguardUnlockAnimationControllerExImpl$setShadeLeashAlpha$1();
        oplusKeyguardUnlockAnimationControllerExImpl$setShadeLeashAlpha$1.this$0 = oplusKeyguardUnlockAnimationControllerExImpl;
        oplusKeyguardUnlockAnimationControllerExImpl$setShadeLeashAlpha$1.$syncRt = z;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallback(oplusKeyguardUnlockAnimationControllerExImpl$setShadeLeashAlpha$1);
    }

    public static final void access$tryToEarlyKeyguardExit(OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl) {
        boolean zIsRunning = ((KeyguardUnlockAnimationController) oplusKeyguardUnlockAnimationControllerExImpl.keyguardUnlockAnimationController.get()).getSurfaceBehindEntryAnimator().isRunning();
        boolean z = ((KeyguardStateControllerImpl) oplusKeyguardUnlockAnimationControllerExImpl.keyguardStateControllerImpl.get()).mKeyguardGoingAway;
        boolean z2 = ((KeyguardStateControllerImpl) oplusKeyguardUnlockAnimationControllerExImpl.keyguardStateControllerImpl.get()).mShowing;
        boolean z3 = ((KeyguardUpdateMonitor) oplusKeyguardUnlockAnimationControllerExImpl.keyguardUpdateMonitor.get()).mDeviceInteractive;
        boolean z4 = ((KeyguardViewMediator) oplusKeyguardUnlockAnimationControllerExImpl.keyguardViewMediator.get()).mPendingLock;
        boolean z5 = zIsRunning && z && z2 && z3 && !z4;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("tryToEarlyKeyguardExit can=", "  isUnlockAnimRunning=", " isKeyguardGoingAway=", z5, zIsRunning);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" isKeyguardShowing=", " isScreenOn=", sbM, z, z2);
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(" isPendingLock=", TAG, sbM, z3, z4);
        if (z5) {
            ((KeyguardViewMediator) oplusKeyguardUnlockAnimationControllerExImpl.keyguardViewMediator.get()).onKeyguardExitFinished("early_keyguard_exit");
            ((StatusBarKeyguardViewManager) ((KeyguardViewController) oplusKeyguardUnlockAnimationControllerExImpl.keyguardViewControllerLazy.get())).hide(0L, 0L);
        }
    }

    private final PowerManager getPowerManager() {
        return (PowerManager) this.powerManager$delegate.getValue();
    }

    private final float getSurfaceRoundedCornerRadius() {
        return ((Number) this.surfaceRoundedCornerRadius$delegate.getValue()).floatValue();
    }

    public static final void setShadeLeashAlpha$applyAlpha(OplusKeyguardUnlockAnimationControllerExImpl oplusKeyguardUnlockAnimationControllerExImpl, boolean z) {
        Object objM10817constructorimpl;
        try {
            SurfaceControl surfaceControl = ((NotificationShadeWindowViewController) oplusKeyguardUnlockAnimationControllerExImpl.nswc.get()).getView().getViewRootImpl().getSurfaceControl();
            if (surfaceControl != null && surfaceControl.isValid()) {
                if (z) {
                    long vsyncId = Choreographer.getInstance().getVsyncId();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->".concat("setShadeAlpha alpha=1.0, vsyncId: " + vsyncId));
                    }
                    if (vsyncId != -1) {
                        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                        transaction.setAlpha(surfaceControl, 1.0f);
                        transaction.setFrameTimelineVsync(vsyncId);
                        transaction.apply();
                    } else {
                        ((KeyguardUnlockAnimationController) oplusKeyguardUnlockAnimationControllerExImpl.keyguardUnlockAnimationController.get()).applyParamsToSurface(new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(surfaceControl).withAlpha(1.0f).build());
                    }
                } else {
                    SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
                    transaction2.setAlpha(surfaceControl, 1.0f);
                    transaction2.apply();
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KgdLogUtil.w(TAG, "setShadeLeashAlpha error alpha=1.0 err=" + thM10818exceptionOrNullimpl.getMessage());
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public void afterSkipUnlockAnimation(KeyguardUnlockAnimationController keyguardUnlockAnimationController) {
        desuppressGcForUnlockAnim();
        if (((Boolean) this.isSupportKeyguardUnlockAnimation$delegate.getValue()).booleanValue()) {
            ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).triggerKeyguardUnlockByNoAnimEvent();
        }
    }

    public final void applySwipeUnlockBounceWallpaperAlpha(boolean z) {
        Object objM10817constructorimpl;
        SurfaceControl.Transaction transaction;
        Object objM10817constructorimpl2;
        Object objM10817constructorimpl3;
        Object objM10817constructorimpl4;
        SurfaceControl surfaceControl = this.swipeUnlockBounceLockWallpaperSc;
        if (!z) {
            if (surfaceControl == null) {
                return;
            }
            this.swipeUnlockBounceLockWallpaperSc = null;
            if (!surfaceControl.isValid()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->".concat("[SwipeUnlockBounce] wallpaperAlpha restore SKIP sc invalid=" + surfaceControl));
                    return;
                }
                return;
            }
            try {
                KgdLogUtil.i(TAG, "[SwipeUnlockBounce] restore wallpaper alpha to 1 after bounce, sc=" + surfaceControl);
                transaction = new SurfaceControl.Transaction();
                try {
                    transaction.setAlpha(surfaceControl, 1.0f).apply();
                    CloseableKt.closeFinally(transaction, null);
                    KgdLogUtil.i(TAG, "[SwipeUnlockBounce] wallpaper alpha restored to 1, sc=" + surfaceControl);
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } finally {
                }
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.w(TAG, "[SwipeUnlockBounce] wallpaperAlpha restore FAIL: " + thM10818exceptionOrNullimpl.getMessage());
                return;
            }
            return;
        }
        if (surfaceControl != null) {
            if (surfaceControl.isValid()) {
                try {
                    KgdLogUtil.i(TAG, "[SwipeUnlockBounce] re-apply wallpaper alpha=0, sc=" + surfaceControl);
                    transaction = new SurfaceControl.Transaction();
                } catch (Throwable th2) {
                    objM10817constructorimpl4 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                }
                try {
                    transaction.setAlpha(surfaceControl, 0.0f).apply();
                    CloseableKt.closeFinally(transaction, null);
                    objM10817constructorimpl4 = Result.m10817constructorimpl(Unit.INSTANCE);
                    Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl4);
                    if (thM10818exceptionOrNullimpl2 != null) {
                        KgdLogUtil.w(TAG, "[SwipeUnlockBounce] wallpaperAlpha re-apply FAIL: " + thM10818exceptionOrNullimpl2.getMessage());
                        return;
                    }
                    return;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->[SwipeUnlockBounce] cached wallpaper sc invalid, re-fetch");
            }
        }
        try {
            OplusWindowInfo oplusWindowInfo = (OplusWindowInfo) ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).getLockScreenWallpaperWindowInfoFlow().getValue();
            objM10817constructorimpl2 = Result.m10817constructorimpl(oplusWindowInfo != null ? oplusWindowInfo.mSurfaceControl : null);
        } catch (Throwable th3) {
            objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th3));
        }
        if (objM10817constructorimpl2 instanceof Result.Failure) {
            objM10817constructorimpl2 = null;
        }
        SurfaceControl surfaceControl2 = (SurfaceControl) objM10817constructorimpl2;
        if (surfaceControl2 == null || !surfaceControl2.isValid()) {
            KgdLogUtil.w(TAG, "[SwipeUnlockBounce] wallpaperAlpha hide SKIP sc=" + surfaceControl2 + " valid=" + (surfaceControl2 != null ? Boolean.valueOf(surfaceControl2.isValid()) : null));
            return;
        }
        try {
            KgdLogUtil.i(TAG, "[SwipeUnlockBounce] set wallpaper alpha to 0 before bounce, sc=" + surfaceControl2);
            transaction = new SurfaceControl.Transaction();
        } catch (Throwable th4) {
            objM10817constructorimpl3 = Result.m10817constructorimpl(ResultKt.createFailure(th4));
        }
        try {
            transaction.setAlpha(surfaceControl2, 0.0f).apply();
            CloseableKt.closeFinally(transaction, null);
            this.swipeUnlockBounceLockWallpaperSc = surfaceControl2;
            KgdLogUtil.i(TAG, "[SwipeUnlockBounce] wallpaper alpha set to 0, sc=" + surfaceControl2);
            objM10817constructorimpl3 = Result.m10817constructorimpl(Unit.INSTANCE);
            Throwable thM10818exceptionOrNullimpl3 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl3);
            if (thM10818exceptionOrNullimpl3 != null) {
                KgdLogUtil.w(TAG, "[SwipeUnlockBounce] wallpaperAlpha hide FAIL: " + thM10818exceptionOrNullimpl3.getMessage());
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void cancelSwipeUnlockBounceSpring() {
        COUISpringAnimation cOUISpringAnimation = this.bounceSpringAnim;
        float f = this.currentBounceScale;
        boolean z = this.swipeUnlockBounceLockWallpaperSc != null;
        this.bounceSpringAnim = null;
        this.currentBounceScale = 1.0f;
        Runnable runnable = this.deferredWallpaperAlphaReapplyRunnable;
        if (runnable != null) {
            ((Context) this.context.get()).getMainThreadHandler().removeCallbacks(runnable);
            this.deferredWallpaperAlphaReapplyRunnable = null;
        }
        applySwipeUnlockBounceWallpaperAlpha(false);
        if ((cOUISpringAnimation != null || z) && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->".concat("[SwipeUnlockBounce] spring cancel scaleAtCancel=" + f + " hadLockWallpaper=" + z));
        }
    }

    public final void desuppressGcForUnlockAnim() {
        if (this.gcSuppressedForUnlockAnim) {
            this.gcSuppressedForUnlockAnim = false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->gcDesuppressionForUnlockAnim");
            }
            this.oplusGcSupressionExt.callGcDesupression(3);
        }
    }

    public final boolean getBlurPreemptiveStateOnlyInPanoramicAod() {
        return this.blurPreemptiveStateOnlyInPanoramicAod;
    }

    public final OplusUnlockAnimRule getCurUnlockAnimRule() {
        return this.curUnlockAnimRule;
    }

    public final float getRecordedUnlockSwipeVelocity$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
        return this.unlockSwipeVelocity;
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public void handleAnimForNonApps(AnimatedSurface[] animatedSurfaceArr, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier) {
        Point point;
        Point point2;
        if (animatedSurfaceArr == null || animatedSurfaceArr.length == 0) {
            return;
        }
        KgdLogUtil.i(TAG, "nonApps-start");
        Matrix matrix = new Matrix();
        Iterator it = ArrayIteratorKt.iterator(animatedSurfaceArr);
        while (it.hasNext()) {
            AnimatedSurface animatedSurface = (AnimatedSurface) it.next();
            ActivityManager.RunningTaskInfo runningTaskInfo = animatedSurface.taskInfo;
            float f = 0.0f;
            float f2 = (runningTaskInfo == null || (point2 = runningTaskInfo.positionInParent) == null) ? 0.0f : point2.x;
            if (runningTaskInfo != null && (point = runningTaskInfo.positionInParent) != null) {
                f = point.y;
            }
            matrix.setTranslate(f2, f);
            syncRtSurfaceTransactionApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(animatedSurface.leash).withMatrix(matrix).build()});
        }
        KgdLogUtil.i(TAG, "nonApps-end");
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public void initAnimRuleWhenskipUnlockAnimation(KeyguardUnlockAnimationController keyguardUnlockAnimationController) {
        if (((Boolean) this.isSupportKeyguardUnlockAnimation$delegate.getValue()).booleanValue()) {
            return;
        }
        if (Companion.isUnlockToLauncherByRemoteTarget(keyguardUnlockAnimationController.getSurfacesBehind()) && OplusDarkModeUtil.isNightMode((Context) this.context.get())) {
            this.curUnlockAnimRule = new OplusUnlockAnimRule(false, false, false, false, true, false, false, OplusKgdAnimParams.getKeyguardExitAlphaAnimationDuration((Context) this.context.get()), false, null, 0.0f, 0.0f, 520222);
        } else {
            this.curUnlockAnimRule = new OplusUnlockAnimRule(false, false, false, false, false, false, true, 0, false, null, 0.0f, 0.0f, 521311);
        }
        this.shadeAlpha = 1.0f;
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public final boolean isPanoramicAodInShowWhenFpUnlock() {
        return KeyguardRapidUnlockUtils.Companion.getInstance().isPanoramicAodFpUnlock;
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public boolean isSimPinLocked(Context context) {
        SimStateHelper.Companion companion = SimStateHelper.Companion;
        return companion.getInstance(context).getSecurityMode() == KeyguardSecurityModel.SecurityMode.SimPin || companion.getInstance(context).getSecurityMode() == KeyguardSecurityModel.SecurityMode.SimPuk;
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public final boolean isUnlockToLauncher() {
        return Companion.isUnlockToLauncher();
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public final void onSurfaceBehindEntryAnimationEnd() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->onSurfaceBehindEntryAnimationEnd");
        }
        this.isRemovedHighlight = false;
        Runnable surfaceBehindEntryAnimationEndRunnable = getSurfaceBehindEntryAnimationEndRunnable();
        if (surfaceBehindEntryAnimationEndRunnable != null) {
            KeyguardThreadUtil.Companion.runOnWorkThread(surfaceBehindEntryAnimationEndRunnable);
            setSurfaceBehindEntryAnimationEndRunnable(null);
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public void onSurfaceBehindEntryAnimationStart(KeyguardUnlockAnimationController keyguardUnlockAnimationController) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->onSurfaceBehindEntryAnimationStart");
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        anonymousClass2.$keyguardUnlockAnimationController = keyguardUnlockAnimationController;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(anonymousClass2);
        SmoothTransitionController companion = SmoothTransitionController.Companion.getInstance((Context) this.context.get());
        companion.getClass();
        LogUtil.i$default(LogUtil.TAG_AOD, "SmoothTransitionController", "onkeyguardExitAnimStart:UNLOCK, anim:true", null, 8);
        int i = 1;
        companion.updateCurrentUistateWorkThread(SmoothTransitionController.SmoothTransitionUiState.UNLOCK, true);
        OplusUnlockAnimRule oplusUnlockAnimRule = this.curUnlockAnimRule;
        if (oplusUnlockAnimRule != null) {
            boolean lockScreenAlpha = oplusUnlockAnimRule.getLockScreenAlpha();
            Lazy lazy = this.oplusPanelKeyguardAnimControllerImpl;
            if (lockScreenAlpha) {
                OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = (OplusPanelKeyguardAnimControllerImpl) lazy.get();
                if (oplusPanelKeyguardAnimControllerImpl.isPanelKydAnimEnable()) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusPanelKeyguardAnimControllerImpl-->startUnlockAnim");
                    }
                    oplusPanelKeyguardAnimControllerImpl.sendUiState(OplusPanelKeyguardAnimControllerImpl.PanelUiState.UNLOCK, true);
                }
            } else {
                ((OplusPanelKeyguardAnimControllerImpl) lazy.get()).triggerKeyguardUnlockByNoAnimEvent();
            }
            boolean wallpaperScale = oplusUnlockAnimRule.getWallpaperScale();
            Lazy lazy2 = this.oplusWallpaperAnimControllerImpl;
            if (wallpaperScale) {
                ((OplusWallpaperAnimControllerImpl) lazy2.get()).triggerKeyguardUnlockAnimEventStart();
            } else {
                ((OplusWallpaperAnimControllerImpl) lazy2.get()).triggerKeyguardUnlockByNoAnimEvent();
            }
            if (oplusUnlockAnimRule.getSwipeUnlockBounce()) {
                Handler mainThreadHandler = ((Context) this.context.get()).getMainThreadHandler();
                RunnableC19721 runnableC19721 = new RunnableC19721(i);
                runnableC19721.this$0 = this;
                VarHandle.storeStoreFence();
                mainThreadHandler.post(runnableC19721);
            }
            if (oplusUnlockAnimRule.getLauncherUnlockMsg()) {
                ((OplusKeyguardViewMediatorEx) this.oplusKeyguardViewMediator.get()).sendMsgToLauncher("surfaceBehindAlphaAnimator", true);
            }
            if (oplusUnlockAnimRule.getLauncherUnlockScene()) {
                WallpaperSignalController.Companion.getInstance((Context) this.context.get()).onKeyguardEvent(4);
            }
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public void onUnlockAnimationFinished(NotificationPanelViewController notificationPanelViewController) {
        boolean z;
        boolean zLeaveOpenOnKeyguardHide = ((StatusBarStateControllerImpl) this.statusBarStateController.get()).leaveOpenOnKeyguardHide();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onUnlockAnimationFinished leaveOpen=", "OplusKeyguardUnlockAnimationControlExImpl-->", "SystemUi--Keyguard", zLeaveOpenOnKeyguardHide);
        }
        desuppressGcForUnlockAnim();
        setBlurPreemptive((Context) this.context.get(), false);
        ((KeyguardStateControllerImpl) this.keyguardStateControllerImpl.get()).getEx().setUnlockAnimationRunning(false);
        if (!zLeaveOpenOnKeyguardHide) {
            ScrimControllerExImp scrimControllerExImp = (ScrimControllerExImp) this.scrimControllerExImp.get();
            scrimControllerExImp.getClass();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "ScrimControllerExImp-->onUnlockAnimationFinished");
            }
            scrimControllerExImp.scheduleHiddenBouncerBlurCheck();
            ScrimController scrimController = scrimControllerExImp.getScrimController();
            scrimController.mBehindAlpha = 0.0f;
            scrimController.getScrimBehind().setViewAlpha(scrimController.mBehindAlpha);
            Object tag = scrimController.getScrimBehind().getTag(ScrimController.TAG_KEY_ANIM);
            ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
            if (valueAnimator != null) {
                valueAnimator.end();
            }
        }
        ViewGroup view = notificationPanelViewController.getView();
        boolean z2 = ((KeyguardViewMediator) this.keyguardViewMediator.get()).mPendingLock;
        boolean hasStartedGoingToSleepAfterKeyguardExitAnim = ((OplusKeyguardViewMediatorEx) this.oplusKeyguardViewMediator.get()).getHasStartedGoingToSleepAfterKeyguardExitAnim();
        OplusUnlockAnimRule oplusUnlockAnimRule = this.curUnlockAnimRule;
        boolean z3 = oplusUnlockAnimRule != null && oplusUnlockAnimRule.getEarlyExit() && (((SysUiStateControllerImpl) this.sysUiStateControllerImpl.get()).getQsExpanded() || ((SysUiStateControllerImpl) this.sysUiStateControllerImpl.get()).getSeparateNtExpand() || ((SysUiStateControllerImpl) this.sysUiStateControllerImpl.get()).getSeparateQSExpand());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            boolean qsExpanded = ((SysUiStateControllerImpl) this.sysUiStateControllerImpl.get()).getQsExpanded();
            boolean separateNtExpand = ((SysUiStateControllerImpl) this.sysUiStateControllerImpl.get()).getSeparateNtExpand();
            boolean separateQSExpand = ((SysUiStateControllerImpl) this.sysUiStateControllerImpl.get()).getSeparateQSExpand();
            z = true;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onUnlockAnimationFinished instantCollapse, pendingLock=", ", hasStartedGoingToSleepAfterKeyguardExitAnim=", ", isQSShowReshowInEarlyExit=", z2, hasStartedGoingToSleepAfterKeyguardExitAnim);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", qsExpanded=", ", separateNtExpand=", sbM, z3, qsExpanded);
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", separateQSExpand=", "OplusKeyguardUnlockAnimationControlExImpl-->", sbM, separateNtExpand, separateQSExpand));
        } else {
            z = true;
        }
        if (this.needResumeShadeWhenPlayUnlockAnimation && !z2 && !hasStartedGoingToSleepAfterKeyguardExitAnim && !z3) {
            notificationPanelViewController.instantCollapse();
        }
        if (zLeaveOpenOnKeyguardHide || view.getVisibility() == 0 || z2 || hasStartedGoingToSleepAfterKeyguardExitAnim || z3) {
            boolean z4 = !KeyguardRapidUnlockUtils.Companion.getInstance().isNeedHide;
            OplusKeyguardUnlockAnimationControllerExImpl$onUnlockAnimationFinished$restore$1 oplusKeyguardUnlockAnimationControllerExImpl$onUnlockAnimationFinished$restore$1 = new OplusKeyguardUnlockAnimationControllerExImpl$onUnlockAnimationFinished$restore$1();
            oplusKeyguardUnlockAnimationControllerExImpl$onUnlockAnimationFinished$restore$1.this$0 = this;
            oplusKeyguardUnlockAnimationControllerExImpl$onUnlockAnimationFinished$restore$1.$needSync = z4;
            VarHandle.storeStoreFence();
            if (!OplusAODMaskAnimController.Companion.getInstance((Context) this.context.get()).runReshowShadeAfterMaskDrawn(oplusKeyguardUnlockAnimationControllerExImpl$onUnlockAnimationFinished$restore$1)) {
                oplusKeyguardUnlockAnimationControllerExImpl$onUnlockAnimationFinished$restore$1.run();
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", MobileInputLogger$$ExternalSyntheticOutline0.m("skip restore shade alpha after unlock finished, shadeVisibility=", view.getVisibility(), " leaveOpen=", "OplusKeyguardUnlockAnimationControlExImpl-->", zLeaveOpenOnKeyguardHide));
        }
        this.needResumeShadeWhenPlayUnlockAnimation = false;
        OplusUnlockAnimRule oplusUnlockAnimRule2 = this.curUnlockAnimRule;
        if (oplusUnlockAnimRule2 != null) {
            if (oplusUnlockAnimRule2.getWallpaperScale()) {
                ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).triggerKeyguardUnlockAnimEventEnd();
            }
            if (oplusUnlockAnimRule2.getLockScreenAlpha()) {
                ((OplusPanelKeyguardAnimControllerImpl) this.oplusPanelKeyguardAnimControllerImpl.get()).triggerKeyguardUnlockAnimEventEnd();
            }
            if (oplusUnlockAnimRule2.getLockScreenBlur()) {
                ((BlurUtils) this.shadeBlurUtils.get()).applyBlur(view.getViewRootImpl(), 0, false, 1.0f);
            }
            boolean z5 = ((OplusKeyguardViewMediatorEx) this.oplusKeyguardViewMediator.get()).isKeyguardDone;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("isKeyguardDone:", "OplusKeyguardUnlockAnimationControlExImpl-->", "SystemUi--Keyguard", z5);
            }
            if (oplusUnlockAnimRule2.isDarkModeUnlockLauncher && z5 && getPowerManager().isInteractive()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->tryHideLockScreenWallpaperAnimLayer");
                }
                ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).tryHideLockScreenWallpaperAnimLayer();
            }
            ((OplusKgdMaskInteractor) this.oplusKgdMaskInteractor.get()).endAllMaskAnim();
        }
        OplusUnlockAnimRule oplusUnlockAnimRule3 = this.curUnlockAnimRule;
        if (oplusUnlockAnimRule3 != null && oplusUnlockAnimRule3.getLauncherUnlockScene() == z && !((OplusKeyguardViewMediatorEx) this.oplusKeyguardViewMediator.get()).isFirstTimeInKeyguard()) {
            ActivityStarter.OnDismissAction afterKeyguardGoneAction = ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManager.get()).getAfterKeyguardGoneAction();
            ScrimState oldState = ((ScrimControllerExImp) this.scrimControllerExImp.get()).getOldState();
            boolean nearmeEngineNetworkStatus = ((KeyguardStyleWidgetUIControllerImpl) this.keyguardStyleWidgetUIControllerImpl.get()).getNearmeEngineNetworkStatus();
            boolean zIsWidgetPluginLoaded = ((KeyguardStyleWidgetUIControllerImpl) this.keyguardStyleWidgetUIControllerImpl.get()).isWidgetPluginLoaded();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->".concat("startQuickAppWindowIfNeed dismissAction=" + afterKeyguardGoneAction + " oldScrimState=" + oldState + " isClockSmallWidgetAlreadyShow=" + nearmeEngineNetworkStatus + " "));
            }
            if (afterKeyguardGoneAction == null && !nearmeEngineNetworkStatus && ((oldState == ScrimState.KEYGUARD || oldState == ScrimState.BOUNCER) && zIsWidgetPluginLoaded)) {
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                RunnableC19721 runnableC19721 = new RunnableC19721(5);
                runnableC19721.this$0 = this;
                VarHandle.storeStoreFence();
                companion.postOnBackgroundThread(runnableC19721);
            }
        }
        this.curUnlockAnimRule = null;
        this.unlockSwipeVelocity = 0.0f;
        cancelSwipeUnlockBounceSpring();
        KeyguardThreadUtil.Companion.getClass();
        KeyguardThreadUtil.Companion.setKgdAnimUADState(16, false);
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public void onUnlockAnimationStarted(NotificationPanelViewController notificationPanelViewController) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->onUnlockAnimationStarted");
        }
        suppressGcForUnlockAnim();
        setBlurPreemptive((Context) this.context.get(), true);
        ((KeyguardStateControllerImpl) this.keyguardStateControllerImpl.get()).getEx().setUnlockAnimationRunning(true);
        OplusUnlockAnimRule oplusUnlockAnimRule = this.curUnlockAnimRule;
        if (oplusUnlockAnimRule != null && !oplusUnlockAnimRule.getLockScreenAlpha() && oplusUnlockAnimRule.getBehindShowImmediate() && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mDeviceInteractive && !((KeyguardViewMediator) this.keyguardViewMediator.get()).mPendingLock && SmoothTransitionController.Companion.getInstance((Context) this.context.get()).isWorkShopAod() && !OplusSubDisplayUtils.Companion.getInstance((Context) this.context.get()).getSubDisplayShow()) {
            ((WorkshopAodUnlockController) this.workshopAodUnlockController.get()).hideForUnlock(((NotificationShadeWindowViewController) this.nswc.get()).getView());
        }
        ScrimControllerExImp scrimControllerExImp = (ScrimControllerExImp) this.scrimControllerExImp.get();
        ScrimControllerExImp.Companion companion = ScrimControllerExImp.Companion;
        scrimControllerExImp.clearFrontScrimWindowBgBlurOnUnlockIfNeeded("clearFrontScrimOnUnlockAnimStart");
        ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).highlightControl((Context) this.context.get(), false, "unlockAnimationStarted");
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    @Deprecated
    public void onUnlockAnimationStartedOld(NotificationPanelViewController notificationPanelViewController) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->onUnlockAnimationStartedOld");
        }
        suppressGcForUnlockAnim();
        this.needResumeShadeWhenPlayUnlockAnimation = true;
        ((KeyguardStateControllerImpl) this.keyguardStateControllerImpl.get()).getEx().setUnlockAnimationRunning(true);
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public final void recordUnlockSwipeVelocity(float f) {
        this.unlockSwipeVelocity = f;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("[SwipeUnlockBounce] recordSwipeVelocity velocity=", f, "OplusKeyguardUnlockAnimationControlExImpl-->", "SystemUi--Keyguard");
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public final void reloadSimPinLockedDelay() {
        KgdLogUtil.i(TAG, "reloadSimPinLockedDelay");
        RunnableC19721 runnableC19721 = new RunnableC19721(0);
        runnableC19721.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThreadDelay(runnableC19721, 2000L);
    }

    public final void setBlurPreemptive(Context context, boolean z) {
        if (ScrimUtil.isBAnimLevel(KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL_IS_VALID())) {
            return;
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC19731 runnableC19731 = new RunnableC19731();
        runnableC19731.$isBlur = z;
        runnableC19731.$context = context;
        runnableC19731.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC19731);
    }

    public final void setCurUnlockAnimRule(OplusUnlockAnimRule oplusUnlockAnimRule) {
        this.curUnlockAnimRule = oplusUnlockAnimRule;
    }

    public final void setNeedChangeStatusbarShowAnim(boolean z) {
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public boolean setOplusSurfaceBehindAppearAmount(float f, float f2, boolean z, KeyguardUnlockAnimationController keyguardUnlockAnimationController, AnimatedSurface[] animatedSurfaceArr, AnimatedSurface[] animatedSurfaceArr2) {
        int i;
        float f3;
        float fLerp;
        int i2;
        SurfaceControl.Transaction alpha;
        float f4;
        Trace.traceCounter(8L, "unlock_anim", (int) (100.0f * f));
        OplusUnlockAnimRule oplusUnlockAnimRule = this.curUnlockAnimRule;
        if (oplusUnlockAnimRule == null) {
            return true;
        }
        int i3 = 2;
        int i4 = 0;
        if (oplusUnlockAnimRule.getEarlyExit() && this.shouldEarlyExit && f > 0.3f && f != 1.0f) {
            this.shouldEarlyExit = false;
            Handler mainThreadHandler = ((Context) this.context.get()).getMainThreadHandler();
            RunnableC19721 runnableC19721 = new RunnableC19721(i3);
            runnableC19721.this$0 = this;
            VarHandle.storeStoreFence();
            mainThreadHandler.post(runnableC19721);
        }
        TimeInterpolator animInterpolator = oplusUnlockAnimRule.getAnimInterpolator();
        float interpolation = animInterpolator != null ? animInterpolator.getInterpolation(f) : f;
        ViewGroup view = ((NotificationPanelViewController) this.npvc.get()).getView();
        float f5 = oplusUnlockAnimRule.getBehindShowImmediate() ? 1.0f : interpolation;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        SurfaceControl surfaceControl = ((NotificationShadeWindowViewController) this.nswc.get()).getView().getViewRootImpl().getSurfaceControl();
        if (surfaceControl != null) {
            try {
                if (surfaceControl.isValid()) {
                    if (unLockToScreenOffAndMaskShow()) {
                        Handler mainThreadHandler2 = ((Context) this.context.get()).getMainThreadHandler();
                        RunnableC19721 runnableC197212 = new RunnableC19721(4);
                        runnableC197212.this$0 = this;
                        VarHandle.storeStoreFence();
                        mainThreadHandler2.post(runnableC197212);
                    } else if (oplusUnlockAnimRule.getLockScreenAlpha()) {
                        transaction.setAlpha(surfaceControl, 1.0f - interpolation).getClass();
                    } else if (this.shadeAlpha != 0.0f) {
                        if (!oplusUnlockAnimRule.getSwipeUnlockBounce()) {
                            transaction.setAlpha(surfaceControl, 0.0f);
                            this.shadeAlpha = 0.0f;
                        } else if (this.swipeUnlockBounceLockWallpaperSc != null) {
                            transaction.setAlpha(surfaceControl, 0.0f);
                            this.shadeAlpha = 0.0f;
                            KgdLogUtil.i(TAG, "[SwipeUnlockBounce] shadeLeash alpha -> 0");
                        }
                    }
                }
            } catch (Throwable th) {
                Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m10817constructorimpl(Unit.INSTANCE);
        AnimatedSurface[] surfacesBehind = keyguardUnlockAnimationController.getSurfacesBehind();
        if (surfacesBehind != null) {
            int length = surfacesBehind.length;
            int i5 = 0;
            while (i5 < length) {
                AnimatedSurface animatedSurface = surfacesBehind[i5];
                Matrix surfaceBehindMatrix = keyguardUnlockAnimationController.getSurfaceBehindMatrix();
                RectF rectF = animatedSurface.endState.bounds;
                surfaceBehindMatrix.setTranslate(rectF.left, rectF.top);
                ActivityManager.RunningTaskInfo runningTaskInfo = animatedSurface.taskInfo;
                if (runningTaskInfo == null || !Companion.isFlexibleFreeform(runningTaskInfo)) {
                    i = i5;
                    f3 = 2.0f;
                    if (oplusUnlockAnimRule.getBehindScale()) {
                        if (!oplusUnlockAnimRule.getSwipeUnlockBounce()) {
                            oplusUnlockAnimRule.getLauncherUnlockScene();
                            fLerp = MathUtils.lerp(1.2f, 1.0f, androidx.core.math.MathUtils.clamp(interpolation, 0.0f, 1.0f));
                        } else if (f >= 1.0f) {
                            fLerp = 1.0f;
                        } else {
                            COUISpringAnimation cOUISpringAnimation = this.bounceSpringAnim;
                            if (cOUISpringAnimation != null) {
                                cOUISpringAnimation.doAnimationFrame(SystemClock.uptimeMillis());
                            }
                            fLerp = this.currentBounceScale;
                        }
                        keyguardUnlockAnimationController.getSurfaceBehindMatrix().postScale(fLerp, fLerp, animatedSurface.endState.bounds.width() / 2.0f, animatedSurface.endState.bounds.height() / 2.0f);
                    }
                } else {
                    Matrix surfaceBehindMatrix2 = keyguardUnlockAnimationController.getSurfaceBehindMatrix();
                    f3 = 2.0f;
                    RectF rectF2 = animatedSurface.endState.bounds;
                    Bundle oplusExtraBundle = TaskInfoAddon.getOplusExtraBundle(runningTaskInfo);
                    if (oplusExtraBundle == null) {
                        i = i5;
                        f4 = 1.0f;
                    } else {
                        i = i5;
                        f4 = oplusExtraBundle.getFloat(FlexibleUtils.KEY_LAUNCH_TASK_SCALE, 1.0f);
                    }
                    surfaceBehindMatrix2.setTranslate(rectF2.left, rectF2.top);
                    surfaceBehindMatrix2.postScale(f4, f4, rectF2.left, rectF2.top);
                }
                if (oplusUnlockAnimRule.getLockScreenBlur()) {
                    OplusKgdAnimParams oplusKgdAnimParams = OplusKgdAnimParams.INSTANCE;
                    oplusKgdAnimParams.getClass();
                    ((BlurUtils) this.shadeBlurUtils.get()).applyBlur(view.getViewRootImpl(), (int) MathUtils.lerp(0, oplusKgdAnimParams.getLockscreenUnlockBlurMax(), ((double) interpolation) <= 0.7d ? (10.0f * interpolation) / 7.0f : (-1.0f) * (((interpolation - 1.0f) * 10.0f) / 3.0f)), false, 1.0f);
                }
                SurfaceControl surfaceControl2 = animatedSurface.leash;
                if (surfaceControl2 == null || !surfaceControl2.isValid()) {
                    i2 = 0;
                } else {
                    try {
                        transaction.setMatrix(surfaceControl2, keyguardUnlockAnimationController.getSurfaceBehindMatrix(), keyguardUnlockAnimationController.getTmpFloat());
                        if (oplusUnlockAnimRule.getSwipeUnlockBounce()) {
                            if (runningTaskInfo == null || !Companion.isFlexibleFreeform(runningTaskInfo)) {
                                try {
                                    RectF rectF3 = animatedSurface.endState.bounds;
                                    i2 = 0;
                                    this.swipeUnlockBounceCropRect.set(0, 0, (int) rectF3.width(), (int) rectF3.height());
                                    transaction.setCrop(surfaceControl2, this.swipeUnlockBounceCropRect);
                                } catch (Throwable th2) {
                                    th = th2;
                                    i2 = 0;
                                    Result.m10817constructorimpl(ResultKt.createFailure(th));
                                    i5 = i + 1;
                                    i4 = i2;
                                }
                            } else {
                                i2 = 0;
                            }
                            OplusSmoothCornerRadiusUtil.INSTANCE.applySmoothCornerRadius(transaction, surfaceControl2, this.swipeUnlockBounceCornerRadius, f3);
                        } else {
                            i2 = 0;
                            transaction.setCornerRadius(surfaceControl2, getSurfaceRoundedCornerRadius());
                        }
                        if (oplusUnlockAnimRule.getLauncherUnlockOneshot()) {
                            try {
                                if (2 == animatedSurface.taskInfo.getActivityType()) {
                                    try {
                                        alpha = transaction.setAlpha(surfaceControl2, 1.0f);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        Result.m10817constructorimpl(ResultKt.createFailure(th));
                                        i5 = i + 1;
                                        i4 = i2;
                                    }
                                }
                                Result.m10817constructorimpl(alpha);
                            } catch (Throwable th4) {
                                th = th4;
                                Result.m10817constructorimpl(ResultKt.createFailure(th));
                                i5 = i + 1;
                                i4 = i2;
                            }
                        }
                        alpha = transaction.setAlpha(surfaceControl2, f5);
                        Result.m10817constructorimpl(alpha);
                    } catch (Throwable th5) {
                        th = th5;
                        i2 = 0;
                    }
                }
                i5 = i + 1;
                i4 = i2;
            }
        }
        int i6 = i4;
        if (z && (oplusUnlockAnimRule.getWallpaperAlpha() || interpolation == 1.0f)) {
            if (oplusUnlockAnimRule.getBehindShowImmediate()) {
                interpolation = 1.0f;
            }
            setOplusWallpaperAppearAmount(interpolation, animatedSurfaceArr, transaction);
            if (oplusUnlockAnimRule.getHideClosingWallpapers() || oplusUnlockAnimRule.getBehindShowImmediate()) {
                setOplusWallpaperAppearAmount(0.0f, animatedSurfaceArr2, transaction);
            } else if (oplusUnlockAnimRule.isDarkModeUnlockLauncher && animatedSurfaceArr2 != null) {
                int length2 = animatedSurfaceArr2.length;
                for (int i7 = i6; i7 < length2; i7++) {
                    AnimatedSurface animatedSurface2 = animatedSurfaceArr2[i7];
                    Companion.getClass();
                    float fLerp2 = MathUtils.lerp(0.0f, 0.76f, interpolation);
                    float map = MathUtils.map(0.0f, 0.76f, 0.0f, 1.0f, (0.76f - fLerp2) / (1.0f - fLerp2));
                    SurfaceControl surfaceControl3 = animatedSurface2.leash;
                    if (surfaceControl3 != null && surfaceControl3.isValid()) {
                        try {
                            Result.m10817constructorimpl(transaction.setAlpha(surfaceControl3, map));
                        } catch (Throwable th6) {
                            Result.m10817constructorimpl(ResultKt.createFailure(th6));
                        }
                    }
                }
            }
        }
        transaction.applyAsyncUnsafe();
        transaction.close();
        return true;
    }

    public final void setOplusWallpaperAppearAmount(float f, AnimatedSurface[] animatedSurfaceArr, SurfaceControl.Transaction transaction) {
        if (this.curUnlockAnimRule == null || animatedSurfaceArr == null) {
            return;
        }
        for (AnimatedSurface animatedSurface : animatedSurfaceArr) {
            SurfaceControl surfaceControl = animatedSurface.leash;
            if (surfaceControl != null && surfaceControl.isValid()) {
                try {
                    Result.m10817constructorimpl(transaction.setAlpha(surfaceControl, f));
                } catch (Throwable th) {
                    Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public boolean skipUnlockAnimation(Context context, BiometricUnlockController biometricUnlockController) {
        return !((Boolean) this.isSupportKeyguardUnlockAnimation$delegate.getValue()).booleanValue() || OplusSubDisplayUtils.Companion.getInstance(context).getSubDisplayShow();
    }

    public final void suppressGcForUnlockAnim() {
        this.gcSuppressedForUnlockAnim = true;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->".concat("gcSuppressionForUnlockAnim duration=800"));
        }
        this.oplusGcSupressionExt.callGcSupression(3, 800);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x036f  */
    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void surfaceBehindEntryAnimatorStartInit(com.android.systemui.keyguard.KeyguardUnlockAnimationController r44) {
        /*
            Method dump skipped, instructions count: 1489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl.surfaceBehindEntryAnimatorStartInit(com.android.systemui.keyguard.KeyguardUnlockAnimationController):void");
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public final void tryToDisableHighLightControl(float f) {
        if (this.isRemovedHighlight || f < 0.3f) {
            return;
        }
        this.isRemovedHighlight = true;
        ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).highlightControl((Context) this.context.get(), false, "surfaceBehindAlphaAnimatorRunning");
    }

    @Override // com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx
    public final boolean unLockToScreenOffAndMaskShow() {
        return !((KeyguardViewMediator) this.keyguardViewMediator.get()).mDeviceInteractive && OplusAODMaskAnimController.Companion.getInstance((Context) this.context.get()).checkMaskShow();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class UnlockTargetType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ UnlockTargetType[] $VALUES;
            public static final UnlockTargetType LAUNCHER_HOME;
            public static final UnlockTargetType LAUNCHER_OVERLAY;
            public static final UnlockTargetType NORMAL_APP;

            static {
                UnlockTargetType unlockTargetType = new UnlockTargetType("LAUNCHER_OVERLAY", 0);
                LAUNCHER_OVERLAY = unlockTargetType;
                UnlockTargetType unlockTargetType2 = new UnlockTargetType("LAUNCHER_HOME", 1);
                LAUNCHER_HOME = unlockTargetType2;
                UnlockTargetType unlockTargetType3 = new UnlockTargetType("NORMAL_APP", 2);
                NORMAL_APP = unlockTargetType3;
                UnlockTargetType[] unlockTargetTypeArr = {unlockTargetType, unlockTargetType2, unlockTargetType3};
                $VALUES = unlockTargetTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(unlockTargetTypeArr);
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static UnlockTargetType valueOf(String str) {
                return (UnlockTargetType) Enum.valueOf(UnlockTargetType.class, str);
            }

            public static UnlockTargetType[] values() {
                return (UnlockTargetType[]) $VALUES.clone();
            }
        }

        private final ComponentName getCurrentDefaultHome() {
            ComponentName homeActivities;
            ArrayList arrayList = new ArrayList();
            PackageManagerWrapper.getInstance().getClass();
            try {
                homeActivities = PackageManagerWrapper.mIPackageManager.getHomeActivities(arrayList);
            } catch (RemoteException e) {
                e.printStackTrace();
                homeActivities = null;
            }
            if (homeActivities != null) {
                Log.i("KeyguardUnlock", "defaultHome= " + homeActivities);
                return homeActivities;
            }
            int size = arrayList.size();
            int i = Integer.MIN_VALUE;
            int i2 = 0;
            while (true) {
                ComponentName componentName = null;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ResolveInfo resolveInfo = (ResolveInfo) obj;
                    int i3 = resolveInfo.priority;
                    if (i3 > i) {
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        componentName = activityInfo != null ? activityInfo.getComponentName() : null;
                        i = resolveInfo.priority;
                    } else if (i3 == i) {
                        break;
                    }
                }
                return componentName;
            }
        }

        public static boolean isZenSpaceTask(TaskInfo taskInfo) {
            ComponentName componentName;
            ComponentName componentName2;
            ComponentName componentName3;
            String packageName = null;
            if (Intrinsics.areEqual((taskInfo == null || (componentName3 = taskInfo.topActivity) == null) ? null : componentName3.getPackageName(), OplusKeyguardUnlockAnimationControllerExImpl.ZEN_SPACE_PACKAGE)) {
                return true;
            }
            if (Intrinsics.areEqual((taskInfo == null || (componentName2 = taskInfo.baseActivity) == null) ? null : componentName2.getPackageName(), OplusKeyguardUnlockAnimationControllerExImpl.ZEN_SPACE_PACKAGE)) {
                return true;
            }
            if (taskInfo != null && (componentName = taskInfo.realActivity) != null) {
                packageName = componentName.getPackageName();
            }
            return Intrinsics.areEqual(packageName, OplusKeyguardUnlockAnimationControllerExImpl.ZEN_SPACE_PACKAGE);
        }

        public final boolean isFlexibleFreeform(TaskInfo taskInfo) {
            Bundle oplusExtraBundle = TaskInfoAddon.getOplusExtraBundle(taskInfo);
            return oplusExtraBundle != null && oplusExtraBundle.getInt(FlexibleUtils.KEY_LAUNCH_TASK_SCENARIO) == 1 && oplusExtraBundle.getBoolean(FlexibleUtils.KEY_LAUNCH_TASK_HAS_CAPTION) && !oplusExtraBundle.getBoolean("androidx.activity.LaunchEmbedded");
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x006d A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isUnlockToLauncher() {
            /*
                r6 = this;
                com.android.systemui.shared.system.ActivityManagerWrapper r0 = com.android.systemui.shared.system.ActivityManagerWrapper.getInstance()
                android.app.ActivityTaskManager r0 = r0.mAtm
                r1 = 3
                r2 = 0
                r3 = -1
                java.util.List r0 = r0.getTasks(r1, r2, r2, r3)
                int r1 = r0.size()
                android.app.ActivityManager$RunningTaskInfo[] r1 = new android.app.ActivityManager.RunningTaskInfo[r1]
                java.lang.Object[] r0 = r0.toArray(r1)
                android.app.ActivityManager$RunningTaskInfo[] r0 = (android.app.ActivityManager.RunningTaskInfo[]) r0
                r0.getClass()
                int r1 = r0.length
                if (r1 != 0) goto L20
                goto L6e
            L20:
                r1 = r0[r2]
                int r3 = r1.getActivityType()
                r4 = 2
                r5 = 1
                if (r3 != r4) goto L40
                boolean r0 = isZenSpaceTask(r1)
                if (r0 == 0) goto L31
                goto L6e
            L31:
                android.content.ComponentName r0 = r1.topActivity
                if (r0 == 0) goto L6e
                android.content.ComponentName r6 = r6.getCurrentDefaultHome()
                boolean r6 = r0.equals(r6)
                if (r6 != r5) goto L6e
                goto L6d
            L40:
                int r3 = r1.getWindowingMode()
                if (r3 != r5) goto L4d
                boolean r1 = com.oplus.flexibletask.utils.FlexibleUtils.isFlexibleTaskAndHasCaption(r1)
                if (r1 != 0) goto L4d
                goto L6e
            L4d:
                int r1 = r0.length
                if (r1 < r4) goto L6e
                r0 = r0[r5]
                int r1 = r0.getActivityType()
                if (r1 != r4) goto L6e
                boolean r1 = isZenSpaceTask(r0)
                if (r1 == 0) goto L5f
                goto L6e
            L5f:
                android.content.ComponentName r0 = r0.topActivity
                if (r0 == 0) goto L6e
                android.content.ComponentName r6 = r6.getCurrentDefaultHome()
                boolean r6 = r0.equals(r6)
                if (r6 != r5) goto L6e
            L6d:
                return r5
            L6e:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl.Companion.isUnlockToLauncher():boolean");
        }

        public final boolean isUnlockToLauncherByRemoteTarget(RemoteAnimationTarget[] remoteAnimationTargetArr) {
            boolean z;
            if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0) {
                return isUnlockToLauncher();
            }
            Iterator<Object> it = ArraysKt___ArraysKt.asSequence(remoteAnimationTargetArr).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                RemoteAnimationTarget remoteAnimationTarget = (RemoteAnimationTarget) it.next();
                ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
                if (runningTaskInfo != null && 2 == runningTaskInfo.getActivityType()) {
                    Companion companion = OplusKeyguardUnlockAnimationControllerExImpl.Companion;
                    ActivityManager.RunningTaskInfo runningTaskInfo2 = remoteAnimationTarget.taskInfo;
                    companion.getClass();
                    if (!isZenSpaceTask(runningTaskInfo2)) {
                        z = true;
                        break;
                    }
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("isUnlockToLauncherByRemoteTarget=", "OplusKeyguardUnlockAnimationControlExImpl-->", "SystemUi--Keyguard", z);
            }
            return z;
        }

        public final boolean isUnlockToLauncherMultiLayerByRemoteTarget(AnimatedSurface[] animatedSurfaceArr) {
            if (animatedSurfaceArr != null) {
                LauncherOverlaySceneObserver.INSTANCE.getClass();
                boolean z = LauncherOverlaySceneObserver.isOverlaySceneState != 0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m("isUnlockToLauncherMultiLayer overlayLauncherScene=", animatedSurfaceArr.length, ",remoteTargets.size:", "OplusKeyguardUnlockAnimationControlExImpl-->", z));
                }
                if (!z) {
                    if (animatedSurfaceArr.length >= 2) {
                        Iterator it = ArrayIteratorKt.iterator(animatedSurfaceArr);
                        while (it.hasNext()) {
                            ActivityManager.RunningTaskInfo runningTaskInfo = ((AnimatedSurface) it.next()).taskInfo;
                            ComponentName componentName = runningTaskInfo != null ? runningTaskInfo.baseActivity : null;
                            if (!"com.heytap.quicksearchbox".equals(componentName != null ? componentName.getPackageName() : null)) {
                                if (OplusKeyguardUnlockAnimationControllerExImpl.CARD_STORE_CLASS_NAME.equals(componentName != null ? componentName.getClassName() : null)) {
                                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                        Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->isUnlockToLauncherMultiLayer, isUnlockToCardStore=true");
                                    }
                                }
                            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->isUnlockToLauncherMultiLayer, isUnlockToSearchHome=true");
                                return true;
                            }
                        }
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusKeyguardUnlockAnimationControlExImpl-->isUnlockToLauncherMultiLayer=false");
                    }
                }
                return true;
            }
            return false;
        }

        public final boolean isUnlockToMultiApps(AnimatedSurface[] animatedSurfaceArr) {
            return (animatedSurfaceArr == null || animatedSurfaceArr.length == 0 || animatedSurfaceArr.length <= 1) ? false : true;
        }

        public final boolean isUnlockToLauncherByRemoteTarget(AnimatedSurface[] animatedSurfaceArr) {
            boolean z;
            if (animatedSurfaceArr != null && animatedSurfaceArr.length != 0) {
                Iterator<Object> it = ArraysKt___ArraysKt.asSequence(animatedSurfaceArr).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    AnimatedSurface animatedSurface = (AnimatedSurface) it.next();
                    ActivityManager.RunningTaskInfo runningTaskInfo = animatedSurface.taskInfo;
                    if (runningTaskInfo != null && 2 == runningTaskInfo.getActivityType()) {
                        Companion companion = OplusKeyguardUnlockAnimationControllerExImpl.Companion;
                        ActivityManager.RunningTaskInfo runningTaskInfo2 = animatedSurface.taskInfo;
                        companion.getClass();
                        if (!isZenSpaceTask(runningTaskInfo2)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("isUnlockToLauncherByRemoteTarget=", "OplusKeyguardUnlockAnimationControlExImpl-->", "SystemUi--Keyguard", z);
                }
                return z;
            }
            return isUnlockToLauncher();
        }

        public final boolean isUnlockToLauncherMultiLayerByRemoteTarget(RemoteAnimationTarget[] remoteAnimationTargetArr) {
            ComponentName componentName;
            boolean z = false;
            if (remoteAnimationTargetArr != null) {
                LauncherOverlaySceneObserver.INSTANCE.getClass();
                boolean z2 = LauncherOverlaySceneObserver.isOverlaySceneState != 0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("isUnlockToLauncherMultiLayer overlayLauncherScene=", "OplusKeyguardUnlockAnimationControlExImpl-->", "SystemUi--Keyguard", z2);
                }
                if (z2) {
                    return true;
                }
                if (remoteAnimationTargetArr.length >= 2) {
                    Iterator<Object> it = ArraysKt___ArraysKt.asSequence(remoteAnimationTargetArr).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ActivityManager.RunningTaskInfo runningTaskInfo = ((RemoteAnimationTarget) it.next()).taskInfo;
                        if ("com.heytap.quicksearchbox".equals((runningTaskInfo == null || (componentName = runningTaskInfo.baseActivity) == null) ? null : componentName.getPackageName())) {
                            z = true;
                            break;
                        }
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        OplusLockIconView$$ExternalSyntheticOutline0.m("isUnlockToLauncherMultiLayer=", "OplusKeyguardUnlockAnimationControlExImpl-->", "SystemUi--Keyguard", z);
                    }
                }
            }
            return z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusUnlockAnimRule {
        private TimeInterpolator animInterpolator;
        public int behindAnimDuration;
        public boolean behindScale;
        public boolean behindShowImmediate;
        public boolean earlyExit;
        public boolean hideClosingWallpapers;
        public boolean isDarkModeUnlockLauncher;
        public boolean isSkipUnlockAnim;
        public boolean launcherUnlockMsg;
        public boolean launcherUnlockOneshot;
        public boolean launcherUnlockScene;
        public boolean lockScreenAlpha;
        public boolean lockScreenBlur;
        public boolean oneShotAnim;
        public boolean swipeUnlockBounce;
        public float swipeUnlockFlingVelocity;
        public float swipeUnlockStartVelocity;
        public boolean wallpaperAlpha;
        public boolean wallpaperScale;

        public /* synthetic */ OplusUnlockAnimRule(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, boolean z8, TimeInterpolator timeInterpolator, float f, float f2, int i2) {
            this((i2 & 1) != 0 ? false : z, false, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? false : z4, (i2 & 32) != 0 ? true : z5, false, (i2 & 128) != 0 ? true : z6, (i2 & 256) != 0 ? false : z7, i, (i2 & 1024) == 0, (i2 & 2048) == 0, false, false, (i2 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? false : z8, (32768 & i2) != 0 ? null : timeInterpolator, (65536 & i2) == 0, (131072 & i2) != 0 ? 0.0f : f, (i2 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 ? 0.0f : f2);
        }

        public final TimeInterpolator component16() {
            return this.animInterpolator;
        }

        public final OplusUnlockAnimRule copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, TimeInterpolator timeInterpolator, boolean z15, float f, float f2) {
            return new OplusUnlockAnimRule(z, z2, z3, z4, z5, z6, z7, z8, z9, i, z10, z11, z12, z13, z14, timeInterpolator, z15, f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OplusUnlockAnimRule)) {
                return false;
            }
            OplusUnlockAnimRule oplusUnlockAnimRule = (OplusUnlockAnimRule) obj;
            return this.behindScale == oplusUnlockAnimRule.behindScale && this.launcherUnlockScene == oplusUnlockAnimRule.launcherUnlockScene && this.launcherUnlockMsg == oplusUnlockAnimRule.launcherUnlockMsg && this.launcherUnlockOneshot == oplusUnlockAnimRule.launcherUnlockOneshot && this.wallpaperScale == oplusUnlockAnimRule.wallpaperScale && this.wallpaperAlpha == oplusUnlockAnimRule.wallpaperAlpha && this.lockScreenBlur == oplusUnlockAnimRule.lockScreenBlur && this.lockScreenAlpha == oplusUnlockAnimRule.lockScreenAlpha && this.behindShowImmediate == oplusUnlockAnimRule.behindShowImmediate && this.behindAnimDuration == oplusUnlockAnimRule.behindAnimDuration && this.isDarkModeUnlockLauncher == oplusUnlockAnimRule.isDarkModeUnlockLauncher && this.isSkipUnlockAnim == oplusUnlockAnimRule.isSkipUnlockAnim && this.hideClosingWallpapers == oplusUnlockAnimRule.hideClosingWallpapers && this.oneShotAnim == oplusUnlockAnimRule.oneShotAnim && this.earlyExit == oplusUnlockAnimRule.earlyExit && Intrinsics.areEqual(this.animInterpolator, oplusUnlockAnimRule.animInterpolator) && this.swipeUnlockBounce == oplusUnlockAnimRule.swipeUnlockBounce && Float.compare(this.swipeUnlockStartVelocity, oplusUnlockAnimRule.swipeUnlockStartVelocity) == 0 && Float.compare(this.swipeUnlockFlingVelocity, oplusUnlockAnimRule.swipeUnlockFlingVelocity) == 0;
        }

        public final TimeInterpolator getAnimInterpolator() {
            return this.animInterpolator;
        }

        public final int getBehindAnimDuration() {
            return this.behindAnimDuration;
        }

        public final boolean getBehindScale() {
            return this.behindScale;
        }

        public final boolean getBehindShowImmediate() {
            return this.behindShowImmediate;
        }

        public final boolean getEarlyExit() {
            return this.earlyExit;
        }

        public final boolean getHideClosingWallpapers() {
            return this.hideClosingWallpapers;
        }

        public final boolean getLauncherUnlockMsg() {
            return this.launcherUnlockMsg;
        }

        public final boolean getLauncherUnlockOneshot() {
            return this.launcherUnlockOneshot;
        }

        public final boolean getLauncherUnlockScene() {
            return this.launcherUnlockScene;
        }

        public final boolean getLockScreenAlpha() {
            return this.lockScreenAlpha;
        }

        public final boolean getLockScreenBlur() {
            return this.lockScreenBlur;
        }

        public final boolean getOneShotAnim() {
            return this.oneShotAnim;
        }

        public final boolean getSwipeUnlockBounce() {
            return this.swipeUnlockBounce;
        }

        public final float getSwipeUnlockFlingVelocity() {
            return this.swipeUnlockFlingVelocity;
        }

        public final float getSwipeUnlockStartVelocity() {
            return this.swipeUnlockStartVelocity;
        }

        public final boolean getWallpaperAlpha() {
            return this.wallpaperAlpha;
        }

        public final boolean getWallpaperScale() {
            return this.wallpaperScale;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.behindAnimDuration, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.behindScale) * 31, 31, this.launcherUnlockScene), 31, this.launcherUnlockMsg), 31, this.launcherUnlockOneshot), 31, this.wallpaperScale), 31, this.wallpaperAlpha), 31, this.lockScreenBlur), 31, this.lockScreenAlpha), 31, this.behindShowImmediate), 31), 31, this.isDarkModeUnlockLauncher), 31, this.isSkipUnlockAnim), 31, this.hideClosingWallpapers), 31, this.oneShotAnim), 31, this.earlyExit);
            TimeInterpolator timeInterpolator = this.animInterpolator;
            return Float.hashCode(this.swipeUnlockFlingVelocity) + ChangeSize$$ExternalSyntheticOutline0.m(this.swipeUnlockStartVelocity, ChangeSize$$ExternalSyntheticOutline0.m((iM + (timeInterpolator == null ? 0 : timeInterpolator.hashCode())) * 31, 31, this.swipeUnlockBounce), 31);
        }

        public final void setAnimInterpolator(TimeInterpolator timeInterpolator) {
            this.animInterpolator = timeInterpolator;
        }

        public final void setBehindAnimDuration(int i) {
            this.behindAnimDuration = i;
        }

        public final void setBehindScale(boolean z) {
            this.behindScale = z;
        }

        public final void setBehindShowImmediate(boolean z) {
            this.behindShowImmediate = z;
        }

        public final void setDarkModeUnlockLauncher(boolean z) {
            this.isDarkModeUnlockLauncher = z;
        }

        public final void setEarlyExit(boolean z) {
            this.earlyExit = z;
        }

        public final void setHideClosingWallpapers(boolean z) {
            this.hideClosingWallpapers = z;
        }

        public final void setLauncherUnlockMsg(boolean z) {
            this.launcherUnlockMsg = z;
        }

        public final void setLauncherUnlockOneshot(boolean z) {
            this.launcherUnlockOneshot = z;
        }

        public final void setLauncherUnlockScene(boolean z) {
            this.launcherUnlockScene = z;
        }

        public final void setLockScreenAlpha(boolean z) {
            this.lockScreenAlpha = z;
        }

        public final void setLockScreenBlur(boolean z) {
            this.lockScreenBlur = z;
        }

        public final void setOneShotAnim(boolean z) {
            this.oneShotAnim = z;
        }

        public final void setSkipUnlockAnim(boolean z) {
            this.isSkipUnlockAnim = z;
        }

        public final void setSwipeUnlockBounce(boolean z) {
            this.swipeUnlockBounce = z;
        }

        public final void setSwipeUnlockFlingVelocity(float f) {
            this.swipeUnlockFlingVelocity = f;
        }

        public final void setSwipeUnlockStartVelocity(float f) {
            this.swipeUnlockStartVelocity = f;
        }

        public final void setWallpaperAlpha(boolean z) {
            this.wallpaperAlpha = z;
        }

        public final void setWallpaperScale(boolean z) {
            this.wallpaperScale = z;
        }

        public String toString() {
            boolean z = this.behindScale;
            boolean z2 = this.launcherUnlockScene;
            boolean z3 = this.launcherUnlockMsg;
            boolean z4 = this.launcherUnlockOneshot;
            boolean z5 = this.wallpaperScale;
            boolean z6 = this.wallpaperAlpha;
            boolean z7 = this.lockScreenBlur;
            boolean z8 = this.lockScreenAlpha;
            boolean z9 = this.behindShowImmediate;
            int i = this.behindAnimDuration;
            boolean z10 = this.isDarkModeUnlockLauncher;
            boolean z11 = this.isSkipUnlockAnim;
            boolean z12 = this.hideClosingWallpapers;
            boolean z13 = this.oneShotAnim;
            boolean z14 = this.earlyExit;
            TimeInterpolator timeInterpolator = this.animInterpolator;
            boolean z15 = this.swipeUnlockBounce;
            float f = this.swipeUnlockStartVelocity;
            float f2 = this.swipeUnlockFlingVelocity;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("OplusUnlockAnimRule(behindScale=", ", launcherUnlockScene=", ", launcherUnlockMsg=", z, z2);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", launcherUnlockOneshot=", ", wallpaperScale=", sbM, z3, z4);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", wallpaperAlpha=", ", lockScreenBlur=", sbM, z5, z6);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", lockScreenAlpha=", ", behindShowImmediate=", sbM, z7, z8);
            PromptIconState$$ExternalSyntheticOutline0.m(i, ", behindAnimDuration=", ", isDarkModeUnlockLauncher=", sbM, z9);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isSkipUnlockAnim=", ", hideClosingWallpapers=", sbM, z10, z11);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", oneShotAnim=", ", earlyExit=", sbM, z12, z13);
            sbM.append(z14);
            sbM.append(", animInterpolator=");
            sbM.append(timeInterpolator);
            sbM.append(", swipeUnlockBounce=");
            sbM.append(z15);
            sbM.append(", swipeUnlockStartVelocity=");
            sbM.append(f);
            sbM.append(", swipeUnlockFlingVelocity=");
            return DpCornerSize$$ExternalSyntheticOutline0.m(f2, ")", sbM);
        }

        public OplusUnlockAnimRule(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, TimeInterpolator timeInterpolator, boolean z15, float f, float f2) {
            this.behindScale = z;
            this.launcherUnlockScene = z2;
            this.launcherUnlockMsg = z3;
            this.launcherUnlockOneshot = z4;
            this.wallpaperScale = z5;
            this.wallpaperAlpha = z6;
            this.lockScreenBlur = z7;
            this.lockScreenAlpha = z8;
            this.behindShowImmediate = z9;
            this.behindAnimDuration = i;
            this.isDarkModeUnlockLauncher = z10;
            this.isSkipUnlockAnim = z11;
            this.hideClosingWallpapers = z12;
            this.oneShotAnim = z13;
            this.earlyExit = z14;
            this.animInterpolator = timeInterpolator;
            this.swipeUnlockBounce = z15;
            this.swipeUnlockStartVelocity = f;
            this.swipeUnlockFlingVelocity = f2;
        }
    }
}
