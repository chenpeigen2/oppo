package com.oplus.systemui.keyguard.anim.transition;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.animation.PathInterpolator;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.WindowAnimationState;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusDoubleClickSleepEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController;
import com.android.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapper;
import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shade.OplusNotificationShadeWindowControllerEx;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.JankUtils;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.android.wm.shell.shared.compat.SurfaceTransition;
import com.coe.syseffect.COESysEffect;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.graphics.OplusBlurManager;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardDependencyExImpl;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.keyguard.utils.QuickPaintUtil;
import com.oplus.systemui.keyguard.KeyguardAffordanceHelper;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.anim.transition.OplusQuickLaunchRTAnimator;
import com.oplus.systemui.keyguard.data.quickaffordance.utils.AffordanceUtils;
import com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep;
import com.oplus.systemui.keyguard.view.OplusLaunchableImageView;
import com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveViewManager;
import com.oplus.systemui.shade.NotificationPanelViewControllerExImp;
import com.oplus.vfxsdk.common.Animator;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKgdTransitionAnimationControllerImpl extends OplusKgdTransitionAnimationController implements ConfigurationController.ConfigurationListener {
    private static final String ANIM_NAME_LEFT = "anim_left";
    private static final String ANIM_NAME_RIGHT = "anim_right";
    private static final String ANIM_TAG_LIGHT_OPEN = "LightOpen";
    private static final String ANIM_TAG_NORMAL = "Normal";
    private static final String ANIM_TAG_REMOTE_APP_EXIT = "RemoteAppExit";
    private static final String ANIM_TAG_REMOTE_APP_OPEN = "RemoteAppOpen";
    private static final String ANIM_TAG_SPRUCE_OPEN = "SpruceOpen";
    private static final String CAMERA_PKG_NAME = "com.oplus.camera";
    private static final String COE_ASSETS_FILE = "magic_cube.coz";
    private static final String GOOGLE_ASSISTANT_PKG_NAME = "com.google.android.googlequicksearchbox";
    private static final String HALO_END_POINT = "_HaloEndPoint";
    private static final String HALO_START_POINT = "_HaloStartPoint";
    private static final String TAG = "OplusKgdTransitionAnimationControllerImpl";
    private static final String WAVE_END_POINT = "_WaveEndPoint";
    private static final String WAVE_START_POINT = "_WaveStartPoint";
    private final Lazy activityTransitionAnimator;
    private final Lazy bottomAreaController;
    private volatile View cacheAnimView;
    private volatile String cacheOccludeAppName;
    public volatile int cacheViewFoldState;
    public volatile int cacheViewOrientation;
    private final kotlin.Lazy clearMode$delegate;
    private final Runnable clearShortcutWakePendingFirstSpruceRunnable;
    private final kotlin.Lazy coeSysEffect$delegate;
    private final Lazy context;
    private OplusKgdTransitionAnimationControllerWrapper currentRunningTransition;
    public volatile boolean immersiveHiddenByQuickLaunch;
    public volatile boolean immersiveShadeFocusLost;
    private final OplusKgdTransitionAnimationControllerImpl$immersiveSuppressWatchdog$1 immersiveSuppressWatchdog;
    public int immersiveSuppressWatchdogHitCount;
    private final Lazy immersiveViewManager;
    private final Lazy keyguardStateController;
    private final Lazy keyguardViewController;
    private final Lazy keyguardViewMediator;
    private final Handler mainHandler;
    private final Lazy notificationPanelViewControllerExImp;
    private final Lazy notificationShadeWindowController;
    private final Lazy oplusKeyguardDependencyExImpl;
    private final Lazy oplusKeyguardStateControllerExImpl;
    public int orientation;
    private volatile ComponentName pendingOccludeLaunchComponent;
    private IRemoteTransitionFinishedCallback pendingPreStartFinishCallback;
    private final Object pendingPreStartLock;
    private IBinder pendingPreStartTransition;
    public volatile boolean pendingRemoteAppOpenAnim;
    private final Lazy qrCodeScannerController;
    public volatile boolean remoteAppExitRunning;
    public volatile boolean shortcutWakePendingFirstSpruce;
    public volatile boolean spruceOccludeAnim;
    private final Lazy wakefulnessLifecycle;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;
    public static final Companion Companion = new Companion();
    private static final Set<Integer> skipFirstOccludeUnoccludeReportScenes = new LinkedHashSet();
    private static final Set<Integer> pendingSkipOccludeUnoccludeEndScenes = new LinkedHashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ OplusKgdTransitionAnimationControllerImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            if (((KeyguardStateControllerImpl) this.this$0.keyguardStateController.get()).mShowing || !this.this$0.immersiveHiddenByQuickLaunch) {
                return;
            }
            this.this$0.releaseImmersiveSuppressWithoutRelight("keyguardHidden");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public static boolean consumeSkippedOccludeUnoccludeJankEnd(int i) {
            if ((i == 502 || i == 503) && !OplusKgdTransitionAnimationControllerImpl.pendingSkipOccludeUnoccludeEndScenes.isEmpty()) {
                return OplusKgdTransitionAnimationControllerImpl.pendingSkipOccludeUnoccludeEndScenes.remove(Integer.valueOf(i));
            }
            return false;
        }

        public static boolean shouldSkipFirstOccludeUnoccludeJankReport(int i) {
            if ((i != 502 && i != 503) || OplusKgdTransitionAnimationControllerImpl.skipFirstOccludeUnoccludeReportScenes.contains(Integer.valueOf(i))) {
                return false;
            }
            OplusKgdTransitionAnimationControllerImpl.skipFirstOccludeUnoccludeReportScenes.add(Integer.valueOf(i));
            OplusKgdTransitionAnimationControllerImpl.pendingSkipOccludeUnoccludeEndScenes.add(Integer.valueOf(i));
            return true;
        }

        public final boolean isQuickAffordanceOccludeUnoccludeAnimTag(String str) {
            return Intrinsics.areEqual(str, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_REMOTE_APP_OPEN) || Intrinsics.areEqual(str, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_LIGHT_OPEN) || Intrinsics.areEqual(str, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_REMOTE_APP_EXIT) || Intrinsics.areEqual(str, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_SPRUCE_OPEN);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class OplusKgdPictorialAnimationController extends OplusKgdTransitionAnimationControllerWrapper {
        public OplusKgdPictorialAnimationController(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl, IRemoteAnimationRunner iRemoteAnimationRunner, ActivityTransitionAnimator.Controller controller, OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter) {
            super(iRemoteAnimationRunner, controller, oplusTransitionAnimationAdapter, "Pictorial");
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public TransitionAnimator.State createAnimatorState() {
            return new TransitionAnimator.State(0, getTransitionContainer().getHeight(), 0, getTransitionContainer().getWidth(), 0.0f, 0.0f, 0.0f, 64);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Timings getCustomTimings() {
            return new TransitionAnimator.Timings(60L, 0L, 0L, 0L, 0L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class OplusOccludeLightKgdAnimationController extends OplusOccludeNormalKgdAnimationController {
        public OplusOccludeLightKgdAnimationController(IRemoteAnimationRunner iRemoteAnimationRunner, ActivityTransitionAnimator.Controller controller, OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter) {
            super(iRemoteAnimationRunner, controller, oplusTransitionAnimationAdapter, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_LIGHT_OPEN);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusOccludeNormalKgdAnimationController, com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Timings getCustomTimings() {
            return new TransitionAnimator.Timings(400L, 0L, 200L, 200L, 200L);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getWindowFadeInAfterDrawable() {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            if (f < 0.92f) {
                return false;
            }
            gradientDrawable.setBounds(0, 0, view.getWidth(), view.getHeight());
            gradientDrawable.setColor(-1);
            gradientDrawable.setAlpha(255);
            gradientDrawable.setXfermode(OplusKgdTransitionAnimationControllerImpl.this.getClearMode());
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public class OplusOccludeNormalKgdAnimationController extends OplusKgdTransitionAnimationControllerWrapper {
        public OplusOccludeNormalKgdAnimationController(IRemoteAnimationRunner iRemoteAnimationRunner, ActivityTransitionAnimator.Controller controller, OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter, String str) {
            super(iRemoteAnimationRunner, controller, oplusTransitionAnimationAdapter, str);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public TransitionAnimator.State createAnimatorState() {
            return new TransitionAnimator.State(0, getTransitionContainer().getHeight(), 0, getTransitionContainer().getWidth(), 0.0f, 0.0f, 0.0f, 64);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Timings getCustomTimings() {
            return new TransitionAnimator.Timings(10L, 0L, 0L, 0L, 0L);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            int i = 1;
            if (ScrimUtil.isLowGaussianLevel((Context) oplusKgdTransitionAnimationControllerImpl.context.get(), false)) {
                Handler mainThreadHandler = ((Context) oplusKgdTransitionAnimationControllerImpl.context.get()).getMainThreadHandler();
                OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 = new OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1(i);
                oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1.this$0 = oplusKgdTransitionAnimationControllerImpl;
                VarHandle.storeStoreFence();
                mainThreadHandler.postDelayed(oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1, 300L);
            }
            super.onTransitionAnimationEnd(z);
            boolean zIsPowerBlock = ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) oplusKgdTransitionAnimationControllerImpl.notificationShadeWindowController.get())).isPowerBlock();
            int wakefulness = ((WakefulnessLifecycle) oplusKgdTransitionAnimationControllerImpl.wakefulnessLifecycle.get()).getWakefulness();
            if (ScrimUtil.isBAnimLevel(false) && zIsPowerBlock) {
                if (wakefulness == 1 || wakefulness == 2) {
                    KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, "normal occlude animation end and screen is on need to remove power block");
                    NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) oplusKgdTransitionAnimationControllerImpl.notificationShadeWindowController.get());
                    ((OplusNotificationShadeWindowControllerEx) notificationShadeWindowControllerImpl.mExt.get()).refreshRealPowerBlock(false, notificationShadeWindowControllerImpl);
                }
            }
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
            super.onTransitionAnimationEndStateCustom(state);
            state.setTopCornerRadius(0.0f);
            state.setBottomCornerRadius(0.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusOccludeTransitionAnimationAdapter extends OplusTransitionAnimationAdapter {
        public OplusOccludeTransitionAnimationAdapter(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl, Context context) {
            super(oplusKgdTransitionAnimationControllerImpl, context, FlexibleUtils.ZOOM_TO_CANVAS_STATE_FULL_HORIZONTAL, JankUtils.DESC_KEYGUARD_OCCLUDE);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public class OplusRemoteAppExitAnimationController implements ActivityTransitionAnimator.Controller {
        private final OplusTransitionAnimationAdapter animAdapter;
        public int delayFrameCount;
        private final Rect endRect;
        private final Float endRectCorner;
        public boolean isCanceledReplaceByEnded;
        public volatile boolean isOriginAnimationRunning;
        public boolean isRtStarted;
        public boolean needMoveUpSurface = true;
        private OplusSurfaceChangedCallback oplusSurfaceChangedCallback;
        private final IRemoteAnimationRunner remoteRunner;
        private final OplusQuickLaunchRTAnimator rtAnimator;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        public final class OplusSurfaceChangedCallback implements ViewRootImpl.SurfaceChangedCallback {
            public int drawCount;
            public boolean hasPost;
            private Choreographer.FrameCallback moveUpSurfaceCallback;
            private final AnimatedSurface window;

            public OplusSurfaceChangedCallback(AnimatedSurface animatedSurface) {
                this.window = animatedSurface;
                OplusKgdTransitionAnimationControllerImpl$OplusRemoteAppExitAnimationController$OplusSurfaceChangedCallback$moveUpSurfaceCallback$1 oplusKgdTransitionAnimationControllerImpl$OplusRemoteAppExitAnimationController$OplusSurfaceChangedCallback$moveUpSurfaceCallback$1 = new OplusKgdTransitionAnimationControllerImpl$OplusRemoteAppExitAnimationController$OplusSurfaceChangedCallback$moveUpSurfaceCallback$1();
                oplusKgdTransitionAnimationControllerImpl$OplusRemoteAppExitAnimationController$OplusSurfaceChangedCallback$moveUpSurfaceCallback$1.this$0 = this;
                VarHandle.storeStoreFence();
                this.moveUpSurfaceCallback = oplusKgdTransitionAnimationControllerImpl$OplusRemoteAppExitAnimationController$OplusSurfaceChangedCallback$moveUpSurfaceCallback$1;
            }

            public final AnimatedSurface getWindow() {
                return this.window;
            }

            public final void safePostFrameCallback() {
                SurfaceControl surfaceControl = OplusRemoteAppExitAnimationController.this.getTransitionContainer().getViewRootImpl().getSurfaceControl();
                if (surfaceControl.isValid()) {
                    surfaceControl.getChoreographer().postFrameCallback(this.moveUpSurfaceCallback);
                }
            }

            public void surfaceCreated(SurfaceControl.Transaction transaction) {
            }

            public final void surfaceDestroyed() {
            }

            public void surfaceReplaced(SurfaceControl.Transaction transaction) {
            }

            public final void vriDrawStarted(boolean z) {
                super.vriDrawStarted(z);
                if (!this.hasPost && this.drawCount >= 1) {
                    safePostFrameCallback();
                    this.hasPost = true;
                }
                this.drawCount++;
            }
        }

        public OplusRemoteAppExitAnimationController(IRemoteAnimationRunner iRemoteAnimationRunner, Rect rect, Float f, OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter) {
            this.remoteRunner = iRemoteAnimationRunner;
            this.endRect = rect;
            this.endRectCorner = f;
            this.animAdapter = oplusTransitionAnimationAdapter;
            this.rtAnimator = new OplusQuickLaunchRTAnimator(false, getTransitionContainer(), OplusKgdTransitionAnimationControllerImpl.access$isMaterialBlurEnabled(OplusKgdTransitionAnimationControllerImpl.this), ((OplusKeyguardBottomAreaController) OplusKgdTransitionAnimationControllerImpl.this.bottomAreaController.get()).getKeyguardAffordanceHelper());
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public TransitionAnimator.State createAnimatorState() {
            float f = ((KeyguardViewMediator) OplusKgdTransitionAnimationControllerImpl.this.keyguardViewMediator.get()).mWindowCornerRadius;
            int width = getTransitionContainer().getWidth();
            int height = getTransitionContainer().getHeight();
            float f2 = width != 0 ? (width * 1.0f) / height : 1.0f;
            Float f3 = this.endRectCorner;
            float fFloatValue = f3 != null ? f3.floatValue() : f2 * f;
            Rect rect = this.endRect;
            if (rect != null) {
                return new TransitionAnimator.State(rect.top, rect.bottom, rect.left, rect.right, fFloatValue, fFloatValue, 0.0f, 64);
            }
            return new TransitionAnimator.State(0, height, 0, width, f, f, 0.0f, 64);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
            boolean z = this.isRtStarted;
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            int i = 1;
            if (!z) {
                int i2 = this.delayFrameCount;
                this.delayFrameCount = i2 + 1;
                if (i2 >= 1) {
                    OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter = this.animAdapter;
                    if (oplusTransitionAnimationAdapter != null) {
                        oplusTransitionAnimationAdapter.onTransitionAnimationStart(OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_REMOTE_APP_EXIT);
                    }
                    OplusQuickLaunchRTAnimator oplusQuickLaunchRTAnimator = this.rtAnimator;
                    ViewGroup transitionContainer = getTransitionContainer();
                    Rect rect = animatedSurface.screenSpaceBounds;
                    float windowCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius((Context) oplusKgdTransitionAnimationControllerImpl.context.get());
                    Rect rect2 = this.endRect;
                    if (rect2 == null) {
                        rect2 = new Rect();
                    }
                    Rect rect3 = rect2;
                    float windowCornerRadius2 = ScreenDecorationsUtils.getWindowCornerRadius((Context) oplusKgdTransitionAnimationControllerImpl.context.get());
                    PointF startVelocity = getStartVelocity();
                    OplusQuickLaunchRTAnimator.RTSpingParams rTSpingParams = new OplusQuickLaunchRTAnimator.RTSpingParams(150.0f, 0.86f, startVelocity != null ? Float.valueOf(startVelocity.x) : null, 150.0f, 0.86f, Float.valueOf(0.0f), 150.0f, 0.86f, 0.0f, 1500.0f, 1.0f, 20L);
                    OplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0 oplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0 = new OplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0(i);
                    oplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    oplusQuickLaunchRTAnimator.startRtWindowAnimation(animatedSurface, transitionContainer, rect, windowCornerRadius, rect3, windowCornerRadius2, 4.71f, 1.0f, rTSpingParams, oplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0);
                    this.isRtStarted = true;
                }
            }
            KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) oplusKgdTransitionAnimationControllerImpl.bottomAreaController.get()).getKeyguardAffordanceHelper();
            if (keyguardAffordanceHelper != null) {
                keyguardAffordanceHelper.seamlessAnimDraw(oplusKgdTransitionAnimationControllerImpl.cacheAnimView);
            }
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ ComponentName getComponent() {
            return super.getComponent();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCouiInterpolators() {
            return super.getCouiInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
            return super.getCouiSpringConfig();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCustomInterpolators() {
            return super.getCustomInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.SpringParams getCustomSpringParams() {
            return new TransitionAnimator.SpringParams(135.0f, 1.0f, 135.0f, 1.0f, 135.0f, 1.0f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.SpringTimings getCustomSpringTimings() {
            return super.getCustomSpringTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Timings getCustomTimings() {
            return super.getCustomTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getForceDrawHole() {
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getForceUseWindowCorner() {
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
            return super.getManagesLaunchWindowLayerLocally();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
            return super.getOpeningWindowSyncView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
            return super.getShadeSurfaceControl();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getSkipAppWindowFadeIn() {
            return super.getSkipAppWindowFadeIn();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ PointF getStartVelocity() {
            return super.getStartVelocity();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public ViewGroup getTransitionContainer() {
            return (ViewGroup) ((KeyguardViewController) OplusKgdTransitionAnimationControllerImpl.this.keyguardViewController.get()).getViewRootImpl().getView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
            return super.getTransitionCookie();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
            return super.getWindowAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
            return super.getWindowFadeInAfterDrawable();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ Bundle getZoomBundle() {
            return super.getZoomBundle();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isBelowAnimatingWindow() {
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isCanceledReplaceByEnded() {
            return this.isCanceledReplaceByEnded;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isDelayFinishCallbackCall() {
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
            return super.isFlingToZoomAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return false;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isOplusKgdAnimator() {
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
            return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            if (!this.needMoveUpSurface) {
                gradientDrawable.setAlpha(0);
                gradientDrawable.setXfermode(null);
                return true;
            }
            gradientDrawable.setBounds(0, 0, view.getWidth(), view.getHeight());
            gradientDrawable.setColor(-1);
            gradientDrawable.setAlpha(255);
            gradientDrawable.setXfermode(OplusKgdTransitionAnimationControllerImpl.this.getClearMode());
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationCancelled(Boolean bool) {
            super.onTransitionAnimationCancelled(bool);
            this.isOriginAnimationRunning = false;
            this.rtAnimator.stopRtWindowAnimation(true);
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            Companion companion = OplusKgdTransitionAnimationControllerImpl.Companion;
            oplusKgdTransitionAnimationControllerImpl.restoreImmersiveAfterQuickLaunch("unOccludeCancelled");
            OplusKgdTransitionAnimationControllerImpl.this.clearCacheAnimParam(true);
            OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter = this.animAdapter;
            if (oplusTransitionAnimationAdapter != null) {
                oplusTransitionAnimationAdapter.onTransitionAnimationCancelled();
            }
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            this.isOriginAnimationRunning = false;
            this.rtAnimator.stopRtWindowAnimation(true);
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            Companion companion = OplusKgdTransitionAnimationControllerImpl.Companion;
            oplusKgdTransitionAnimationControllerImpl.restoreImmersiveAfterQuickLaunch("unOccludeEnd");
            OplusKgdTransitionAnimationControllerImpl.this.clearCacheAnimParam(false);
            OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter = this.animAdapter;
            if (oplusTransitionAnimationAdapter != null) {
                oplusTransitionAnimationAdapter.onTransitionAnimationEnd();
            }
            OplusMultiLayerBlurManager.INSTANCE.getClass();
            OplusMultiLayerBlurManager.releaseBlurLayer();
            KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) OplusKgdTransitionAnimationControllerImpl.this.bottomAreaController.get()).getKeyguardAffordanceHelper();
            if (keyguardAffordanceHelper != null) {
                keyguardAffordanceHelper.onTransitionAnimationEnd(false);
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
            super.onTransitionAnimationEndStateCustom(state);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            super.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
            super.onTransitionAnimationStartQs(z, animatedSurface, function1);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
            super.onTransitionAnimationStartWithWindow(z, animatedSurface);
            this.isOriginAnimationRunning = true;
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            Companion companion = OplusKgdTransitionAnimationControllerImpl.Companion;
            oplusKgdTransitionAnimationControllerImpl.hideImmersiveForQuickLaunch("remoteAppExitStart");
            this.oplusSurfaceChangedCallback = new OplusSurfaceChangedCallback(animatedSurface);
            ViewRootImpl viewRootImpl = getTransitionContainer().getViewRootImpl();
            if (viewRootImpl != null) {
                viewRootImpl.addSurfaceChangedCallback(this.oplusSurfaceChangedCallback);
            }
            KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) OplusKgdTransitionAnimationControllerImpl.this.bottomAreaController.get()).getKeyguardAffordanceHelper();
            if (keyguardAffordanceHelper != null) {
                keyguardAffordanceHelper.setQuickAffordanceViewToSurface(animatedSurface.leash, OplusKgdTransitionAnimationControllerImpl.this.cacheAnimView, true);
            }
        }

        public void setCanceledReplaceByEnded(boolean z) {
            this.isCanceledReplaceByEnded = z;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
            super.setFlingToZoomAnimator(bool);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void setTransitionContainer(ViewGroup viewGroup) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class OplusSpruceOpenAnimationController extends OplusKgdTransitionAnimationControllerWrapper {
        private final String animName;
        private final PathInterpolator blurInterpolator;
        public boolean relativeLayerApplied;
        private final PathInterpolator scaleInterpolator;
        private final Rect startRect;
        private final COUISpringInterpolator xOSpringInterpolator;
        private final COUISpringInterpolator yOSpringInterpolator;

        public OplusSpruceOpenAnimationController(IRemoteAnimationRunner iRemoteAnimationRunner, ActivityTransitionAnimator.Controller controller, OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter, Rect rect) {
            super(iRemoteAnimationRunner, controller, oplusTransitionAnimationAdapter, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_SPRUCE_OPEN);
            this.startRect = rect;
            this.animName = (rect == null || rect.left != 0) ? OplusKgdTransitionAnimationControllerImpl.ANIM_NAME_RIGHT : OplusKgdTransitionAnimationControllerImpl.ANIM_NAME_LEFT;
            this.yOSpringInterpolator = new COUISpringInterpolator(0.6d, 0.0d);
            this.xOSpringInterpolator = new COUISpringInterpolator(0.4d, 0.0d);
            this.blurInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
            this.scaleInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
            OplusKgdTransitionAnimationControllerImpl.this.getCoeSysEffect();
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public TransitionAnimator.State createAnimatorState() {
            float f = ((KeyguardViewMediator) OplusKgdTransitionAnimationControllerImpl.this.keyguardViewMediator.get()).mWindowCornerRadius;
            int width = getTransitionContainer().getWidth();
            int height = getTransitionContainer().getHeight();
            float f2 = f * (width != 0 ? (width * 1.0f) / height : 1.0f);
            Rect rect = this.startRect;
            TransitionAnimator.State state = rect != null ? new TransitionAnimator.State(rect.top, rect.bottom, rect.left, rect.right, f2, f2, 0.0f, 64) : new TransitionAnimator.State(0, height, 0, width, f, f, 0.0f, 64);
            int top = state.getTop();
            int bottom = state.getBottom();
            int left = state.getLeft();
            int right = state.getRight();
            float topCornerRadius = state.getTopCornerRadius();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("createAnimatorState top=", top, bottom, " bottom=", " l=");
            RectList$$ExternalSyntheticOutline0.m(left, right, " r=", " c=", sbM);
            sbM.append(topCornerRadius);
            KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, sbM.toString());
            return state;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Interpolators getCustomInterpolators() {
            return new TransitionAnimator.Interpolators(this.yOSpringInterpolator, this.xOSpringInterpolator, Interpolators.LINEAR_OUT_SLOW_IN, new PathInterpolator(0.0f, 0.0f, 0.6f, 1.0f));
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Timings getCustomTimings() {
            return new TransitionAnimator.Timings(883L, 0L, 100L, 100L, 300L);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getManagesLaunchWindowLayerLocally() {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isDelayFinishCallbackCall() {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isReparentLayer() {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isSpruceOpenAnimator() {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
            SurfaceControl.Transaction transaction;
            float interpolation = this.blurInterpolator.getInterpolation(f) * 600.0f;
            float fLerp = MathUtils.lerp(1.0f, 0.9f, this.scaleInterpolator.getInterpolation(f));
            if (OplusKgdTransitionAnimationControllerImpl.access$isMaterialBlurEnabled(OplusKgdTransitionAnimationControllerImpl.this)) {
                transaction = new SurfaceControl.Transaction();
                OplusBlurParam oplusBlurParam = new OplusBlurParam();
                oplusBlurParam.setMirrorParams(2, fLerp);
                oplusBlurParam.setBlurType(5);
                OplusBlurManager.setBackgroundBlurRadius(transaction, animatedSurface.leash, (int) interpolation, oplusBlurParam);
            } else {
                transaction = null;
            }
            if (!this.relativeLayerApplied) {
                this.relativeLayerApplied = true;
                ViewRootImpl viewRootImpl = getTransitionContainer().getViewRootImpl();
                SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
                if (surfaceControl != null && surfaceControl.isValid() && animatedSurface.leash.isValid()) {
                    if (transaction == null) {
                        transaction = new SurfaceControl.Transaction();
                    }
                    transaction.setRelativeLayer(animatedSurface.leash, surfaceControl, 1);
                }
            }
            return transaction;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            if (f >= 0.8f) {
                return false;
            }
            gradientDrawable.setAlpha(0);
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            super.onTransitionAnimationEnd(z);
            COESysEffect coeSysEffect = OplusKgdTransitionAnimationControllerImpl.this.getCoeSysEffect();
            coeSysEffect.stopAllAnim();
            coeSysEffect.seekAnimTo(this.animName, 0.0d);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            if (state3.getHeight() == 0) {
                return;
            }
            float width = ((state3.getWidth() * 1.0f) / state3.getHeight()) * state.getHeight();
            float interpolation = interpolators.getPositionXInterpolator().getInterpolation(f);
            if (state2.getCenterX() < state3.getCenterX()) {
                state.setRight(MathKt.roundToInt(MathUtils.lerp(state2.getRight(), state3.getRight(), interpolation)));
                state.setLeft(MathKt.roundToInt(state.getRight() - width));
            } else {
                state.setLeft(MathKt.roundToInt(MathUtils.lerp(state2.getLeft(), state3.getLeft(), interpolation)));
                state.setRight(MathKt.roundToInt(state.getLeft() + width));
            }
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
            super.onTransitionAnimationStartWithWindow(z, animatedSurface);
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            oplusKgdTransitionAnimationControllerImpl.setSpruceOccludeAnim(true);
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                if (animatedSurface.leash.isValid()) {
                    transaction.setAlpha(animatedSurface.leash, 0.0f);
                }
                transaction.apply();
                CloseableKt.closeFinally(transaction, null);
                float fCenterX = this.startRect != null ? r0.centerX() : 0.0f;
                float fCenterY = this.startRect != null ? r1.centerY() : 0.0f;
                float width = getTransitionContainer().getWidth() / 2.0f;
                float height = getTransitionContainer().getHeight() / 2.0f;
                COESysEffect coeSysEffect = oplusKgdTransitionAnimationControllerImpl.getCoeSysEffect();
                coeSysEffect.setSurfaceControl(animatedSurface.leash);
                coeSysEffect.setAnimMode(this.animName, Animator.AnimMode.ONCE);
                coeSysEffect.setParameter(OplusKgdTransitionAnimationControllerImpl.HALO_START_POINT, Float.valueOf(fCenterX), Float.valueOf(fCenterY));
                coeSysEffect.setParameter(OplusKgdTransitionAnimationControllerImpl.HALO_END_POINT, Float.valueOf(width), Float.valueOf(height));
                coeSysEffect.setParameter(OplusKgdTransitionAnimationControllerImpl.WAVE_START_POINT, Float.valueOf(fCenterX), Float.valueOf(fCenterY));
                coeSysEffect.setParameter(OplusKgdTransitionAnimationControllerImpl.WAVE_END_POINT, Float.valueOf(width), Float.valueOf(height));
                coeSysEffect.playAnim(this.animName);
            } finally {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public class OplusTransitionAnimationAdapter {
        private final Context context;
        public boolean jankStarted;
        public final int scene;
        private final String sceneDesc;

        public OplusTransitionAnimationAdapter(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl, Context context, int i, String str) {
            this.context = context;
            this.scene = i;
            this.sceneDesc = str;
        }

        public final void onTransitionAnimationCancelled() {
            if (this.context != null) {
                KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, "onTransitionAnimationCancelled : " + this.scene + " " + this.sceneDesc);
            }
        }

        public final void onTransitionAnimationEnd() {
            Context context = this.context;
            if (context != null) {
                String str = this.sceneDesc;
                StringBuilder sb = new StringBuilder("onTransitionAnimationEnd : ");
                int i = this.scene;
                sb.append(i);
                sb.append(" ");
                sb.append(str);
                KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, sb.toString());
                OplusKgdTransitionAnimationControllerImpl.Companion.getClass();
                if (Companion.consumeSkippedOccludeUnoccludeJankEnd(i)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m(i, "skip paired jank end after boot: ", OplusKgdTransitionAnimationControllerImpl.TAG);
                } else if (this.jankStarted) {
                    this.jankStarted = false;
                    JankUtils.gfxSceneEnd(context, i);
                }
            }
        }

        public final void onTransitionAnimationStart(String str) {
            Context context = this.context;
            if (context != null) {
                String strM = this.sceneDesc;
                if (str != null) {
                    strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(strM, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, str);
                }
                StringBuilder sb = new StringBuilder("onTransitionAnimationStart : ");
                int i = this.scene;
                sb.append(i);
                sb.append(" ");
                sb.append(strM);
                KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, sb.toString());
                if (OplusKgdTransitionAnimationControllerImpl.Companion.isQuickAffordanceOccludeUnoccludeAnimTag(str)) {
                    if (!Companion.shouldSkipFirstOccludeUnoccludeJankReport(i)) {
                        this.jankStarted = true;
                        JankUtils.gfxSceneBegin(context, i, strM, 0L, 0L, false);
                        return;
                    }
                    KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, "skip first jank report after boot: " + i + " " + strM);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class OplusUnOccludeTransitionAnimationAdapter extends OplusTransitionAnimationAdapter {
        public OplusUnOccludeTransitionAnimationAdapter(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl, Context context) {
            super(oplusKgdTransitionAnimationControllerImpl, context, 503, JankUtils.DESC_KEYGUARD_UNOCCLUDE);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class UnlockTransitionAnimationController implements ActivityTransitionAnimator.Controller {
        private ViewGroup transitionContainer;

        public UnlockTransitionAnimationController(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl) {
            this.transitionContainer = (ViewGroup) ((KeyguardViewController) oplusKgdTransitionAnimationControllerImpl.keyguardViewController.get()).getViewRootImpl().getView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public TransitionAnimator.State createAnimatorState() {
            return new TransitionAnimator.State(0, getTransitionContainer().getHeight(), 0, getTransitionContainer().getWidth(), 0.0f, 0.0f, 0.0f, 64);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
            return super.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ ComponentName getComponent() {
            return super.getComponent();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCouiInterpolators() {
            return super.getCouiInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
            return super.getCouiSpringConfig();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCustomInterpolators() {
            return super.getCustomInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.SpringParams getCustomSpringParams() {
            return super.getCustomSpringParams();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.SpringTimings getCustomSpringTimings() {
            return super.getCustomSpringTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Timings getCustomTimings() {
            return super.getCustomTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getForceDrawHole() {
            return super.getForceDrawHole();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getForceUseWindowCorner() {
            return super.getForceUseWindowCorner();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
            return super.getManagesLaunchWindowLayerLocally();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
            return super.getOpeningWindowSyncView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
            return super.getShadeSurfaceControl();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getSkipAppWindowFadeIn() {
            return super.getSkipAppWindowFadeIn();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ PointF getStartVelocity() {
            return super.getStartVelocity();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public ViewGroup getTransitionContainer() {
            return this.transitionContainer;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
            return super.getTransitionCookie();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
            return super.getWindowAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
            return super.getWindowFadeInAfterDrawable();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ Bundle getZoomBundle() {
            return super.getZoomBundle();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
            return super.isFlingToZoomAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return true;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isOplusKgdAnimator() {
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
            return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationCancelled(Boolean bool) {
            super.onTransitionAnimationCancelled(bool);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKgdTransitionAnimationControllerImpl-->onTransitionAnimationEnd: unlock anim");
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
            super.onTransitionAnimationEndStateCustom(state);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            super.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationStart(boolean z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKgdTransitionAnimationControllerImpl-->onTransitionAnimationStart: unlock anim");
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
            super.onTransitionAnimationStartQs(z, animatedSurface, function1);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
            super.onTransitionAnimationStartWithWindow(z, animatedSurface);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
            super.setFlingToZoomAnimator(bool);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void setTransitionContainer(ViewGroup viewGroup) {
            this.transitionContainer = viewGroup;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl$clearCacheAnimParam$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC20581 implements Runnable {
        public /* synthetic */ View $animView;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKgdTransitionAnimationControllerImpl this$0;

        public /* synthetic */ RunnableC20581(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = this.this$0;
                    View view = this.$animView;
                    Companion companion = OplusKgdTransitionAnimationControllerImpl.Companion;
                    oplusKgdTransitionAnimationControllerImpl.resetViewState(view);
                    break;
                default:
                    OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl2 = this.this$0;
                    View view2 = this.$animView;
                    Companion companion2 = OplusKgdTransitionAnimationControllerImpl.Companion;
                    oplusKgdTransitionAnimationControllerImpl2.resetViewState(view2);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl$hideImmersiveForQuickLaunch$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20591 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ String $reason;
        public /* synthetic */ OplusKgdTransitionAnimationControllerImpl this$0;

        public /* synthetic */ RunnableC20591(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, "[" + this.$reason + "] hide immersive surface for 11903567");
                    ((OplusImmersiveViewManager) this.this$0.immersiveViewManager.get()).setImmersiveShowSuppressed(true);
                    OplusKgdTransitionAnimationControllerImpl.access$startImmersiveSuppressWatchdog(this.this$0);
                    break;
                case 1:
                    KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, "[" + this.$reason + "] release immersive suppress for 11903567");
                    ((OplusImmersiveViewManager) this.this$0.immersiveViewManager.get()).setImmersiveShowSuppressed(false);
                    break;
                default:
                    KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, "[" + this.$reason + "] restore immersive view for 11903567");
                    ((OplusImmersiveViewManager) this.this$0.immersiveViewManager.get()).restoreImmersiveAfterUnOcclude();
                    break;
            }
        }
    }

    public static COESysEffect $r8$lambda$zKzzNFYEikw6dTBcDj8uKHwvdtI(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl) {
        COESysEffect cOESysEffect = new COESysEffect((Context) oplusKgdTransitionAnimationControllerImpl.context.get());
        cOESysEffect.load(COE_ASSETS_FILE, false, false);
        return cOESysEffect;
    }

    public OplusKgdTransitionAnimationControllerImpl(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, Lazy lazy12, Lazy lazy13, Handler handler) {
        this.context = lazy;
        this.notificationPanelViewControllerExImp = lazy2;
        this.notificationShadeWindowController = lazy3;
        this.keyguardViewMediator = lazy4;
        this.keyguardViewController = lazy5;
        this.keyguardStateController = lazy6;
        this.activityTransitionAnimator = lazy7;
        this.bottomAreaController = lazy8;
        this.wakefulnessLifecycle = lazy9;
        this.oplusKeyguardDependencyExImpl = lazy10;
        this.oplusKeyguardStateControllerExImpl = lazy11;
        this.immersiveViewManager = lazy12;
        this.qrCodeScannerController = lazy13;
        this.mainHandler = handler;
        OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 = new OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1(3);
        oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.clearShortcutWakePendingFirstSpruceRunnable = oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1;
        this.pendingPreStartLock = new Object();
        this.cacheViewFoldState = -1;
        OplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0 oplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0 = new OplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0(0);
        oplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.coeSysEffect$delegate = LazyKt__LazyJVMKt.lazy(oplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0);
        OplusKgdTransitionAnimationControllerImpl$wakefulnessObserver$1 oplusKgdTransitionAnimationControllerImpl$wakefulnessObserver$1 = new OplusKgdTransitionAnimationControllerImpl$wakefulnessObserver$1();
        oplusKgdTransitionAnimationControllerImpl$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = oplusKgdTransitionAnimationControllerImpl$wakefulnessObserver$1;
        this.clearMode$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda1());
        ((WakefulnessLifecycle) lazy9.get()).addObserver(oplusKgdTransitionAnimationControllerImpl$wakefulnessObserver$1);
        ((OplusKeyguardDependencyExImpl) lazy10.get()).getConfigurationController().addCallback(this);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) lazy6.get();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
        OplusKgdTransitionAnimationControllerImpl$immersiveSuppressWatchdog$1 oplusKgdTransitionAnimationControllerImpl$immersiveSuppressWatchdog$1 = new OplusKgdTransitionAnimationControllerImpl$immersiveSuppressWatchdog$1();
        oplusKgdTransitionAnimationControllerImpl$immersiveSuppressWatchdog$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.immersiveSuppressWatchdog = oplusKgdTransitionAnimationControllerImpl$immersiveSuppressWatchdog$1;
    }

    public static final boolean access$canRestoreImmersiveFromShadeFocus(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl) {
        NotificationShadeWindowState currentShadeWindowState = ((NotificationShadeWindowController) oplusKgdTransitionAnimationControllerImpl.notificationShadeWindowController.get()).getCurrentShadeWindowState();
        if (currentShadeWindowState == null || currentShadeWindowState.qsExpanded || currentShadeWindowState.qsPanelVisible) {
            return false;
        }
        int i = currentShadeWindowState.statusBarState;
        return i == 1 || (i == 0 && !currentShadeWindowState.shadeOrQsExpanded);
    }

    public static final boolean access$isMaterialBlurEnabled(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl) {
        KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) oplusKgdTransitionAnimationControllerImpl.bottomAreaController.get()).getKeyguardAffordanceHelper();
        if (keyguardAffordanceHelper != null) {
            return keyguardAffordanceHelper.isMaterialBlurEnabled;
        }
        return false;
    }

    public static final boolean access$isShadeWindowFocused(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl) {
        Object objM10817constructorimpl;
        try {
            ViewRootImpl viewRootImpl = ((KeyguardViewController) oplusKgdTransitionAnimationControllerImpl.keyguardViewController.get()).getViewRootImpl();
            objM10817constructorimpl = Result.m10817constructorimpl(viewRootImpl != null ? viewRootImpl.getView() : null);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        View view = (View) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
        return view != null && view.hasWindowFocus();
    }

    public static final void access$restoreImmersiveIfExitNotComing(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl) {
        Handler handler = oplusKgdTransitionAnimationControllerImpl.mainHandler;
        OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 = new OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1(0);
        oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1.this$0 = oplusKgdTransitionAnimationControllerImpl;
        VarHandle.storeStoreFence();
        handler.post(oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1);
    }

    public static final boolean access$shouldHideImmersiveOnQuickLaunch(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl) {
        int wakefulness = ((WakefulnessLifecycle) oplusKgdTransitionAnimationControllerImpl.wakefulnessLifecycle.get()).getWakefulness();
        if (wakefulness == 0 || wakefulness == 3) {
            return false;
        }
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) oplusKgdTransitionAnimationControllerImpl.keyguardStateController.get();
        return !keyguardStateControllerImpl.mShowing || keyguardStateControllerImpl.mOccluded || keyguardStateControllerImpl.mKeyguardGoingAway;
    }

    public static final void access$startImmersiveSuppressWatchdog(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl) {
        oplusKgdTransitionAnimationControllerImpl.immersiveShadeFocusLost = false;
        oplusKgdTransitionAnimationControllerImpl.immersiveSuppressWatchdogHitCount = 0;
        oplusKgdTransitionAnimationControllerImpl.mainHandler.removeCallbacks(oplusKgdTransitionAnimationControllerImpl.immersiveSuppressWatchdog);
        oplusKgdTransitionAnimationControllerImpl.mainHandler.postDelayed(oplusKgdTransitionAnimationControllerImpl.immersiveSuppressWatchdog, 250L);
    }

    public static boolean enableSeamlessAnim(AnimatedSurface[] animatedSurfaceArr) {
        return animatedSurfaceArr != null && animatedSurfaceArr.length != 0 && shouldAppUseOplusAnim((AnimatedSurface) ArraysKt___ArraysKt.first(animatedSurfaceArr)) && ScrimUtil.getAnimLevel(KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL_IS_VALID()) <= 2;
    }

    public static boolean firstOf(String str, AnimatedSurface[] animatedSurfaceArr) {
        AnimatedSurface animatedSurface;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        if (animatedSurfaceArr == null || (animatedSurface = (AnimatedSurface) ArraysKt___ArraysKt.firstOrNull(animatedSurfaceArr)) == null || (runningTaskInfo = animatedSurface.taskInfo) == null) {
            return false;
        }
        ComponentName componentName = runningTaskInfo.baseActivity;
        if (Intrinsics.areEqual(componentName != null ? componentName.getPackageName() : null, str)) {
            return true;
        }
        ComponentName componentName2 = runningTaskInfo.realActivity;
        return Intrinsics.areEqual(componentName2 != null ? componentName2.getPackageName() : null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PorterDuffXfermode getClearMode() {
        return (PorterDuffXfermode) this.clearMode$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final COESysEffect getCoeSysEffect() {
        return (COESysEffect) this.coeSysEffect$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PointF getStartVelocity() {
        Pair<Float, Float> iconAnimationVelocity;
        KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
        if (keyguardAffordanceHelper == null || (iconAnimationVelocity = keyguardAffordanceHelper.getIconAnimationVelocity()) == null) {
            return null;
        }
        if (iconAnimationVelocity.getFirst().floatValue() == 0.0f && iconAnimationVelocity.getSecond().floatValue() == 0.0f) {
            return null;
        }
        KgdLogUtil.i(TAG, "origin velocity:" + iconAnimationVelocity);
        return new PointF(iconAnimationVelocity.getFirst().floatValue(), iconAnimationVelocity.getSecond().floatValue());
    }

    public static final boolean isQuickAffordanceOccludeUnoccludeAnimTag(String str) {
        return Companion.isQuickAffordanceOccludeUnoccludeAnimTag(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSpruceOccludeAnim(boolean z) {
        if (z) {
            this.mainHandler.removeCallbacks(this.clearShortcutWakePendingFirstSpruceRunnable);
        } else if (this.spruceOccludeAnim) {
            this.mainHandler.removeCallbacks(this.clearShortcutWakePendingFirstSpruceRunnable);
            this.shortcutWakePendingFirstSpruce = false;
        }
        this.spruceOccludeAnim = z;
    }

    public static boolean shouldAppUseOplusAnim(AnimatedSurface animatedSurface) {
        ComponentName componentName;
        ActivityManager.RunningTaskInfo runningTaskInfo = animatedSurface.taskInfo;
        if (GOOGLE_ASSISTANT_PKG_NAME.equals((runningTaskInfo == null || (componentName = runningTaskInfo.baseActivity) == null) ? null : componentName.getPackageName())) {
            return false;
        }
        AffordanceUtils.INSTANCE.getClass();
        return !AffordanceUtils.isNeedMultiAppChooser;
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController
    public void attachPreStartAppLayerBelowRtWindowIfNeeded(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        OplusQuickLaunchRTAnimator rtAnimator;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            KgdLogUtil.i(TAG, "appLeash invalid");
            transaction.apply();
            return;
        }
        KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
        if (keyguardAffordanceHelper != null && (rtAnimator = keyguardAffordanceHelper.getRtAnimator()) != null) {
            rtAnimator.attachAppLayerBelowRtWindowTarget(surfaceControl, transaction);
        } else {
            KgdLogUtil.i(TAG, "rt anim invalid");
            transaction.apply();
        }
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController
    public void cachePendingOccludeLaunchComponent(ComponentName componentName) {
        ComponentName componentName2;
        this.pendingOccludeLaunchComponent = componentName;
        Intent intent = ((QRCodeScannerController) this.qrCodeScannerController.get()).getIntent();
        ComponentName component = intent != null ? intent.getComponent() : null;
        if (component == null || (componentName2 = this.pendingOccludeLaunchComponent) == null) {
            return;
        }
        if (componentName2.equals(component) || Intrinsics.areEqual(componentName2.getPackageName(), component.getPackageName())) {
            this.pendingRemoteAppOpenAnim = true;
            KgdLogUtil.i(TAG, "pendingRemoteAppOpenAnim=true from QR launch pending");
        }
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController
    public void cancelCurrentRunningTransitionAnimation(String str) {
        if (Intrinsics.areEqual(str, "goingToSleep") && isRemoteAppOpenAnimRunning()) {
            KgdLogUtil.i(TAG, "skip cancel RemoteAppOpen anim during goingToSleep");
            return;
        }
        KgdLogUtil.i(TAG, "cancelCurrentRunningTransitionAnimation r=" + str + " transition=" + this.currentRunningTransition);
        OplusKgdTransitionAnimationControllerWrapper oplusKgdTransitionAnimationControllerWrapper = this.currentRunningTransition;
        if (oplusKgdTransitionAnimationControllerWrapper != null) {
            oplusKgdTransitionAnimationControllerWrapper.endAnimation();
        }
        setSpruceOccludeAnim(false);
    }

    public final SurfaceTransition changeUnlockTransitionRunnerIfNeed(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, AnimatedSurface[] animatedSurfaceArr) {
        if (iRemoteAnimationFinishedCallback instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
            OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = (OplusRemoteAnimationFinishedCallbackWrapper) iRemoteAnimationFinishedCallback;
            int animType = oplusRemoteAnimationFinishedCallbackWrapper.getAnimType();
            int[] animStartPosition = oplusRemoteAnimationFinishedCallbackWrapper.getAnimStartPosition();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKgdTransitionAnimationControllerImpl-->".concat("change unlock runner: animType=" + animType + " startPosition=" + (animStartPosition != null ? Arrays.toString(animStartPosition) : null)));
            }
            if (animType == 1) {
                Rect openStartRect = OplusGetOpenStartRectUtilKt.getOpenStartRect((Context) this.context.get(), animStartPosition, (KeyguardStateControllerImpl) this.keyguardStateController.get(), (KeyguardViewController) this.keyguardViewController.get());
                UnlockTransitionAnimationController unlockTransitionAnimationController = new UnlockTransitionAnimationController(this);
                UnlockTransitionAnimationRunner unlockTransitionAnimationRunner = new UnlockTransitionAnimationRunner(null);
                unlockTransitionAnimationRunner.setController(new OplusSpruceOpenAnimationController(unlockTransitionAnimationRunner, unlockTransitionAnimationController, null, openStartRect));
                KgdLogUtil.i(TAG, "change unlock runner: by spruce");
                return SurfaceTransition.from((IRemoteAnimationRunner) unlockTransitionAnimationRunner);
            }
            if (enableSeamlessAnim(animatedSurfaceArr)) {
                KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
                this.cacheAnimView = keyguardAffordanceHelper != null ? keyguardAffordanceHelper.getLaunchAnimView() : null;
                KgdLogUtil.i(TAG, "getOplusOccludeTransitionControllerWrapper animView: " + this.cacheAnimView);
                if (this.cacheAnimView != null) {
                    UnlockTransitionAnimationController unlockTransitionAnimationController2 = new UnlockTransitionAnimationController(this);
                    UnlockTransitionAnimationRunner unlockTransitionAnimationRunner2 = new UnlockTransitionAnimationRunner(null);
                    unlockTransitionAnimationRunner2.setController(getOplusRemoteAppOpenAnimationController(unlockTransitionAnimationRunner2, unlockTransitionAnimationController2, null, true));
                    KgdLogUtil.i(TAG, "change unlock runner");
                    return SurfaceTransition.from((IRemoteAnimationRunner) unlockTransitionAnimationRunner2);
                }
            } else if (enableOccludedLightAnimForUnlock(animatedSurfaceArr)) {
                UnlockTransitionAnimationController unlockTransitionAnimationController3 = new UnlockTransitionAnimationController(this);
                UnlockTransitionAnimationRunner unlockTransitionAnimationRunner3 = new UnlockTransitionAnimationRunner(null);
                unlockTransitionAnimationRunner3.setController(new OplusOccludeLightKgdAnimationController(unlockTransitionAnimationRunner3, unlockTransitionAnimationController3, null));
                KgdLogUtil.i(TAG, "change unlock runner: light");
                KeyguardAffordanceHelper keyguardAffordanceHelper2 = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
                if (keyguardAffordanceHelper2 != null) {
                    keyguardAffordanceHelper2.clearLaunchAnimView();
                }
                return SurfaceTransition.from((IRemoteAnimationRunner) unlockTransitionAnimationRunner3);
            }
            KeyguardAffordanceHelper keyguardAffordanceHelper3 = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
            if (keyguardAffordanceHelper3 != null) {
                keyguardAffordanceHelper3.clearLaunchAnimView();
            }
        }
        return null;
    }

    public final void clearCacheAnimParam(boolean z) {
        View view = this.cacheAnimView;
        int i = 0;
        if (z) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            RunnableC20581 runnableC20581 = new RunnableC20581(i);
            runnableC20581.this$0 = this;
            runnableC20581.$animView = view;
            VarHandle.storeStoreFence();
            companion.postOnMainThreadImmediately(runnableC20581);
        } else {
            resetViewState(view);
        }
        this.cacheAnimView = null;
        this.cacheOccludeAppName = null;
        this.pendingOccludeLaunchComponent = null;
        this.pendingRemoteAppOpenAnim = false;
        if (this.immersiveHiddenByQuickLaunch) {
            if (isQuickLaunchSleeping()) {
                releaseImmersiveSuppressWithoutRelight("clearCacheSleep");
            } else {
                restoreImmersiveAfterQuickLaunch("clearCache");
            }
        }
        this.remoteAppExitRunning = false;
    }

    public final ActivityTransitionAnimator.Controller convertButtonSwipeAnimFromView(View view) {
        UnlockTransitionAnimationController unlockTransitionAnimationController = new UnlockTransitionAnimationController(this);
        UnlockTransitionAnimationRunner unlockTransitionAnimationRunner = new UnlockTransitionAnimationRunner(null);
        OplusRemoteAppOpenAnimationController oplusRemoteAppOpenAnimationController = getOplusRemoteAppOpenAnimationController(unlockTransitionAnimationRunner, unlockTransitionAnimationController, null, false);
        unlockTransitionAnimationRunner.setController(oplusRemoteAppOpenAnimationController);
        return oplusRemoteAppOpenAnimationController;
    }

    public final boolean enableOccludedLightAnimForUnlock(AnimatedSurface[] animatedSurfaceArr) {
        ComponentName componentName;
        if (animatedSurfaceArr == null || animatedSurfaceArr.length == 0 || !shouldAppUseOplusAnim((AnimatedSurface) ArraysKt___ArraysKt.first(animatedSurfaceArr))) {
            return false;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = ((AnimatedSurface) ArraysKt___ArraysKt.first(animatedSurfaceArr)).taskInfo;
        if ("com.oplus.camera".equals((runningTaskInfo == null || (componentName = runningTaskInfo.baseActivity) == null) ? null : componentName.getPackageName()) || ScrimUtil.getAnimLevel(KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL_IS_VALID()) <= 2) {
            return false;
        }
        KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
        return (keyguardAffordanceHelper != null ? keyguardAffordanceHelper.getLaunchAnimView() : null) != null;
    }

    public final Rect generateTargetRectByPoint(int i, int i2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKgdTransitionAnimationControllerImpl-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("generateTargetRectByPoint: (", i, i2, ", ", ")")));
        }
        if (i >= 0 && i2 >= 0) {
            return new Rect(i, i2, i, i2);
        }
        ViewRootImpl viewRootImpl = ((KeyguardViewController) this.keyguardViewController.get()).getViewRootImpl();
        int width = viewRootImpl.getWidth() / 2;
        int height = viewRootImpl.getHeight() / 2;
        return new Rect(width, height, width, height);
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController
    public ActivityTransitionAnimator.Controller getOplusOccludeTransitionControllerWrapper(IRemoteAnimationRunner iRemoteAnimationRunner, Context context, ActivityTransitionAnimator.Controller controller, int i, AnimatedSurface[] animatedSurfaceArr, AnimatedSurface[] animatedSurfaceArr2, AnimatedSurface[] animatedSurfaceArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        AnimatedSurface animatedSurface;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        Rect rectGenerateTargetRectByPoint;
        OplusOccludeTransitionAnimationAdapter oplusOccludeTransitionAnimationAdapter = new OplusOccludeTransitionAnimationAdapter(this, context);
        int i2 = 1;
        String packageName = null;
        if (iRemoteAnimationFinishedCallback instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
            OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = (OplusRemoteAnimationFinishedCallbackWrapper) iRemoteAnimationFinishedCallback;
            int animType = oplusRemoteAnimationFinishedCallbackWrapper.getAnimType();
            int[] animStartPosition = oplusRemoteAnimationFinishedCallbackWrapper.getAnimStartPosition();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKgdTransitionAnimationControllerImpl-->".concat("animType=" + animType + " startPosition=" + (animStartPosition != null ? Arrays.toString(animStartPosition) : null)));
            }
            if (animType == 1) {
                Rect openStartRect = OplusGetOpenStartRectUtilKt.getOpenStartRect((Context) this.context.get(), animStartPosition, (KeyguardStateControllerImpl) this.keyguardStateController.get(), (KeyguardViewController) this.keyguardViewController.get());
                KgdLogUtil.i(TAG, "createOccludeAnimationController: for spruce");
                return new OplusSpruceOpenAnimationController(iRemoteAnimationRunner, controller, oplusOccludeTransitionAnimationAdapter, openStartRect);
            }
        }
        boolean zIsKeyguardSliderLayoutInMainPager = ((NotificationPanelViewControllerExImp) this.notificationPanelViewControllerExImp.get()).isKeyguardSliderLayoutInMainPager();
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("createOccludeAnimationController isInSwipeLeft=", TAG, !zIsKeyguardSliderLayoutInMainPager);
        if (!zIsKeyguardSliderLayoutInMainPager) {
            return new OplusKgdPictorialAnimationController(this, iRemoteAnimationRunner, controller, oplusOccludeTransitionAnimationAdapter);
        }
        if (firstOf(QuickPaintUtil.getQuickPaintPackageName(), animatedSurfaceArr)) {
            OplusDoubleClickSleepEx oplusDoubleClickSleep = ((OplusKeyguardDependencyExImpl) this.oplusKeyguardDependencyExImpl.get()).getOplusDoubleClickSleep();
            if (oplusDoubleClickSleep instanceof OplusDoubleClickSleep) {
                OplusDoubleClickSleep oplusDoubleClickSleep2 = (OplusDoubleClickSleep) oplusDoubleClickSleep;
                rectGenerateTargetRectByPoint = generateTargetRectByPoint(oplusDoubleClickSleep2.getLastSingleTapX(), oplusDoubleClickSleep2.getLastSingleTapY());
            } else {
                rectGenerateTargetRectByPoint = generateTargetRectByPoint(-1, -1);
            }
            return new OplusRemoteAppOpenAnimationController(this, iRemoteAnimationRunner, controller, oplusOccludeTransitionAnimationAdapter, rectGenerateTargetRectByPoint, false, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }
        if (enableSeamlessAnim(animatedSurfaceArr)) {
            View view = this.cacheAnimView;
            KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
            this.cacheAnimView = keyguardAffordanceHelper != null ? keyguardAffordanceHelper.getLaunchAnimView() : null;
            if (view != null && !view.equals(this.cacheAnimView)) {
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                RunnableC20581 runnableC20581 = new RunnableC20581(i2);
                runnableC20581.this$0 = this;
                runnableC20581.$animView = view;
                VarHandle.storeStoreFence();
                companion.postOnMainThreadImmediately(runnableC20581);
            }
            KgdLogUtil.i(TAG, "getOplusOccludeTransitionControllerWrapper cacheAnimView: " + this.cacheAnimView);
            if (this.cacheAnimView != null) {
                if (animatedSurfaceArr != null && (animatedSurface = (AnimatedSurface) ArraysKt___ArraysKt.first(animatedSurfaceArr)) != null && (runningTaskInfo = animatedSurface.taskInfo) != null && (componentName = runningTaskInfo.baseActivity) != null) {
                    packageName = componentName.getPackageName();
                }
                this.cacheOccludeAppName = packageName;
                this.cacheViewOrientation = this.orientation;
                this.cacheViewFoldState = DeviceStateController.getInstance().getState();
                return getOplusRemoteAppOpenAnimationController(iRemoteAnimationRunner, controller, oplusOccludeTransitionAnimationAdapter, false);
            }
        } else if (enableOccludedLightAnimForUnlock(animatedSurfaceArr)) {
            KeyguardAffordanceHelper keyguardAffordanceHelper2 = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
            if (keyguardAffordanceHelper2 != null) {
                keyguardAffordanceHelper2.clearLaunchAnimView();
            }
            return new OplusOccludeLightKgdAnimationController(iRemoteAnimationRunner, controller, oplusOccludeTransitionAnimationAdapter);
        }
        KeyguardAffordanceHelper keyguardAffordanceHelper3 = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
        if (keyguardAffordanceHelper3 != null) {
            keyguardAffordanceHelper3.clearLaunchAnimView();
        }
        return new OplusOccludeNormalKgdAnimationController(iRemoteAnimationRunner, controller, oplusOccludeTransitionAnimationAdapter, ANIM_TAG_NORMAL);
    }

    public final OplusRemoteAppOpenAnimationController getOplusRemoteAppOpenAnimationController(IRemoteAnimationRunner iRemoteAnimationRunner, ActivityTransitionAnimator.Controller controller, OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter, boolean z) {
        KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
        if (keyguardAffordanceHelper != null) {
            keyguardAffordanceHelper.clearLaunchAnimView();
        }
        if (!z) {
            this.pendingRemoteAppOpenAnim = true;
            hideImmersiveForQuickLaunch("remoteAppOpenCreate");
        }
        return new OplusRemoteAppOpenAnimationController(this, iRemoteAnimationRunner, controller, oplusTransitionAnimationAdapter, null, z, 56);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0117  */
    @Override // com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.systemui.animation.ActivityTransitionAnimator.Controller getOplusUnOccludeTransitionController(android.content.Context r11, com.android.wm.shell.shared.compat.AnimatedSurface[] r12, android.view.IRemoteAnimationRunner r13) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.getOplusUnOccludeTransitionController(android.content.Context, com.android.wm.shell.shared.compat.AnimatedSurface[], android.view.IRemoteAnimationRunner):com.android.systemui.animation.ActivityTransitionAnimator$Controller");
    }

    public final boolean getShortcutWakePendingFirstSpruce() {
        return this.shortcutWakePendingFirstSpruce;
    }

    public final void hideImmersiveForQuickLaunch(String str) {
        if (isQuickLaunchSleeping()) {
            return;
        }
        this.immersiveHiddenByQuickLaunch = true;
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20591 runnableC20591 = new RunnableC20591(0);
        runnableC20591.$reason = str;
        runnableC20591.this$0 = this;
        VarHandle.storeStoreFence();
        companion.postOnMainThreadImmediately(runnableC20591);
    }

    public final boolean isQuickLaunchSleeping() {
        int wakefulness = ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).getWakefulness();
        return wakefulness == 3 || wakefulness == 0;
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController
    public final boolean isRemoteAppOpenAnimRunning() {
        OplusKgdTransitionAnimationControllerWrapper oplusKgdTransitionAnimationControllerWrapper = this.currentRunningTransition;
        return Intrinsics.areEqual(oplusKgdTransitionAnimationControllerWrapper != null ? oplusKgdTransitionAnimationControllerWrapper.getAnimTag() : null, ANIM_TAG_REMOTE_APP_OPEN);
    }

    public final boolean isSpruceAnimRunning() {
        OplusKgdTransitionAnimationControllerWrapper oplusKgdTransitionAnimationControllerWrapper = this.currentRunningTransition;
        return Intrinsics.areEqual(oplusKgdTransitionAnimationControllerWrapper != null ? oplusKgdTransitionAnimationControllerWrapper.getAnimTag() : null, ANIM_TAG_SPRUCE_OPEN);
    }

    public final void markShortcutWakePendingFirstSpruce(String str) {
        this.shortcutWakePendingFirstSpruce = true;
        this.mainHandler.removeCallbacks(this.clearShortcutWakePendingFirstSpruceRunnable);
        this.mainHandler.postDelayed(this.clearShortcutWakePendingFirstSpruceRunnable, 2000L);
        KeyguardVFXController$$ExternalSyntheticOutline0.m(new StringBuilder("shortcutWakePendingFirstSpruce=true reason="), str, TAG);
    }

    public final void onOccludeAnimationPlayingChanged(boolean z) {
        if (z) {
            return;
        }
        setSpruceOccludeAnim(false);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onOrientationChanged(int i) {
        this.orientation = i;
    }

    public final void releaseImmersiveSuppressWithoutRelight(String str) {
        if (!this.immersiveHiddenByQuickLaunch) {
            this.remoteAppExitRunning = false;
            return;
        }
        this.immersiveHiddenByQuickLaunch = false;
        this.remoteAppExitRunning = false;
        this.immersiveSuppressWatchdogHitCount = 0;
        this.mainHandler.removeCallbacks(this.immersiveSuppressWatchdog);
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20591 runnableC20591 = new RunnableC20591(1);
        runnableC20591.$reason = str;
        runnableC20591.this$0 = this;
        VarHandle.storeStoreFence();
        companion.postOnMainThreadImmediately(runnableC20591);
    }

    public final void resetViewState(View view) {
        View view2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKgdTransitionAnimationControllerImpl-->".concat("resetViewState animView: " + view));
        }
        if (view != null) {
            if (!(view instanceof OplusLaunchableImageView)) {
                KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
                if (keyguardAffordanceHelper != null) {
                    keyguardAffordanceHelper.setAnimatorState(view, null);
                }
                KeyguardAffordanceHelper keyguardAffordanceHelper2 = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
                if (keyguardAffordanceHelper2 != null) {
                    keyguardAffordanceHelper2.setImageAlpha(view, 1.0f, false);
                }
                KeyguardAffordanceHelper keyguardAffordanceHelper3 = ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).getKeyguardAffordanceHelper();
                if (keyguardAffordanceHelper3 != null) {
                    view2 = view;
                    keyguardAffordanceHelper3.setImageScale(view2, 1.0f, false, 0.0f, 0.0f);
                }
                view2.invalidate();
            }
            OplusLaunchableImageView oplusLaunchableImageView = (OplusLaunchableImageView) view;
            oplusLaunchableImageView.setAnimatorState(null);
            oplusLaunchableImageView.setImageAlpha(1.0f, false);
            oplusLaunchableImageView.setImageScale();
            view2 = view;
            view2.invalidate();
        }
    }

    public final void restoreImmersiveAfterQuickLaunch(String str) {
        if (!this.immersiveHiddenByQuickLaunch) {
            this.remoteAppExitRunning = false;
            return;
        }
        this.immersiveHiddenByQuickLaunch = false;
        this.remoteAppExitRunning = false;
        this.immersiveSuppressWatchdogHitCount = 0;
        this.mainHandler.removeCallbacks(this.immersiveSuppressWatchdog);
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20591 runnableC20591 = new RunnableC20591(2);
        runnableC20591.$reason = str;
        runnableC20591.this$0 = this;
        VarHandle.storeStoreFence();
        companion.postOnMainThreadImmediately(runnableC20591);
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController
    public void savePendingPreStartFinishCallback(IBinder iBinder, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        synchronized (this.pendingPreStartLock) {
            this.pendingPreStartTransition = iBinder;
            this.pendingPreStartFinishCallback = iRemoteTransitionFinishedCallback;
        }
        KgdLogUtil.i(TAG, "savePendingPreStartFinishCallback transition=" + iBinder + " callback=" + iRemoteTransitionFinishedCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    @Override // com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldDeferHideKeyguardForRemoteAppOpen() {
        /*
            r9 = this;
            dagger.Lazy r0 = r9.keyguardStateController
            java.lang.Object r0 = r0.get()
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r0 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r0
            com.oplusos.systemui.common.feature.FeatureOption r1 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isTablet()
            r2 = 0
            if (r1 == 0) goto Lcb
            boolean r1 = r0.mOccluded
            if (r1 == 0) goto Lcb
            boolean r0 = r0.mSecure
            if (r0 != 0) goto L1e
            goto Lcb
        L1e:
            com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper r0 = r9.currentRunningTransition
            r1 = 0
            if (r0 == 0) goto L28
            java.lang.String r0 = r0.getAnimTag()
            goto L29
        L28:
            r0 = r1
        L29:
            java.lang.String r3 = "RemoteAppOpen"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r4 = 1
            if (r3 != 0) goto L3d
            java.lang.String r3 = "LightOpen"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L3b
            goto L3d
        L3b:
            r0 = r2
            goto L3e
        L3d:
            r0 = r4
        L3e:
            boolean r3 = r9.isRemoteAppOpenAnimRunning()
            if (r3 == 0) goto L46
        L44:
            r3 = r4
            goto L66
        L46:
            dagger.Lazy r3 = r9.bottomAreaController
            java.lang.Object r3 = r3.get()
            com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController r3 = (com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController) r3
            com.oplus.systemui.keyguard.KeyguardAffordanceHelper r3 = r3.getKeyguardAffordanceHelper()
            if (r3 == 0) goto L59
            com.oplus.systemui.keyguard.anim.transition.OplusQuickLaunchRTAnimator r3 = r3.getRtAnimator()
            goto L5a
        L59:
            r3 = r1
        L5a:
            if (r3 == 0) goto L65
            boolean r5 = r3.isLaunching
            if (r5 == 0) goto L65
            boolean r3 = r3.rtWindowAnimStarted
            if (r3 == 0) goto L65
            goto L44
        L65:
            r3 = r2
        L66:
            boolean r5 = r9.pendingRemoteAppOpenAnim
            if (r0 != 0) goto L6f
            if (r3 != 0) goto L6f
            if (r5 != 0) goto L6f
            goto Lcb
        L6f:
            dagger.Lazy r6 = r9.qrCodeScannerController
            java.lang.Object r6 = r6.get()
            com.android.systemui.qrcodescanner.controller.QRCodeScannerController r6 = (com.android.systemui.qrcodescanner.controller.QRCodeScannerController) r6
            android.content.Intent r6 = r6.getIntent()
            if (r6 == 0) goto L81
            android.content.ComponentName r1 = r6.getComponent()
        L81:
            if (r1 != 0) goto L84
            goto L9e
        L84:
            android.content.ComponentName r6 = r9.pendingOccludeLaunchComponent
            if (r6 != 0) goto L89
            goto L9e
        L89:
            boolean r7 = r6.equals(r1)
            if (r7 != 0) goto L9d
            java.lang.String r6 = r6.getPackageName()
            java.lang.String r7 = r1.getPackageName()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L9e
        L9d:
            r2 = r4
        L9e:
            if (r2 == 0) goto Lcb
            android.content.ComponentName r4 = r9.pendingOccludeLaunchComponent
            java.lang.String r9 = r9.cacheOccludeAppName
            java.lang.String r6 = " running="
            java.lang.String r7 = " pendingPreStart="
            java.lang.String r8 = "shouldDeferHideKeyguardForRemoteAppOpen matched="
            java.lang.StringBuilder r0 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r8, r6, r7, r2, r0)
            java.lang.String r6 = " pendingController="
            java.lang.String r7 = " pendingOccludeLaunchComponent="
            com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r6, r7, r0, r3, r5)
            r0.append(r4)
            java.lang.String r3 = " configuredQr="
            r0.append(r3)
            r0.append(r1)
            java.lang.String r1 = " cacheOccludeAppName="
            r0.append(r1)
            java.lang.String r1 = "OplusKgdTransitionAnimationControllerImpl"
            com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0.m(r0, r9, r1)
        Lcb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.shouldDeferHideKeyguardForRemoteAppOpen():boolean");
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController
    public IRemoteAnimationFinishedCallback wrapRemoteFinishedCallback(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        return new OplusRemoteAnimationFinishedCallbackWrapperImpl(iRemoteAnimationFinishedCallback, (Context) this.context.get());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @SuppressLint({"VisibleForTests"})
    /* loaded from: classes8.dex */
    public final class UnlockTransitionAnimationRunner extends IRemoteAnimationRunner.Stub {
        private ActivityTransitionAnimator.Controller controller;
        private ActivityTransitionAnimator.Runner runner;

        public /* synthetic */ UnlockTransitionAnimationRunner(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl, ActivityTransitionAnimator.Controller controller, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : controller);
        }

        public final ActivityTransitionAnimator.Controller getController() {
            return this.controller;
        }

        public void onAnimationCancelled() {
            ActivityTransitionAnimator.Runner runner = this.runner;
            if (runner != null) {
                runner.onAnimationCancelled();
            }
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (this.controller == null) {
                KgdLogUtil.e(OplusKgdTransitionAnimationControllerImpl.TAG, "UnlockTransitionAnimationRunner onAnimationStart: controller is null");
                return;
            }
            ActivityTransitionAnimator activityTransitionAnimator = (ActivityTransitionAnimator) OplusKgdTransitionAnimationControllerImpl.this.activityTransitionAnimator.get();
            ActivityTransitionAnimator.Controller controller = this.controller;
            controller.getClass();
            ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
            ActivityTransitionAnimator.Runner runnerCreateEphemeralRunner = activityTransitionAnimator.createEphemeralRunner(controller, false);
            this.runner = runnerCreateEphemeralRunner;
            if (runnerCreateEphemeralRunner != null) {
                runnerCreateEphemeralRunner.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
            }
        }

        public final void setController(ActivityTransitionAnimator.Controller controller) {
            this.controller = controller;
        }

        public UnlockTransitionAnimationRunner(ActivityTransitionAnimator.Controller controller) {
            this.controller = controller;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class OplusRemoteAppOpenAnimationController extends OplusKgdTransitionAnimationControllerWrapper {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final float alphaStiffness;
        public final float extendRatio;
        public final boolean isUnlock;
        private final OplusQuickLaunchRTAnimator rtAnimator;
        public final float scaleDampingRatio;
        public final float scaleStiffness;
        public final float simpleDampingRatio;
        private final Rect startRect;
        private final Float startRectCorner;
        private final Float startScale;
        public final float xDampingRatio;
        public final float xStiffness;
        public final float yDampingRatio;
        public final float yStiffness;

        public OplusRemoteAppOpenAnimationController(IRemoteAnimationRunner iRemoteAnimationRunner, ActivityTransitionAnimator.Controller controller, OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter, Rect rect, Float f, Float f2, boolean z) {
            super(iRemoteAnimationRunner, controller, oplusTransitionAnimationAdapter, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_REMOTE_APP_OPEN);
            this.startRect = rect;
            this.startRectCorner = f;
            this.startScale = f2;
            this.isUnlock = z;
            this.rtAnimator = new OplusQuickLaunchRTAnimator(true, getTransitionContainer(), OplusKgdTransitionAnimationControllerImpl.access$isMaterialBlurEnabled(OplusKgdTransitionAnimationControllerImpl.this), ((OplusKeyguardBottomAreaController) OplusKgdTransitionAnimationControllerImpl.this.bottomAreaController.get()).getKeyguardAffordanceHelper());
            this.xStiffness = 400.0f;
            this.xDampingRatio = 1.12f;
            this.yStiffness = 400.0f;
            this.yDampingRatio = 1.12f;
            this.scaleStiffness = 400.0f;
            this.scaleDampingRatio = 1.12f;
            this.simpleDampingRatio = 1.0f;
            this.alphaStiffness = 1754.0f;
            this.extendRatio = 2.0f;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public TransitionAnimator.State createAnimatorState() {
            float f = ((KeyguardViewMediator) OplusKgdTransitionAnimationControllerImpl.this.keyguardViewMediator.get()).mWindowCornerRadius;
            int width = getTransitionContainer().getWidth();
            int height = getTransitionContainer().getHeight();
            float f2 = width != 0 ? (width * 1.0f) / height : 1.0f;
            Float f3 = this.startRectCorner;
            float fFloatValue = f3 != null ? f3.floatValue() : f2 * f;
            Rect rect = this.startRect;
            TransitionAnimator.State state = rect != null ? new TransitionAnimator.State(rect.top, rect.bottom, rect.left, rect.right, fFloatValue, fFloatValue, 0.0f, 64) : new TransitionAnimator.State(0, height, 0, width, f, f, 0.0f, 64);
            int top = state.getTop();
            int bottom = state.getBottom();
            int left = state.getLeft();
            int right = state.getRight();
            float topCornerRadius = state.getTopCornerRadius();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("createAnimatorState top=", top, bottom, " bottom=", " l=");
            RectList$$ExternalSyntheticOutline0.m(left, right, " r=", " c=", sbM);
            sbM.append(topCornerRadius);
            KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, sbM.toString());
            return state;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.SpringParams getCustomSpringParams() {
            float f = this.yStiffness;
            float f2 = this.scaleStiffness;
            float f3 = this.xStiffness;
            float f4 = this.extendRatio;
            return new TransitionAnimator.SpringParams(f3, f4, f, f4, f2, f4);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getForceDrawHole() {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public PointF getStartVelocity() {
            return OplusKgdTransitionAnimationControllerImpl.this.getStartVelocity();
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isBelowAnimatingWindow() {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isDelayFinishCallbackCall() {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isReparentLayer() {
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            OplusQuickLaunchRTAnimator oplusQuickLaunchRTAnimator = this.rtAnimator;
            if (oplusQuickLaunchRTAnimator != null) {
                f = oplusQuickLaunchRTAnimator.getRtProgress();
            }
            if (f < 0.92f) {
                gradientDrawable.setAlpha(0);
                return true;
            }
            gradientDrawable.setBounds(0, 0, view.getWidth(), view.getHeight());
            gradientDrawable.setColor(-1);
            gradientDrawable.setAlpha(255);
            gradientDrawable.setXfermode(OplusKgdTransitionAnimationControllerImpl.this.getClearMode());
            return true;
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationCancelled(Boolean bool) {
            super.onTransitionAnimationCancelled(bool);
            this.rtAnimator.stopRtWindowAnimation(true);
            if (this.isUnlock) {
                return;
            }
            Companion companion = OplusKgdTransitionAnimationControllerImpl.Companion;
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            oplusKgdTransitionAnimationControllerImpl.hideImmersiveForQuickLaunch("remoteAppOpenCancelled");
            OplusKgdTransitionAnimationControllerImpl.access$restoreImmersiveIfExitNotComing(oplusKgdTransitionAnimationControllerImpl);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            super.onTransitionAnimationEnd(z);
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            View view = oplusKgdTransitionAnimationControllerImpl.cacheAnimView;
            if (view != null) {
                if (view instanceof OplusLaunchableImageView) {
                    OplusLaunchableImageView oplusLaunchableImageView = (OplusLaunchableImageView) view;
                    oplusLaunchableImageView.setAnimatorState(null);
                    oplusLaunchableImageView.setImageAlpha(1.0f, false);
                    oplusLaunchableImageView.setImageScale();
                } else {
                    KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) oplusKgdTransitionAnimationControllerImpl.bottomAreaController.get()).getKeyguardAffordanceHelper();
                    if (keyguardAffordanceHelper != null) {
                        keyguardAffordanceHelper.setAnimatorState(view, null);
                    }
                    KeyguardAffordanceHelper keyguardAffordanceHelper2 = ((OplusKeyguardBottomAreaController) oplusKgdTransitionAnimationControllerImpl.bottomAreaController.get()).getKeyguardAffordanceHelper();
                    if (keyguardAffordanceHelper2 != null) {
                        keyguardAffordanceHelper2.setImageAlpha(view, 1.0f, false);
                    }
                    KeyguardAffordanceHelper keyguardAffordanceHelper3 = ((OplusKeyguardBottomAreaController) oplusKgdTransitionAnimationControllerImpl.bottomAreaController.get()).getKeyguardAffordanceHelper();
                    if (keyguardAffordanceHelper3 != null) {
                        keyguardAffordanceHelper3.setImageScale(view, 1.0f, false, 0.0f, 0.0f);
                    }
                }
                view.invalidate();
            }
            if (this.isUnlock) {
                oplusKgdTransitionAnimationControllerImpl.cacheAnimView = null;
            }
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            OplusQuickLaunchRTAnimator oplusQuickLaunchRTAnimator = this.rtAnimator;
            if (oplusQuickLaunchRTAnimator != null) {
                f2 = oplusQuickLaunchRTAnimator.getRtProgress();
            }
            super.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl.OplusKgdTransitionAnimationControllerWrapper, com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
            float fFloatValue;
            SurfaceControl quickAffordanceMirrorSurfaceControl;
            super.onTransitionAnimationStartWithWindow(z, animatedSurface);
            boolean z2 = this.isUnlock;
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            if (!z2) {
                Companion companion = OplusKgdTransitionAnimationControllerImpl.Companion;
                oplusKgdTransitionAnimationControllerImpl.hideImmersiveForQuickLaunch("remoteAppOpenStart");
            }
            SurfaceControl surfaceControl = getTransitionContainer().getViewRootImpl().getSurfaceControl();
            KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) oplusKgdTransitionAnimationControllerImpl.bottomAreaController.get()).getKeyguardAffordanceHelper();
            if (keyguardAffordanceHelper != null && (quickAffordanceMirrorSurfaceControl = keyguardAffordanceHelper.getQuickAffordanceMirrorSurfaceControl()) != null) {
                if (!quickAffordanceMirrorSurfaceControl.isValid()) {
                    quickAffordanceMirrorSurfaceControl = null;
                }
                if (quickAffordanceMirrorSurfaceControl != null) {
                    OplusMultiLayerBlurManager.INSTANCE.bindQuickAffordanceLayer(quickAffordanceMirrorSurfaceControl);
                }
            }
            OplusMultiLayerBlurManager oplusMultiLayerBlurManager = OplusMultiLayerBlurManager.INSTANCE;
            SurfaceControl surfaceControl2 = animatedSurface.leash;
            surfaceControl.getClass();
            oplusMultiLayerBlurManager.attachOccludedAppLayer(surfaceControl2, surfaceControl);
            KeyguardAffordanceHelper keyguardAffordanceHelper2 = ((OplusKeyguardBottomAreaController) oplusKgdTransitionAnimationControllerImpl.bottomAreaController.get()).getKeyguardAffordanceHelper();
            TransitionAnimator.State stateForInherit = keyguardAffordanceHelper2 != null ? keyguardAffordanceHelper2.getStateForInherit() : null;
            Rect rect = this.startRect;
            if (rect == null) {
                if (stateForInherit != null) {
                    oplusKgdTransitionAnimationControllerImpl.getClass();
                    rect = new Rect(stateForInherit.getLeft(), stateForInherit.getTop(), stateForInherit.getRight(), stateForInherit.getBottom());
                } else {
                    rect = null;
                }
                if (rect == null) {
                    rect = new Rect();
                }
            }
            float fWidth = rect.width() / 2.0f;
            Float f = this.startScale;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                Float fValueOf = stateForInherit != null ? Float.valueOf(stateForInherit.getIconScale()) : null;
                fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
            }
            float f2 = fFloatValue;
            PointF startVelocity = oplusKgdTransitionAnimationControllerImpl.getStartVelocity();
            OplusQuickLaunchRTAnimator oplusQuickLaunchRTAnimator = this.rtAnimator;
            ViewGroup transitionContainer = getTransitionContainer();
            Rect rect2 = rect;
            Rect rect3 = animatedSurface.screenSpaceBounds;
            float windowCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius((Context) oplusKgdTransitionAnimationControllerImpl.context.get());
            OplusQuickLaunchRTAnimator.RTSpingParams rTSpingParams = new OplusQuickLaunchRTAnimator.RTSpingParams(this.xStiffness, this.xDampingRatio, startVelocity != null ? Float.valueOf(startVelocity.x) : null, this.yStiffness, this.yDampingRatio, startVelocity != null ? Float.valueOf(startVelocity.y) : null, this.scaleStiffness, this.scaleDampingRatio, 0.0f, this.alphaStiffness, this.simpleDampingRatio, 0L);
            OplusKgdTransitionAnimationControllerImpl$OplusRemoteAppOpenAnimationController$$ExternalSyntheticLambda0 oplusKgdTransitionAnimationControllerImpl$OplusRemoteAppOpenAnimationController$$ExternalSyntheticLambda0 = new OplusKgdTransitionAnimationControllerImpl$OplusRemoteAppOpenAnimationController$$ExternalSyntheticLambda0();
            oplusKgdTransitionAnimationControllerImpl$OplusRemoteAppOpenAnimationController$$ExternalSyntheticLambda0.f$0 = this;
            oplusKgdTransitionAnimationControllerImpl$OplusRemoteAppOpenAnimationController$$ExternalSyntheticLambda0.f$1 = oplusKgdTransitionAnimationControllerImpl;
            VarHandle.storeStoreFence();
            oplusQuickLaunchRTAnimator.startRtWindowAnimation(animatedSurface, transitionContainer, rect2, fWidth, rect3, windowCornerRadius, f2, 4.71f, rTSpingParams, oplusKgdTransitionAnimationControllerImpl$OplusRemoteAppOpenAnimationController$$ExternalSyntheticLambda0);
            oplusMultiLayerBlurManager.attachOccludedAppLayer(animatedSurface.leash, surfaceControl);
        }

        public /* synthetic */ OplusRemoteAppOpenAnimationController(OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl, IRemoteAnimationRunner iRemoteAnimationRunner, ActivityTransitionAnimator.Controller controller, OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter, Rect rect, boolean z, int i) {
            this(iRemoteAnimationRunner, controller, oplusTransitionAnimationAdapter, (i & 8) != 0 ? null : rect, null, null, (i & 64) != 0 ? false : z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class OplusKgdTransitionAnimationControllerWrapper implements ActivityTransitionAnimator.Controller {
        private final OplusTransitionAnimationAdapter animAdapter;
        private final String animTag;
        public boolean isAboutToOccluded;
        public boolean isAnimationRunning;
        public boolean isCanceledReplaceByEnded;
        public boolean needHideSpecialSurface;
        private final ActivityTransitionAnimator.Controller originController;
        private final IRemoteAnimationRunner remoteRunner;

        public OplusKgdTransitionAnimationControllerWrapper(IRemoteAnimationRunner iRemoteAnimationRunner, ActivityTransitionAnimator.Controller controller, OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter, String str) {
            this.remoteRunner = iRemoteAnimationRunner;
            this.originController = controller;
            this.animAdapter = oplusTransitionAnimationAdapter;
            this.animTag = str;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public TransitionAnimator.State createAnimatorState() {
            return this.originController.createAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
            return this.originController.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
        }

        public final void endAnimation() {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("endAnimation isAnimRunning=", OplusKgdTransitionAnimationControllerImpl.TAG, this.isAnimationRunning);
            if (this.isAnimationRunning) {
                setCanceledReplaceByEnded(true);
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                OplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1 oplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1 = new OplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1(0);
                oplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1.this$0 = this;
                VarHandle.storeStoreFence();
                companion.postOnMainThreadImmediately(oplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1);
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void forceSetShadeSurfaceAlpha(float f) {
            this.originController.forceSetShadeSurfaceAlpha(f);
        }

        public final String getAnimTag() {
            return this.animTag;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public ComponentName getComponent() {
            return this.originController.getComponent();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Interpolators getCouiInterpolators() {
            return this.originController.getCouiInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public float[] getCouiSpringConfig() {
            return this.originController.getCouiSpringConfig();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Interpolators getCustomInterpolators() {
            return this.originController.getCustomInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.SpringParams getCustomSpringParams() {
            return this.originController.getCustomSpringParams();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.SpringTimings getCustomSpringTimings() {
            return this.originController.getCustomSpringTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Timings getCustomTimings() {
            return this.originController.getCustomTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getForceDrawHole() {
            return this.originController.getForceDrawHole();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getForceUseWindowCorner() {
            return this.originController.getForceUseWindowCorner();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getManagesLaunchWindowLayerLocally() {
            return this.originController.getManagesLaunchWindowLayerLocally();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public View getOpeningWindowSyncView() {
            return this.originController.getOpeningWindowSyncView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public SurfaceControl getShadeSurfaceControl() {
            return this.originController.getShadeSurfaceControl();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getSkipAppWindowFadeIn() {
            return this.originController.getSkipAppWindowFadeIn();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public PointF getStartVelocity() {
            return this.originController.getStartVelocity();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public ViewGroup getTransitionContainer() {
            return this.originController.getTransitionContainer();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
            return this.originController.getTransitionCookie();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public WindowAnimationState getWindowAnimatorState() {
            return this.originController.getWindowAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getWindowFadeInAfterDrawable() {
            return this.originController.getWindowFadeInAfterDrawable();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public Bundle getZoomBundle() {
            return this.originController.getZoomBundle();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean isBelowAnimatingWindow() {
            return this.originController.isBelowAnimatingWindow();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isCancelAnimator() {
            return this.originController.isCancelAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isCanceledReplaceByEnded() {
            return this.isCanceledReplaceByEnded;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean isDelayFinishCallbackCall() {
            return this.originController.isDelayFinishCallbackCall();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isDialogLaunch() {
            return this.originController.isDialogLaunch();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public Boolean isFlingToZoomAnimator() {
            return this.originController.isFlingToZoomAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return this.originController.isLaunching();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isMoreSettingAnimator() {
            return this.originController.isMoreSettingAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isNotificationAnimator() {
            return this.originController.isNotificationAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isOplusKgdAnimator() {
            return true;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isQsLaunchingAnimator() {
            return this.originController.isQsLaunchingAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public boolean isReparentLayer() {
            return this.originController.isReparentLayer();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isSeedlingAnimator() {
            return this.originController.isSeedlingAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isSeedlingCardAnimator() {
            return this.originController.isSeedlingCardAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public boolean isSpruceOpenAnimator() {
            return this.originController.isSpruceOpenAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isValid() {
            return this.originController.isValid();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isWidgetAnimator() {
            return this.originController.isWidgetAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
            return this.originController.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            return this.originController.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onDispose() {
            this.originController.onDispose();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onIntentStarted(boolean z) {
            this.originController.onIntentStarted(z);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationCancelled(Boolean bool) {
            this.originController.onTransitionAnimationCancelled(bool);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public void onTransitionAnimationEnd(boolean z) {
            KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, "onTransitionAnimationEnd");
            OplusKgdTransitionAnimationControllerImpl.this.currentRunningTransition = null;
            this.isAnimationRunning = false;
            if (Intrinsics.areEqual(this.animTag, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_REMOTE_APP_OPEN) || Intrinsics.areEqual(this.animTag, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_LIGHT_OPEN)) {
                OplusKgdTransitionAnimationControllerImpl.this.pendingRemoteAppOpenAnim = false;
            }
            this.originController.onTransitionAnimationEnd(z);
            OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter = this.animAdapter;
            if (oplusTransitionAnimationAdapter != null) {
                oplusTransitionAnimationAdapter.onTransitionAnimationEnd();
            }
            if (!this.isAboutToOccluded && !((KeyguardStateControllerImpl) OplusKgdTransitionAnimationControllerImpl.this.keyguardStateController.get()).mCanDismissLockScreen) {
                this.isAboutToOccluded = true;
                ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) OplusKgdTransitionAnimationControllerImpl.this.notificationShadeWindowController.get())).setIsAboutToOccluded(true, true);
            }
            OplusMultiLayerBlurManager.INSTANCE.getClass();
            OplusMultiLayerBlurManager.releaseBlurLayer();
            KeyguardAffordanceHelper keyguardAffordanceHelper = ((OplusKeyguardBottomAreaController) OplusKgdTransitionAnimationControllerImpl.this.bottomAreaController.get()).getKeyguardAffordanceHelper();
            if (keyguardAffordanceHelper != null) {
                keyguardAffordanceHelper.onTransitionAnimationEnd(true);
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
            this.originController.onTransitionAnimationEndStateCustom(state);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = OplusKgdTransitionAnimationControllerImpl.this;
            if (f2 >= 0.9f && !this.isAboutToOccluded && !((KeyguardStateControllerImpl) oplusKgdTransitionAnimationControllerImpl.keyguardStateController.get()).mCanDismissLockScreen) {
                this.isAboutToOccluded = true;
                ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) oplusKgdTransitionAnimationControllerImpl.notificationShadeWindowController.get())).setIsAboutToOccluded(true, true);
            }
            if (this.needHideSpecialSurface && f > 0.98f) {
                if (OplusKgdTransitionAnimationControllerImpl.access$shouldHideImmersiveOnQuickLaunch(oplusKgdTransitionAnimationControllerImpl)) {
                    KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, "[onTransitionAnimationProgress] progress=" + f);
                    if (!Intrinsics.areEqual(this.animTag, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_REMOTE_APP_OPEN)) {
                        ((OplusKeyguardDependencyExImpl) oplusKgdTransitionAnimationControllerImpl.oplusKeyguardDependencyExImpl.get()).getOplusKgdImmersiveController().hideSpecialSurface();
                    }
                }
                this.needHideSpecialSurface = false;
            }
            this.originController.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            this.originController.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationStart(boolean z) {
            this.originController.onTransitionAnimationStart(z);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
            this.originController.onTransitionAnimationStartQs(z, animatedSurface, function1);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
            KgdLogUtil.i(OplusKgdTransitionAnimationControllerImpl.TAG, "onTransitionAnimationStart");
            this.needHideSpecialSurface = z;
            OplusKgdTransitionAnimationControllerImpl.this.currentRunningTransition = this;
            this.isAnimationRunning = true;
            if (Intrinsics.areEqual(this.animTag, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_REMOTE_APP_OPEN) || Intrinsics.areEqual(this.animTag, OplusKgdTransitionAnimationControllerImpl.ANIM_TAG_LIGHT_OPEN)) {
                OplusKgdTransitionAnimationControllerImpl.this.pendingRemoteAppOpenAnim = false;
            }
            OplusTransitionAnimationAdapter oplusTransitionAnimationAdapter = this.animAdapter;
            if (oplusTransitionAnimationAdapter != null) {
                oplusTransitionAnimationAdapter.onTransitionAnimationStart(this.animTag);
            }
            this.originController.onTransitionAnimationStart(z);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationTakeover() {
            this.originController.onTransitionAnimationTakeover();
        }

        public final void setAboutToOccluded(boolean z) {
            this.isAboutToOccluded = z;
        }

        public void setCanceledReplaceByEnded(boolean z) {
            this.isCanceledReplaceByEnded = z;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void setFlingToZoomAnimator(Boolean bool) {
            this.originController.setFlingToZoomAnimator(bool);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void setTransitionContainer(ViewGroup viewGroup) {
            this.originController.setTransitionContainer(viewGroup);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z, boolean z2) {
            this.originController.onTransitionAnimationEnd(z, z2);
        }
    }
}
