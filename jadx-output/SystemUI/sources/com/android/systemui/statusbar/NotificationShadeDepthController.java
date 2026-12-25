package com.android.systemui.statusbar;

import android.animation.Animator;
import android.app.ActivityManager;
import android.os.SystemClock;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ShadeInterpolation;
import com.android.systemui.desktop.DesktopModeRepository;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.android.systemui.shade.ShadeStateTraceLogger;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shared.navigationbar.RegionSamplingHelper;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.oplus.effectengine.blur.BlurConstantsKt;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationShadeDepthController implements ShadeExpansionListener, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DepthController";
    public boolean appLaunchTransitionIsInProgress;
    private final CoroutineScope applicationScope;
    private final Choreographer.FrameCallback applyZoomOutForFrame;
    private final BiometricUnlockController biometricUnlockController;
    private final BlurUtils blurUtils;
    public boolean blursDisabledForAppLaunch;
    public boolean blursDisabledForUnlock;
    public boolean brightnessMirrorVisible;
    private final Choreographer choreographer;
    private final DesktopModeRepository desktopModeRepository;
    private final DozeParameters dozeParameters;
    private Integer existingStatusBarState;
    private final Lazy ext;
    private final FocusedDisplayRepository focusedDisplayRepository;
    public boolean isBlurred;
    public boolean isOpen;
    private Animator keyguardAnimator;
    private final KeyguardInteractor keyguardInteractor;
    private final NotificationShadeDepthController$keyguardStateCallback$1 keyguardStateCallback;
    private final KeyguardStateController keyguardStateController;
    public int lastAppliedBlur;
    public final float maxBlurRadiusPx;
    private Animator notificationAnimator;
    private final NotificationShadeWindowController notificationShadeWindowController;
    private final PanelAnimationEx panelAnimationEx;
    public float panelPullDownMinFraction;
    public float prevDozeAmount;
    public int prevShadeDirection;
    public float prevShadeVelocity;
    public boolean prevTracking;
    public float qsPanelExpansion;
    public View root;
    public boolean scrimsVisible;
    private final StateFlow shadeDisplayId;
    private final Lazy shadeDisplaysRepository;
    public float shadeExpansion;
    private final ShadeModeInteractor shadeModeInteractor;
    private final NotificationShadeDepthController$statusBarStateCallback$1 statusBarStateCallback;
    private final StatusBarStateController statusBarStateController;
    public float transitionToFullShadeProgress;
    private final Choreographer.FrameCallback updateBlurCallback;
    public boolean updateScheduled;
    public float wakeAndUnlockBlurRadius;
    private final WallpaperInteractor wallpaperInteractor;
    public boolean wallpaperSupportsAmbientMode;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;
    public float zoomOutCalculatedFromShadeRadius;
    public boolean isClosed = true;
    private List<DepthListener> listeners = new ArrayList();
    public long prevTimestamp = -1;
    public boolean isHomeFocused = true;
    private DepthAnimation shadeAnimation = new DepthAnimation();
    private DepthAnimation brightnessMirrorSpring = new DepthAnimation();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationShadeDepthController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            boolean z = false;
            switch (this.$r8$classId) {
                case 0:
                    Integer num = (Integer) obj;
                    NotificationShadeDepthController notificationShadeDepthController = this.this$0;
                    if (num != null && num.intValue() == 2) {
                        z = true;
                    }
                    notificationShadeDepthController.setScrimsVisible(z);
                    break;
                default:
                    Integer num2 = (Integer) obj;
                    if (!this.this$0.getUpdateScheduled()) {
                        this.this$0.scheduleUpdate();
                        break;
                    } else {
                        TrackTracer.Companion.instantForGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "shade_blur_radius", num2.intValue());
                        this.this$0.setUpdateScheduled(false);
                        NotificationShadeDepthController.access$onBlurApplied(this.this$0, num2.intValue(), this.this$0.zoomOutCalculatedFromShadeRadius);
                        break;
                    }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass1 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ NotificationShadeDepthController this$0;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
                        if (runningTaskInfo != null && runningTaskInfo.displayId == 0) {
                            this.this$0.isHomeFocused = runningTaskInfo.getActivityType() == 2;
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 1:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
                        notificationShadeDepthController.setWallpaperSupportsAmbientMode(zBooleanValue);
                        if (notificationShadeDepthController.getNewWakeBlurRadius(notificationShadeDepthController.prevDozeAmount) == notificationShadeDepthController.wakeAndUnlockBlurRadius) {
                            NotificationShadeDepthController.access$updateWakeBlurRadius(notificationShadeDepthController, notificationShadeDepthController.prevDozeAmount);
                        }
                        break;
                    default:
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        NotificationShadeDepthController notificationShadeDepthController2 = this.this$0;
                        if (zBooleanValue2) {
                            notificationShadeDepthController2.scheduleUpdate();
                        } else {
                            notificationShadeDepthController2.setUpdateScheduled(false);
                            NotificationShadeDepthController.access$onBlurApplied(notificationShadeDepthController2, 0, 0.0f);
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationShadeDepthController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow globallyFocusedTask = NotificationShadeDepthController.this.focusedDisplayRepository.getGloballyFocusedTask();
                NotificationShadeDepthController notificationShadeDepthController = NotificationShadeDepthController.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = notificationShadeDepthController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (globallyFocusedTask.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationShadeDepthController.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow wallpaperSupportsAmbientMode = NotificationShadeDepthController.this.wallpaperInteractor.getWallpaperSupportsAmbientMode();
                NotificationShadeDepthController notificationShadeDepthController = NotificationShadeDepthController.this;
                AnonymousClass2.AnonymousClass1 anonymousClass1 = new AnonymousClass2.AnonymousClass1(i2);
                anonymousClass1.this$0 = notificationShadeDepthController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (wallpaperSupportsAmbientMode.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$4, reason: invalid class name */
    public final class AnonymousClass4 implements PanelAnimationEx.ExpandedFractionChangeListener {
        public /* synthetic */ NotificationShadeDepthController this$0;

        @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
        public final void onFractionChanged(float f) {
            this.this$0.scheduleUpdate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DepthAnimation {
        public int pendingRadius = -1;
        public float radius;
        private SpringAnimation springAnimation;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$DepthAnimation$1, reason: invalid class name */
        /* loaded from: classes3.dex */
        public final class AnonymousClass1 implements DynamicAnimation.OnAnimationEndListener {
            public /* synthetic */ DepthAnimation this$0;

            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                this.this$0.pendingRadius = -1;
            }
        }

        public DepthAnimation() {
            SpringAnimation springAnimation = new SpringAnimation(new FloatPropertyCompat() { // from class: com.android.systemui.statusbar.NotificationShadeDepthController$DepthAnimation$springAnimation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(BlurConstantsKt.UNIFORM_TEXTURE_BLUR_RADIUS);
                }

                @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                public final float getValue(Object obj) {
                    return this.this$0.getRadius();
                }

                @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                public final void setValue(Object obj, float f) {
                    this.this$0.setRadius(f);
                    notificationShadeDepthController.scheduleUpdate();
                }
            }, this);
            this.springAnimation = springAnimation;
            springAnimation.setSpring(new SpringForce(0.0f));
            this.springAnimation.getSpring().setDampingRatio(1.0f);
            this.springAnimation.getSpring().setStiffness(10000.0f);
            SpringAnimation springAnimation2 = this.springAnimation;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            springAnimation2.addEndListener(anonymousClass1);
        }

        public final void animateTo(int i) {
            if (this.pendingRadius == i) {
                return;
            }
            this.pendingRadius = i;
            this.springAnimation.animateToFinalPosition(i);
        }

        public final void finishIfRunning() {
            SpringAnimation springAnimation = this.springAnimation;
            if (springAnimation.mRunning) {
                springAnimation.skipToEnd();
            }
        }

        public final float getRadius() {
            return this.radius;
        }

        public final float getRatio() {
            return NotificationShadeDepthController.this.getBlurUtils().ratioOfBlurRadius(this.radius);
        }

        public final void setDampingRatio(float f) {
            this.springAnimation.getSpring().setDampingRatio(f);
        }

        public final void setRadius(float f) {
            this.radius = f;
        }

        public final void setStartVelocity(float f) {
            this.springAnimation.setStartVelocity(f);
        }

        public final void setStiffness(float f) {
            this.springAnimation.getSpring().setStiffness(f);
        }

        public final void skipTo() {
            if (this.pendingRadius == 0) {
                return;
            }
            this.pendingRadius = 0;
            this.springAnimation.cancel();
            this.springAnimation.setStartValue(0.0f);
            this.springAnimation.animateToFinalPosition(0.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface DepthListener {
    }

    public NotificationShadeDepthController(StatusBarStateController statusBarStateController, BlurUtils blurUtils, BiometricUnlockController biometricUnlockController, KeyguardStateController keyguardStateController, KeyguardInteractor keyguardInteractor, Choreographer choreographer, WallpaperInteractor wallpaperInteractor, NotificationShadeWindowController notificationShadeWindowController, DozeParameters dozeParameters, ShadeModeInteractor shadeModeInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor, Lazy lazy, FocusedDisplayRepository focusedDisplayRepository, CoroutineScope coroutineScope, DesktopModeRepository desktopModeRepository, DumpManager dumpManager, Lazy lazy2, PanelAnimationEx panelAnimationEx) {
        this.statusBarStateController = statusBarStateController;
        this.blurUtils = blurUtils;
        this.biometricUnlockController = biometricUnlockController;
        this.keyguardStateController = keyguardStateController;
        this.keyguardInteractor = keyguardInteractor;
        this.choreographer = choreographer;
        this.wallpaperInteractor = wallpaperInteractor;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.dozeParameters = dozeParameters;
        this.shadeModeInteractor = shadeModeInteractor;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.shadeDisplaysRepository = lazy;
        this.focusedDisplayRepository = focusedDisplayRepository;
        this.applicationScope = coroutineScope;
        this.desktopModeRepository = desktopModeRepository;
        this.ext = lazy2;
        this.panelAnimationEx = panelAnimationEx;
        this.shadeDisplayId = ((ShadeDisplaysRepository) lazy.get()).getDisplayId();
        int i = 1;
        this.maxBlurRadiusPx = blurUtils.getMaxBlurRadius();
        int i2 = 0;
        NotificationShadeDepthController$updateBlurCallback$1 notificationShadeDepthController$updateBlurCallback$1 = new NotificationShadeDepthController$updateBlurCallback$1(i2);
        notificationShadeDepthController$updateBlurCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateBlurCallback = notificationShadeDepthController$updateBlurCallback$1;
        NotificationShadeDepthController$updateBlurCallback$1 notificationShadeDepthController$updateBlurCallback$12 = new NotificationShadeDepthController$updateBlurCallback$1(i);
        notificationShadeDepthController$updateBlurCallback$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.applyZoomOutForFrame = notificationShadeDepthController$updateBlurCallback$12;
        NotificationShadeDepthController$keyguardStateCallback$1 notificationShadeDepthController$keyguardStateCallback$1 = new NotificationShadeDepthController$keyguardStateCallback$1();
        notificationShadeDepthController$keyguardStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStateCallback = notificationShadeDepthController$keyguardStateCallback$1;
        NotificationShadeDepthController$statusBarStateCallback$1 notificationShadeDepthController$statusBarStateCallback$1 = new NotificationShadeDepthController$statusBarStateCallback$1();
        notificationShadeDepthController$statusBarStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateCallback = notificationShadeDepthController$statusBarStateCallback$1;
        ((NotificationShadeDepthControllerEx) lazy2.get()).bindNotificationShadeDepthController(this);
        dumpManager.registerCriticalDumpable(NotificationShadeDepthController.class.getName(), this);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) notificationShadeDepthController$keyguardStateCallback$1);
        statusBarStateController.addCallback(notificationShadeDepthController$statusBarStateCallback$1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        notificationShadeWindowController.setScrimsVisibilityListener(anonymousClass1);
        this.shadeAnimation.setStiffness(200.0f);
        this.shadeAnimation.setDampingRatio(1.0f);
        this.brightnessMirrorSpring.setStiffness(200.0f);
        this.brightnessMirrorSpring.setDampingRatio(1.0f);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(null), 3);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        windowRootViewBlurInteractor.registerBlurAppliedListener(anonymousClass12);
        BuildersKt.launch$default(coroutineScope, null, null, new NotificationShadeDepthController$initBlurListeners$2(this, null), 3);
        if (panelAnimationEx.getUseLayeredAnimation()) {
            PanelAnimationEx.ExpandedFraction panelExpandFraction = panelAnimationEx.getPanelExpandFraction();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            VarHandle.storeStoreFence();
            panelExpandFraction.addCallback(anonymousClass4);
        }
    }

    public static final void access$onBlurApplied(NotificationShadeDepthController notificationShadeDepthController, int i, float f) {
        if (((NotificationShadeDepthControllerEx) notificationShadeDepthController.ext.get()).isOplusLogic()) {
            return;
        }
        notificationShadeDepthController.lastAppliedBlur = i;
        notificationShadeDepthController.onZoomOutChanged(f);
        Iterator<T> it = notificationShadeDepthController.listeners.iterator();
        while (it.hasNext()) {
            NavigationBar.AnonymousClass8 anonymousClass8 = (NavigationBar.AnonymousClass8) ((DepthListener) it.next());
            anonymousClass8.getClass();
            boolean z = i != 0;
            if (z != anonymousClass8.mHasBlurs) {
                anonymousClass8.mHasBlurs = z;
                anonymousClass8.this$0.mRegionSamplingHelper.setWindowHasBlurs(z);
            }
        }
        notificationShadeDepthController.notificationShadeWindowController.setBackgroundBlurRadius(i);
    }

    public static final void access$updateWakeBlurRadius(NotificationShadeDepthController notificationShadeDepthController, float f) {
        notificationShadeDepthController.setWakeAndUnlockBlurRadius(notificationShadeDepthController.getNewWakeBlurRadius(f));
    }

    private final boolean getAreBlursDisabledForAppLaunch() {
        return getBlursDisabledForAppLaunch() || this.appLaunchTransitionIsInProgress;
    }

    public static /* synthetic */ void getBrightnessMirrorSpring$annotations() {
    }

    public static /* synthetic */ void getShadeExpansion$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getShouldBlurBeOpaque() {
        return false;
    }

    public static /* synthetic */ void getUpdateBlurCallback$annotations() {
    }

    public static /* synthetic */ void getWallpaperSupportsAmbientMode$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setWakeAndUnlockBlurRadius(float f) {
        if (this.wakeAndUnlockBlurRadius == f) {
            return;
        }
        this.wakeAndUnlockBlurRadius = f;
        scheduleUpdate();
    }

    public final void addListener(DepthListener depthListener) {
        this.listeners.add(depthListener);
    }

    public final void animateBlur(float f, boolean z) {
        this.isBlurred = z;
        float f2 = (z && shouldApplyShadeBlur()) ? 1.0f : 0.0f;
        this.shadeAnimation.setStartVelocity(f);
        this.shadeAnimation.animateTo((int) this.blurUtils.blurRadiusOfRatio(f2));
    }

    public final Pair computeBlurAndZoomOut() {
        float fMax = Math.max(Math.max(Math.max((MathUtils.constrain(this.shadeAnimation.getRadius(), this.blurUtils.getMinBlurRadius(), this.blurUtils.getMaxBlurRadius()) * 0.19999999f) + (this.blurUtils.blurRadiusOfRatio(ShadeInterpolation.getNotificationScrimAlpha(shouldApplyShadeBlur() ? this.shadeExpansion : 0.0f)) * 0.8f), this.blurUtils.blurRadiusOfRatio(ShadeInterpolation.getNotificationScrimAlpha(this.qsPanelExpansion) * this.shadeExpansion)), this.blurUtils.blurRadiusOfRatio(this.transitionToFullShadeProgress)), this.wakeAndUnlockBlurRadius);
        if (getAreBlursDisabledForAppLaunch() || this.blursDisabledForUnlock) {
            fMax = 0.0f;
        }
        float ratio = (1.0f - this.brightnessMirrorSpring.getRatio()) * fMax;
        int i = (int) ratio;
        float fSaturate = (((Number) ((ShadeDisplaysRepository) this.shadeDisplaysRepository.get()).getDisplayId().getValue()).intValue() != 0 || ratio == this.wakeAndUnlockBlurRadius || this.shadeModeInteractor.isSplitShade() || this.scrimsVisible) ? 0.0f : MathUtils.saturate(this.blurUtils.ratioOfBlurRadius(ratio));
        this.blurUtils.getClass();
        if (!BlurUtils.supportsBlursOnWindowsBase()) {
            i = 0;
        }
        if (!Float.isNaN(fSaturate)) {
            return new Pair(Integer.valueOf(i), Float.valueOf(fSaturate));
        }
        Log.i(TAG, "Invalid zoomOut (NaN). blurRadius: " + i);
        return new Pair(Integer.valueOf(i), Float.valueOf(0.0f));
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("StatusBarWindowBlurController:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("shadeExpansion: " + this.shadeExpansion);
        ExpandHelper$$ExternalSyntheticOutline0.m("shouldApplyShadeBlur: ", shouldApplyShadeBlur(), indentingPrintWriter);
        indentingPrintWriter.println("shadeAnimation: " + this.shadeAnimation.getRadius());
        indentingPrintWriter.println("brightnessMirrorRadius: " + this.brightnessMirrorSpring.getRadius());
        indentingPrintWriter.println("wakeAndUnlockBlurRadius: " + this.wakeAndUnlockBlurRadius);
        ExpandHelper$$ExternalSyntheticOutline0.m("blursDisabledForAppLaunch: ", getBlursDisabledForAppLaunch(), indentingPrintWriter);
        ExpandHelper$$ExternalSyntheticOutline0.m("appLaunchTransitionIsInProgress: ", this.appLaunchTransitionIsInProgress, indentingPrintWriter);
        indentingPrintWriter.println("qsPanelExpansion: " + this.qsPanelExpansion);
        indentingPrintWriter.println("transitionToFullShadeProgress: " + this.transitionToFullShadeProgress);
        indentingPrintWriter.println("lastAppliedBlur: " + this.lastAppliedBlur);
    }

    public final BlurUtils getBlurUtils() {
        return this.blurUtils;
    }

    @Deprecated
    public final boolean getBlursDisabledForAppLaunch() {
        return this.blursDisabledForAppLaunch;
    }

    public final boolean getBlursDisabledForUnlock() {
        return this.blursDisabledForUnlock;
    }

    public final DepthAnimation getBrightnessMirrorSpring() {
        return this.brightnessMirrorSpring;
    }

    public final boolean getBrightnessMirrorVisible() {
        return this.brightnessMirrorVisible;
    }

    public final Integer getExistingStatusBarState() {
        return this.existingStatusBarState;
    }

    public final NotificationShadeDepthControllerEx getExt() {
        return (NotificationShadeDepthControllerEx) this.ext.get();
    }

    public final List<DepthListener> getListeners() {
        return this.listeners;
    }

    public final float getMaxBlurRadiusPx() {
        return this.maxBlurRadiusPx;
    }

    public final float getNewWakeBlurRadius(float f) {
        if (!this.wallpaperSupportsAmbientMode) {
            return 0.0f;
        }
        BlurUtils blurUtils = this.blurUtils;
        if (f != 0.0f) {
            return MathUtils.lerp(blurUtils.minBlurRadius, blurUtils.maxBlurRadius / 2.0f, f);
        }
        blurUtils.getClass();
        return 0.0f;
    }

    public final float getPanelPullDownMinFraction() {
        return this.panelPullDownMinFraction;
    }

    public final float getQsPanelExpansion() {
        return this.qsPanelExpansion;
    }

    public final View getRoot() {
        View view = this.root;
        if (view != null) {
            return view;
        }
        return null;
    }

    public final boolean getScrimsVisible() {
        return this.scrimsVisible;
    }

    public final DepthAnimation getShadeAnimation() {
        return this.shadeAnimation;
    }

    public final float getShadeExpansion() {
        return this.shadeExpansion;
    }

    public final float getTransitionToFullShadeProgress() {
        return this.transitionToFullShadeProgress;
    }

    public final Choreographer.FrameCallback getUpdateBlurCallback() {
        return this.updateBlurCallback;
    }

    public final boolean getUpdateScheduled() {
        return this.updateScheduled;
    }

    public final boolean getWallpaperSupportsAmbientMode() {
        return this.wallpaperSupportsAmbientMode;
    }

    @Override // com.android.systemui.shade.ShadeExpansionListener
    public void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        float fraction = shadeExpansionChangeEvent.getFraction();
        boolean tracking = shadeExpansionChangeEvent.getTracking();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        float f = this.panelPullDownMinFraction;
        float fConstrain = 1.0f;
        float fSaturate = MathUtils.saturate((fraction - f) / (1.0f - f));
        if (this.shadeExpansion == fSaturate && this.prevTracking == tracking) {
            this.prevTimestamp = jElapsedRealtimeNanos;
            return;
        }
        if (this.prevTimestamp < 0) {
            this.prevTimestamp = jElapsedRealtimeNanos;
        } else {
            fConstrain = MathUtils.constrain((float) ((jElapsedRealtimeNanos - r5) / 1.0E9d), 1.0E-5f, 1.0f);
        }
        float f2 = fSaturate - this.shadeExpansion;
        int iSignum = (int) Math.signum(f2);
        float fConstrain2 = MathUtils.constrain((f2 * 100.0f) / fConstrain, -3000.0f, 3000.0f);
        if (fSaturate == 0.0f && this.appLaunchTransitionIsInProgress && !getBlursDisabledForAppLaunch()) {
            Log.d(TAG, "appLaunchTransitionIsInProgress is now false from shade expansion event");
            this.appLaunchTransitionIsInProgress = false;
        }
        updateShadeAnimationBlur(iSignum, fSaturate, fConstrain2, tracking);
        this.prevShadeDirection = iSignum;
        this.prevShadeVelocity = fConstrain2;
        this.shadeExpansion = fSaturate;
        this.prevTracking = tracking;
        this.prevTimestamp = jElapsedRealtimeNanos;
        scheduleUpdate();
    }

    public final void onTransitionAnimationEnd(SurfaceControl.Transaction transaction) {
        setBlursDisabledForAppLaunch(false);
        ViewRootImpl viewRootImpl = getRoot().getViewRootImpl();
        SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.setBackgroundBlurRadius(surfaceControl, 0);
    }

    public final void onTransitionAnimationProgress(float f) {
        if (f < 0.98f || this.shadeAnimation.getRadius() <= 0.0f) {
            return;
        }
        setBlursDisabledForAppLaunch(true);
    }

    public final void onZoomOutChanged(float f) {
        TrackTracer.Companion.instantForGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "zoom_out", f);
        this.keyguardInteractor.setZoomOut(f);
    }

    public final void removeListener(DepthListener depthListener) {
        this.listeners.remove(depthListener);
    }

    public final void restrainNavigationBarInvertColor(boolean z) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            NavigationBar.AnonymousClass8 anonymousClass8 = (NavigationBar.AnonymousClass8) ((DepthListener) it.next());
            anonymousClass8.getClass();
            Log.d("NavigationBar", "restrainNavigationBarInvertColor: " + z);
            RegionSamplingHelper regionSamplingHelper = anonymousClass8.this$0.mRegionSamplingHelper;
            if (RegionSamplingHelper.IS_INVERT_COLOR_DISABLED) {
                regionSamplingHelper.mNeedRestrainInvertColorWhenAnimation = z;
                regionSamplingHelper.updateSamplingListener();
            } else {
                regionSamplingHelper.getClass();
            }
        }
    }

    public final void scheduleUpdate() {
        if (((NotificationShadeDepthControllerEx) this.ext.get()).isOplusLogic()) {
            ((NotificationShadeDepthControllerEx) this.ext.get()).scheduleUpdate(this.choreographer);
            return;
        }
        Pair pairComputeBlurAndZoomOut = computeBlurAndZoomOut();
        int iIntValue = ((Number) pairComputeBlurAndZoomOut.component1()).intValue();
        float fFloatValue = ((Number) pairComputeBlurAndZoomOut.component2()).floatValue();
        this.zoomOutCalculatedFromShadeRadius = fFloatValue;
        WindowRootViewBlurInteractor windowRootViewBlurInteractor = this.windowRootViewBlurInteractor;
        if (windowRootViewBlurInteractor.isBlurredWallpaperOnShadeSupported) {
            if (((Boolean) windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue()) {
                this.updateScheduled = this.windowRootViewBlurInteractor.requestBlurForShade(zoomOutAsScale(fFloatValue), iIntValue);
            } else {
                if (this.updateScheduled) {
                    return;
                }
                this.updateScheduled = true;
                this.choreographer.postFrameCallback(this.applyZoomOutForFrame);
            }
        }
    }

    public final void setBlursDisabledForAppLaunch(boolean z) {
        if (this.blursDisabledForAppLaunch == z) {
            return;
        }
        if (z) {
            this.appLaunchTransitionIsInProgress = true;
        } else if (this.shadeExpansion == 0.0f) {
            this.appLaunchTransitionIsInProgress = false;
        }
        this.blursDisabledForAppLaunch = z;
        scheduleUpdate();
        if (!(this.shadeExpansion == 0.0f && this.shadeAnimation.getRadius() == 0.0f) && z) {
            this.shadeAnimation.skipTo();
        }
    }

    public final void setBlursDisabledForUnlock(boolean z) {
        if (this.blursDisabledForUnlock == z) {
            return;
        }
        this.blursDisabledForUnlock = z;
        scheduleUpdate();
    }

    public final void setBrightnessMirrorSpring(DepthAnimation depthAnimation) {
        this.brightnessMirrorSpring = depthAnimation;
    }

    public final void setBrightnessMirrorVisible(boolean z) {
        this.brightnessMirrorVisible = z;
        this.brightnessMirrorSpring.animateTo(z ? (int) this.blurUtils.blurRadiusOfRatio(1.0f) : 0);
    }

    public final void setExistingStatusBarState(Integer num) {
        this.existingStatusBarState = num;
    }

    public final void setListeners(List<DepthListener> list) {
        this.listeners = list;
    }

    public final void setPanelPullDownMinFraction(float f) {
        this.panelPullDownMinFraction = f;
    }

    public final void setQsPanelExpansion(float f) {
        if (Float.isNaN(f)) {
            Log.w(TAG, "Invalid qs expansion");
        } else {
            if (this.qsPanelExpansion == f) {
                return;
            }
            this.qsPanelExpansion = f;
            scheduleUpdate();
        }
    }

    public final void setRoot(View view) {
        this.root = view;
    }

    public final void setScrimsVisible(boolean z) {
        if (this.scrimsVisible == z) {
            return;
        }
        this.scrimsVisible = z;
        scheduleUpdate();
    }

    public final void setShadeAnimation(DepthAnimation depthAnimation) {
        this.shadeAnimation = depthAnimation;
    }

    public final void setShadeExpansion(float f) {
        this.shadeExpansion = f;
    }

    public final void setTransitionToFullShadeProgress(float f) {
        if (this.transitionToFullShadeProgress == f) {
            return;
        }
        this.transitionToFullShadeProgress = f;
        scheduleUpdate();
    }

    public final void setUpdateScheduled(boolean z) {
        this.updateScheduled = z;
    }

    public final void setWallpaperSupportsAmbientMode(boolean z) {
        this.wallpaperSupportsAmbientMode = z;
    }

    public final boolean shouldApplyShadeBlur() {
        int state = this.statusBarStateController.getState();
        if (LogUtil.getNormalDebug()) {
            boolean z = state == 0;
            boolean z2 = z && !((KeyguardStateControllerImpl) this.keyguardStateController).mKeyguardFadingAway;
            if (z && !z2 && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "DepthController-->shouldApplyShadeBlur false in shade");
            }
        }
        return state == 0 && !((KeyguardStateControllerImpl) this.keyguardStateController).mKeyguardFadingAway;
    }

    public final void updateShadeAnimationBlur(int i, float f, float f2, boolean z) {
        if (((NotificationShadeDepthControllerEx) this.ext.get()).isOplusLogic()) {
            return;
        }
        if (!shouldApplyShadeBlur()) {
            animateBlur(0.0f, false);
            this.isClosed = true;
            this.isOpen = false;
            return;
        }
        boolean z2 = this.isClosed;
        if (f <= 0.0f) {
            if (z2) {
                return;
            }
            this.isClosed = true;
            if (this.isBlurred) {
                animateBlur(f2, false);
                return;
            }
            return;
        }
        if (z2) {
            animateBlur(f2, true);
            this.isClosed = false;
        }
        if (z && !this.isBlurred) {
            animateBlur(0.0f, true);
        }
        if (!z && i < 0 && this.isBlurred) {
            animateBlur(f2, false);
        }
        if (f != 1.0f) {
            this.isOpen = false;
        } else {
            if (this.isOpen) {
                return;
            }
            this.isOpen = true;
            if (this.isBlurred) {
                return;
            }
            animateBlur(f2, true);
        }
    }

    public final float zoomOutAsScale(float f) {
        return 1.0f - (f * (this.isHomeFocused ? 0.05f : 0.025f));
    }
}
