package com.oplus.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.animation.OplusSmoothCornerRadiusUtil;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.IKeyguardTipsViewController;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.coui.appcompat.animation.blendanimation.COUIProperty;
import com.coui.appcompat.animation.blendanimation.COUISpringMotion;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.comm.Comm;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.anim.RtCOUIPropertyTransX;
import com.oplus.systemui.keyguard.anim.RtCOUIPropertyTransY;
import com.oplus.systemui.keyguard.anim.transition.OplusKgdSpringMotionTarget;
import com.oplus.systemui.keyguard.anim.transition.OplusMultiLayerBlurManager;
import com.oplus.systemui.keyguard.anim.transition.OplusQuickLaunchRTAnimator;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.helper.OplusKeyguardBottomAreaColorHelper;
import com.oplus.systemui.keyguard.view.OplusLaunchableImageView;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.volume.utils.ScreenUtils;
import com.oplus.view.OplusRenderNodeAnimator;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceHelper {
    private static final String ANIMATION_BLUR_SWITCH_KEY = "animationBlurrySwitch";
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_VALUE = "";
    public static final String TAG = "KeyguardAffordanceHelper";
    private final MutableStateFlow _endDragOverrideAlpha;
    private final MutableStateFlow _startDragOverrideAlpha;
    public volatile long activeQuickAffordanceSessionId;
    public final int affordanceIconHotAreaExtraDp;
    private final Paint backgroundPaint;
    private final Paint backgroundPaintActivated;
    private final Paint backgroundPaintActivatedInverse;
    private final Callback callback;
    public boolean clearForShowBouncer;
    private final Context context;
    public float currentLaunchBlurRatio;
    public volatile boolean debugLogEnabled;
    private Animator dragFollowRtAnimatorX;
    private Animator dragFollowRtAnimatorY;
    private COUISpringMotion dragFollowSpringX;
    private COUISpringMotion dragFollowSpringY;
    public int dragIconHeight;
    private volatile TransitionAnimator.State dragIconState;
    public int dragIconWidth;
    private Animator dragThrowRtAnimatorX;
    private Animator dragThrowRtAnimatorY;
    public float dragTranslationX;
    public float dragTranslationY;
    public volatile float dragVelocityX;
    public volatile float dragVelocityY;
    public boolean dragXDone;
    public boolean dragXUpdated;
    public boolean dragYDone;
    public boolean dragYUpdated;
    private String endAffordanceId;
    private final StateFlow endDragOverrideAlpha;
    private IconScaleSpringMode endIconScaleSpringMode;
    private COUISpringAnimation endIconTranslationSpring;
    private IconScaleSpringMode fallbackIconScaleSpringMode;
    private COUISpringAnimation fallbackIconTranslationSpring;
    public volatile boolean hasDrawDragIcon;
    public boolean hasDrawSeamlessIcon;
    public volatile boolean hasRedrawnForSnapBack;
    public volatile boolean hasShownOriginalViewEarly;
    private volatile Pair<Float, Float> iconAnimationVelocity;
    public boolean isLaunchingQuickAffordanceApp;
    public boolean isMaterialBlurEnabled;
    public volatile boolean isSeamlessAnim;
    public boolean isStartWithWindow;
    public boolean isSwipingInProgress;
    public boolean isTouching;
    public boolean isVibrated;
    private final Lazy keyguardBottomAreaColorHelper;
    private final View keyguardBottomAreaView;
    private KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final KeyguardAffordanceHelper$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    private final Lazy keyguardViewMediator;
    private COUISpringAnimation launchBlurRatioSpring;
    private LaunchBlurSpringMode launchBlurSpringMode;
    private FlingAnimationUtils mFlingAnimationUtils;
    private final AnimatorListenerAdapter mFlingEndListener;
    public float mInitialTouchX;
    public float mInitialTouchY;
    private View mLaunchAnimView;
    public final int mMinBackgroundRadius;
    public final int mMinFlingVelocity;
    public final int mMinTranslationAmount;
    private Animator mSwipeAnimator;
    private View mTargetedView;
    public boolean mTouchSlopExeeded;
    public final int mTouchTargetSize;
    public float mTranslation;
    private VelocityTracker mVelocityTracker;
    private final KeyguardAffordanceHelper$materialBlurSettingObserver$1 materialBlurSettingObserver;
    private Matrix matrix;
    private final kotlin.Lazy maxDragDistancePx$delegate;
    private final kotlin.Lazy maxIconRadius$delegate;
    public boolean motionCancelled;
    private final NotificationShadeWindowView nswv;
    private final OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIController;
    public boolean pendingReleaseQuickAffordanceSurfaceOnAnimEnd;
    private SurfaceView quickAffordanceMirrorSurfaceView;
    private final Lazy quickAffordanceRepository;
    private View quickAffordanceSessionTarget;
    private SurfaceControlViewHost quickAffordanceSurfaceHost;
    private OplusQuickLaunchRTAnimator rtAnimator;
    public volatile float rtDragTranslationX;
    public volatile float rtDragTranslationY;
    private ScreenLifecycle screenLifecycle;
    private final ScreenLifecycle.Observer screenObserver;
    private ValueAnimator showAlphaAnimator;
    public boolean snapBackCompleteX;
    public boolean snapBackCompleteY;
    private volatile Animator snapBackRtAnimatorX;
    private volatile Animator snapBackRtAnimatorY;
    private COUISpringMotion snapBackSpringX;
    private COUISpringMotion snapBackSpringY;
    private String startAffordanceId;
    private final StateFlow startDragOverrideAlpha;
    private IconScaleSpringMode startIconScaleSpringMode;
    private COUISpringAnimation startIconTranslationSpring;
    private ValueAnimator surfaceFadeOutAnimator;
    private final float[] tmpFloat;
    public float translationOnDown;
    private WakefulnessLifecycle wakefulnessLifecycle;
    private final WakefulnessLifecycle.Observer wakefulnessLifecycleObserver;
    private final Lazy wallpaperAnimController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Callback {
        void onSwipingSnapBack(String str, boolean z, boolean z2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class IconScaleSpringMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IconScaleSpringMode[] $VALUES;
        public static final IconScaleSpringMode FOLLOW;
        public static final IconScaleSpringMode REBOUND;

        static {
            IconScaleSpringMode iconScaleSpringMode = new IconScaleSpringMode("FOLLOW", 0);
            FOLLOW = iconScaleSpringMode;
            IconScaleSpringMode iconScaleSpringMode2 = new IconScaleSpringMode("REBOUND", 1);
            REBOUND = iconScaleSpringMode2;
            IconScaleSpringMode[] iconScaleSpringModeArr = {iconScaleSpringMode, iconScaleSpringMode2};
            $VALUES = iconScaleSpringModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iconScaleSpringModeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static IconScaleSpringMode valueOf(String str) {
            return (IconScaleSpringMode) Enum.valueOf(IconScaleSpringMode.class, str);
        }

        public static IconScaleSpringMode[] values() {
            return (IconScaleSpringMode[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class LaunchBlurSpringMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LaunchBlurSpringMode[] $VALUES;
        public static final LaunchBlurSpringMode FOLLOW;
        public static final LaunchBlurSpringMode REBOUND;

        static {
            LaunchBlurSpringMode launchBlurSpringMode = new LaunchBlurSpringMode("FOLLOW", 0);
            FOLLOW = launchBlurSpringMode;
            LaunchBlurSpringMode launchBlurSpringMode2 = new LaunchBlurSpringMode("REBOUND", 1);
            REBOUND = launchBlurSpringMode2;
            LaunchBlurSpringMode[] launchBlurSpringModeArr = {launchBlurSpringMode, launchBlurSpringMode2};
            $VALUES = launchBlurSpringModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(launchBlurSpringModeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LaunchBlurSpringMode valueOf(String str) {
            return (LaunchBlurSpringMode) Enum.valueOf(LaunchBlurSpringMode.class, str);
        }

        public static LaunchBlurSpringMode[] values() {
            return (LaunchBlurSpringMode[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.KeyguardAffordanceHelper$startSnapBackSurfaceFadeOut$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ long $fadeOutDuration;
        public /* synthetic */ long $sessionId;
        public /* synthetic */ KeyguardAffordanceHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.surfaceFadeOutAnimator == null && this.this$0.isActiveQuickAffordanceSession(this.$sessionId, null)) {
                SurfaceControl quickAffordanceMirrorSurfaceControl = this.this$0.getQuickAffordanceMirrorSurfaceControl();
                if (quickAffordanceMirrorSurfaceControl != null) {
                    new SurfaceControl.Transaction().setAlpha(quickAffordanceMirrorSurfaceControl, 1.0f).apply();
                }
                KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                long j = this.$fadeOutDuration;
                final KeyguardAffordanceHelper keyguardAffordanceHelper2 = this.this$0;
                final long j2 = this.$sessionId;
                valueAnimatorOfFloat.setDuration(j);
                KeyguardAffordanceHelper$startSnapBackSurfaceFadeOut$2$2$1 keyguardAffordanceHelper$startSnapBackSurfaceFadeOut$2$2$1 = new KeyguardAffordanceHelper$startSnapBackSurfaceFadeOut$2$2$1();
                keyguardAffordanceHelper$startSnapBackSurfaceFadeOut$2$2$1.this$0 = keyguardAffordanceHelper2;
                keyguardAffordanceHelper$startSnapBackSurfaceFadeOut$2$2$1.$sessionId = j2;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(keyguardAffordanceHelper$startSnapBackSurfaceFadeOut$2$2$1);
                valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.KeyguardAffordanceHelper$startSnapBackSurfaceFadeOut$2$2$2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        super.onAnimationCancel(animator);
                        if (keyguardAffordanceHelper2.surfaceFadeOutAnimator == animator) {
                            keyguardAffordanceHelper2.surfaceFadeOutAnimator = null;
                        }
                        if (keyguardAffordanceHelper2.isActiveQuickAffordanceSession(j2, null)) {
                            keyguardAffordanceHelper2.releaseQuickAffordanceSurface(false);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (keyguardAffordanceHelper2.surfaceFadeOutAnimator == animator) {
                            keyguardAffordanceHelper2.surfaceFadeOutAnimator = null;
                        }
                        if (keyguardAffordanceHelper2.isActiveQuickAffordanceSession(j2, null)) {
                            keyguardAffordanceHelper2.releaseQuickAffordanceSurface(false);
                        }
                    }
                });
                valueAnimatorOfFloat.start();
                keyguardAffordanceHelper.surfaceFadeOutAnimator = valueAnimatorOfFloat;
            }
        }
    }

    /* renamed from: $r8$lambda$-n6A3wd-vJ4VqRGNd6OgaBDYJkQ, reason: not valid java name */
    public static Unit m10228$r8$lambda$n6A3wdvJ4VqRGNd6OgaBDYJkQ(KeyguardAffordanceHelper keyguardAffordanceHelper) {
        keyguardAffordanceHelper.snapBackSpringY = null;
        keyguardAffordanceHelper.snapBackRtAnimatorY = null;
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$YITv-1sMlevTO2hwgxwYEB68OLs, reason: not valid java name */
    public static Unit m10229$r8$lambda$YITv1sMlevTO2hwgxwYEB68OLs(KeyguardAffordanceHelper keyguardAffordanceHelper) {
        keyguardAffordanceHelper.snapBackSpringX = null;
        keyguardAffordanceHelper.snapBackRtAnimatorX = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.ContentObserver, com.oplus.systemui.keyguard.KeyguardAffordanceHelper$materialBlurSettingObserver$1] */
    public KeyguardAffordanceHelper(Context context, View view, String str, String str2, boolean z, Callback callback, OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl, Lazy lazy, Lazy lazy2, NotificationShadeWindowView notificationShadeWindowView, Lazy lazy3, Lazy lazy4) throws Resources.NotFoundException {
        this.context = context;
        this.keyguardBottomAreaView = view;
        this.startAffordanceId = str;
        this.endAffordanceId = str2;
        this.motionCancelled = z;
        this.callback = callback;
        this.oplusKeyguardStyleBaseUIController = oplusKeyguardStyleBaseUIControllerImpl;
        this.wallpaperAnimController = lazy;
        this.quickAffordanceRepository = lazy2;
        this.nswv = notificationShadeWindowView;
        this.keyguardViewMediator = lazy3;
        this.keyguardBottomAreaColorHelper = lazy4;
        int i = 0;
        this.mFlingEndListener = new KeyguardAffordanceHelper$mFlingEndListener$1(this, i);
        KeyguardAffordanceHelper$screenObserver$1 keyguardAffordanceHelper$screenObserver$1 = new KeyguardAffordanceHelper$screenObserver$1();
        keyguardAffordanceHelper$screenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenObserver = keyguardAffordanceHelper$screenObserver$1;
        final Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        ?? r0 = new ContentObserver(mainHandler) { // from class: com.oplus.systemui.keyguard.KeyguardAffordanceHelper$materialBlurSettingObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z2) {
                this.this$0.refreshMaterialBlurEnabled();
            }
        };
        this.materialBlurSettingObserver = r0;
        KeyguardAffordanceHelper$wakefulnessLifecycleObserver$1 keyguardAffordanceHelper$wakefulnessLifecycleObserver$1 = new KeyguardAffordanceHelper$wakefulnessLifecycleObserver$1();
        keyguardAffordanceHelper$wakefulnessLifecycleObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessLifecycleObserver = keyguardAffordanceHelper$wakefulnessLifecycleObserver$1;
        KeyguardAffordanceHelper$keyguardUpdateMonitorCallback$1 keyguardAffordanceHelper$keyguardUpdateMonitorCallback$1 = new KeyguardAffordanceHelper$keyguardUpdateMonitorCallback$1();
        keyguardAffordanceHelper$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = keyguardAffordanceHelper$keyguardUpdateMonitorCallback$1;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._startDragOverrideAlpha = MutableStateFlow;
        this.startDragOverrideAlpha = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._endDragOverrideAlpha = MutableStateFlow2;
        this.endDragOverrideAlpha = FlowKt.asStateFlow(MutableStateFlow2);
        this.tmpFloat = new float[9];
        this.matrix = new Matrix();
        this.dragIconState = new TransitionAnimator.State(0, 0, 0, 0, 0.0f, 0.0f, 0.0f, 127);
        KeyguardAffordanceHelper$$ExternalSyntheticLambda0 keyguardAffordanceHelper$$ExternalSyntheticLambda0 = new KeyguardAffordanceHelper$$ExternalSyntheticLambda0(i);
        keyguardAffordanceHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.maxIconRadius$delegate = LazyKt__LazyJVMKt.lazy(keyguardAffordanceHelper$$ExternalSyntheticLambda0);
        KeyguardAffordanceHelper$$ExternalSyntheticLambda0 keyguardAffordanceHelper$$ExternalSyntheticLambda02 = new KeyguardAffordanceHelper$$ExternalSyntheticLambda0(1);
        keyguardAffordanceHelper$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.maxDragDistancePx$delegate = LazyKt__LazyJVMKt.lazy(keyguardAffordanceHelper$$ExternalSyntheticLambda02);
        Paint paint = new Paint(1);
        paint.setColor(8421504);
        paint.setAlpha(51);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint.setMaskFilter(new BlurMaskFilter(80.0f, blur));
        this.backgroundPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(16777215);
        paint2.setAlpha(229);
        paint2.setStyle(style);
        paint2.setMaskFilter(new BlurMaskFilter(80.0f, blur));
        this.backgroundPaintActivated = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(4868167);
        paint3.setAlpha(200);
        paint3.setStyle(style);
        paint3.setMaskFilter(new BlurMaskFilter(80.0f, blur));
        this.backgroundPaintActivatedInverse = paint3;
        this.mMinFlingVelocity = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.mMinTranslationAmount = context.getResources().getDimensionPixelSize(R.dimen.keyguard_min_swipe_amount);
        this.mMinBackgroundRadius = context.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_min_background_radius);
        this.mTouchTargetSize = context.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_touch_target_size);
        this.affordanceIconHotAreaExtraDp = context.getResources().getDimensionPixelSize(R.dimen.affordance_icon_hot_area_extra_dp);
        context.getResources().getDimensionPixelSize(R.dimen.hint_grow_amount_sideways);
        this.mFlingAnimationUtils = new FlingAnimationUtils(context.getResources().getDisplayMetrics(), 0.4f);
        refreshMaterialBlurEnabled();
        try {
            context.getContentResolver().registerContentObserver(Settings.System.getUriFor(ANIMATION_BLUR_SWITCH_KEY), false, r0, -1);
        } catch (SecurityException e) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("register blur setting observer failed: ", e.getMessage(), TAG);
        }
        updateIcon(this.oplusKeyguardStyleBaseUIController.getStartButton(), 0.0f, 1.0f, false, false, true, false);
        updateIcon(this.oplusKeyguardStyleBaseUIController.getEndButton(), 0.0f, 1.0f, false, false, true, false);
        ScreenLifecycle screenLifecycle = (ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class);
        this.screenLifecycle = screenLifecycle;
        if (screenLifecycle != null) {
            screenLifecycle.addObserver(this.screenObserver);
        }
        WakefulnessLifecycle wakefulnessLifecycle = (WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class);
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        if (wakefulnessLifecycle != null) {
            wakefulnessLifecycle.addObserver(this.wakefulnessLifecycleObserver);
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        if (keyguardUpdateMonitor != null) {
            keyguardUpdateMonitor.registerCallback(this.keyguardUpdateMonitorCallback);
        }
        this.debugLogEnabled = SystemProperties.getBoolean("debug.anim.affordance", false);
    }

    public static final COUISpringAnimation access$getOrCreateAndConfigLaunchBlurSpring(KeyguardAffordanceHelper keyguardAffordanceHelper, LaunchBlurSpringMode launchBlurSpringMode) {
        Triple triple;
        Float fValueOf = Float.valueOf(0.01f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (keyguardAffordanceHelper.launchBlurSpringMode != launchBlurSpringMode) {
            COUISpringAnimation cOUISpringAnimation = keyguardAffordanceHelper.launchBlurRatioSpring;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.cancel();
            }
            keyguardAffordanceHelper.launchBlurRatioSpring = null;
        }
        COUISpringAnimation cOUISpringAnimation2 = keyguardAffordanceHelper.launchBlurRatioSpring;
        if (cOUISpringAnimation2 == null) {
            cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder());
            KeyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$1 keyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$1 = new KeyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$1();
            keyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$1.this$0 = keyguardAffordanceHelper;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addUpdateListener(keyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$1);
            KeyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$2 keyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$2 = new KeyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$2();
            keyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$2.this$0 = keyguardAffordanceHelper;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addEndListener(keyguardAffordanceHelper$getOrCreateAndConfigLaunchBlurSpring$spring$1$2);
            keyguardAffordanceHelper.launchBlurRatioSpring = cOUISpringAnimation2;
        }
        if (keyguardAffordanceHelper.launchBlurSpringMode == launchBlurSpringMode) {
            return cOUISpringAnimation2;
        }
        int iOrdinal = launchBlurSpringMode.ordinal();
        if (iOrdinal == 0) {
            triple = new Triple(Float.valueOf(0.3f), fValueOf2, fValueOf);
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            triple = new Triple(Float.valueOf(0.4f), fValueOf2, fValueOf);
        }
        float fFloatValue = ((Number) triple.component1()).floatValue();
        float fFloatValue2 = ((Number) triple.component2()).floatValue();
        float fFloatValue3 = ((Number) triple.component3()).floatValue();
        cOUISpringAnimation2.setSpring(new COUISpringForce().setBounce(fFloatValue2).setResponse(fFloatValue));
        cOUISpringAnimation2.setMinimumVisibleChange(fFloatValue3);
        cOUISpringAnimation2.setStartValue(keyguardAffordanceHelper.currentLaunchBlurRatio);
        keyguardAffordanceHelper.launchBlurSpringMode = launchBlurSpringMode;
        return cOUISpringAnimation2;
    }

    public static void applyDragIconMatrix$default(KeyguardAffordanceHelper keyguardAffordanceHelper, View view, Animator animator, int i) {
        Pair pair;
        Animator animator2 = (i & 2) != 0 ? null : animator;
        boolean z = (i & 4) == 0;
        SurfaceControl quickAffordanceMirrorSurfaceControl = keyguardAffordanceHelper.getQuickAffordanceMirrorSurfaceControl();
        if (quickAffordanceMirrorSurfaceControl == null) {
            return;
        }
        if (keyguardAffordanceHelper.dragIconWidth <= 0 || keyguardAffordanceHelper.dragIconHeight <= 0) {
            keyguardAffordanceHelper.dragIconWidth = view.getWidth();
            keyguardAffordanceHelper.dragIconHeight = view.getHeight();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("init drag icon size before matrix, width:", keyguardAffordanceHelper.dragIconWidth, keyguardAffordanceHelper.dragIconHeight, ", height:", "KeyguardAffordanceHelper-->"));
            }
        }
        if (keyguardAffordanceHelper.dragIconWidth <= 0 || keyguardAffordanceHelper.dragIconHeight <= 0) {
            return;
        }
        Object parent = view.getParent();
        if ((parent instanceof View ? (View) parent : null) != null) {
            pair = TuplesKt.to(Float.valueOf(view.getLeft()), Float.valueOf(view.getTop()));
        } else {
            view.getLocationOnScreen(new int[2]);
            pair = TuplesKt.to(Float.valueOf(r8[0]), Float.valueOf(r8[1]));
        }
        float mImageScale = view instanceof OplusLaunchableImageView ? ((OplusLaunchableImageView) view).getMImageScale() : keyguardAffordanceHelper.getImageScale(view);
        float paddingLeft = (keyguardAffordanceHelper.dragIconWidth / 2.0f) + view.getPaddingLeft();
        float paddingTop = (keyguardAffordanceHelper.dragIconHeight / 2.0f) + view.getPaddingTop();
        SurfaceView surfaceView = keyguardAffordanceHelper.quickAffordanceMirrorSurfaceView;
        int width = surfaceView != null ? surfaceView.getWidth() : 0;
        SurfaceView surfaceView2 = keyguardAffordanceHelper.quickAffordanceMirrorSurfaceView;
        int height = surfaceView2 != null ? surfaceView2.getHeight() : 0;
        float f = (width - keyguardAffordanceHelper.dragIconWidth) / 2.0f;
        float f2 = (height - keyguardAffordanceHelper.dragIconHeight) / 2.0f;
        keyguardAffordanceHelper.matrix.reset();
        keyguardAffordanceHelper.matrix.setScale(mImageScale, mImageScale, paddingLeft, paddingTop);
        keyguardAffordanceHelper.matrix.postTranslate((((Number) pair.getFirst()).floatValue() + keyguardAffordanceHelper.rtDragTranslationX) - (f * mImageScale), (((Number) pair.getSecond()).floatValue() + keyguardAffordanceHelper.rtDragTranslationY) - (f2 * mImageScale));
        int iRoundToInt = MathKt.roundToInt(f);
        if (iRoundToInt < 0) {
            iRoundToInt = 0;
        }
        int iRoundToInt2 = MathKt.roundToInt(f2);
        if (iRoundToInt2 < 0) {
            iRoundToInt2 = 0;
        }
        int width2 = view.getWidth() + iRoundToInt;
        if (width2 <= width) {
            width = width2;
        }
        int height2 = view.getHeight() + iRoundToInt2;
        if (height2 <= height) {
            height = height2;
        }
        Rect rect = new Rect(iRoundToInt, iRoundToInt2, width, height);
        float fMin = Math.min(view.getWidth(), view.getHeight()) / 2.0f;
        RectF rectF = new RectF(rect.left, rect.top, rect.right, rect.bottom);
        keyguardAffordanceHelper.matrix.mapRect(rectF);
        TransitionAnimator.State state = keyguardAffordanceHelper.dragIconState;
        state.setTop(MathKt.roundToInt(rectF.top));
        state.setBottom(MathKt.roundToInt(rectF.bottom));
        state.setLeft(MathKt.roundToInt(rectF.left));
        state.setRight(MathKt.roundToInt(rectF.right));
        state.setIconScale(mImageScale);
        if (keyguardAffordanceHelper.debugLogEnabled && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            TransitionAnimator.State state2 = keyguardAffordanceHelper.dragIconState;
            Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->".concat("calcCurrentDragIconState, dragIconState=" + new Rect(state2.getLeft(), state2.getTop(), state2.getRight(), state2.getBottom())));
        }
        if (quickAffordanceMirrorSurfaceControl.isValid()) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.setMatrix(quickAffordanceMirrorSurfaceControl, keyguardAffordanceHelper.matrix, keyguardAffordanceHelper.tmpFloat);
                transaction.setCrop(quickAffordanceMirrorSurfaceControl, rect);
                OplusSmoothCornerRadiusUtil.INSTANCE.applySmoothCornerRadius(transaction, quickAffordanceMirrorSurfaceControl, fMin, 2.0f);
                if (z) {
                    transaction.setAlpha(quickAffordanceMirrorSurfaceControl, 1.0f);
                }
                if (animator2 == null) {
                    transaction.apply();
                } else {
                    view.getViewRootImpl().mergeWithNextTransaction(transaction, OplusRenderNodeAnimator.getFrameNumber(animator2));
                }
                CloseableKt.closeFinally(transaction, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(transaction, th);
                    throw th2;
                }
            }
        }
    }

    public static Bundle callAcrossClassLoader(View view, String str, Bundle bundle) {
        try {
            Comm.CommDelegate commDelegate = Comm.Companion.get(view);
            if (commDelegate != null) {
                return commDelegate.call(str, bundle);
            }
            return null;
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM == null) {
                return null;
            }
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("invokeCrossClassLoader exception: ", thM.getMessage(), TAG);
            return null;
        }
    }

    public static Pair clampDragTranslationInParent(float f, float f2, View view) {
        if (view == null) {
            return TuplesKt.to(Float.valueOf(f), Float.valueOf(f2));
        }
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return TuplesKt.to(Float.valueOf(f), Float.valueOf(f2));
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        if (width <= 0 || height <= 0) {
            return TuplesKt.to(Float.valueOf(f), Float.valueOf(f2));
        }
        return TuplesKt.to(Float.valueOf(RangesKt___RangesKt.coerceIn(f, (-view.getLeft()) + (view.getWidth() / 2), (width - view.getRight()) - (view.getWidth() / 2))), Float.valueOf(RangesKt___RangesKt.coerceIn(f2, -view.getTop(), (height - view.getBottom()) - (view.getHeight() / 2))));
    }

    public static void forceResetButtonTranslation(View view) {
        if (view == null) {
            return;
        }
        view.animate().cancel();
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public static float getCurrentIconDragAbsTranslation(ImageView imageView) {
        if (imageView instanceof OplusLaunchableImageView) {
            return ((OplusLaunchableImageView) imageView).getDragAbsTranslation();
        }
        Bundle bundleCallAcrossClassLoader = callAcrossClassLoader(imageView, "getDragAbsTranslation", new Bundle());
        if (bundleCallAcrossClassLoader != null) {
            return bundleCallAcrossClassLoader.getFloat("absTranslation");
        }
        return 0.0f;
    }

    private final Pair<Float, Float> getCurrentVelocityVector() {
        Float fValueOf = Float.valueOf(0.0f);
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            return TuplesKt.to(fValueOf, fValueOf);
        }
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
        }
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        Float fValueOf2 = Float.valueOf(velocityTracker2 != null ? velocityTracker2.getXVelocity() : 0.0f);
        VelocityTracker velocityTracker3 = this.mVelocityTracker;
        return TuplesKt.to(fValueOf2, Float.valueOf(velocityTracker3 != null ? velocityTracker3.getYVelocity() : 0.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMaxDragDistancePx() {
        return ((Number) this.maxDragDistancePx$delegate.getValue()).intValue();
    }

    private final int getMaxIconRadius() {
        return ((Number) this.maxIconRadius$delegate.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SurfaceControl getQuickAffordanceBlurSurfaceControl() {
        SurfaceControlViewHost.SurfacePackage surfacePackage;
        SurfaceControlViewHost surfaceControlViewHost = this.quickAffordanceSurfaceHost;
        SurfaceControl surfaceControl = (surfaceControlViewHost == null || (surfacePackage = surfaceControlViewHost.getSurfacePackage()) == null) ? null : surfacePackage.getSurfaceControl();
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return null;
        }
        return surfaceControl;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void renderTargetToSurface$default(com.oplus.systemui.keyguard.KeyguardAffordanceHelper r9, android.view.View r10, boolean r11, android.animation.Animator r12, int r13) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.KeyguardAffordanceHelper.renderTargetToSurface$default(com.oplus.systemui.keyguard.KeyguardAffordanceHelper, android.view.View, boolean, android.animation.Animator, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSwipingInProgress(boolean z) {
        if (z != this.isSwipingInProgress) {
            this.isSwipingInProgress = z;
            Callback callback = this.callback;
            if (callback != null) {
                OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = ((OplusKeyguardBottomAreaController.InnerKeyguardAffordanceCallback) callback).this$0;
                if (!oplusKeyguardBottomAreaController.mIsLaunchTransitionRunning) {
                    oplusKeyguardBottomAreaController.notifyLaunchingAffordanceStateChanged();
                }
                if (z) {
                    ((IKeyguardTipsViewController) oplusKeyguardBottomAreaController.oplusKeyguardTipsViewController.get()).setVisibleForAffordanceSwipe(false);
                } else {
                    ((IKeyguardTipsViewController) oplusKeyguardBottomAreaController.oplusKeyguardTipsViewController.get()).setVisibleForAffordanceSwipe(true);
                }
            }
        }
    }

    public final void applyIconScaleSpringConfig(ImageView imageView, COUISpringAnimation cOUISpringAnimation, IconScaleSpringMode iconScaleSpringMode) {
        Triple triple;
        Float fValueOf = Float.valueOf(0.01f);
        Float fValueOf2 = Float.valueOf(0.45f);
        if ((imageView == this.oplusKeyguardStyleBaseUIController.getStartButton() ? this.startIconScaleSpringMode : imageView == this.oplusKeyguardStyleBaseUIController.getEndButton() ? this.endIconScaleSpringMode : this.fallbackIconScaleSpringMode) == iconScaleSpringMode) {
            return;
        }
        cOUISpringAnimation.cancel();
        int iOrdinal = iconScaleSpringMode.ordinal();
        if (iOrdinal == 0) {
            triple = new Triple(fValueOf2, fValueOf2, fValueOf);
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            triple = new Triple(fValueOf2, Float.valueOf(0.22f), fValueOf);
        }
        float fFloatValue = ((Number) triple.component1()).floatValue();
        float fFloatValue2 = ((Number) triple.component2()).floatValue();
        float fFloatValue3 = ((Number) triple.component3()).floatValue();
        cOUISpringAnimation.setSpring(new COUISpringForce().setResponse(fFloatValue).setBounce(fFloatValue2));
        cOUISpringAnimation.setMinimumVisibleChange(fFloatValue3);
        cOUISpringAnimation.setStartValue(getCurrentIconDragAbsTranslation(imageView));
        if (imageView == this.oplusKeyguardStyleBaseUIController.getStartButton()) {
            this.startIconScaleSpringMode = iconScaleSpringMode;
        } else if (imageView == this.oplusKeyguardStyleBaseUIController.getEndButton()) {
            this.endIconScaleSpringMode = iconScaleSpringMode;
        } else {
            this.fallbackIconScaleSpringMode = iconScaleSpringMode;
        }
    }

    public final void attachSurface(SurfaceControl surfaceControl, KeyguardAffordanceHelper$preNotifyCamera$1 keyguardAffordanceHelper$preNotifyCamera$1) {
        SurfaceControlViewHost surfaceControlViewHost = this.quickAffordanceSurfaceHost;
        if (surfaceControlViewHost == null) {
            return;
        }
        SurfaceControlViewHost.SurfacePackage surfacePackage = surfaceControlViewHost.getSurfacePackage();
        SurfaceControl surfaceControl2 = surfacePackage != null ? surfacePackage.getSurfaceControl() : null;
        SurfaceControl surfaceControl3 = this.nswv.getViewRootImpl().getSurfaceControl();
        SurfaceControl surfaceControl4 = surfaceControl == null ? surfaceControl3 : surfaceControl;
        if (surfaceControl2 == null || !surfaceControl2.isValid() || surfaceControl4 == null || !surfaceControl4.isValid()) {
            releaseQuickAffordanceSurface(false);
        } else if (surfaceControl == null) {
            OplusMultiLayerBlurManager oplusMultiLayerBlurManager = OplusMultiLayerBlurManager.INSTANCE;
            surfaceControl3.getClass();
            oplusMultiLayerBlurManager.attachQuickAffordanceLayer(surfaceControl2, surfaceControl3, keyguardAffordanceHelper$preNotifyCamera$1);
        }
    }

    public final void cancelAnimation(boolean z) {
        Animator animator = this.mSwipeAnimator;
        if (animator != null) {
            animator.cancel();
        }
        if (!z) {
            cancelDragFollowSprings();
        }
        cancelDragThrowAnimator(false);
        COUISpringAnimation cOUISpringAnimation = this.startIconTranslationSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.endIconTranslationSpring;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        COUISpringAnimation cOUISpringAnimation3 = this.fallbackIconTranslationSpring;
        if (cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.cancel();
        }
        this.startIconTranslationSpring = null;
        this.endIconTranslationSpring = null;
        this.fallbackIconTranslationSpring = null;
        this.startIconScaleSpringMode = null;
        this.endIconScaleSpringMode = null;
        this.fallbackIconScaleSpringMode = null;
        cancelSnapBackSprings();
    }

    public final void cancelDragFollowSprings() {
        Animator animator = this.dragFollowRtAnimatorX;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.dragFollowRtAnimatorY;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.dragFollowRtAnimatorX = null;
        this.dragFollowRtAnimatorY = null;
        COUISpringMotion cOUISpringMotion = this.dragFollowSpringX;
        if (cOUISpringMotion != null) {
            cOUISpringMotion.cancel();
        }
        COUISpringMotion cOUISpringMotion2 = this.dragFollowSpringY;
        if (cOUISpringMotion2 != null) {
            cOUISpringMotion2.cancel();
        }
        this.dragFollowSpringX = null;
        this.dragFollowSpringY = null;
        this.snapBackCompleteX = false;
        this.snapBackCompleteY = false;
        this.dragXUpdated = false;
        this.dragYUpdated = false;
        this.dragXDone = false;
        this.dragYDone = false;
        this.hasShownOriginalViewEarly = false;
    }

    public final void cancelDragThrowAnimator(boolean z) {
        Animator animator = this.dragThrowRtAnimatorX;
        if (animator != null) {
            animator.cancel();
        }
        this.dragThrowRtAnimatorX = null;
        Animator animator2 = this.dragThrowRtAnimatorY;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.dragThrowRtAnimatorY = null;
        if (z) {
            this.iconAnimationVelocity = null;
        }
    }

    public final void cancelSnapBackSprings() {
        COUISpringMotion cOUISpringMotion = this.snapBackSpringX;
        if (cOUISpringMotion != null) {
            cOUISpringMotion.cancel();
        }
        COUISpringMotion cOUISpringMotion2 = this.snapBackSpringY;
        if (cOUISpringMotion2 != null) {
            cOUISpringMotion2.cancel();
        }
        this.snapBackSpringX = null;
        this.snapBackSpringY = null;
        cancelSurfaceFadeOut();
        this.dragXUpdated = false;
        this.dragYUpdated = false;
        this.dragXDone = false;
        this.dragYDone = false;
        this.hasShownOriginalViewEarly = false;
    }

    public final void cancelSurfaceFadeOut() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->cancelSurfaceFadeOut");
        }
        ValueAnimator valueAnimator = this.surfaceFadeOutAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.surfaceFadeOutAnimator = null;
    }

    public final void clearLaunchAnimView() {
        this.mLaunchAnimView = null;
    }

    public final void clearLaunchAnimViewAndCleanSurface(boolean z) {
        this.clearForShowBouncer = z;
        if (!z) {
            this.isLaunchingQuickAffordanceApp = false;
            return;
        }
        boolean z2 = this.isLaunchingQuickAffordanceApp;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("clearLaunchAnimViewAndCleanSurface bouncerIsOrWillBeShowing=", " shouldFadeOutForAppLaunch=", "KeyguardAffordanceHelper-->", z, z2));
        }
        this.mLaunchAnimView = null;
        if (z2) {
            startSnapBackSurfaceFadeOut(200L);
        } else {
            releaseQuickAffordanceSurface(false);
            cancelDragFollowSprings();
            cancelSnapBackSprings();
        }
        forceResetAffordanceButtonTranslation$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic();
    }

    public final COUISpringMotion createAndStartSnapBackSpring(View view, COUIProperty cOUIProperty, float f, float f2, Function0 function0) {
        Float fValueOf = Float.valueOf(0.28f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->SnapBack createAndStartSnapBackSpring");
        }
        RtCOUIPropertyTransX.Companion companion = RtCOUIPropertyTransX.Companion;
        Pair pair = Intrinsics.areEqual(cOUIProperty, companion.getInstance()) ? TuplesKt.to(Float.valueOf(0.65f), fValueOf) : TuplesKt.to(Float.valueOf(0.45f), fValueOf);
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        long j = this.activeQuickAffordanceSessionId;
        COUISpringMotion cOUISpringMotion = new COUISpringMotion(view, cOUIProperty, 0);
        cOUISpringMotion.getSpring().setResponse(fFloatValue);
        cOUISpringMotion.getSpring().setBounce(fFloatValue2);
        cOUISpringMotion.getSpring().setBlendDuration(200.0f);
        KeyguardAffordanceHelper$createAndStartSnapBackSpring$2$1 keyguardAffordanceHelper$createAndStartSnapBackSpring$2$1 = new KeyguardAffordanceHelper$createAndStartSnapBackSpring$2$1();
        keyguardAffordanceHelper$createAndStartSnapBackSpring$2$1.this$0 = this;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$2$1.$sessionId = j;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$2$1.$view = view;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$2$1.$onEnd = function0;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$2$1.$property = cOUIProperty;
        VarHandle.storeStoreFence();
        cOUISpringMotion.addEndListener(keyguardAffordanceHelper$createAndStartSnapBackSpring$2$1);
        KeyguardAffordanceHelper$createAndStartSnapBackSpring$2$2 keyguardAffordanceHelper$createAndStartSnapBackSpring$2$2 = new KeyguardAffordanceHelper$createAndStartSnapBackSpring$2$2();
        keyguardAffordanceHelper$createAndStartSnapBackSpring$2$2.this$0 = this;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$2$2.$sessionId = j;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$2$2.$view = view;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$2$2.$property = cOUIProperty;
        VarHandle.storeStoreFence();
        cOUISpringMotion.addUpdateListener(keyguardAffordanceHelper$createAndStartSnapBackSpring$2$2);
        KeyguardAffordanceHelper$createAndStartSnapBackSpring$3$1 keyguardAffordanceHelper$createAndStartSnapBackSpring$3$1 = new KeyguardAffordanceHelper$createAndStartSnapBackSpring$3$1();
        keyguardAffordanceHelper$createAndStartSnapBackSpring$3$1.this$0 = this;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$3$1.$sessionId = j;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$3$1.$view = view;
        keyguardAffordanceHelper$createAndStartSnapBackSpring$3$1.$property = cOUIProperty;
        VarHandle.storeStoreFence();
        if (!cOUISpringMotion.mLogicallyCompleteListeners.contains(keyguardAffordanceHelper$createAndStartSnapBackSpring$3$1)) {
            cOUISpringMotion.mLogicallyCompleteListeners.add(keyguardAffordanceHelper$createAndStartSnapBackSpring$3$1);
        }
        cOUISpringMotion.setStartValue(f);
        cOUISpringMotion.setStartVelocity(f2);
        Animator animatorCreateRtAnimator = OplusRenderNodeAnimator.createRtAnimator(new OplusKgdSpringMotionTarget(cOUISpringMotion), view);
        animatorCreateRtAnimator.start();
        if (cOUIProperty.equals(companion.getInstance())) {
            this.snapBackRtAnimatorX = animatorCreateRtAnimator;
            return cOUISpringMotion;
        }
        this.snapBackRtAnimatorY = animatorCreateRtAnimator;
        return cOUISpringMotion;
    }

    public final void drawIconForTransaction(View view, Canvas canvas) {
        Drawable drawable;
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        if (imageView == null) {
            return;
        }
        Drawable drawable2 = imageView.getDrawable();
        LayerDrawable layerDrawable = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
        if ((layerDrawable == null || (drawable = layerDrawable.getDrawable(2)) == null) && (drawable = imageView.getDrawable()) == null) {
            return;
        }
        ImageView imageView2 = (ImageView) view;
        boolean zIsActivated = imageView2.isActivated();
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), zIsActivated ? ((OplusKeyguardBottomAreaColorHelper) this.keyguardBottomAreaColorHelper.get()).getIsLightScene() ? this.backgroundPaintActivatedInverse : this.backgroundPaintActivated : this.backgroundPaint);
        int width = imageView2.getWidth();
        if (!zIsActivated) {
            width /= 2;
        }
        int height = imageView2.getHeight();
        if (!zIsActivated) {
            height /= 2;
        }
        if (width <= 0 || height <= 0) {
            return;
        }
        float width2 = (canvas.getWidth() - width) / 2.0f;
        float height2 = (canvas.getHeight() - height) / 2.0f;
        Drawable.Callback callback = drawable.getCallback();
        int alpha = drawable.getAlpha();
        Rect rect = new Rect(drawable.getBounds());
        try {
            drawable.setCallback(null);
            drawable.setAlpha(255);
            int iSave = canvas.save();
            canvas.translate(width2, height2);
            try {
                drawable.setBounds(0, 0, width, height);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
                drawable.setBounds(rect);
                drawable.setAlpha(alpha);
                drawable.setCallback(callback);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        } catch (Throwable th2) {
            drawable.setBounds(rect);
            drawable.setAlpha(alpha);
            drawable.setCallback(callback);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void endMotion(float r17, float r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.KeyguardAffordanceHelper.endMotion(float, float, boolean):void");
    }

    public final void forceFinishQuickAffordanceSession() {
        Animator animator = this.mSwipeAnimator;
        if (animator != null) {
            animator.removeListener(this.mFlingEndListener);
        }
        if (this.mTargetedView == null && this.mLaunchAnimView == null && this.mTranslation == 0.0f) {
            cancelAnimation(false);
            setTranslation(0.0f, true, false);
        } else {
            reset(false, false);
        }
        this.mSwipeAnimator = null;
        this.mTranslation = 0.0f;
        this.translationOnDown = 0.0f;
        cancelSurfaceFadeOut();
        ValueAnimator valueAnimator = this.showAlphaAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.showAlphaAnimator = null;
        releaseQuickAffordanceSurface(false);
        this.mTargetedView = null;
        this.mLaunchAnimView = null;
        setSwipingInProgress(false);
        this.isVibrated = false;
    }

    public final void forceResetAffordanceButtonTranslation$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->forceResetAffordanceButtonTranslation");
        }
        Animator animator = this.snapBackRtAnimatorX;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.snapBackRtAnimatorY;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.snapBackRtAnimatorX = null;
        this.snapBackRtAnimatorY = null;
        setTranslation(0.0f, true, false);
        cancelSnapBackSprings();
        cancelDragFollowSprings();
        cancelDragThrowAnimator(true);
        forceResetButtonTranslation(this.oplusKeyguardStyleBaseUIController.getStartButton());
        forceResetButtonTranslation(this.oplusKeyguardStyleBaseUIController.getEndButton());
    }

    public final int getAffordancePaddingBottom(View view) {
        Object objM10817constructorimpl;
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        int iDp2px = companion.dp2px(this.context, 86.0f);
        try {
            Comm.CommDelegate commDelegate = Comm.Companion.get(view);
            Bundle bundleCall = commDelegate != null ? commDelegate.call("getAffordancePaddingBottom", null) : null;
            iDp2px = bundleCall != null ? bundleCall.getInt("paddingBottom") : companion.dp2px(this.context, 86.0f);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->".concat("getAffordancePaddingBottom paddingBottom: " + iDp2px));
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getAffordancePaddingBottom exception: ", thM10818exceptionOrNullimpl.getMessage(), TAG);
        }
        return iDp2px;
    }

    public final StateFlow getEndDragOverrideAlpha() {
        return this.endDragOverrideAlpha;
    }

    public final Pair<Float, Float> getIconAnimationVelocity() {
        return this.iconAnimationVelocity;
    }

    public final View getIconAtPosition(float f, float f2) {
        KeyguardAffordanceHelper keyguardAffordanceHelper;
        float f3;
        float f4;
        boolean z = ListPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1;
        ImageView startButton = this.oplusKeyguardStyleBaseUIController.getStartButton();
        if (startButton == null || !startButton.isShown() || startButton.getAlpha() == 0.0f) {
            keyguardAffordanceHelper = this;
            f3 = f;
            f4 = f2;
        } else {
            keyguardAffordanceHelper = this;
            f3 = f;
            f4 = f2;
            if (keyguardAffordanceHelper.isOnIcon(this.oplusKeyguardStyleBaseUIController.getStartButton(), f3, f4, true, z)) {
                return keyguardAffordanceHelper.oplusKeyguardStyleBaseUIController.getStartButton();
            }
        }
        ImageView endButton = keyguardAffordanceHelper.oplusKeyguardStyleBaseUIController.getEndButton();
        if (endButton != null && endButton.isShown() && endButton.getAlpha() != 0.0f && keyguardAffordanceHelper.isOnIcon(keyguardAffordanceHelper.oplusKeyguardStyleBaseUIController.getEndButton(), f3, f4, false, z)) {
            return keyguardAffordanceHelper.oplusKeyguardStyleBaseUIController.getEndButton();
        }
        return null;
    }

    public final Rect getIconCurrentRect(View view) {
        try {
            Comm.CommDelegate commDelegate = Comm.Companion.get(view);
            Bundle bundleCall = commDelegate != null ? commDelegate.call("getIconCurrentRect", null) : null;
            int i = bundleCall != null ? bundleCall.getInt("left") : 0;
            int i2 = bundleCall != null ? bundleCall.getInt("top") : 0;
            int i3 = bundleCall != null ? bundleCall.getInt("right") : 0;
            int i4 = bundleCall != null ? bundleCall.getInt("bottom") : 0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->".concat("getIconCurrentRect left: " + i + ", top: " + i2 + ", right: " + i3 + ", bottom: " + i4));
            }
            return new Rect(i, i2, i3, i4);
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getIconCurrentRect exception: ", thM.getMessage(), TAG);
            }
            return new Rect();
        }
    }

    public final Rect getIconOriginRect(View view) {
        try {
            Comm.CommDelegate commDelegate = Comm.Companion.get(view);
            Bundle bundleCall = commDelegate != null ? commDelegate.call("getIconOriginRect", null) : null;
            int i = bundleCall != null ? bundleCall.getInt("left") : 0;
            int i2 = bundleCall != null ? bundleCall.getInt("top") : 0;
            int i3 = bundleCall != null ? bundleCall.getInt("right") : 0;
            int i4 = bundleCall != null ? bundleCall.getInt("bottom") : 0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->".concat("getIconOriginRect left: " + i + ", top: " + i2 + ", right: " + i3 + ", bottom: " + i4));
            }
            return new Rect(i, i2, i3, i4);
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getIconOriginRect exception: ", thM.getMessage(), TAG);
            }
            return new Rect();
        }
    }

    public final Rect getIconTranslatedRect(View view, int i) {
        Bundle bundleCall;
        try {
            Comm.CommDelegate commDelegate = Comm.Companion.get(view);
            if (commDelegate != null) {
                Bundle bundle = new Bundle();
                bundle.putInt(ItemInfo.KEY_VIEW_TYPE, i);
                bundleCall = commDelegate.call("getIconTranslatedRect", bundle);
            } else {
                bundleCall = null;
            }
            int i2 = bundleCall != null ? bundleCall.getInt("left") : 0;
            int i3 = bundleCall != null ? bundleCall.getInt("top") : 0;
            int i4 = bundleCall != null ? bundleCall.getInt("right") : 0;
            int i5 = bundleCall != null ? bundleCall.getInt("bottom") : 0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->".concat("getIconTranslatedRect left: " + i2 + ", top: " + i3 + ", right: " + i4 + ", bottom: " + i5));
            }
            return new Rect(i2, i3, i4, i5);
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getIconTranslatedRect exception: ", thM.getMessage(), TAG);
            }
            return new Rect();
        }
    }

    public final float getImageScale(View view) {
        Bundle bundleCallAcrossClassLoader = callAcrossClassLoader(view, "getImageScale", null);
        if (bundleCallAcrossClassLoader != null) {
            return bundleCallAcrossClassLoader.getFloat("imageScale");
        }
        return 1.0f;
    }

    public final View getLaunchAnimView() {
        return this.mLaunchAnimView;
    }

    public final COUISpringMotion getOrCreateDragFollowSpring(View view, COUIProperty cOUIProperty, float f) {
        boolean zAreEqual = Intrinsics.areEqual(cOUIProperty, RtCOUIPropertyTransX.Companion.getInstance());
        COUISpringMotion cOUISpringMotion = zAreEqual ? this.dragFollowSpringX : this.dragFollowSpringY;
        if (cOUISpringMotion != null) {
            return cOUISpringMotion;
        }
        long j = this.activeQuickAffordanceSessionId;
        COUISpringMotion cOUISpringMotion2 = new COUISpringMotion(view, cOUIProperty);
        cOUISpringMotion2.setSpring(new COUISpringForce().setBounce(0.14f).setResponse(0.15f).setBlendDuration(200.0f).setFinalPosition(f));
        KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1 keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1 = new KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1();
        keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1.this$0 = this;
        keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1.$sessionId = j;
        keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1.$view = view;
        keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1.$isX = zAreEqual;
        VarHandle.storeStoreFence();
        cOUISpringMotion2.addUpdateListener(keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1);
        KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$2 keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$2 = new KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$2();
        keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$2.this$0 = this;
        keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$2.$sessionId = j;
        keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$2.$view = view;
        keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$2.$isX = zAreEqual;
        VarHandle.storeStoreFence();
        cOUISpringMotion2.addEndListener(keyguardAffordanceHelper$getOrCreateDragFollowSpring$1$2);
        if (zAreEqual) {
            this.dragFollowSpringX = cOUISpringMotion2;
            return cOUISpringMotion2;
        }
        this.dragFollowSpringY = cOUISpringMotion2;
        return cOUISpringMotion2;
    }

    public final SurfaceControl getQuickAffordanceMirrorSurfaceControl() {
        SurfaceControlViewHost.SurfacePackage surfacePackage;
        SurfaceControlViewHost surfaceControlViewHost = this.quickAffordanceSurfaceHost;
        SurfaceControl surfaceControl = (surfaceControlViewHost == null || (surfacePackage = surfaceControlViewHost.getSurfacePackage()) == null) ? null : surfacePackage.getSurfaceControl();
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return null;
        }
        return surfaceControl;
    }

    public final SurfaceView getQuickAffordanceMirrorSurfaceView() {
        return this.quickAffordanceMirrorSurfaceView;
    }

    public final OplusQuickLaunchRTAnimator getRtAnimator() {
        return this.rtAnimator;
    }

    public final StateFlow getStartDragOverrideAlpha() {
        return this.startDragOverrideAlpha;
    }

    public final TransitionAnimator.State getStateForInherit() {
        cancelDragFollowSprings();
        this.isSeamlessAnim = true;
        return this.dragIconState;
    }

    public final void hideOriginalTargetView() {
        Float fValueOf = Float.valueOf(0.001f);
        if (ScrimUtil.isLowGaussianLevel(this.context, false)) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->hideOriginalTargetView");
        }
        if (!isActiveQuickAffordanceSession(this.activeQuickAffordanceSessionId, this.quickAffordanceSessionTarget)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->hideOriginalTargetView, return");
                return;
            }
            return;
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        KeyguardAffordanceHelper$preNotifyCamera$1 keyguardAffordanceHelper$preNotifyCamera$1 = new KeyguardAffordanceHelper$preNotifyCamera$1(1);
        keyguardAffordanceHelper$preNotifyCamera$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnAnimThread(keyguardAffordanceHelper$preNotifyCamera$1);
        View view = this.mTargetedView;
        if (view == null) {
            return;
        }
        if (view.equals(this.oplusKeyguardStyleBaseUIController.getStartButton())) {
            this._startDragOverrideAlpha.setValue(fValueOf);
        } else if (view.equals(this.oplusKeyguardStyleBaseUIController.getEndButton())) {
            this._endDragOverrideAlpha.setValue(fValueOf);
        }
    }

    public final boolean isActiveQuickAffordanceSession(long j, View view) {
        if (j != this.activeQuickAffordanceSessionId) {
            return false;
        }
        return view == null || this.quickAffordanceSessionTarget == view;
    }

    public final boolean isCameraTargetedView() {
        if (this.mTargetedView == this.oplusKeyguardStyleBaseUIController.getStartButton() && Intrinsics.areEqual(this.startAffordanceId, "camera")) {
            return true;
        }
        return this.mTargetedView == this.oplusKeyguardStyleBaseUIController.getEndButton() && Intrinsics.areEqual(this.endAffordanceId, "camera");
    }

    public final boolean isEndAnimView(View view) {
        return view == this.oplusKeyguardStyleBaseUIController.getEndButton();
    }

    public final boolean isOnIcon(View view, float f, float f2, boolean z, boolean z2) {
        if (view == null) {
            return false;
        }
        float f3 = this.context.getResources().getDisplayMetrics().widthPixels;
        int i = this.affordanceIconHotAreaExtraDp;
        if (z != z2) {
            float y = view.getY() - i;
            float x = view.getX() + view.getWidth();
            float y2 = view.getY() + view.getHeight() + i;
            boolean z3 = f >= 0.0f && f <= x && f2 >= y && f2 <= y2;
            logHotAreaRect("left", z, z2, 0.0f, y, x, y2, f, f2, z3);
            return z3;
        }
        float x2 = view.getX();
        float y3 = view.getY() - i;
        float y4 = view.getY() + view.getHeight() + i;
        boolean z4 = f >= x2 && f <= f3 && f2 >= y3 && f2 <= y4;
        logHotAreaRect("right", z, z2, x2, y3, f3, y4, f, f2, z4);
        return z4;
    }

    public final void logHotAreaRect(String str, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, float f6, boolean z3) {
        if (this.oplusKeyguardStyleBaseUIController.mDebugAffordanceLog && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("hotArea rect (", str, ") isStart=", z, " isRtl=");
            sbM.append(z2);
            sbM.append(" Rect(");
            sbM.append(f);
            sbM.append(", ");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f2, ", ", f3, ", ");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f4, ") touch(", f5, ", ");
            sbM.append(f6);
            sbM.append(") result=");
            sbM.append(z3);
            Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->".concat(sbM.toString()));
        }
    }

    public final void markDragUpdateAndMaybeRender(View view, int i, boolean z, boolean z2, Animator animator) {
        if (i == 1) {
            this.dragXUpdated = !z;
            if (z) {
                this.dragXDone = true;
            }
        } else if (i == 2) {
            this.dragYUpdated = !z;
            if (z) {
                this.dragYDone = true;
            }
        }
        if (this.dragXUpdated || this.dragXDone) {
            if (this.dragYUpdated || this.dragYDone) {
                this.dragXUpdated = false;
                this.dragYUpdated = false;
                renderTargetToSurface$default(this, view, z2, animator, 2);
            }
        }
    }

    public final void onAffordanceActivationChanged(View view) {
        SurfaceView surfaceView;
        SurfaceHolder holder;
        if (view == null || (surfaceView = this.quickAffordanceMirrorSurfaceView) == null || (holder = surfaceView.getHolder()) == null) {
            return;
        }
        long j = this.activeQuickAffordanceSessionId;
        if (this.quickAffordanceSessionTarget == view && holder.getSurface().isValid()) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            KeyguardAffordanceHelper$renderTargetToSurface$1 keyguardAffordanceHelper$renderTargetToSurface$1 = new KeyguardAffordanceHelper$renderTargetToSurface$1(1);
            keyguardAffordanceHelper$renderTargetToSurface$1.this$0 = this;
            keyguardAffordanceHelper$renderTargetToSurface$1.$sessionId = j;
            keyguardAffordanceHelper$renderTargetToSurface$1.$target = view;
            keyguardAffordanceHelper$renderTargetToSurface$1.$holder = holder;
            VarHandle.storeStoreFence();
            companion.runOnAnimThread(keyguardAffordanceHelper$renderTargetToSurface$1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.KeyguardAffordanceHelper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void onTransitionAnimationEnd(boolean z) {
        boolean z2 = this.isSeamlessAnim;
        this.isSeamlessAnim = false;
        this.isLaunchingQuickAffordanceApp = false;
        boolean z3 = z || this.pendingReleaseQuickAffordanceSurfaceOnAnimEnd;
        this.pendingReleaseQuickAffordanceSurfaceOnAnimEnd = false;
        if ((this.rtDragTranslationX != 0.0f || this.isTouching) && z2) {
            return;
        }
        if (z3) {
            releaseQuickAffordanceSurface(false);
        }
        resetDragTranslation(false, false);
        this.mTargetedView = null;
        this.isStartWithWindow = false;
    }

    public final void playIconLaunchAnimation() {
        View view = this.mTargetedView;
        this.mLaunchAnimView = view;
        if (view == this.oplusKeyguardStyleBaseUIController.getStartButton()) {
            KeyguardQuickAffordanceConfig config = ((KeyguardQuickAffordanceRepository) this.quickAffordanceRepository.get()).getConfig(this.startAffordanceId);
            if (config == null || !config.getOnTriggeredWithKeyguardExit()) {
                return;
            }
        } else {
            if (view != this.oplusKeyguardStyleBaseUIController.getEndButton()) {
                return;
            }
            KeyguardQuickAffordanceConfig config2 = ((KeyguardQuickAffordanceRepository) this.quickAffordanceRepository.get()).getConfig(this.endAffordanceId);
            if (config2 == null || !config2.getOnTriggeredWithKeyguardExit()) {
                return;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->resetTriggeredAffordanceLaunch");
        }
        cancelAnimation(true);
        setTranslation(0.0f, true, true);
        resetDragTranslation(true, true);
        this.motionCancelled = true;
        Callback callback = this.callback;
        if (callback != null) {
            ((OplusKeyguardBottomAreaController.InnerKeyguardAffordanceCallback) callback).onSwipingAborted(this.isSwipingInProgress);
        }
        setSwipingInProgress(false);
        this.isVibrated = false;
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        KeyguardAffordanceHelper$preNotifyCamera$1 keyguardAffordanceHelper$preNotifyCamera$1 = new KeyguardAffordanceHelper$preNotifyCamera$1(4);
        keyguardAffordanceHelper$preNotifyCamera$1.this$0 = this;
        VarHandle.storeStoreFence();
        mainHandler.post(keyguardAffordanceHelper$preNotifyCamera$1);
    }

    public final void refreshMaterialBlurEnabled() {
        boolean z = false;
        try {
            if (Settings.System.getIntForUser(this.context.getContentResolver(), ANIMATION_BLUR_SWITCH_KEY, 0, KeyguardUpdateMonitor.getCurrentUser()) == 1) {
                z = true;
            }
        } catch (SecurityException unused) {
        }
        this.isMaterialBlurEnabled = z;
    }

    public final void release() {
        ScreenLifecycle screenLifecycle = this.screenLifecycle;
        if (screenLifecycle != null) {
            screenLifecycle.removeObserver(this.screenObserver);
        }
        this.screenLifecycle = null;
        WakefulnessLifecycle wakefulnessLifecycle = this.wakefulnessLifecycle;
        if (wakefulnessLifecycle != null) {
            wakefulnessLifecycle.removeObserver(this.wakefulnessLifecycleObserver);
        }
        this.wakefulnessLifecycle = null;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        if (keyguardUpdateMonitor != null) {
            keyguardUpdateMonitor.removeCallback(this.keyguardUpdateMonitorCallback);
        }
        this.keyguardUpdateMonitor = null;
        this.context.getContentResolver().unregisterContentObserver(this.materialBlurSettingObserver);
    }

    public final void releaseQuickAffordanceSurface(boolean z) {
        boolean z2;
        if (this.isSeamlessAnim && !(z2 = this.clearForShowBouncer) && !z) {
            OlockStateUtil$$ExternalSyntheticOutline0.m("keep surface, clearForShowBouncer=", ", isKeyguardGone=", TAG, z2, z);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->releaseQuickAffordanceSurface");
        }
        resetLaunchBlurSpringAndApplyDefault(false);
        SurfaceControlViewHost surfaceControlViewHost = this.quickAffordanceSurfaceHost;
        if (surfaceControlViewHost != null) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            KeyguardAffordanceHelper$preNotifyCamera$1 keyguardAffordanceHelper$preNotifyCamera$1 = new KeyguardAffordanceHelper$preNotifyCamera$1(6);
            keyguardAffordanceHelper$preNotifyCamera$1.this$0 = surfaceControlViewHost;
            VarHandle.storeStoreFence();
            companion.postOnMainThread(keyguardAffordanceHelper$preNotifyCamera$1);
        }
        this.quickAffordanceSurfaceHost = null;
        this.quickAffordanceMirrorSurfaceView = null;
        this.quickAffordanceSessionTarget = null;
        this.hasDrawDragIcon = false;
        this.hasRedrawnForSnapBack = false;
        this.hasDrawSeamlessIcon = false;
        this.hasShownOriginalViewEarly = false;
        this.dragIconHeight = 0;
        this.dragIconWidth = 0;
        TransitionAnimator.State state = this.dragIconState;
        state.setTop(0);
        state.setBottom(0);
        state.setLeft(0);
        state.setRight(0);
        state.setIconScale(1.0f);
        cancelSurfaceFadeOut();
        ValueAnimator valueAnimator = this.showAlphaAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.showAlphaAnimator = null;
        showOriginalTargetView(false);
    }

    public final void reset(boolean z, boolean z2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("reset animate:", ", inheritFromFollowSpring:", "KeyguardAffordanceHelper-->", z, z2));
        }
        cancelAnimation(z2);
        setTranslation(0.0f, true, z);
        resetDragTranslation(z, z2);
        this.motionCancelled = true;
        this.mTargetedView = null;
        Callback callback = this.callback;
        if (callback != null) {
            ((OplusKeyguardBottomAreaController.InnerKeyguardAffordanceCallback) callback).onSwipingAborted(this.isSwipingInProgress);
        }
        setSwipingInProgress(false);
        Callback callback2 = this.callback;
        if (callback2 != null) {
            ((OplusKeyguardBottomAreaController.InnerKeyguardAffordanceCallback) callback2).reset();
        }
        this.isVibrated = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.oplus.systemui.keyguard.KeyguardAffordanceHelper] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resetDragTranslation(boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.KeyguardAffordanceHelper.resetDragTranslation(boolean, boolean):void");
    }

    public final void resetLaunchBlurSpringAndApplyDefault(boolean z) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        KeyguardAffordanceHelper$preNotifyCamera$1 keyguardAffordanceHelper$preNotifyCamera$1 = new KeyguardAffordanceHelper$preNotifyCamera$1(3);
        keyguardAffordanceHelper$preNotifyCamera$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.postOnMainThread(keyguardAffordanceHelper$preNotifyCamera$1);
        this.launchBlurSpringMode = null;
        this.currentLaunchBlurRatio = 0.0f;
        if (z) {
            KeyguardAffordanceHelper$applyLaunchBlur$1 keyguardAffordanceHelper$applyLaunchBlur$1 = new KeyguardAffordanceHelper$applyLaunchBlur$1();
            keyguardAffordanceHelper$applyLaunchBlur$1.this$0 = this;
            keyguardAffordanceHelper$applyLaunchBlur$1.$blurRadius = 0;
            keyguardAffordanceHelper$applyLaunchBlur$1.$scale = 1.0f;
            VarHandle.storeStoreFence();
            companion.postOnMainThread(keyguardAffordanceHelper$applyLaunchBlur$1);
        }
    }

    public final void seamlessAnimDraw(View view) {
        if (view == null || view != this.mTargetedView) {
            return;
        }
        renderTargetToSurface$default(this, view, false, null, 12);
    }

    public final void setAnimatorState(View view, TransitionAnimator.State state) {
        if (state == null) {
            callAcrossClassLoader(view, "cleraAnimatorState", new Bundle());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("left", state.getLeft());
        bundle.putInt("top", state.getTop());
        bundle.putInt("right", state.getRight());
        bundle.putInt("bottom", state.getBottom());
        bundle.putFloat("topCornerRadius", state.getTopCornerRadius());
        bundle.putFloat("bottomCornerRadius", state.getBottomCornerRadius());
        callAcrossClassLoader(view, "setAnimatorState", bundle);
    }

    public final void setIconAnimationVelocity(Pair<Float, Float> pair) {
        this.iconAnimationVelocity = pair;
    }

    public final void setImageAlpha(View view, float f, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putFloat("alpha", f);
        bundle.putBoolean("animate", z);
        callAcrossClassLoader(view, "setImageAlpha", bundle);
    }

    public final void setImageScale(View view, float f, boolean z, float f2, float f3) {
        Bundle bundle = new Bundle();
        bundle.putFloat("imageScale", f);
        bundle.putBoolean("animate", z);
        bundle.putFloat("velocityX", f2);
        bundle.putFloat("velocityY", f3);
        callAcrossClassLoader(view, "setImageScale", bundle);
    }

    public final void setQuickAffordanceViewToSurface(SurfaceControl surfaceControl, View view, boolean z) {
        SurfaceControl quickAffordanceMirrorSurfaceControl;
        SurfaceControl quickAffordanceMirrorSurfaceControl2;
        if (ScrimUtil.isLowGaussianLevel(this.context, false)) {
            return;
        }
        if (SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            KgdLogUtil.i(TAG, "skip setQuickAffordanceViewToSurface in super power save");
            return;
        }
        if (this.isStartWithWindow) {
            this.isStartWithWindow = false;
            hideOriginalTargetView();
            cancelSurfaceFadeOut();
            SurfaceControl quickAffordanceMirrorSurfaceControl3 = getQuickAffordanceMirrorSurfaceControl();
            if (quickAffordanceMirrorSurfaceControl3 != null && quickAffordanceMirrorSurfaceControl3.isValid()) {
                new SurfaceControl.Transaction().setAlpha(quickAffordanceMirrorSurfaceControl3, 1.0f).apply();
            }
        }
        View view2 = view == null ? this.mTargetedView : view;
        if (this.quickAffordanceSurfaceHost == null || (quickAffordanceMirrorSurfaceControl2 = getQuickAffordanceMirrorSurfaceControl()) == null || !quickAffordanceMirrorSurfaceControl2.isValid() || this.quickAffordanceSessionTarget != view2 || z) {
            if (this.quickAffordanceSurfaceHost != null) {
                releaseQuickAffordanceSurface(false);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->setQuickAffordanceViewToSurface start");
            }
            ViewRootImpl viewRootImpl = this.keyguardBottomAreaView.getViewRootImpl();
            if (viewRootImpl == null) {
                return;
            }
            int screenWidth = ScreenUtils.getScreenWidth(this.context) / 4;
            int screenHeight = ScreenUtils.getScreenHeight(this.context) / 4;
            Context context = this.context;
            SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, context.getDisplay(), viewRootImpl.getInputTransferToken(), TAG);
            SurfaceView surfaceView = new SurfaceView(this.context);
            surfaceView.setLayoutParams(new ViewGroup.LayoutParams(screenWidth, screenHeight));
            surfaceView.setZOrderOnTop(true);
            surfaceView.getHolder().setFormat(-3);
            surfaceView.setBackgroundColor(0);
            this.quickAffordanceMirrorSurfaceView = surfaceView;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = screenWidth;
            layoutParams.height = screenHeight;
            layoutParams.format = -3;
            layoutParams.flags = 24;
            layoutParams.setTitle("KgdAffordanceMirror");
            surfaceControlViewHost.setView(surfaceView, layoutParams);
            surfaceView.measure(View.MeasureSpec.makeMeasureSpec(screenWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(screenHeight, 1073741824));
            surfaceView.layout(0, 0, screenWidth, screenHeight);
            surfaceView.invalidate();
            this.quickAffordanceSurfaceHost = surfaceControlViewHost;
            if (!z && (quickAffordanceMirrorSurfaceControl = getQuickAffordanceMirrorSurfaceControl()) != null) {
                if (!quickAffordanceMirrorSurfaceControl.isValid()) {
                    quickAffordanceMirrorSurfaceControl = null;
                }
                if (quickAffordanceMirrorSurfaceControl != null) {
                    new SurfaceControl.Transaction().setAlpha(quickAffordanceMirrorSurfaceControl, 0.0f).apply();
                }
            }
            if (view != null) {
                this.mTargetedView = view;
                KgdLogUtil.i(TAG, "set mTargetedView");
            }
            if (view == null) {
                view = this.mTargetedView;
            }
            this.quickAffordanceSessionTarget = view;
            if (view != null) {
                renderTargetToSurface$default(this, view, false, null, 14);
            }
            if (z) {
                this.isStartWithWindow = true;
                attachSurface(surfaceControl, null);
                hideOriginalTargetView();
            } else {
                KeyguardAffordanceHelper$preNotifyCamera$1 keyguardAffordanceHelper$preNotifyCamera$1 = new KeyguardAffordanceHelper$preNotifyCamera$1(5);
                keyguardAffordanceHelper$preNotifyCamera$1.this$0 = this;
                VarHandle.storeStoreFence();
                attachSurface(surfaceControl, keyguardAffordanceHelper$preNotifyCamera$1);
            }
        }
    }

    public final void setStartEndAffordanceId(Pair<String, String> pair) {
        this.startAffordanceId = pair.getFirst();
        this.endAffordanceId = pair.getSecond();
    }

    public final void setTranslation(float f, boolean z, boolean z2) {
        float f2;
        boolean z3;
        boolean z4;
        boolean z5;
        float fAbs = Math.abs(f);
        if (f != this.mTranslation || z) {
            OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.oplusKeyguardStyleBaseUIController;
            ImageView startButton = f > 0.0f ? oplusKeyguardStyleBaseUIControllerImpl.getStartButton() : oplusKeyguardStyleBaseUIControllerImpl.getEndButton();
            OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl2 = this.oplusKeyguardStyleBaseUIController;
            ImageView endButton = f > 0.0f ? oplusKeyguardStyleBaseUIControllerImpl2.getEndButton() : oplusKeyguardStyleBaseUIControllerImpl2.getStartButton();
            boolean z6 = z && z2;
            boolean z7 = z && !z2;
            float maxIconRadius = fAbs > 0.0f ? this.mMinBackgroundRadius + (((1.0f - (1.0f / (((0.36f * fAbs) / getMaxIconRadius()) + 1.0f))) * getMaxIconRadius()) - 0.0f) : 0.0f;
            boolean z8 = z && Math.abs(this.mTranslation) < Math.abs(this.translationOnDown) + ((float) this.mMinTranslationAmount);
            if (z) {
                f2 = fAbs;
                ImageView imageView = startButton;
                z3 = z6;
                z4 = z7;
                z5 = z8;
                updateIcon(imageView, 0.0f, 0.0f, z3, z5, true, z4);
            } else {
                updateIcon(startButton, maxIconRadius, fAbs, false, false, false, false);
                f2 = fAbs;
                z3 = z6;
                z4 = z7;
                z5 = z8;
            }
            updateIcon(endButton, 0.0f, 0.0f, z3, z5, z, z4);
            this.mTranslation = f;
            if (this.mTargetedView == null) {
                return;
            }
            if (!this.isMaterialBlurEnabled) {
                resetLaunchBlurSpringAndApplyDefault(true);
                return;
            }
            float fHypot = (z && z2) ? (float) Math.hypot(this.dragTranslationX, this.dragTranslationY) : f2;
            LaunchBlurSpringMode launchBlurSpringMode = LaunchBlurSpringMode.FOLLOW;
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            KeyguardAffordanceHelper$updateLaunchBlurWithSpring$1 keyguardAffordanceHelper$updateLaunchBlurWithSpring$1 = new KeyguardAffordanceHelper$updateLaunchBlurWithSpring$1();
            keyguardAffordanceHelper$updateLaunchBlurWithSpring$1.$absTranslation = fHypot;
            keyguardAffordanceHelper$updateLaunchBlurWithSpring$1.this$0 = this;
            keyguardAffordanceHelper$updateLaunchBlurWithSpring$1.$mode = launchBlurSpringMode;
            VarHandle.storeStoreFence();
            companion.postOnMainThread(keyguardAffordanceHelper$updateLaunchBlurWithSpring$1);
        }
    }

    public final void showOriginalTargetView(boolean z) {
        if (ScrimUtil.isLowGaussianLevel(this.context, false)) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("showOriginalTargetView, needAnim: ", "KeyguardAffordanceHelper-->", "SystemUi--Keyguard", z);
        }
        boolean zAreEqual = Intrinsics.areEqual((Float) this._startDragOverrideAlpha.getValue(), 0.001f);
        boolean zAreEqual2 = Intrinsics.areEqual((Float) this._endDragOverrideAlpha.getValue(), 0.001f);
        if (!z || (!zAreEqual && !zAreEqual2)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->showOriginalTargetView, no need anim");
            }
            this._startDragOverrideAlpha.setValue(null);
            this._endDragOverrideAlpha.setValue(null);
            return;
        }
        ValueAnimator valueAnimator = this.showAlphaAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.001f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        KeyguardAffordanceHelper$showOriginalTargetView$3$1 keyguardAffordanceHelper$showOriginalTargetView$3$1 = new KeyguardAffordanceHelper$showOriginalTargetView$3$1();
        keyguardAffordanceHelper$showOriginalTargetView$3$1.this$0 = this;
        keyguardAffordanceHelper$showOriginalTargetView$3$1.$animateStart = zAreEqual;
        keyguardAffordanceHelper$showOriginalTargetView$3$1.$animateEnd = zAreEqual2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(keyguardAffordanceHelper$showOriginalTargetView$3$1);
        valueAnimatorOfFloat.addListener(new KeyguardAffordanceHelper$mFlingEndListener$1(this, 1));
        valueAnimatorOfFloat.start();
        this.showAlphaAnimator = valueAnimatorOfFloat;
    }

    public final void startSnapBackSurfaceCrossFade() {
        View view = this.quickAffordanceSessionTarget;
        if (view != null) {
            view.isActivated();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("maybeEarlyShowOriginalView, snapBack=true, isDone=false, hasShownOriginalViewEarly=", "KeyguardAffordanceHelper-->", "SystemUi--Keyguard", this.hasShownOriginalViewEarly);
        }
        if (!this.hasShownOriginalViewEarly) {
            float fHypot = (float) Math.hypot(this.dragTranslationX, this.dragTranslationY);
            this.hasShownOriginalViewEarly = true;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("maybeEarlyShowOriginalView triggered, remainingDist=", fHypot, "KeyguardAffordanceHelper-->", "SystemUi--Keyguard");
            }
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            KeyguardAffordanceHelper$preNotifyCamera$1 keyguardAffordanceHelper$preNotifyCamera$1 = new KeyguardAffordanceHelper$preNotifyCamera$1(2);
            keyguardAffordanceHelper$preNotifyCamera$1.this$0 = this;
            VarHandle.storeStoreFence();
            companion.postOnMainThread(keyguardAffordanceHelper$preNotifyCamera$1);
        }
        startSnapBackSurfaceFadeOut(500L);
    }

    public final void startSnapBackSurfaceFadeOut(long j) {
        if (this.surfaceFadeOutAnimator != null) {
            return;
        }
        long j2 = this.activeQuickAffordanceSessionId;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardAffordanceHelper-->startSnapBackSurfaceFadeOut");
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$sessionId = j2;
        anonymousClass2.$fadeOutDuration = j;
        VarHandle.storeStoreFence();
        companion.postOnMainThread(anonymousClass2);
    }

    public final void updateDragTranslationWithFollowSpring(float f, float f2, View view) {
        if (view == null) {
            return;
        }
        COUISpringMotion orCreateDragFollowSpring = getOrCreateDragFollowSpring(view, RtCOUIPropertyTransX.Companion.getInstance(), f);
        boolean z = orCreateDragFollowSpring.mRunning;
        if (!z) {
            Animator animatorCreateRtAnimator = OplusRenderNodeAnimator.createRtAnimator(new OplusKgdSpringMotionTarget(orCreateDragFollowSpring), view);
            this.dragFollowRtAnimatorX = animatorCreateRtAnimator;
            if (animatorCreateRtAnimator != null) {
                animatorCreateRtAnimator.start();
            }
        } else if (z) {
            orCreateDragFollowSpring.mPendingPosition = f;
        } else {
            if (orCreateDragFollowSpring.mSpring == null) {
                orCreateDragFollowSpring.mSpring = new COUISpringForce(f);
            }
            orCreateDragFollowSpring.mSpring.setFinalPosition(f);
            orCreateDragFollowSpring.start();
        }
        COUISpringMotion orCreateDragFollowSpring2 = getOrCreateDragFollowSpring(view, RtCOUIPropertyTransY.Companion.getInstance(), f2);
        boolean z2 = orCreateDragFollowSpring2.mRunning;
        if (!z2) {
            Animator animatorCreateRtAnimator2 = OplusRenderNodeAnimator.createRtAnimator(new OplusKgdSpringMotionTarget(orCreateDragFollowSpring2), view);
            this.dragFollowRtAnimatorY = animatorCreateRtAnimator2;
            if (animatorCreateRtAnimator2 != null) {
                animatorCreateRtAnimator2.start();
                return;
            }
            return;
        }
        if (z2) {
            orCreateDragFollowSpring2.mPendingPosition = f2;
            return;
        }
        if (orCreateDragFollowSpring2.mSpring == null) {
            orCreateDragFollowSpring2.mSpring = new COUISpringForce(f2);
        }
        orCreateDragFollowSpring2.mSpring.setFinalPosition(f2);
        orCreateDragFollowSpring2.start();
    }

    public final void updateIcon(ImageView imageView, float f, float f2, boolean z, boolean z2, boolean z3, boolean z4) {
        if ((imageView == null || imageView.getVisibility() != 0) && !z3) {
            return;
        }
        if (z4) {
            if (imageView instanceof OplusLaunchableImageView) {
                ((OplusLaunchableImageView) imageView).setCircleRadiusWithoutAnimation(f);
            } else {
                Bundle bundle = new Bundle();
                bundle.putFloat("circleRadius", f);
                callAcrossClassLoader(imageView, "setCircleRadiusWithoutAnimation", bundle);
            }
        } else if (imageView instanceof OplusLaunchableImageView) {
            ((OplusLaunchableImageView) imageView).setCircleRadius(f, z2, false);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putFloat("circleRadius", f);
            bundle2.putBoolean("slowAnimation", z2);
            bundle2.putBoolean("noAnimation", false);
            callAcrossClassLoader(imageView, "setCircleRadius", bundle2);
        }
        if (imageView == null) {
            return;
        }
        IconScaleSpringMode iconScaleSpringMode = z ? IconScaleSpringMode.REBOUND : IconScaleSpringMode.FOLLOW;
        COUISpringAnimation cOUISpringAnimation = imageView == this.oplusKeyguardStyleBaseUIController.getStartButton() ? this.startIconTranslationSpring : imageView == this.oplusKeyguardStyleBaseUIController.getEndButton() ? this.endIconTranslationSpring : this.fallbackIconTranslationSpring;
        if (cOUISpringAnimation != null) {
            applyIconScaleSpringConfig(imageView, cOUISpringAnimation, iconScaleSpringMode);
        } else {
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder(getCurrentIconDragAbsTranslation(imageView)));
            cOUISpringAnimation2.setSpring(new COUISpringForce().setResponse(0.0f).setBounce(0.0f));
            KeyguardAffordanceHelper$getOrCreateIconTranslationSpring$2$1 keyguardAffordanceHelper$getOrCreateIconTranslationSpring$2$1 = new KeyguardAffordanceHelper$getOrCreateIconTranslationSpring$2$1();
            keyguardAffordanceHelper$getOrCreateIconTranslationSpring$2$1.this$0 = this;
            keyguardAffordanceHelper$getOrCreateIconTranslationSpring$2$1.$view = imageView;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addUpdateListener(keyguardAffordanceHelper$getOrCreateIconTranslationSpring$2$1);
            if (imageView == this.oplusKeyguardStyleBaseUIController.getStartButton()) {
                this.startIconTranslationSpring = cOUISpringAnimation2;
            } else if (imageView == this.oplusKeyguardStyleBaseUIController.getEndButton()) {
                this.endIconTranslationSpring = cOUISpringAnimation2;
            } else {
                this.fallbackIconTranslationSpring = cOUISpringAnimation2;
            }
            applyIconScaleSpringConfig(imageView, cOUISpringAnimation2, iconScaleSpringMode);
            cOUISpringAnimation = cOUISpringAnimation2;
        }
        cOUISpringAnimation.animateToFinalPosition(f2);
    }

    public final void updateIconState() {
        updateIcon(this.oplusKeyguardStyleBaseUIController.getStartButton(), 0.0f, 1.0f, false, false, true, false);
        updateIcon(this.oplusKeyguardStyleBaseUIController.getEndButton(), 0.0f, 1.0f, false, false, true, false);
    }
}
