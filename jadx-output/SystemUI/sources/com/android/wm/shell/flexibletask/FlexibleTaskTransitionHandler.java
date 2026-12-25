package com.android.wm.shell.flexibletask;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.gui.BorderSettings;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Slog;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.PathInterpolator;
import android.view.animation.Transformation;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import android.window.WindowOrganizer;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;
import com.android.systemui.qs.external.TileLifecycleManager$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ScreenshotUtils;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.fullscreen.FullscreenTaskOperations;
import com.android.wm.shell.fullscreen.OplusFlexibleWindowAnimationUtils;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.startingsurface.OplusShellStartingWindowUtils;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.android.wm.shell.transition.DefaultTransitionHandler;
import com.android.wm.shell.transition.OplusPanoramaWorkBranchAnimController;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.transition.WindowAnimation;
import com.android.wm.shell.util.ShellPerformanceUtils;
import com.oplus.animation.COUISpringInterpolator;
import com.oplus.animation.DynamicAnimation;
import com.oplus.animation.FloatValueHolder;
import com.oplus.animation.SpringAnimation;
import com.oplus.animation.SpringForce;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.flexibletask.animation.MultiSpringAnimation;
import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;
import com.oplus.flexibletask.animation.OplusSpringHolder;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.tips.FlexibleTaskLingGuangTipsManager;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.OplusFlexibleRotationHelper;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.transition.FlexibleTransitionUtils;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.wrapper.view.SurfaceControl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FlexibleTaskTransitionHandler implements Transitions.TransitionHandler {
    private static final int ALPHA_EXPONENT = 4;
    private static final float ALPHA_SHALLOWER_THRESHOLD = 0.85f;
    private static final int ANIMATION_END = 200;
    private static final int ANIMATION_START = 100;
    private static final int ANIMATION_TYPE_ENTER_OR_EXIT = 20105;
    private static final float ANIM_START_NORMAL_ENTER_FROM_ALPHA = 0.0f;
    private static final float ANIM_START_NORMAL_ENTER_TO_ALPHA = 1.0f;
    private static final int DEBUG_DEPTH = 5;
    private static final long DEFAULT_ANIMATION_ALPHA_TIMES = 400;
    private static final long DEFAULT_ANIMATION_SCALE_TIMES = 400;
    private static final float DEFAULT_CLOSE_ANIM_SCALE = 0.3f;
    private static final int DELAY_NOTIFY_SF_ANIMATION_TO_END = 34;
    private static final int EXCHANGE_ANIM_CHANGE_NUM = 2;
    private static final long FLEXIBLE_TASK_CHANGING_DURATION = 400;
    private static final long FLEXIBLE_TASK_CHANGING_ROTATE_DURATION = 336;
    private static final int FLEXIBLE_TASK_CLOSE_ANIM_MAX_TIME = 650;
    private static final int FLEXIBLE_TASK_CLOSE_ANIM_MIN_TIME = 300;
    private static final int FLEXIBLE_TASK_CLOSE_MOVE_MAX_DIS = 400;
    private static final int FLEXIBLE_TASK_CLOSE_MOVE_MIN_DIS = 110;
    private static final float FLEXIBLE_TASK_DEFAULT_ANIM_SCALE_PART = 0.3f;
    private static final long FLEXIBLE_TASK_EXCHANGE_MAX_DURATION = 350;
    private static final int FLEXIBLE_TASK_EXIT_BY_BOTTOM = 1;
    private static final int FLEXIBLE_TASK_EXIT_BY_SWIPE = 2;
    private static final long FLEXIBLE_TASK_MAXIMIAED_DURATION = 600;
    private static final float FLEXIBLE_TASK_MAXIMIAED_SCALE_PART = 0.7f;
    private static final long FLEXIBLE_TASK_MAXIMIAED_SNAPSHOT_ALPHA_DURATION = 200;
    private static final int FLEXIBLE_TASK_MAX_HANDLE_SPEED = 24000;
    private static final int FLEXIBLE_TASK_MIN_HANDLE_SPEED = 4500;
    private static final int FLEXIBLE_TASK_RECT_DEVIATION = 5;
    private static final String FLEXIBLE_TO_FULLSCREEN = "Flexible2FullScreen";
    private static final String FULLSCREEN_TO_FLEXIBLE = "fullScreen2Flexible";
    private static final String LAUNCHER_DEBUG_NAME = "QuickstepLaunch";
    private static final int MAX_ANIMATION_DURATION = 3000;
    private static final int MAX_NOTIFY_SF_ANIMATION = 800;
    private static final int METADATA_ZOOM_MODE = 100;
    private static final int METADATA_ZOOM_VALUE = 1;
    private static final float MOVE_DISTANCE_FLEIXBLE_TASK_CLOSE = 80.0f;
    private static final float RELATIVE_TO_CENTER = 0.5f;
    private static final String TAG = "FlexibleTaskTransitionHandler";
    private final ShellExecutor mAnimExecutor;
    private final Context mContext;
    private final DisplayController mDisplayController;
    private IBinder mFlexibleExChangeToFullTransition;
    private TransitionInfo.Change mFlexibleExChangeToMiniChange;
    private FullscreenToFreeformAnimationConfig mFullscreenToFreeformAnimationConfig;
    private final ShellExecutor mMainExecutor;
    private final FullscreenTaskOperations mTaskOperations;
    private final TransactionPool mTransactionPool;
    private IBinder mTransition;
    private final WindowOrganizer mWindowOrganizer;
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int FLEXIBLE_SHADOW_OFFSET_X = SystemProperties.getInt("persist.flexible.shadows.offsetX", 0);
    private static final int FLEXIBLE_SHADOW_OFFSET_Y = SystemProperties.getInt("persist.flexible.shadows.offsetY", 0);
    private static final float SHOULD_ADJUST_ALPHA = SystemProperties.getInt("persist.flexible.shadows.spotAlpha.adjustAlpha", 15) / 100.0f;
    private static final float NOT_ADJUST_ALPHA = SystemProperties.getInt("persist.flexible.shadows.spotAlpha", 22) / 100.0f;
    private final COUISpringInterpolator mCOUIMoveEaseInterpolator = new COUISpringInterpolator(40.0d, 1.0d, 0.0d, 1.0f, 6666.0f);
    private final com.coui.appcompat.animation.COUISpringInterpolator mOnlyMaxInterpolator = new com.coui.appcompat.animation.COUISpringInterpolator(0.550000011920929d, -0.20000000298023224d);
    private final com.coui.appcompat.animation.COUISpringInterpolator mExChangeInterpolator = new com.coui.appcompat.animation.COUISpringInterpolator(0.800000011920929d, -0.4000000059604645d);
    private final com.coui.appcompat.animation.COUISpringInterpolator mMAXClipCropXInterpolator = new com.coui.appcompat.animation.COUISpringInterpolator(0.6499999761581421d, -0.10000000149011612d);
    private final com.coui.appcompat.animation.COUISpringInterpolator mMAXClipCropYInterpolator = new com.coui.appcompat.animation.COUISpringInterpolator(0.5d, -0.10000000149011612d);
    private final com.coui.appcompat.animation.COUISpringInterpolator mMAXAlphaInterpolator = new com.coui.appcompat.animation.COUISpringInterpolator(0.4000000059604645d, 0.0d);
    private final AnimationStateManager mAnimationStateManager = new AnimationStateManager();
    private final ArrayMap<IBinder, ArrayList<Object>> mAnimations = new ArrayMap<>();
    private final ArrayMap<IBinder, Boolean> mIsFlexibleClosingAnims = new ArrayMap<>();
    private final ArrayMap<IBinder, Boolean> mIsFlexibleChangingAnims = new ArrayMap<>();
    private final ArrayMap<IBinder, Boolean> mShouldNotifyLogicEnd = new ArrayMap<>();
    private final ArrayMap<MultiSpringAnimation, ReverseAnimationSession> mReverseAnimationSessions = new ArrayMap<>();
    private final ArrayMap<IBinder, ArrayMap<Integer, ExchangeAnimationEndpoint>> mExchangeAnimationEndpoints = new ArrayMap<>();
    private ArrayList<SurfaceControl> mNeedRemoveSurface = new ArrayList<>();
    private com.coui.appcompat.animation.COUISpringInterpolator mMaxiumizeInterpolator = new com.coui.appcompat.animation.COUISpringInterpolator(0.550000011920929d, -0.20000000298023224d);
    private int mDynamicFramerType = DynamicFrameRateManager.getDynamicFrameRateType();
    private boolean hasRunningExchangeFlexibleToFullTransition = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class AnimationBounds {
        final Rect mEndBounds;
        final Rect mStartBounds;

        public AnimationBounds(Rect rect, Rect rect2) {
            this.mStartBounds = rect;
            this.mEndBounds = rect2;
        }

        public boolean isValid() {
            return !this.mStartBounds.isEmpty() && this.mStartBounds.isValid() && !this.mEndBounds.isEmpty() && this.mEndBounds.isValid();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class AnimationStateManager {
        private static final float DEFAULT_PROGRESS_THRESHOLD = 0.7f;
        private final ArrayMap<IBinder, AnimationState> mRunningAnimations = new ArrayMap<>();
        private final ArrayMap<IBinder, ArrayList<ITransitionProgressCallback>> mCallbacksMap = new ArrayMap<>();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        class AnimationState {
            float currentProgress;
            boolean hasNotifiedThreshold;
            boolean isRunning;
            IBinder transitionToken;

            public boolean isProgressOverThreshold(float f) {
                return this.currentProgress >= f;
            }
        }

        private void checkAndNotifyProgress(IBinder iBinder, AnimationState animationState) {
            ArrayList<ITransitionProgressCallback> arrayList = this.mCallbacksMap.get(iBinder);
            if (animationState.isProgressOverThreshold(DEFAULT_PROGRESS_THRESHOLD)) {
                animationState.hasNotifiedThreshold = true;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    ITransitionProgressCallback iTransitionProgressCallback = arrayList.get(i);
                    i++;
                    iTransitionProgressCallback.onProgressThresholdReached();
                }
                arrayList.clear();
            }
        }

        public void addProgressCallback(IBinder iBinder, ITransitionProgressCallback iTransitionProgressCallback) {
            ArrayList<ITransitionProgressCallback> arrayList = this.mCallbacksMap.get(iBinder);
            if (arrayList != null) {
                arrayList.add(iTransitionProgressCallback);
            }
        }

        public void finishAnimation(IBinder iBinder) {
            AnimationState animationStateRemove = this.mRunningAnimations.remove(iBinder);
            this.mCallbacksMap.remove(iBinder);
            if (animationStateRemove != null) {
                animationStateRemove.isRunning = false;
            }
        }

        public AnimationState getAnimationState(IBinder iBinder) {
            return this.mRunningAnimations.get(iBinder);
        }

        public boolean hasRegisterAnimation(IBinder iBinder) {
            return this.mCallbacksMap.containsKey(iBinder);
        }

        public void registerAnimation(IBinder iBinder) {
            AnimationState animationState = new AnimationState();
            animationState.isRunning = true;
            animationState.transitionToken = iBinder;
            animationState.hasNotifiedThreshold = false;
            this.mRunningAnimations.put(iBinder, animationState);
            this.mCallbacksMap.put(iBinder, new ArrayList<>());
        }

        public void updateProgress(IBinder iBinder, float f) {
            AnimationState animationState = this.mRunningAnimations.get(iBinder);
            if (animationState != null) {
                animationState.currentProgress = f;
                checkAndNotifyProgress(iBinder, animationState);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    interface AnimationUpdateStrategy {
        void onUpdate(MaximizedAnimationConfig maximizedAnimationConfig, SurfaceControl.Transaction transaction);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    abstract class BaseAnimationConfig {
        private static final int INIT_SIZE = 1;
        final float mAdjustAlpha;
        final ArrayList<Object> mAnimations;
        final TransitionInfo.Change mChange;
        final Rect mEndBounds;
        final int mEndH;
        final int mEndW;
        final Runnable mFinishCallback;
        final boolean mIsExChangeAnim;
        final boolean mIsLockRotation;
        final SurfaceAnimValueHolder mLeashHolder;
        final SurfaceControl mLeashLayer;
        final Runnable mLogicEndCallback;
        final float mScaleXScreenshot;
        final float mScaleYScreenshot;
        final SurfaceAnimValueHolder mScreenshotHolder;
        SurfaceControl mScreenshotLayer;
        final float mShadowRadius;
        MultiSpringAnimation mSpringAnimation;
        final Rect mStartBounds;
        final int mStartH;
        final int mStartW;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        abstract class BaseBuilder<T extends BaseBuilder<T>> {
            protected float mAdjustAlpha;
            protected ArrayList<Object> mAnimations;
            protected TransitionInfo.Change mChange;
            protected Rect mEndBounds;
            protected Runnable mFinishCallback;
            protected boolean mIsExChangeAnim;
            protected boolean mIsLockRotation;
            protected SurfaceAnimValueHolder mLeashHolder;
            protected SurfaceControl mLeashLayer;
            protected Runnable mLogicEndCallback;
            private float mScaleXScreenshot;
            private float mScaleYScreenshot;
            protected SurfaceAnimValueHolder mScreenshotHolder;
            protected SurfaceControl mScreenshotLayer;
            protected float mShadowRadius;
            protected Rect mStartBounds;

            public T self() {
                return this;
            }

            public T setAdjustAlpha(float f) {
                this.mAdjustAlpha = f;
                return (T) self();
            }

            public T setAnimations(ArrayList<Object> arrayList) {
                this.mAnimations = arrayList;
                return (T) self();
            }

            public T setChange(TransitionInfo.Change change) {
                this.mChange = change;
                return (T) self();
            }

            public T setEndBounds(Rect rect) {
                this.mEndBounds = rect;
                return (T) self();
            }

            public T setExChangeAnim(boolean z) {
                this.mIsExChangeAnim = z;
                return (T) self();
            }

            public T setFinishCallback(Runnable runnable) {
                this.mFinishCallback = runnable;
                return (T) self();
            }

            public T setLeashHolder(SurfaceAnimValueHolder surfaceAnimValueHolder) {
                this.mLeashHolder = surfaceAnimValueHolder;
                return (T) self();
            }

            public T setLeashLayer(SurfaceControl surfaceControl) {
                this.mLeashLayer = surfaceControl;
                return (T) self();
            }

            public T setLockRotation(boolean z) {
                this.mIsLockRotation = z;
                return (T) self();
            }

            public T setLogicEndCallback(Runnable runnable) {
                this.mLogicEndCallback = runnable;
                return (T) self();
            }

            public T setScaleXScreenshot(float f) {
                this.mScaleXScreenshot = f;
                return (T) self();
            }

            public T setScaleYScreenshot(float f) {
                this.mScaleYScreenshot = f;
                return (T) self();
            }

            public T setScreenshotHolder(SurfaceAnimValueHolder surfaceAnimValueHolder) {
                this.mScreenshotHolder = surfaceAnimValueHolder;
                return (T) self();
            }

            public T setScreenshotLayer(SurfaceControl surfaceControl) {
                this.mScreenshotLayer = surfaceControl;
                return (T) self();
            }

            public T setShadowRadius(float f) {
                this.mShadowRadius = f;
                return (T) self();
            }

            public T setStartBounds(Rect rect) {
                this.mStartBounds = rect;
                return (T) self();
            }
        }

        public BaseAnimationConfig(BaseBuilder<?> baseBuilder) {
            this.mIsExChangeAnim = baseBuilder.mIsExChangeAnim;
            this.mAnimations = baseBuilder.mAnimations;
            this.mLeashHolder = baseBuilder.mLeashHolder;
            this.mScreenshotHolder = baseBuilder.mScreenshotHolder;
            this.mChange = baseBuilder.mChange;
            this.mLeashLayer = baseBuilder.mLeashLayer;
            this.mScreenshotLayer = baseBuilder.mScreenshotLayer;
            this.mScaleXScreenshot = ((BaseBuilder) baseBuilder).mScaleXScreenshot;
            this.mScaleYScreenshot = ((BaseBuilder) baseBuilder).mScaleYScreenshot;
            this.mShadowRadius = baseBuilder.mShadowRadius;
            this.mAdjustAlpha = baseBuilder.mAdjustAlpha;
            Rect rect = baseBuilder.mStartBounds;
            this.mStartBounds = rect;
            Rect rect2 = baseBuilder.mEndBounds;
            this.mEndBounds = rect2;
            this.mIsLockRotation = baseBuilder.mIsLockRotation;
            if (rect != null) {
                this.mStartW = rect.width();
                this.mStartH = rect.height();
            } else {
                this.mStartW = 1;
                this.mStartH = 1;
            }
            if (rect2 != null) {
                this.mEndW = rect2.width();
                this.mEndH = rect2.height();
            } else {
                this.mEndW = 1;
                this.mEndH = 1;
            }
            this.mFinishCallback = baseBuilder.mFinishCallback;
            this.mLogicEndCallback = baseBuilder.mLogicEndCallback;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class CurrentVisualState {
        final Rect mCurrentBounds;
        final float mCurrentScaleX;
        final float mCurrentScaleY;
        final float mLeashAlpha;
        final float mScreenshotAlpha;

        public CurrentVisualState(Rect rect, float f, float f2, float f3, float f4) {
            this.mCurrentBounds = rect;
            this.mLeashAlpha = f;
            this.mScreenshotAlpha = f2;
            this.mCurrentScaleX = f3;
            this.mCurrentScaleY = f4;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class ExchangeAnimationEndpoint {
        float mAlpha;
        ArrayList<Object> mAnimations;
        TransitionInfo.Change mChange;
        float mCornerRadius;
        boolean mCropPreferRight;
        ReverseAnimationProfile mCurrentProfile;
        Runnable mFinishCallback;
        float mFlexibleScale;
        Rect mFlexibleTaskBounds;
        Rect mFullscreenBounds;
        boolean mIsExchangeAnim;
        TransitionInfo.Change mPeerChange;
        ReverseAnimationSession mRunningSession;
        int mScaleIconSize;
        SurfaceControl mScaleIconSurface;
        ReverseAnimationProfile mSettledProfile;
        float mShadowRadius;
        final int mTaskId;
        final IBinder mTransition;
        boolean mUseCrop;

        public ExchangeAnimationEndpoint(IBinder iBinder, int i) {
            this.mTransition = iBinder;
            this.mTaskId = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface ITransitionProgressCallback {
        void onProgressThresholdReached();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    enum ReverseAnimationProfile {
        MAXIMIZED,
        FULLSCREEN_TO_FLEXIBLE
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class ReverseAnimationSession {
        final float mAlpha;
        final MultiSpringAnimation mAnimation;
        final ArrayList<Object> mAnimations;
        float mCornerRadius;
        final boolean mCropPreferRight;
        BaseAnimationConfig mCurrentConfig;
        ReverseAnimationProfile mCurrentProfile;
        ExchangeAnimationEndpoint mEndpoint;
        final Runnable mFinishCallback;
        float mFlexibleScale;
        Rect mFlexibleTaskBounds;
        final Rect mFullscreenBounds;
        final boolean mIsExchangeAnim;
        ArrayList<AnimationUpdateStrategy> mMaximizedStrategies;
        final int mScaleIconSize;
        final SurfaceControl mScaleIconSurface;
        final float mShadowRadius;
        final SurfaceControl.Transaction mTransaction;
        final IBinder mTransition;
        final boolean mUseCrop;

        public ReverseAnimationSession(IBinder iBinder, MultiSpringAnimation multiSpringAnimation, SurfaceControl.Transaction transaction, BaseAnimationConfig baseAnimationConfig, ReverseAnimationProfile reverseAnimationProfile, ArrayList<AnimationUpdateStrategy> arrayList, Rect rect, Rect rect2, float f, float f2, float f3, float f4, boolean z, boolean z2, boolean z3, SurfaceControl surfaceControl, int i) {
            this.mTransition = iBinder;
            this.mAnimation = multiSpringAnimation;
            this.mTransaction = transaction;
            this.mAnimations = baseAnimationConfig.mAnimations;
            this.mFinishCallback = baseAnimationConfig.mFinishCallback;
            this.mCurrentConfig = baseAnimationConfig;
            this.mCurrentProfile = reverseAnimationProfile;
            this.mMaximizedStrategies = arrayList;
            this.mFullscreenBounds = new Rect(rect);
            this.mFlexibleTaskBounds = new Rect(rect2);
            this.mFlexibleScale = f;
            this.mAlpha = f2;
            this.mCornerRadius = f3;
            this.mShadowRadius = f4;
            this.mUseCrop = z;
            this.mCropPreferRight = z2;
            this.mIsExchangeAnim = z3;
            this.mScaleIconSurface = surfaceControl;
            this.mScaleIconSize = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class SpringOpenCloseParam {
        private static final float DEF_SPRING_PARAM_RATE = 1.0f;
        private static final float EX_CHANGE_CLOSE_DAMP_RATE = 0.9f;
        private static final float EX_CHANGE_CLOSE_STIFF_RATE = 0.7f;
        private static final float EX_CHANGE_OPEN_DAMP_RATE = 1.0f;
        private static final float EX_CHANGE_OPEN_STIFF_RATE = 0.6f;
        private static final float[] OPEN_X_Y_SPRING_PARAM = {420.0f, 1.04f};
        private static final float[] OPEN_W_H_SPRING_PARAM = {420.0f, 1.04f};
        private static final float[] OPEN_ALPHA_SPRING_PARAM = {1000.0f, 1.0f};
        private static final float[] OPEN_RADIUS_SPRING_PARAM = {400.0f, 1.0f};
        private static final float[] CLOSE_X_Y_SPRING_PARAM = {250.0f, 0.86f};
        private static final float[] CLOSE_W_H_SPRING_PARAM = {250.0f, 0.86f};
        private static final float[] CLOSE_ALPHA_SPRING_PARAM = {1000.0f, 1.0f};
        private static final float[] CLOSE_RADIUS_SPRING_PARAM = {400.0f, 1.0f};
        private static final float[] CLOSE_X_Y_SPRING_PARAM_V2 = {200.0f, 0.87f};

        private SpringOpenCloseParam() {
        }
    }

    public FlexibleTaskTransitionHandler(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, TransactionPool transactionPool, Context context, Transitions transitions, DisplayController displayController) {
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
        this.mTransactionPool = transactionPool;
        this.mDisplayController = displayController;
        this.mWindowOrganizer = transitions.getShellTaskOrganizer();
        this.mTaskOperations = new FullscreenTaskOperations(transitions.getShellTaskOrganizer(), transitions);
        transitions.addHandler(this);
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda7 flexibleTaskTransitionHandler$$ExternalSyntheticLambda7 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda7();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        TransitionUtil.setsAnimLayerZOrderConsumer(flexibleTaskTransitionHandler$$ExternalSyntheticLambda7);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void applyFullScreenToFreeform(com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.FullscreenToFreeformAnimationConfig r13, android.view.SurfaceControl.Transaction r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.applyFullScreenToFreeform(com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$FullscreenToFreeformAnimationConfig, android.view.SurfaceControl$Transaction, boolean):void");
    }

    private static void applyMaximizedAnimation(MaximizedAnimationConfig maximizedAnimationConfig, SurfaceControl.Transaction transaction, ArrayList<AnimationUpdateStrategy> arrayList) {
        if (multiSpringAnimHasAbort(maximizedAnimationConfig.mSpringAnimation)) {
            Slog.w(TAG, " applyMaximizedAnimation current anim has been abort: " + maximizedAnimationConfig.mSpringAnimation);
        } else {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                AnimationUpdateStrategy animationUpdateStrategy = arrayList.get(i);
                i++;
                animationUpdateStrategy.onUpdate(maximizedAnimationConfig, transaction);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyMaximizedLockRotationCornerCompensation(MaximizedAnimationConfig maximizedAnimationConfig, SurfaceControl.Transaction transaction, float f, float f2) {
        if (!maximizedAnimationConfig.mIsLockRotation || maximizedAnimationConfig.mCornerRadius <= 0.0f) {
            return;
        }
        float fMin = Math.min(f, f2);
        if (fMin <= 0.0f) {
            return;
        }
        float fMin2 = Math.min((maximizedAnimationConfig.mStartW * 1.0f) / Math.max(maximizedAnimationConfig.mEndW, 1), (maximizedAnimationConfig.mStartH * 1.0f) / Math.max(maximizedAnimationConfig.mEndH, 1));
        FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, maximizedAnimationConfig.mLeashLayer, ((1.0f - (fMin2 < 1.0f ? Math.max(0.0f, Math.min((1.0f - fMin) / (1.0f - fMin2), 1.0f)) : 1.0f)) * maximizedAnimationConfig.mCornerRadius) / fMin);
    }

    private void applyReverseSessionFrame(ReverseAnimationSession reverseAnimationSession) {
        if (!isFlexibleSurfacesValid(reverseAnimationSession.mCurrentConfig.mLeashLayer) || multiSpringAnimHasAbort(reverseAnimationSession.mAnimation)) {
            return;
        }
        ReverseAnimationProfile reverseAnimationProfile = reverseAnimationSession.mCurrentProfile;
        ReverseAnimationProfile reverseAnimationProfile2 = ReverseAnimationProfile.MAXIMIZED;
        BaseAnimationConfig baseAnimationConfig = reverseAnimationSession.mCurrentConfig;
        if (reverseAnimationProfile != reverseAnimationProfile2) {
            applyFullScreenToFreeform((FullscreenToFreeformAnimationConfig) baseAnimationConfig, reverseAnimationSession.mTransaction, true);
            return;
        }
        applyMaximizedAnimation((MaximizedAnimationConfig) baseAnimationConfig, reverseAnimationSession.mTransaction, reverseAnimationSession.mMaximizedStrategies);
        reverseAnimationSession.mTransaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        reverseAnimationSession.mTransaction.apply();
    }

    private ArrayList<AnimationUpdateStrategy> buildMaximizedUpdateStrategies(MaximizedAnimationConfig maximizedAnimationConfig) {
        ArrayList<AnimationUpdateStrategy> arrayList = new ArrayList<>();
        int i = 0;
        arrayList.add(new LeashUpdateStrategy(this, i));
        arrayList.add(new ScreenshotUpdateStrategy(this, i));
        if (maximizedAnimationConfig.mFlexibleTaskScaleIconSurface != null) {
            arrayList.add(new ScaleIconUpdateStrategy(this, i));
        }
        return arrayList;
    }

    private AnimationBounds calcMaximizedAnimationBounds(TransitionInfo.Change change, Bundle bundle, float f, Rect rect) {
        Rect endAbsBounds = change.getEndAbsBounds();
        Rect flexibleTaskEmbeddedBounds = FlexibleTaskTransitionUtils.getFlexibleTaskEmbeddedBounds(bundle);
        if (flexibleTaskEmbeddedBounds == null || flexibleTaskEmbeddedBounds.isEmpty()) {
            flexibleTaskEmbeddedBounds = new Rect(change.getStartAbsBounds());
            rect.set(flexibleTaskEmbeddedBounds);
            float flexibleTaskScale2FullscreenScaleX = FlexibleTaskTransitionUtils.getFlexibleTaskScale2FullscreenScaleX(bundle);
            if (flexibleTaskScale2FullscreenScaleX <= 0.0f) {
                scaleBoundsWithFixLeftTop(f, flexibleTaskEmbeddedBounds);
            } else {
                int i = flexibleTaskEmbeddedBounds.left;
                flexibleTaskEmbeddedBounds = new Rect(i, flexibleTaskEmbeddedBounds.top, ((int) (flexibleTaskEmbeddedBounds.width() * flexibleTaskScale2FullscreenScaleX)) + i, flexibleTaskEmbeddedBounds.top + ((int) (flexibleTaskEmbeddedBounds.height() * f)));
            }
        } else {
            rect.set(flexibleTaskEmbeddedBounds);
        }
        return new AnimationBounds(flexibleTaskEmbeddedBounds, endAbsBounds);
    }

    private static float calculateFlexibleChangingVisualCorner(float f, float f2, float f3, float f4) {
        float f5 = f2 * f;
        return (((f * f3) - f5) * f4) + f5;
    }

    private CurrentVisualState captureCurrentVisualState(ReverseAnimationSession reverseAnimationSession) {
        ReverseAnimationProfile reverseAnimationProfile = reverseAnimationSession.mCurrentProfile;
        ReverseAnimationProfile reverseAnimationProfile2 = ReverseAnimationProfile.MAXIMIZED;
        BaseAnimationConfig baseAnimationConfig = reverseAnimationSession.mCurrentConfig;
        if (reverseAnimationProfile != reverseAnimationProfile2) {
            FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig = (FullscreenToFreeformAnimationConfig) baseAnimationConfig;
            float shareProgress = fullscreenToFreeformAnimationConfig.mLeashHolder.getShareProgress();
            float progressVal = getProgressVal(shareProgress, fullscreenToFreeformAnimationConfig.mStartBounds.left, fullscreenToFreeformAnimationConfig.mEndBounds.left);
            float progressVal2 = getProgressVal(shareProgress, fullscreenToFreeformAnimationConfig.mStartBounds.top, fullscreenToFreeformAnimationConfig.mEndBounds.top);
            float progressVal3 = getProgressVal(shareProgress, fullscreenToFreeformAnimationConfig.mStartScaleX, fullscreenToFreeformAnimationConfig.mEndScale);
            float progressVal4 = getProgressVal(shareProgress, fullscreenToFreeformAnimationConfig.mStartScaleY, fullscreenToFreeformAnimationConfig.mEndScale);
            return new CurrentVisualState(new Rect(Math.round(progressVal), Math.round(progressVal2), Math.round(progressVal) + Math.max(1, Math.round(fullscreenToFreeformAnimationConfig.mEndW * progressVal3)), Math.round(progressVal2) + Math.max(1, Math.round(fullscreenToFreeformAnimationConfig.mEndH * progressVal4))), fullscreenToFreeformAnimationConfig.mLeashHolder.getAlpha(), fullscreenToFreeformAnimationConfig.mScreenshotHolder.getAlpha(), progressVal3, progressVal4);
        }
        MaximizedAnimationConfig maximizedAnimationConfig = (MaximizedAnimationConfig) baseAnimationConfig;
        int iRound = Math.round(maximizedAnimationConfig.mLeashHolder.getX());
        int iRound2 = Math.round(maximizedAnimationConfig.mLeashHolder.getY());
        return new CurrentVisualState(new Rect(iRound, iRound2, Math.max(1, Math.round(maximizedAnimationConfig.mLeashHolder.getCrop())) + iRound, Math.max(1, Math.round(maximizedAnimationConfig.mLeashHolder.getCropH())) + iRound2), maximizedAnimationConfig.mLeashHolder.getAlpha(), maximizedAnimationConfig.mScreenshotHolder.getAlpha(), (maximizedAnimationConfig.mLeashHolder.getCrop() * 1.0f) / maximizedAnimationConfig.mEndW, (maximizedAnimationConfig.mLeashHolder.getCropH() * 1.0f) / maximizedAnimationConfig.mEndH);
    }

    private void collectOldScreenshotFromEndpoints(ArrayMap<Integer, ExchangeAnimationEndpoint> arrayMap, TransitionInfo.Change change, Map<String, SurfaceControl> map) {
        if (change == null) {
            return;
        }
        int currChangeTaskId = getCurrChangeTaskId(change);
        for (ExchangeAnimationEndpoint exchangeAnimationEndpoint : arrayMap.values()) {
            Log.i(TAG, "updateCurrTransitionInfoByReadyTransition endpoint.mChange=" + exchangeAnimationEndpoint.mChange + " currChange=" + change + " oldScreenshotLayersToRemove=" + map);
            if (exchangeAnimationEndpoint.mTaskId != currChangeTaskId) {
                boolean zContainsKey = map.containsKey(FLEXIBLE_TO_FULLSCREEN);
                TransitionInfo.Change change2 = exchangeAnimationEndpoint.mChange;
                if (zContainsKey) {
                    map.put(FULLSCREEN_TO_FLEXIBLE, change2.getSnapshot());
                } else {
                    map.put(FLEXIBLE_TO_FULLSCREEN, change2.getSnapshot());
                }
            }
        }
    }

    private boolean consumedByThisHandler(TransitionInfo transitionInfo) {
        if (OplusPanoramaWorkBranchAnimController.getInstance().isPanoramaRemoteTransition(transitionInfo)) {
            Log.d(TAG, "Don't need handle this remote transition " + transitionInfo.getDebugId());
            return false;
        }
        boolean zIsSupportFlexibleFixRotationSeamlessV2 = OplusFlexibleRotationHelper.isSupportFlexibleFixRotationSeamlessV2();
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
            if (OplusPanoramaWorkBranchAnimController.getInstance().isPanoramaFlexibleTaskHasDefaultAnimation(flexibleTaskBundleFromChange)) {
                return false;
            }
            if (zIsSupportFlexibleFixRotationSeamlessV2 && FlexibleTaskTransitionUtils.isFlexibleFixRotationScene(flexibleTaskBundleFromChange)) {
                return false;
            }
            if (FlexibleTaskTransitionUtils.isFlexibleTask(flexibleTaskBundleFromChange) || isFlexibleTaskMaximizedWithoutRotation(flexibleTaskBundleFromChange, transitionInfo, change) || FlexibleTaskTransitionUtils.isFlexibleTaskChanging(flexibleTaskBundleFromChange)) {
                Log.d(TAG, " need handler this transitionInfo: " + transitionInfo);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.animation.Animation createFlexibleStartEnterAnimation(int r27, float r28, android.window.TransitionInfo.Change r29) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.createFlexibleStartEnterAnimation(int, float, android.window.TransitionInfo$Change):android.view.animation.Animation");
    }

    private FullscreenToFreeformAnimationConfig createFullscreenToFreeformAnimationConfig(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, TransitionInfo.Change change, Runnable runnable, Runnable runnable2) {
        boolean z;
        boolean z2;
        boolean z3;
        SurfaceAnimValueHolder surfaceAnimValueHolder;
        SurfaceControl leash = change.getLeash();
        if (!isFlexibleSurfacesValid(leash)) {
            Log.w(TAG, "startFullscreenToFreeformSpringAnimation invalid leash");
            return null;
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            Log.w(TAG, "startFullscreenToFreeformSpringAnimation invalid task info");
            return null;
        }
        Rect startAbsBounds = change.getStartAbsBounds();
        if (startAbsBounds.isEmpty() || !startAbsBounds.isValid()) {
            return null;
        }
        Rect endAbsBounds = change.getEndAbsBounds();
        if (endAbsBounds.isEmpty() || !endAbsBounds.isValid()) {
            return null;
        }
        Bundle bundleOplusExtraBundle = FlexibleUtils.oplusExtraBundle(taskInfo);
        float flexibleTaskScale = FlexibleUtils.getFlexibleTaskScale(bundleOplusExtraBundle);
        float flexibleTaskCornerRadius = FlexibleUtils.getFlexibleTaskCornerRadius(bundleOplusExtraBundle);
        float flexibleTaskShadowRadius = FlexibleUtils.getFlexibleTaskShadowRadius(bundleOplusExtraBundle);
        float alpha = FlexibleSeekBarManager.getInstance().getAlpha(taskInfo);
        SurfaceAnimValueHolder surfaceAnimValueHolderCreateFullscreenToFreeformLeashAnimationHolder = createFullscreenToFreeformLeashAnimationHolder(transitionInfo, startAbsBounds, endAbsBounds, flexibleTaskScale, alpha);
        boolean z4 = false;
        SurfaceAnimValueHolder surfaceAnimValueHolderCreateScreenshotAnimationHolder = createScreenshotAnimationHolder(false, 1.0f, 0.0f);
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        boolean z5 = transitionInfo != null && FlexibleTaskTransitionUtils.isFlexibleTaskUseCrop(flexibleTaskBundleFromChange);
        if (transitionInfo != null && FlexibleTaskTransitionUtils.isFlexibleTaskCropPreferRight(flexibleTaskBundleFromChange)) {
            z4 = true;
        }
        boolean zIsFlexibleTaskExchangeAndLockRotation = FlexibleTaskTransitionUtils.isFlexibleTaskExchangeAndLockRotation(flexibleTaskBundleFromChange);
        boolean zIsNotSameRectSnapShotAndStartAbs = isNotSameRectSnapShotAndStartAbs(change, flexibleTaskBundleFromChange);
        if (!z5 || z4) {
            z = zIsFlexibleTaskExchangeAndLockRotation;
            z2 = z5;
            z3 = false;
            surfaceAnimValueHolder = surfaceAnimValueHolderCreateScreenshotAnimationHolder;
        } else {
            if (zIsNotSameRectSnapShotAndStartAbs) {
                surfaceAnimValueHolder = surfaceAnimValueHolderCreateScreenshotAnimationHolder;
                z = zIsFlexibleTaskExchangeAndLockRotation;
                z3 = false;
            } else {
                surfaceAnimValueHolder = surfaceAnimValueHolderCreateScreenshotAnimationHolder;
                z = zIsFlexibleTaskExchangeAndLockRotation;
                z3 = true;
            }
            z2 = false;
        }
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("createFullscreenToFreeformAnimationConfig useCrop: ", ", cropPreferRight: ", ", pendingLeftTopCrop: ", z2, z4);
        sbM.append(z3);
        sbM.append(", ");
        sbM.append(change);
        sbM.append(" isRever=");
        sbM.append(zIsNotSameRectSnapShotAndStartAbs);
        Log.d(TAG, sbM.toString());
        return new FullscreenToFreeformAnimationConfig.Builder().setAnimations(arrayList).setChange(change).setLeashLayer(leash).setLeashHolder(surfaceAnimValueHolderCreateFullscreenToFreeformLeashAnimationHolder).setAlpha(alpha).setStartScaleX((startAbsBounds.width() * 1.0f) / endAbsBounds.width()).setStartScaleY((startAbsBounds.height() * 1.0f) / endAbsBounds.height()).setEndScale(flexibleTaskScale).setAdjustAlpha(alpha < 1.0f ? SHOULD_ADJUST_ALPHA * alpha : NOT_ADJUST_ALPHA).setStartBounds(startAbsBounds).setEndBounds(endAbsBounds).setCornerRadius(flexibleTaskCornerRadius).setShadowRadius(flexibleTaskShadowRadius).setScreenshotLayer(getOrCreateScreenshot(change, change, transaction)).setScreenshotHolder(surfaceAnimValueHolder).setScaleXScreenshot(zIsNotSameRectSnapShotAndStartAbs ? 1.0f : (endAbsBounds.width() * 1.0f) / startAbsBounds.width()).setScaleYScreenshot(zIsNotSameRectSnapShotAndStartAbs ? 1.0f : (endAbsBounds.height() * 1.0f) / startAbsBounds.height()).setFinishCallback(runnable).setLogicEndCallback(runnable2).setExChangeAnim(true).setUseCrop(z2).setCropPreferRight(z4).setPendingLeftTopCrop(z3).setLockRotation(z).build();
    }

    private FullscreenToFreeformAnimationConfig createFullscreenToFreeformConfigForReverse(ReverseAnimationSession reverseAnimationSession, CurrentVisualState currentVisualState, TransitionInfo.Change change) {
        boolean z;
        boolean z2;
        Rect rect = new Rect(currentVisualState.mCurrentBounds);
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect rect2 = new Rect(change.getEndAbsBounds());
        float flexibleTaskCornerRadius = reverseAnimationSession.mCornerRadius;
        Bundle bundleOplusExtraBundle = FlexibleUtils.oplusExtraBundle(change.getTaskInfo());
        float alpha = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
        if (flexibleTaskCornerRadius == 0.0f) {
            flexibleTaskCornerRadius = FlexibleUtils.getFlexibleTaskCornerRadius(bundleOplusExtraBundle);
        }
        float flexibleTaskShadowRadius = reverseAnimationSession.mShadowRadius;
        if (flexibleTaskShadowRadius == 0.0f) {
            flexibleTaskShadowRadius = FlexibleUtils.getFlexibleTaskShadowRadius(bundleOplusExtraBundle);
        }
        float flexibleTaskScale = FlexibleUtils.getFlexibleTaskScale(bundleOplusExtraBundle);
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        boolean zIsNotSameRectSnapShotAndStartAbs = isNotSameRectSnapShotAndStartAbs(change, flexibleTaskBundleFromChange);
        boolean zIsFlexibleTaskUseCrop = FlexibleTaskTransitionUtils.isFlexibleTaskUseCrop(flexibleTaskBundleFromChange);
        boolean zIsFlexibleTaskCropPreferRight = FlexibleTaskTransitionUtils.isFlexibleTaskCropPreferRight(flexibleTaskBundleFromChange);
        if (!zIsFlexibleTaskUseCrop || zIsFlexibleTaskCropPreferRight) {
            z = zIsFlexibleTaskUseCrop;
            z2 = false;
        } else {
            z2 = !zIsNotSameRectSnapShotAndStartAbs;
            z = false;
        }
        boolean zIsFlexibleTaskExchangeAndLockRotation = FlexibleTaskTransitionUtils.isFlexibleTaskExchangeAndLockRotation(flexibleTaskBundleFromChange);
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("createReverseFullscreenToFreeformConfig: startBounds=");
            sb.append(rect);
            sb.append(" endBounds=");
            sb.append(rect2);
            sb.append(" session.mFlexibleTaskBounds=");
            sb.append(reverseAnimationSession.mFlexibleTaskBounds);
            sb.append(" session.mFlexibleScale=");
            sb.append(reverseAnimationSession.mFlexibleScale);
            sb.append(" startAbsBounds=");
            sb.append(startAbsBounds);
            sb.append(" flexibleScale=");
            sb.append(flexibleTaskScale);
            sb.append(" isRever=");
            sb.append(zIsNotSameRectSnapShotAndStartAbs);
            sb.append(" pendingLeftTopCrop=");
            ChildHelper$$ExternalSyntheticOutline0.m(TAG, sb, z2);
        }
        float fSafeDiv = safeDiv(rect.width(), rect2.width());
        float fSafeDiv2 = safeDiv(rect.height(), rect2.height());
        return new FullscreenToFreeformAnimationConfig.Builder().setAnimations(reverseAnimationSession.mAnimations).setChange(reverseAnimationSession.mCurrentConfig.mChange).setLeashLayer(reverseAnimationSession.mCurrentConfig.mLeashLayer).setLeashHolder(createReverseFullscreenToFreeformLeashAnimationHolder(fSafeDiv, fSafeDiv2, currentVisualState.mLeashAlpha, alpha)).setAlpha(alpha).setStartScaleX(fSafeDiv).setStartScaleY(fSafeDiv2).setEndScale(flexibleTaskScale).setAdjustAlpha(alpha < 1.0f ? SHOULD_ADJUST_ALPHA * alpha : NOT_ADJUST_ALPHA).setStartBounds(rect).setEndBounds(rect2).setCornerRadius(flexibleTaskCornerRadius).setShadowRadius(flexibleTaskShadowRadius).setScreenshotLayer(reverseAnimationSession.mCurrentConfig.mScreenshotLayer).setScreenshotHolder(createScreenshotAnimationHolder(false, currentVisualState.mScreenshotAlpha, 0.0f)).setScaleXScreenshot(zIsNotSameRectSnapShotAndStartAbs ? 1.0f : safeDiv(rect2.width(), rect.width())).setScaleYScreenshot(zIsNotSameRectSnapShotAndStartAbs ? 1.0f : safeDiv(rect2.height(), rect.height())).setFinishCallback(reverseAnimationSession.mFinishCallback).setExChangeAnim(reverseAnimationSession.mIsExchangeAnim).setUseCrop(z).setLogicEndCallback(reverseAnimationSession.mCurrentConfig.mLogicEndCallback).setCropPreferRight(zIsFlexibleTaskCropPreferRight).setPendingLeftTopCrop(z2).setLockRotation(zIsFlexibleTaskExchangeAndLockRotation).build();
    }

    private SurfaceAnimValueHolder createFullscreenToFreeformLeashAnimationHolder(TransitionInfo transitionInfo, Rect rect, Rect rect2, float f, float f2) {
        boolean zIsFlexibleExChangeV2 = FlexibleTaskTransitionUtils.isFlexibleExChangeV2(transitionInfo);
        float f3 = zIsFlexibleExChangeV2 ? FLEXIBLE_TASK_MAXIMIAED_SCALE_PART : 1.0f;
        float f4 = zIsFlexibleExChangeV2 ? 0.9f : 1.0f;
        SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
        float f5 = zIsFlexibleExChangeV2 ? SpringOpenCloseParam.CLOSE_X_Y_SPRING_PARAM_V2[1] * f4 : SpringOpenCloseParam.CLOSE_X_Y_SPRING_PARAM[1];
        float f6 = zIsFlexibleExChangeV2 ? SpringOpenCloseParam.CLOSE_X_Y_SPRING_PARAM_V2[0] * f3 : SpringOpenCloseParam.CLOSE_X_Y_SPRING_PARAM[0];
        surfaceAnimValueHolder.setShare(0.0f, 1.0f).setProgressAsPrimary(true).setShareSpringForce(f5, f6, 0.0f).setShareMinimumVisibleChange(0.001f);
        surfaceAnimValueHolder.setAlpha(1.0f, f2).setAlphaSpringForce(SpringOpenCloseParam.CLOSE_ALPHA_SPRING_PARAM[1], SpringOpenCloseParam.CLOSE_ALPHA_SPRING_PARAM[0], 0.0f).setAlphaMinimumVisibleChange(0.00390625f);
        Log.d(TAG, "createFullscreenToFreeformLeashAnimationHolder damping: " + f5 + ", stiffness" + f6);
        surfaceAnimValueHolder.initialize();
        return surfaceAnimValueHolder;
    }

    private MaximizedAnimationConfig createMaximizedAnimationConfig(IBinder iBinder, ArrayList<Object> arrayList, TransitionInfo.Change change, TransitionInfo transitionInfo, Runnable runnable, Runnable runnable2) {
        float fWidth;
        float fHeight;
        SurfaceControl leash = change.getLeash();
        if (!isFlexibleSurfacesValid(leash)) {
            Log.w(TAG, "startSpringFlexibleTaskMaximizedAnimation invalid leash");
            return null;
        }
        boolean zIsFlexibleExChangeV2 = FlexibleTaskTransitionUtils.isFlexibleExChangeV2(transitionInfo);
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        boolean zIsFlexibleTaskExchangeAndLockRotation = FlexibleTaskTransitionUtils.isFlexibleTaskExchangeAndLockRotation(flexibleTaskBundleFromChange);
        float flexibleTaskScale = FlexibleTaskTransitionUtils.getFlexibleTaskScale(flexibleTaskBundleFromChange);
        Rect rect = new Rect();
        AnimationBounds animationBoundsCalcMaximizedAnimationBounds = calcMaximizedAnimationBounds(change, flexibleTaskBundleFromChange, flexibleTaskScale, rect);
        if (!animationBoundsCalcMaximizedAnimationBounds.isValid()) {
            Log.e(TAG, "Invalid animation bounds");
            return null;
        }
        if (FlexibleTaskTransitionUtils.getFlexibleTaskExitReason(flexibleTaskBundleFromChange) == 1) {
            FlexibleTaskLingGuangTipsManager.notifyFlexibleTaskExitByBottom(this.mContext, 2);
        }
        boolean zIsFlexibleTaskBeenExChanging = FlexibleTaskTransitionUtils.isFlexibleTaskBeenExChanging(flexibleTaskBundleFromChange);
        if (zIsFlexibleTaskBeenExChanging && iBinder != null) {
            this.mFlexibleExChangeToFullTransition = iBinder;
            this.mAnimationStateManager.registerAnimation(iBinder);
        }
        float alpha = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
        SurfaceAnimValueHolder surfaceAnimValueHolderCreateMaximizedLeashAnimationHolder = createMaximizedLeashAnimationHolder(animationBoundsCalcMaximizedAnimationBounds, alpha, zIsFlexibleExChangeV2);
        SurfaceAnimValueHolder surfaceAnimValueHolderCreateScreenshotAnimationHolder = createScreenshotAnimationHolder(true, alpha, 0.0f);
        SurfaceControl flexibleTaskScaleIconSurface = FlexibleTaskTransitionUtils.getFlexibleTaskScaleIconSurface(flexibleTaskBundleFromChange);
        boolean zIsNotSameRectSnapShotAndStartAbs = isNotSameRectSnapShotAndStartAbs(change, flexibleTaskBundleFromChange);
        if (flexibleTaskScaleIconSurface != null) {
            fWidth = (animationBoundsCalcMaximizedAnimationBounds.mEndBounds.width() * 1.0f) / animationBoundsCalcMaximizedAnimationBounds.mStartBounds.width();
            fHeight = (animationBoundsCalcMaximizedAnimationBounds.mEndBounds.height() * 1.0f) / animationBoundsCalcMaximizedAnimationBounds.mStartBounds.height();
        } else if (!rect.isValid() || rect.isEmpty()) {
            fWidth = 1.0f;
            fHeight = 1.0f;
        } else {
            float fWidth2 = zIsNotSameRectSnapShotAndStartAbs ? 1.0f : (animationBoundsCalcMaximizedAnimationBounds.mEndBounds.width() * 1.0f) / rect.width();
            fHeight = zIsNotSameRectSnapShotAndStartAbs ? 1.0f : (animationBoundsCalcMaximizedAnimationBounds.mEndBounds.height() * 1.0f) / rect.height();
            fWidth = fWidth2;
        }
        return new MaximizedAnimationConfig.Builder().setAnimations(arrayList).setChange(change).setLeashLayer(leash).setLeashHolder(surfaceAnimValueHolderCreateMaximizedLeashAnimationHolder).setScreenshotLayer(change.getSnapshot()).setScreenshotHolder(surfaceAnimValueHolderCreateScreenshotAnimationHolder).setScaleXScreenshot(fWidth).setScaleYScreenshot(fHeight).setFinishCallback(runnable).setLogicEndCallback(runnable2).setFlexibleTaskScaleIconSurface(flexibleTaskScaleIconSurface).setFlexibleTaskScaleIconSize(FlexibleTaskTransitionUtils.getFlexibleTaskScaleIconSize(flexibleTaskBundleFromChange)).setShadowRadius(FlexibleTaskTransitionUtils.getFlexibleTaskShadowRadius(flexibleTaskBundleFromChange)).setAdjustAlpha(alpha < 1.0f ? SHOULD_ADJUST_ALPHA * alpha : NOT_ADJUST_ALPHA).setStartBounds(animationBoundsCalcMaximizedAnimationBounds.mStartBounds).setEndBounds(animationBoundsCalcMaximizedAnimationBounds.mEndBounds).setExChangeAnim(zIsFlexibleTaskBeenExChanging).setLockRotation(zIsFlexibleTaskExchangeAndLockRotation).setCornerRadius(resolveMaximizedStartCornerRadius(flexibleTaskBundleFromChange, change)).build();
    }

    private MultiSpringAnimation createMaximizedAnimationSet(MaximizedAnimationConfig maximizedAnimationConfig) {
        int i = 1;
        MultiSpringAnimation multiSpringAnimation = new MultiSpringAnimation(maximizedAnimationConfig.mIsExChangeAnim ? 2 : 1);
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = maximizedAnimationConfig.mLeashHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda42 flexibleTaskTransitionHandler$$ExternalSyntheticLambda42 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda42(0);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda42.f$0 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda42.f$1 = maximizedAnimationConfig;
        VarHandle.storeStoreFence();
        propertys.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda42);
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys2 = maximizedAnimationConfig.mScreenshotHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda42 flexibleTaskTransitionHandler$$ExternalSyntheticLambda422 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda42(i);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda422.f$0 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda422.f$1 = maximizedAnimationConfig;
        VarHandle.storeStoreFence();
        propertys2.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda422);
        return multiSpringAnimation;
    }

    private MaximizedAnimationConfig createMaximizedConfigForReverse(ReverseAnimationSession reverseAnimationSession, CurrentVisualState currentVisualState, TransitionInfo.Change change) {
        Rect rect = new Rect(currentVisualState.mCurrentBounds);
        change.getStartAbsBounds();
        Rect rect2 = new Rect(change.getEndAbsBounds());
        SurfaceAnimValueHolder surfaceAnimValueHolderCreateMaximizedLeashAnimationHolder = createMaximizedLeashAnimationHolder(new AnimationBounds(rect, rect2), currentVisualState.mLeashAlpha, true);
        SurfaceAnimValueHolder surfaceAnimValueHolderCreateScreenshotAnimationHolder = createScreenshotAnimationHolder(true, currentVisualState.mScreenshotAlpha, 0.0f);
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        boolean zIsNotSameRectSnapShotAndStartAbs = isNotSameRectSnapShotAndStartAbs(change, flexibleTaskBundleFromChange);
        boolean zIsFlexibleTaskExchangeAndLockRotation = FlexibleTaskTransitionUtils.isFlexibleTaskExchangeAndLockRotation(flexibleTaskBundleFromChange);
        float fResolveMaximizedStartCornerRadius = reverseAnimationSession.mCornerRadius;
        if (fResolveMaximizedStartCornerRadius <= 0.0f) {
            fResolveMaximizedStartCornerRadius = resolveMaximizedStartCornerRadius(flexibleTaskBundleFromChange, change);
        }
        Log.i(TAG, "createReverseMaximizedConfig isRever=" + zIsNotSameRectSnapShotAndStartAbs);
        MaximizedAnimationConfig.Builder flexibleTaskScaleIconSize = new MaximizedAnimationConfig.Builder().setAnimations(reverseAnimationSession.mAnimations).setChange(reverseAnimationSession.mCurrentConfig.mChange).setLeashLayer(reverseAnimationSession.mCurrentConfig.mLeashLayer).setLeashHolder(surfaceAnimValueHolderCreateMaximizedLeashAnimationHolder).setScreenshotLayer(reverseAnimationSession.mCurrentConfig.mScreenshotLayer).setScreenshotHolder(surfaceAnimValueHolderCreateScreenshotAnimationHolder).setScaleXScreenshot(zIsNotSameRectSnapShotAndStartAbs ? 1.0f : safeDiv(rect2.width(), rect.width() / currentVisualState.mCurrentScaleX)).setScaleYScreenshot(zIsNotSameRectSnapShotAndStartAbs ? 1.0f : safeDiv(rect2.height(), rect.height() / currentVisualState.mCurrentScaleY)).setFinishCallback(reverseAnimationSession.mFinishCallback).setFlexibleTaskScaleIconSurface(reverseAnimationSession.mScaleIconSurface).setFlexibleTaskScaleIconSize(reverseAnimationSession.mScaleIconSize);
        float f = reverseAnimationSession.mAlpha;
        return flexibleTaskScaleIconSize.setAdjustAlpha(f < 1.0f ? SHOULD_ADJUST_ALPHA * f : NOT_ADJUST_ALPHA).setStartBounds(rect).setEndBounds(rect2).setLogicEndCallback(reverseAnimationSession.mCurrentConfig.mLogicEndCallback).setExChangeAnim(reverseAnimationSession.mIsExchangeAnim).setLockRotation(zIsFlexibleTaskExchangeAndLockRotation).setCornerRadius(fResolveMaximizedStartCornerRadius).build();
    }

    private SurfaceAnimValueHolder createMaximizedLeashAnimationHolder(AnimationBounds animationBounds, float f, boolean z) {
        float f2 = z ? 0.6f : 1.0f;
        SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
        surfaceAnimValueHolder.setX(animationBounds.mStartBounds.left, animationBounds.mEndBounds.left).setXSpringForce(SpringOpenCloseParam.OPEN_X_Y_SPRING_PARAM[1] * 1.0f, SpringOpenCloseParam.OPEN_X_Y_SPRING_PARAM[0] * f2, 0.0f).setXAsPrimary(true).setXMinimumVisibleChange(1.0f);
        surfaceAnimValueHolder.setY(animationBounds.mStartBounds.top, animationBounds.mEndBounds.top).setYSpringForce(SpringOpenCloseParam.OPEN_X_Y_SPRING_PARAM[1] * 1.0f, SpringOpenCloseParam.OPEN_X_Y_SPRING_PARAM[0] * f2, 0.0f).setYMinimumVisibleChange(1.0f);
        surfaceAnimValueHolder.setCrop(animationBounds.mStartBounds.width(), animationBounds.mEndBounds.width()).setCropSpringForce(SpringOpenCloseParam.OPEN_W_H_SPRING_PARAM[1] * 1.0f, SpringOpenCloseParam.OPEN_W_H_SPRING_PARAM[0] * f2, 0.0f, 1.0f);
        surfaceAnimValueHolder.setCropH(animationBounds.mStartBounds.height(), animationBounds.mEndBounds.height()).setCropHSpringForce(SpringOpenCloseParam.OPEN_W_H_SPRING_PARAM[1] * 1.0f, SpringOpenCloseParam.OPEN_W_H_SPRING_PARAM[0] * f2, 0.0f, 1.0f);
        surfaceAnimValueHolder.setAlpha(f, 1.0f).setAlphaSpringForce(SpringOpenCloseParam.OPEN_ALPHA_SPRING_PARAM[1], SpringOpenCloseParam.OPEN_ALPHA_SPRING_PARAM[0], 0.0f).setAlphaMinimumVisibleChange(0.00390625f);
        surfaceAnimValueHolder.initialize();
        return surfaceAnimValueHolder;
    }

    private MultiSpringAnimation createMultiSpringAnimationForFullscreenToFreeform(FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig) {
        int i = 0;
        MultiSpringAnimation multiSpringAnimation = new MultiSpringAnimation(fullscreenToFreeformAnimationConfig.mIsExChangeAnim ? 4 : 0);
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = fullscreenToFreeformAnimationConfig.mLeashHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda40 flexibleTaskTransitionHandler$$ExternalSyntheticLambda40 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda40(i);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda40.f$0 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda40.f$1 = fullscreenToFreeformAnimationConfig;
        VarHandle.storeStoreFence();
        propertys.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda40);
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys2 = fullscreenToFreeformAnimationConfig.mScreenshotHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda40 flexibleTaskTransitionHandler$$ExternalSyntheticLambda402 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda40(1);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda402.f$0 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda402.f$1 = fullscreenToFreeformAnimationConfig;
        VarHandle.storeStoreFence();
        propertys2.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda402);
        return multiSpringAnimation;
    }

    private ReverseAnimationSession createReverseAnimationSession(IBinder iBinder, MultiSpringAnimation multiSpringAnimation, MaximizedAnimationConfig maximizedAnimationConfig, ArrayList<AnimationUpdateStrategy> arrayList, SurfaceControl.Transaction transaction) {
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(maximizedAnimationConfig.mChange);
        ReverseAnimationSession reverseAnimationSession = new ReverseAnimationSession(iBinder, multiSpringAnimation, transaction, maximizedAnimationConfig, ReverseAnimationProfile.MAXIMIZED, arrayList, maximizedAnimationConfig.mEndBounds, maximizedAnimationConfig.mChange.getStartAbsBounds(), FlexibleTaskTransitionUtils.getFlexibleTaskScale(flexibleTaskBundleFromChange), FlexibleSeekBarManager.getInstance().getAlpha(maximizedAnimationConfig.mChange.getTaskInfo()), FlexibleTaskTransitionUtils.getFlexibleTaskCornerRadius(flexibleTaskBundleFromChange), maximizedAnimationConfig.mShadowRadius, FlexibleTaskTransitionUtils.isFlexibleTaskUseCrop(flexibleTaskBundleFromChange), FlexibleTaskTransitionUtils.isFlexibleTaskCropPreferRight(flexibleTaskBundleFromChange), maximizedAnimationConfig.mIsExChangeAnim, maximizedAnimationConfig.mFlexibleTaskScaleIconSurface, maximizedAnimationConfig.mFlexibleTaskScaleIconSize);
        reverseAnimationSession.mEndpoint = registerExchangeAnimationEndpoint(reverseAnimationSession);
        return reverseAnimationSession;
    }

    private SurfaceAnimValueHolder createReverseFullscreenToFreeformLeashAnimationHolder(float f, float f2, float f3, float f4) {
        SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
        surfaceAnimValueHolder.setShare(0.0f, 1.0f).setShareSpringForce(FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation() ? SpringOpenCloseParam.CLOSE_X_Y_SPRING_PARAM_V2[1] * 0.9f : SpringOpenCloseParam.CLOSE_X_Y_SPRING_PARAM[1], FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation() ? SpringOpenCloseParam.CLOSE_X_Y_SPRING_PARAM_V2[0] * FLEXIBLE_TASK_MAXIMIAED_SCALE_PART : SpringOpenCloseParam.CLOSE_X_Y_SPRING_PARAM[0], 0.0f).setShareMinimumVisibleChange(0.001f);
        surfaceAnimValueHolder.setAlpha(f3, f4).setAlphaSpringForce(SpringOpenCloseParam.CLOSE_ALPHA_SPRING_PARAM[1], SpringOpenCloseParam.CLOSE_ALPHA_SPRING_PARAM[0], 0.0f).setAlphaMinimumVisibleChange(0.00390625f);
        surfaceAnimValueHolder.initialize();
        return surfaceAnimValueHolder;
    }

    private SurfaceAnimValueHolder createScreenshotAnimationHolder(boolean z, float f, float f2) {
        SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
        surfaceAnimValueHolder.setAlpha(f, f2).setAlphaMinimumVisibleChange(0.00390625f);
        if (z) {
            surfaceAnimValueHolder.setAlphaSpringForce(SpringOpenCloseParam.OPEN_ALPHA_SPRING_PARAM[1], SpringOpenCloseParam.OPEN_ALPHA_SPRING_PARAM[0], 0.0f);
        } else {
            surfaceAnimValueHolder.setAlphaSpringForce(SpringOpenCloseParam.CLOSE_ALPHA_SPRING_PARAM[1], SpringOpenCloseParam.CLOSE_ALPHA_SPRING_PARAM[0], 0.0f);
        }
        surfaceAnimValueHolder.initialize();
        return surfaceAnimValueHolder;
    }

    private void enableLeftTopCropAtLayerSwitch(FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig) {
        if (fullscreenToFreeformAnimationConfig == null || !fullscreenToFreeformAnimationConfig.mPendingLeftTopCrop || fullscreenToFreeformAnimationConfig.mCropPreferRight) {
            return;
        }
        fullscreenToFreeformAnimationConfig.mPendingLeftTopCrop = false;
        fullscreenToFreeformAnimationConfig.mUseCrop = true;
        Log.d(TAG, "enableLeftTopCropAtLayerSwitch enabled config=" + fullscreenToFreeformAnimationConfig);
    }

    private void ensurePeerAnimationRunning(MultiSpringAnimation multiSpringAnimation, TransitionInfo transitionInfo, Map<String, SurfaceControl> map, Map<String, TransitionInfo.Change> map2) {
        ExchangeAnimationEndpoint exchangeAnimationEndpointFindPeerEndpoint;
        ReverseAnimationSession reverseAnimationSession = this.mReverseAnimationSessions.get(multiSpringAnimation);
        if (reverseAnimationSession == null || reverseAnimationSession.mEndpoint == null || (exchangeAnimationEndpointFindPeerEndpoint = findPeerEndpoint(reverseAnimationSession)) == null) {
            return;
        }
        if (reverseAnimationSession.mCurrentProfile == ReverseAnimationProfile.FULLSCREEN_TO_FLEXIBLE) {
            startSyntheticMaximizedAnimation(exchangeAnimationEndpointFindPeerEndpoint, transitionInfo, reverseAnimationSession, map, map2);
        } else {
            startSyntheticFullscreenToFreeformAnimation(exchangeAnimationEndpointFindPeerEndpoint, reverseAnimationSession, map, map2, transitionInfo);
        }
    }

    private void executeFullscreenToFreeformSpringAnimation(IBinder iBinder, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig) {
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        MultiSpringAnimation multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform = createMultiSpringAnimationForFullscreenToFreeform(fullscreenToFreeformAnimationConfig);
        Log.d(TAG, "executeFullscreenToFreeformSpringAnimation  animationSet" + multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform + " config.mAnimations=" + fullscreenToFreeformAnimationConfig.mAnimations);
        setupFullscreenToFreeformAnimationListeners(iBinder, multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform, fullscreenToFreeformAnimationConfig, transactionAcquire);
        fullscreenToFreeformAnimationConfig.mSpringAnimation = multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform;
        fullscreenToFreeformAnimationConfig.mAnimations.add(multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform);
    }

    private void executeMaximizedSpringAnimation(IBinder iBinder, MaximizedAnimationConfig maximizedAnimationConfig, ArrayList<AnimationUpdateStrategy> arrayList) {
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        MultiSpringAnimation multiSpringAnimationCreateMaximizedAnimationSet = createMaximizedAnimationSet(maximizedAnimationConfig);
        setupMaximizedAnimationListeners(iBinder, multiSpringAnimationCreateMaximizedAnimationSet, maximizedAnimationConfig, transactionAcquire, arrayList);
        maximizedAnimationConfig.mSpringAnimation = multiSpringAnimationCreateMaximizedAnimationSet;
        maximizedAnimationConfig.mAnimations.add(multiSpringAnimationCreateMaximizedAnimationSet);
    }

    private ExchangeAnimationEndpoint findPeerEndpoint(ReverseAnimationSession reverseAnimationSession) {
        ArrayMap<Integer, ExchangeAnimationEndpoint> arrayMap = this.mExchangeAnimationEndpoints.get(reverseAnimationSession.mTransition);
        if (arrayMap == null) {
            return null;
        }
        for (int i = 0; i < arrayMap.size(); i++) {
            ExchangeAnimationEndpoint exchangeAnimationEndpointValueAt = arrayMap.valueAt(i);
            StringBuilder sb = new StringBuilder("findPeerEndpoint  endpoint=");
            sb.append(exchangeAnimationEndpointValueAt);
            sb.append(" curr=");
            sb.append(exchangeAnimationEndpointValueAt == null ? " null" : exchangeAnimationEndpointValueAt.mCurrentProfile);
            Log.i(TAG, sb.toString());
            if (exchangeAnimationEndpointValueAt != null && exchangeAnimationEndpointValueAt.mCurrentProfile != reverseAnimationSession.mCurrentProfile) {
                return exchangeAnimationEndpointValueAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishReverseSession(ReverseAnimationSession reverseAnimationSession, MultiSpringAnimation multiSpringAnimation, MultiSpringAnimation.OnMultiAnimationUpdateListener onMultiAnimationUpdateListener) {
        SurfaceControl surfaceControl;
        BaseAnimationConfig baseAnimationConfig = reverseAnimationSession.mCurrentConfig;
        multiSpringAnimation.removeUpdateListener(onMultiAnimationUpdateListener);
        boolean z = false;
        if (reverseAnimationSession.mCurrentProfile == ReverseAnimationProfile.MAXIMIZED) {
            MaximizedAnimationConfig maximizedAnimationConfig = (MaximizedAnimationConfig) baseAnimationConfig;
            setFrameRateIfNeed(maximizedAnimationConfig.mLeashLayer, false, 20105);
            SurfaceControl surfaceControl2 = maximizedAnimationConfig.mFlexibleTaskScaleIconSurface;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                reverseAnimationSession.mTransaction.remove(maximizedAnimationConfig.mFlexibleTaskScaleIconSurface);
            }
            Log.i(TAG, "finishReverseSession maxing finish");
            IBinder iBinder = this.mFlexibleExChangeToFullTransition;
            if (iBinder != null && reverseAnimationSession.mIsExchangeAnim) {
                this.mAnimationStateManager.finishAnimation(iBinder);
                this.mFlexibleExChangeToFullTransition = null;
            }
        } else {
            FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig = (FullscreenToFreeformAnimationConfig) baseAnimationConfig;
            FlexibleUtils.setFrameRateIfNeed(fullscreenToFreeformAnimationConfig.mLeashLayer, false, FlexibleUtils.ANIMATION_TYPE_STATE_CHANGE);
            if (FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation() && fullscreenToFreeformAnimationConfig.mIsExChangeAnim) {
                SurfaceControl.Transaction transaction = reverseAnimationSession.mTransaction;
                SurfaceControl surfaceControl3 = fullscreenToFreeformAnimationConfig.mLeashLayer;
                Rect rect = fullscreenToFreeformAnimationConfig.mEndBounds;
                SurfaceControl.Transaction position = transaction.setPosition(surfaceControl3, rect.left, rect.top);
                SurfaceControl surfaceControl4 = fullscreenToFreeformAnimationConfig.mLeashLayer;
                float f = fullscreenToFreeformAnimationConfig.mEndScale;
                position.setScale(surfaceControl4, f, f).setWindowCrop(fullscreenToFreeformAnimationConfig.mLeashLayer, fullscreenToFreeformAnimationConfig.mEndW, fullscreenToFreeformAnimationConfig.mEndH);
            }
        }
        if (!isFlexibleSurfacesValid(baseAnimationConfig.mScreenshotLayer)) {
            surfaceControl = null;
        } else if (FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation() && baseAnimationConfig.mIsExChangeAnim && baseAnimationConfig.mChange.getSnapshot() != null) {
            surfaceControl = baseAnimationConfig.mScreenshotLayer;
        } else {
            reverseAnimationSession.mTransaction.remove(baseAnimationConfig.mScreenshotLayer);
            surfaceControl = null;
        }
        reverseAnimationSession.mTransaction.apply();
        ExchangeAnimationEndpoint exchangeAnimationEndpoint = reverseAnimationSession.mEndpoint;
        if (exchangeAnimationEndpoint != null) {
            exchangeAnimationEndpoint.mRunningSession = null;
            exchangeAnimationEndpoint.mSettledProfile = reverseAnimationSession.mCurrentProfile;
        }
        this.mReverseAnimationSessions.remove(multiSpringAnimation);
        if (reverseAnimationSession.mAnimations.size() == 1 && reverseAnimationSession.mAnimations.contains(multiSpringAnimation)) {
            z = true;
        }
        this.mTransactionPool.release(reverseAnimationSession.mTransaction);
        ShellExecutor shellExecutor = this.mMainExecutor;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda47 flexibleTaskTransitionHandler$$ExternalSyntheticLambda47 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda47();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda47.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda47.f$1 = surfaceControl;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda47.f$2 = reverseAnimationSession;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda47.f$3 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda47.f$4 = z;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda47);
    }

    private int getCurrChangeTaskId(TransitionInfo.Change change) {
        return change.getTaskInfo() != null ? change.getTaskInfo().taskId : System.identityHashCode(change.getLeash());
    }

    private int getCurrLeashLayerZByChange(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        int flexibleTaskLayerZ = FlexibleTaskTransitionUtils.getFlexibleTaskLayerZ(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
        if (flexibleTaskLayerZ > 0) {
            return transitionInfo.getChanges().size() + flexibleTaskLayerZ;
        }
        return Integer.MAX_VALUE;
    }

    private ExchangeAnimationEndpoint getExchangeAnimationEndpoint(ExchangeAnimationEndpoint exchangeAnimationEndpoint, ReverseAnimationSession reverseAnimationSession) {
        ArrayMap<Integer, ExchangeAnimationEndpoint> arrayMap;
        TransitionInfo.Change change = exchangeAnimationEndpoint.mChange;
        if (change == reverseAnimationSession.mCurrentConfig.mChange && (arrayMap = this.mExchangeAnimationEndpoints.get(reverseAnimationSession.mTransition)) != null) {
            for (int i = 0; i < arrayMap.size(); i++) {
                ExchangeAnimationEndpoint exchangeAnimationEndpointValueAt = arrayMap.valueAt(i);
                if (exchangeAnimationEndpointValueAt != null && change != exchangeAnimationEndpointValueAt.mChange) {
                    Log.i(TAG, "startSyntheticFullscreenToFreeformAnimation endpoint.mChange=" + exchangeAnimationEndpoint.mChange + " currChange=" + change);
                    return exchangeAnimationEndpointValueAt;
                }
            }
        }
        return exchangeAnimationEndpoint;
    }

    private Map<String, TransitionInfo.Change> getFlexibleTaskExchangeChangesMap(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        int size = transitionInfo.getChanges().size();
        ArrayMap arrayMap = new ArrayMap();
        if (FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation()) {
            for (int i = size - 1; i >= 0; i--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
                boolean zIsFlexibleTaskChanging = FlexibleTaskTransitionUtils.isFlexibleTaskChanging(flexibleTaskBundleFromChange);
                if (isFlexibleTaskMaximizedWithoutRotation(flexibleTaskBundleFromChange, transitionInfo, change)) {
                    if (FlexibleTaskTransitionUtils.getFlexibleTaskExitReason(flexibleTaskBundleFromChange) != 2) {
                        arrayMap.put(FLEXIBLE_TO_FULLSCREEN, change);
                        if (isFlexibleSurfacesValid(change.getLeash())) {
                            transaction.setLayer(change.getLeash(), Integer.MAX_VALUE);
                        }
                    }
                } else if (zIsFlexibleTaskChanging && FlexibleTaskTransitionUtils.isFlexibleTaskFullToDefaultAnim(flexibleTaskBundleFromChange) && (transitionInfo.getType() == 1107 || (FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation() && zIsFlexibleTaskChanging))) {
                    arrayMap.put(FULLSCREEN_TO_FLEXIBLE, change);
                    if (isFlexibleSurfacesValid(change.getLeash())) {
                        transaction.setLayer(change.getLeash(), SplitLayout.RESTING_DIM_LAYER);
                    }
                }
            }
        }
        return arrayMap;
    }

    private SurfaceControl getOrCreateScreenshot(TransitionInfo.Change change, TransitionInfo.Change change2, SurfaceControl.Transaction transaction) {
        SurfaceControl snapshot = change.getSnapshot();
        if (isFlexibleSurfacesValid(snapshot)) {
            transaction.reparent(snapshot, change2.getLeash());
            return snapshot;
        }
        if (!FlexibleTaskTransitionUtils.isFlexibleTaskSkipSnapshot(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change))) {
            Rect rect = new Rect(change.getStartAbsBounds());
            rect.offsetTo(0, 0);
            return ScreenshotUtils.takeScreenshot(transaction, change.getLeash(), change2.getLeash(), rect, Integer.MAX_VALUE);
        }
        Log.d(TAG, "getOrCreateScreenshot skip Snapshot " + change);
        return null;
    }

    private float getProgressVal(float f, float f2, float f3) {
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f3, f2, f, f2);
    }

    private float getResultBySpeedAndLimit(float f, int i, int i2) {
        if (f > 0.0f) {
            return 0.0f;
        }
        float f2 = f * (-1.0f);
        if (f2 < 4500.0f) {
            f2 = 4500.0f;
        } else if (f2 > 24000.0f) {
            f2 = 24000.0f;
        }
        float fPow = (float) (((double) ((f2 - 4500.0f) / 19500.0f)) < 0.5d ? 4.0f * r5 * r5 * r5 : 1.0d - (Math.pow((r5 * (-2.0f)) + 2.0f, 4.0d) / 2.0d));
        if (fPow >= 0.0f && fPow <= 1.0f) {
            return ((i2 - i) * fPow) + i;
        }
        StringBuilder sbM = KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(fPow, i, "getResultBySpeedAndLimit error easeInOutCubic=", " minValue=", "maxValue=");
        sbM.append(i2);
        Slog.e(TAG, sbM.toString());
        return i;
    }

    private AnimationSet getScreenShotAnimation(float f, Rect rect, Rect rect2, float f2, float f3, float f4, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f4, 0.0f);
        alphaAnimation.setDuration(200L);
        alphaAnimation.setInterpolator(this.mMAXAlphaInterpolator);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.initialize(rect.width(), rect.height(), rect2.width(), rect2.height());
        return animationSet;
    }

    private SurfaceControl getScreenShotLayerWithReparent(SurfaceControl.Transaction transaction, TransitionInfo.Change change, SurfaceControl surfaceControl, SurfaceControl surfaceControl2) {
        transaction.reparent(surfaceControl, surfaceControl2);
        SurfaceControl snapshot = change.getSnapshot();
        if (isFlexibleSurfacesValid(snapshot)) {
            transaction.reparent(snapshot, surfaceControl2);
        }
        return snapshot;
    }

    private TransitionInfo.Change getSingleRunningSessionChange() {
        TransitionInfo.Change change = null;
        if (this.mReverseAnimationSessions.values().size() == 1) {
            Iterator<ReverseAnimationSession> it = this.mReverseAnimationSessions.values().iterator();
            while (it.hasNext()) {
                change = it.next().mCurrentConfig.mChange;
            }
        }
        return change;
    }

    private static Rect getTransformingRect(Rect rect, Rect rect2, float f) {
        return new Rect((int) (((rect2.left - r0) * f) + rect.left), (int) (((rect2.top - r1) * f) + rect.top), (int) (((rect2.right - r2) * f) + rect.right), (int) ((f * (rect2.bottom - r5)) + rect.bottom));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCalAnimLayerZOrder(TransitionInfo.Change change, int i) {
        if (change == null) {
            return;
        }
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        if (FlexibleUtils.FLEXIBLE_EX_CHANGE_V2) {
            if (FlexibleTaskTransitionUtils.isFlexibleTaskBeenExChanging(flexibleTaskBundleFromChange) || FlexibleTaskTransitionUtils.isFlexibleTaskChanging(flexibleTaskBundleFromChange)) {
                Log.i(TAG, "setupAnimHierarchy " + change.getLeash() + ", layerZ=" + i);
                flexibleTaskBundleFromChange.putInt(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_LAYER_Z, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFlexibleSurfacesValid(SurfaceControl surfaceControl) {
        return surfaceControl != null && surfaceControl.isValid();
    }

    private boolean isFlexibleTaskChangingAnimationInNormal(SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, TransitionInfo.Change change, float f, float f2, Runnable runnable, TransitionInfo transitionInfo) {
        SurfaceControl surfaceControl;
        String str;
        SurfaceControl surfaceControl2;
        float f3;
        String str2;
        boolean z;
        float fPow;
        SurfaceControl leash = change.getLeash();
        SurfaceControl leash2 = transitionInfo.getRoot(TransitionUtil.rootIndexFor(change, transitionInfo)).getLeash();
        if (f2 == 0.0f) {
            Log.d(TAG, "rotatedScale = 0");
            return false;
        }
        if (!isFlexibleSurfacesValid(leash) || !isFlexibleSurfacesValid(leash2)) {
            Log.d(TAG, "changeLayer or parentLeash errot while changeLayer = " + leash + " parentLeash = " + leash2);
            return false;
        }
        Rect flexibleTaskVisibleBounds = getFlexibleTaskVisibleBounds(f, change.getStartAbsBounds());
        Rect flexibleTaskVisibleBounds2 = getFlexibleTaskVisibleBounds(f2, change.getEndAbsBounds());
        if (flexibleTaskVisibleBounds2.width() == 0 || flexibleTaskVisibleBounds.width() == 0) {
            Log.d(TAG, "changing anim error while endVisBounds or startVisBounds = 0");
            return false;
        }
        float flexibleTaskCornerRadius = FlexibleTaskTransitionUtils.getFlexibleTaskCornerRadius(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
        SurfaceControl screenShotLayerWithReparent = getScreenShotLayerWithReparent(transaction, change, leash, leash2);
        boolean zIsFlexibleSurfacesValid = isFlexibleSurfacesValid(screenShotLayerWithReparent);
        boolean z2 = Math.abs(flexibleTaskVisibleBounds.width() - flexibleTaskVisibleBounds2.width()) < 5 && Math.abs(flexibleTaskVisibleBounds.height() - flexibleTaskVisibleBounds2.height()) < 5;
        if (zIsFlexibleSurfacesValid) {
            surfaceControl = screenShotLayerWithReparent;
            snapshotCoverResizedTaskAnim(transaction, f, leash, surfaceControl, flexibleTaskVisibleBounds, flexibleTaskCornerRadius, z2);
        } else {
            surfaceControl = screenShotLayerWithReparent;
            Log.d(TAG, "screenshotLayer error while screenshotLayer = " + surfaceControl);
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (z2) {
            str = TAG;
            valueAnimatorOfFloat.setDuration(400L);
            surfaceControl2 = surfaceControl;
            f3 = 1.0f;
            valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        } else {
            str = TAG;
            valueAnimatorOfFloat.setDuration(336L);
            valueAnimatorOfFloat.setInterpolator(this.mCOUIMoveEaseInterpolator);
            surfaceControl2 = surfaceControl;
            f3 = 1.0f;
        }
        boolean z3 = flexibleTaskVisibleBounds.width() < flexibleTaskVisibleBounds.height() && flexibleTaskVisibleBounds2.width() > flexibleTaskVisibleBounds2.height();
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("startFlexibleTaskChangingAnimation scale=", f, " rotatedScale=", f2, "startVisBounds=");
        sbM.append(flexibleTaskVisibleBounds);
        sbM.append(" endVisBounds=");
        sbM.append(flexibleTaskVisibleBounds2);
        sbM.append(" isToLandScapeChange=");
        sbM.append(z3);
        String str3 = str;
        Log.d(str3, sbM.toString());
        float alpha = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
        boolean z4 = z2;
        if (z3) {
            str2 = str3;
            z = z3;
            fPow = (float) (1.0d / Math.pow(0.1499999761581421d, 4.0d));
        } else {
            str2 = str3;
            z = z3;
            fPow = f3;
        }
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda12 flexibleTaskTransitionHandler$$ExternalSyntheticLambda12 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda12();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$1 = leash;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$2 = valueAnimatorOfFloat;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$3 = flexibleTaskVisibleBounds;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$4 = flexibleTaskVisibleBounds2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$5 = f2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$6 = zIsFlexibleSurfacesValid;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$7 = f;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$8 = alpha;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$9 = z;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$10 = fPow;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$11 = z4;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$12 = flexibleTaskCornerRadius;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$13 = transactionAcquire;
        SurfaceControl surfaceControl3 = surfaceControl2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda12.f$14 = surfaceControl3;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda12);
        releaseChangingAnim(arrayList, runnable, surfaceControl3, transactionAcquire, valueAnimatorOfFloat, flexibleTaskTransitionHandler$$ExternalSyntheticLambda12);
        arrayList.add(valueAnimatorOfFloat);
        Log.d(str2, "startFlexibleTaskChangingAnimation finished");
        return true;
    }

    private boolean isFlexibleTaskMaximizedWithoutRotation(Bundle bundle, TransitionInfo transitionInfo, TransitionInfo.Change change) {
        return FlexibleTaskTransitionUtils.isFlexibleTaskMaximized(bundle) && (transitionInfo.getFlags() & 1073741824) == 0 && change.getStartRotation() == change.getEndRotation();
    }

    private boolean isNotSameRectSnapShotAndStartAbs(TransitionInfo.Change change, Bundle bundle) {
        if (change == null) {
            return false;
        }
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect flexibleTaskExchangeSnapShotRect = FlexibleTaskTransitionUtils.getFlexibleTaskExchangeSnapShotRect(bundle);
        Log.d(TAG, "isNotSameRectSnapShotAndStartAbs snapshotRect=" + flexibleTaskExchangeSnapShotRect + " startAbs=" + startAbsBounds);
        if (flexibleTaskExchangeSnapShotRect == null) {
            return false;
        }
        return (flexibleTaskExchangeSnapShotRect.width() == startAbsBounds.width() && flexibleTaskExchangeSnapShotRect.height() == startAbsBounds.height()) ? false : true;
    }

    private static boolean isSeamlessDisplayChangeTransition(TransitionInfo transitionInfo, DisplayController displayController) {
        if (transitionInfo == null) {
            return false;
        }
        if (FlexibleTaskTransitionUtils.isForceFlexibleSeamlessTransition(transitionInfo)) {
            Log.d(TAG, " isSeamlessDisplayChangeTransition force flexible seamless rotation.");
            return true;
        }
        if (transitionInfo.getType() != 6) {
            return false;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change != null && change.getMode() == 6 && change.hasFlags(32) && DefaultTransitionHandler.getRotationAnimationHint(change, transitionInfo, displayController) == 3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createMaximizedAnimationSet$31(MultiSpringAnimation multiSpringAnimation, MaximizedAnimationConfig maximizedAnimationConfig, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        multiSpringAnimation.addSpringHolder(new OplusSpringHolder(maximizedAnimationConfig.mLeashHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createMaximizedAnimationSet$32(MultiSpringAnimation multiSpringAnimation, MaximizedAnimationConfig maximizedAnimationConfig, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        multiSpringAnimation.addSpringHolder(new OplusSpringHolder(maximizedAnimationConfig.mScreenshotHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createMaximizedAnimationSet$45(MultiSpringAnimation multiSpringAnimation, SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        multiSpringAnimation.addSpringHolder(new OplusSpringHolder(surfaceAnimValueHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createMaximizedAnimationSet$46(MultiSpringAnimation multiSpringAnimation, SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        multiSpringAnimation.addSpringHolder(new OplusSpringHolder(surfaceAnimValueHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createMultiSpringAnimationForFullscreenToFreeform$38(MultiSpringAnimation multiSpringAnimation, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        multiSpringAnimation.addSpringHolder(new OplusSpringHolder(fullscreenToFreeformAnimationConfig.mLeashHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createMultiSpringAnimationForFullscreenToFreeform$39(MultiSpringAnimation multiSpringAnimation, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        multiSpringAnimation.addSpringHolder(new OplusSpringHolder(fullscreenToFreeformAnimationConfig.mScreenshotHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$finishReverseSession$26(SurfaceControl surfaceControl, ReverseAnimationSession reverseAnimationSession, MultiSpringAnimation multiSpringAnimation, boolean z) {
        if (isFlexibleSurfacesValid(surfaceControl)) {
            this.mNeedRemoveSurface.add(surfaceControl);
        }
        StringBuilder sb = new StringBuilder("finishReverseSession session.set=");
        sb.append(reverseAnimationSession.mCurrentConfig.mAnimations);
        sb.append(" session.mCurrentProfile isMax =");
        ChildHelper$$ExternalSyntheticOutline0.m(TAG, sb, reverseAnimationSession.mCurrentProfile == ReverseAnimationProfile.MAXIMIZED);
        reverseAnimationSession.mAnimations.remove(multiSpringAnimation);
        if (z) {
            this.mExchangeAnimationEndpoints.remove(reverseAnimationSession.mTransition);
        }
        reverseAnimationSession.mFinishCallback.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$isFlexibleTaskChangingAnimationInNormal$27(SurfaceControl surfaceControl, ValueAnimator valueAnimator, Rect rect, Rect rect2, float f, boolean z, float f2, float f3, boolean z2, float f4, boolean z3, float f5, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl2, ValueAnimator valueAnimator2) {
        float fWidth;
        float f6;
        float f7;
        float f8;
        float f9;
        float fPow = f3;
        if (!isFlexibleSurfacesValid(surfaceControl) && valueAnimator.isRunning()) {
            Log.w(TAG, "startFlexibleTaskChangingAnimation need force end anim because surface has release.");
            valueAnimator.cancel();
            return;
        }
        float animatedFraction = valueAnimator2.getAnimatedFraction();
        Rect transformingRect = getTransformingRect(rect, rect2, animatedFraction);
        float fWidth2 = transformingRect.width() / rect2.width();
        float f10 = fWidth2 * f;
        if (z) {
            fWidth = transformingRect.width() / rect.width();
            f6 = fWidth * f2;
        } else {
            fWidth = 1.0f;
            f6 = 1.0f;
        }
        if (!z2) {
            f7 = f6;
            f8 = f10;
            f9 = 0.0f;
            float f11 = fPow - (2.0f * animatedFraction);
            if (z3) {
                f11 = fPow - animatedFraction;
            }
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            fPow = f11;
        } else if (animatedFraction > 0.85f) {
            f9 = 0.0f;
            f7 = f6;
            f8 = f10;
            fPow = (float) ((Math.pow(animatedFraction - 0.85f, 4.0d) * (-f4) * fPow) + fPow);
        } else {
            f7 = f6;
            f8 = f10;
            f9 = 0.0f;
        }
        float fCalculateFlexibleChangingVisualCorner = calculateFlexibleChangingVisualCorner(f5, f2, f, animatedFraction);
        if (f8 != f9 && fWidth2 != f9) {
            float f12 = f8;
            transaction.show(surfaceControl).setPosition(surfaceControl, transformingRect.left, transformingRect.top).setMatrix(surfaceControl, f12, 0.0f, 0.0f, f8).setWindowCrop(surfaceControl, (int) (transformingRect.width() / f12), (int) (transformingRect.height() / f12));
            FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, surfaceControl, toFlexibleChangingLayerCornerRadius(fCalculateFlexibleChangingVisualCorner, f12));
        }
        if (z && f7 != f9 && fWidth != f9) {
            float f13 = f7;
            transaction.setPosition(surfaceControl2, transformingRect.left, transformingRect.top).setMatrix(surfaceControl2, f13, 0.0f, 0.0f, f7).setWindowCrop(surfaceControl2, (int) (transformingRect.width() / f13), (int) (transformingRect.height() / f13));
            FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, surfaceControl2, toFlexibleChangingLayerCornerRadius(fCalculateFlexibleChangingVisualCorner, f13)).setAlpha(surfaceControl2, fPow);
        }
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$mergeExchangeAnimIfNeed$17(Map map, SurfaceControl.Transaction transaction, IBinder iBinder, ArrayList arrayList, TransitionInfo transitionInfo, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (this.mReverseAnimationSessions.size() <= 0) {
            return;
        }
        TransitionInfo.Change change = (TransitionInfo.Change) map.get(FULLSCREEN_TO_FLEXIBLE);
        if (change != null && change.getStartAbsBounds() != null && isFlexibleSurfacesValid(change.getLeash())) {
            Rect startAbsBounds = change.getStartAbsBounds();
            transaction.setWindowCrop(change.getLeash(), startAbsBounds.width(), startAbsBounds.height()).apply();
        }
        Map<String, SurfaceControl> mapUpdateCurrTransitionInfoByReadyTransition = updateCurrTransitionInfoByReadyTransition(iBinder, map);
        int i = 0;
        int i2 = 0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof MultiSpringAnimation) {
                MultiSpringAnimation multiSpringAnimation = (MultiSpringAnimation) obj;
                if (multiSpringAnimation.isRunning() && this.mReverseAnimationSessions.containsKey(multiSpringAnimation)) {
                    i2++;
                }
            }
        }
        boolean z = false;
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            Object obj2 = arrayList.get(size2);
            if (obj2 instanceof MultiSpringAnimation) {
                MultiSpringAnimation multiSpringAnimation2 = (MultiSpringAnimation) obj2;
                Log.d(TAG, "mergeAnimation spring = " + multiSpringAnimation2 + " spring.isRunning()=" + multiSpringAnimation2.isRunning() + " mapList=" + map);
                if (tryReverseSpringAnimation(multiSpringAnimation2, iBinder, map, mapUpdateCurrTransitionInfoByReadyTransition)) {
                    if (i2 == 1) {
                        ensurePeerAnimationRunning(multiSpringAnimation2, transitionInfo, mapUpdateCurrTransitionInfoByReadyTransition, map);
                    }
                    StringBuilder sb = new StringBuilder("mergeAnimation schedule reverse spring = ");
                    sb.append(multiSpringAnimation2);
                    sb.append(" shouldStartPeer=");
                    ChildHelper$$ExternalSyntheticOutline0.m(TAG, sb, i2 == 1);
                    z = true;
                }
            }
        }
        if (z) {
            ShellExecutor shellExecutor = this.mMainExecutor;
            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0 flexibleTaskTransitionHandler$$ExternalSyntheticLambda0 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0(i);
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performAnimation$0(ArrayList arrayList, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (arrayList.isEmpty()) {
            Log.d(TAG, "call finish anim：" + iBinder);
            ArrayList<SurfaceControl> arrayList2 = this.mNeedRemoveSurface;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                SurfaceControl surfaceControl = arrayList2.get(i);
                i++;
                SurfaceControl surfaceControl2 = surfaceControl;
                if (isFlexibleSurfacesValid(surfaceControl2)) {
                    surfaceControl2.release();
                }
            }
            this.mNeedRemoveSurface.clear();
            this.mAnimations.remove(iBinder);
            this.mIsFlexibleClosingAnims.clear();
            this.mIsFlexibleChangingAnims.clear();
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performAnimation$1(IBinder iBinder) {
        boolean zBooleanValue;
        if (this.mShouldNotifyLogicEnd.containsKey(iBinder)) {
            synchronized (this.mShouldNotifyLogicEnd) {
                zBooleanValue = this.mShouldNotifyLogicEnd.remove(iBinder).booleanValue();
            }
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            Log.d(TAG, "call anim logic end: " + iBinder);
            AdaptiveSmoothShellAnimManager.getInstance().notifyTransitionLogicEnd(iBinder, this.mWindowOrganizer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$performAnimation$2(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            TransitionAnimationUtil.setAnimationThreadUx(true);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof Animator) {
                ((Animator) obj).start();
            } else if (obj instanceof MultiSpringAnimation) {
                ((MultiSpringAnimation) obj).start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$releaseChangingAnim$28(ArrayList arrayList, ValueAnimator valueAnimator, Runnable runnable) {
        arrayList.remove(valueAnimator);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseChangingAnim$29(SurfaceControl.Transaction transaction, ArrayList arrayList, ValueAnimator valueAnimator, Runnable runnable) {
        this.mTransactionPool.release(transaction);
        ShellExecutor shellExecutor = this.mMainExecutor;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda22 flexibleTaskTransitionHandler$$ExternalSyntheticLambda22 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda22(0);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda22.f$0 = arrayList;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda22.f$1 = valueAnimator;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda22.f$2 = runnable;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$replaceSpringHolders$19(MultiSpringAnimation multiSpringAnimation, BaseAnimationConfig baseAnimationConfig, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        multiSpringAnimation.addSpringHolder(new OplusSpringHolder(baseAnimationConfig.mLeashHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$replaceSpringHolders$20(MultiSpringAnimation multiSpringAnimation, BaseAnimationConfig baseAnimationConfig, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        multiSpringAnimation.addSpringHolder(new OplusSpringHolder(baseAnimationConfig.mScreenshotHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setLayerAndAlphaAnimating$3(SurfaceAnimValueHolder surfaceAnimValueHolder, MultiSpringAnimation multiSpringAnimation, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        OplusSpringHolder oplusSpringHolder = new OplusSpringHolder(surfaceAnimValueHolder, surfaceProperty);
        multiSpringAnimation.addSpringHolder(oplusSpringHolder);
        oplusSpringHolder.initStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupAnimationLifecycleListeners$34(MaximizedAnimationConfig maximizedAnimationConfig, MultiSpringAnimation multiSpringAnimation) {
        Log.i(TAG, "startSpringFlexibleTaskMaximizedAnimation onAnimationEnd config.mAnimations=" + maximizedAnimationConfig.mAnimations + " mAnimation=" + this.mAnimations);
        maximizedAnimationConfig.mAnimations.remove(multiSpringAnimation);
        maximizedAnimationConfig.mFinishCallback.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupAnimationLifecycleListeners$35(MultiSpringAnimation multiSpringAnimation, MultiSpringAnimation.OnMultiAnimationUpdateListener onMultiAnimationUpdateListener, SurfaceControl.Transaction transaction, MaximizedAnimationConfig maximizedAnimationConfig) {
        multiSpringAnimation.removeUpdateListener(onMultiAnimationUpdateListener);
        this.mTransactionPool.release(transaction);
        ShellExecutor shellExecutor = this.mMainExecutor;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda2 flexibleTaskTransitionHandler$$ExternalSyntheticLambda2 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda2(1);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda2.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda2.f$1 = maximizedAnimationConfig;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda2.f$2 = multiSpringAnimation;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupAnimationLifecycleListeners$36(MaximizedAnimationConfig maximizedAnimationConfig, MultiSpringAnimation multiSpringAnimation) {
        Log.d(TAG, "startSpringFlexibleTaskMaximizedAnimation onAnimationStart");
        setFrameRateIfNeed(maximizedAnimationConfig.mLeashLayer, true, 20105);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupAnimationLifecycleListeners$37(MaximizedAnimationConfig maximizedAnimationConfig, MultiSpringAnimation multiSpringAnimation, MultiSpringAnimation multiSpringAnimation2, boolean z) {
        Log.d(TAG, "onAnimationLogicEnd " + maximizedAnimationConfig.mChange);
        multiSpringAnimation.skipToEnd();
        Runnable runnable = maximizedAnimationConfig.mLogicEndCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupFullscreenToFreeformAnimationLifecycleListeners$42(FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, MultiSpringAnimation multiSpringAnimation) {
        Log.d(TAG, "endFullscreenToFreeformSpringAnimation will remove config.mAnimations=" + fullscreenToFreeformAnimationConfig.mAnimations + " animationSet=" + multiSpringAnimation);
        fullscreenToFreeformAnimationConfig.mAnimations.remove(multiSpringAnimation);
        fullscreenToFreeformAnimationConfig.mFinishCallback.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupFullscreenToFreeformAnimationLifecycleListeners$43(MultiSpringAnimation multiSpringAnimation, MultiSpringAnimation.OnMultiAnimationUpdateListener onMultiAnimationUpdateListener, SurfaceControl.Transaction transaction, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig) {
        multiSpringAnimation.removeUpdateListener(onMultiAnimationUpdateListener);
        this.mTransactionPool.release(transaction);
        ShellExecutor shellExecutor = this.mMainExecutor;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25 flexibleTaskTransitionHandler$$ExternalSyntheticLambda25 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25(0);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda25.f$0 = fullscreenToFreeformAnimationConfig;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda25.f$1 = multiSpringAnimation;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda25);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupFullscreenToFreeformAnimationLifecycleListeners$44(FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, MultiSpringAnimation multiSpringAnimation) {
        Log.d(TAG, "startFullscreenToFreeformSpringAnimation onAnimationStart");
        FlexibleUtils.setFrameRateIfNeed(fullscreenToFreeformAnimationConfig.mLeashLayer, true, FlexibleUtils.ANIMATION_TYPE_STATE_CHANGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupFullscreenToFreeformAnimationListenersLegacy$40(FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, SurfaceControl.Transaction transaction, MultiSpringAnimation multiSpringAnimation) {
        if (isFlexibleSurfacesValid(fullscreenToFreeformAnimationConfig.mLeashLayer) || !multiSpringAnimation.isRunning()) {
            applyFullScreenToFreeform(fullscreenToFreeformAnimationConfig, transaction, true);
        } else {
            Log.w(TAG, "startFullscreenToFreeformSpringAnimation invalid leash");
            multiSpringAnimation.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupFullscreenToFreeformAnimationListenersLegacy$41(FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, MultiSpringAnimation multiSpringAnimation, MultiSpringAnimation multiSpringAnimation2, boolean z) {
        Log.d(TAG, "onAnimationLogicEnd " + fullscreenToFreeformAnimationConfig.mChange);
        multiSpringAnimation.skipToEnd();
        Runnable runnable = fullscreenToFreeformAnimationConfig.mLogicEndCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMaximizedAnimationListeners$33(MaximizedAnimationConfig maximizedAnimationConfig, SurfaceControl.Transaction transaction, ArrayList arrayList, MultiSpringAnimation multiSpringAnimation) {
        if (!isFlexibleSurfacesValid(maximizedAnimationConfig.mLeashLayer) && multiSpringAnimation.isRunning()) {
            Log.w(TAG, "startSpringFlexibleTaskMaximizedAnimation invalid leash");
            multiSpringAnimation.cancel();
        } else {
            if (!isFlexibleSurfacesValid(maximizedAnimationConfig.mLeashLayer) || multiSpringAnimHasAbort(maximizedAnimationConfig.mSpringAnimation)) {
                return;
            }
            applyMaximizedAnimation(maximizedAnimationConfig, transaction, arrayList);
            transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
            transaction.apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupReverseSessionAnimationListeners$23(ReverseAnimationSession reverseAnimationSession, MultiSpringAnimation multiSpringAnimation) {
        if (isFlexibleSurfacesValid(reverseAnimationSession.mCurrentConfig.mLeashLayer) || !multiSpringAnimation.isRunning()) {
            applyReverseSessionFrame(reverseAnimationSession);
        } else {
            Log.w(TAG, "setupReverseSessionAnimationListeners invalid leash");
            multiSpringAnimation.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupReverseSessionAnimationListeners$24(ReverseAnimationSession reverseAnimationSession, MultiSpringAnimation multiSpringAnimation) {
        ReverseAnimationProfile reverseAnimationProfile = reverseAnimationSession.mCurrentProfile;
        ReverseAnimationProfile reverseAnimationProfile2 = ReverseAnimationProfile.MAXIMIZED;
        BaseAnimationConfig baseAnimationConfig = reverseAnimationSession.mCurrentConfig;
        if (reverseAnimationProfile == reverseAnimationProfile2) {
            setFrameRateIfNeed(baseAnimationConfig.mLeashLayer, true, 20105);
        } else {
            FlexibleUtils.setFrameRateIfNeed(baseAnimationConfig.mLeashLayer, true, FlexibleUtils.ANIMATION_TYPE_STATE_CHANGE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupReverseSessionAnimationListeners$25(BaseAnimationConfig baseAnimationConfig, MultiSpringAnimation multiSpringAnimation, MultiSpringAnimation multiSpringAnimation2, boolean z) {
        Log.d(TAG, "onAnimationLogicEnd " + baseAnimationConfig.mChange);
        multiSpringAnimation.skipToEnd();
        Runnable runnable = baseAnimationConfig.mLogicEndCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFlexibleAnimation$6(SurfaceControl surfaceControl, ValueAnimator valueAnimator, Transformation transformation, Animation animation, Point point, float f, SurfaceControl.Transaction transaction, float[] fArr, boolean z, int i, SurfaceControl.Transaction transaction2, float f2, float f3, ValueAnimator valueAnimator2) {
        if (!isFlexibleSurfacesValid(surfaceControl) && valueAnimator.isRunning()) {
            Log.w(TAG, " startFlexibleAnimation current leash is not valid.");
            valueAnimator.cancel();
            return;
        }
        long jMin = Math.min(valueAnimator.getDuration(), valueAnimator.getCurrentPlayTime());
        transformation.clear();
        animation.getTransformation(jMin, transformation);
        transformation.getMatrix().postTranslate(point.x, point.y);
        transformation.getMatrix().preScale(f, f, 0.0f, 0.0f);
        transaction.setMatrix(surfaceControl, transformation.getMatrix(), fArr);
        if (!z) {
            transaction.setAlpha(surfaceControl, transformation.getAlpha());
        }
        if (i > 0) {
            transaction2.setShadowParams(surfaceControl, i, FLEXIBLE_SHADOW_OFFSET_X, FLEXIBLE_SHADOW_OFFSET_Y, (transformation.getAlpha() / f3) * f2);
        }
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startFlexibleAnimation$7(ArrayList arrayList, ValueAnimator valueAnimator, Runnable runnable) {
        arrayList.remove(valueAnimator);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFlexibleAnimation$8(SurfaceControl.Transaction transaction, ArrayList arrayList, ValueAnimator valueAnimator, Runnable runnable) {
        this.mTransactionPool.release(transaction);
        ShellExecutor shellExecutor = this.mMainExecutor;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda22 flexibleTaskTransitionHandler$$ExternalSyntheticLambda22 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda22(1);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda22.f$0 = arrayList;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda22.f$1 = valueAnimator;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda22.f$2 = runnable;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startLayerZChangeAnimation$4(SurfaceAnimValueHolder surfaceAnimValueHolder, MultiSpringAnimation multiSpringAnimation, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        OplusSpringHolder oplusSpringHolder = new OplusSpringHolder(surfaceAnimValueHolder, surfaceProperty);
        multiSpringAnimation.addSpringHolder(oplusSpringHolder);
        oplusSpringHolder.initStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startSpringFlexibleAnimation$13(MultiSpringAnimation multiSpringAnimation, SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        multiSpringAnimation.addSpringHolder(new OplusSpringHolder(surfaceAnimValueHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startSpringFlexibleAnimation$14(ArrayList arrayList, MultiSpringAnimation multiSpringAnimation, Runnable runnable) {
        arrayList.remove(multiSpringAnimation);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSpringFlexibleAnimation$15(SurfaceControl.Transaction transaction, ArrayList arrayList, MultiSpringAnimation multiSpringAnimation, Runnable runnable) {
        this.mTransactionPool.release(transaction);
        ShellExecutor shellExecutor = this.mMainExecutor;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda2 flexibleTaskTransitionHandler$$ExternalSyntheticLambda2 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda2(2);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda2.f$0 = arrayList;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda2.f$1 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda2.f$2 = runnable;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSpringFlexibleChangeAnim$10(SurfaceControl.Transaction transaction, ArrayList arrayList, SpringAnimation springAnimation, Runnable runnable) {
        this.mTransactionPool.release(transaction);
        ShellExecutor shellExecutor = this.mMainExecutor;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda2 flexibleTaskTransitionHandler$$ExternalSyntheticLambda2 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda2(0);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda2.f$0 = arrayList;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda2.f$1 = springAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda2.f$2 = runnable;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startSpringFlexibleChangeAnim$11(Rect rect, Rect rect2, Rect rect3, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, android.view.SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect4, float f11, android.view.SurfaceControl surfaceControl2, android.view.SurfaceControl surfaceControl3, DynamicAnimation dynamicAnimation, float f12, float f13) {
        float fWidth = ((rect2.width() - rect.width()) * f12) + rect.width();
        float fHeight = ((rect2.height() - rect.height()) * f12) + rect.height();
        float f14 = ((rect2.left - r9) * f12) + rect.left;
        float f15 = ((rect2.top - r14) * f12) + rect.top;
        rect3.set((int) f14, (int) f15, (int) (f14 + fWidth), (int) (f15 + fHeight));
        float f16 = ((f2 - f) * f12) + f;
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f4, f3, f12, f3);
        float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f6, f5, f12, f5);
        float fM3 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f6, f7, f12, f7);
        float f17 = f8 / f9;
        float fM4 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f10, f17, f12, f17);
        float f18 = (((f10 * fM2) - f8) * f12) + f8;
        float f19 = 1.0f - f12;
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.setScale(surfaceControl, f16 / fM2, fM / fM3);
            FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, surfaceControl, f18).setAlpha(surfaceControl, f19);
        }
        int iWidth = (int) ((rect4.width() * 0.5f) - (f11 / fM2));
        int iHeight = (int) ((rect4.height() * 0.5f) - (f11 / fM3));
        if (surfaceControl2 != null && surfaceControl2.isValid()) {
            transaction.setScale(surfaceControl2, 1.0f / fM2, 1.0f / fM3).setPosition(surfaceControl2, iWidth, iHeight).setAlpha(surfaceControl2, f19);
        }
        if (surfaceControl3 != null && surfaceControl3.isValid()) {
            transaction.setPosition(surfaceControl3, rect3.left, rect3.top).setWindowCrop(surfaceControl3, rect4.width(), rect4.height()).setScale(surfaceControl3, fM2, fM3);
            FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, surfaceControl3, fM4);
        }
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSpringFlexibleChangeAnim$12(android.view.SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, android.view.SurfaceControl surfaceControl2, android.view.SurfaceControl surfaceControl3, Rect rect, Rect rect2, float f, Runnable runnable, DynamicAnimation dynamicAnimation, boolean z, float f2, float f3) {
        if (isFlexibleSurfacesValid(surfaceControl)) {
            transaction.remove(surfaceControl);
        }
        if (isFlexibleSurfacesValid(surfaceControl2)) {
            transaction.remove(surfaceControl2);
        }
        if (isFlexibleSurfacesValid(surfaceControl3)) {
            transaction.setPosition(surfaceControl3, rect.left, rect.top).setWindowCrop(surfaceControl3, rect2.width(), rect2.height()).setScale(surfaceControl3, f, f);
        }
        transaction.apply();
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startSpringFlexibleChangeAnim$9(ArrayList arrayList, SpringAnimation springAnimation, Runnable runnable) {
        arrayList.remove(springAnimation);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSpringFlexibleTaskMaximizedAnimation$30(TransitionInfo transitionInfo) {
        setExChangeToMiniLayerZ(transitionInfo, this.mFullscreenToFreeformAnimationConfig, this.mFlexibleExChangeToMiniChange);
        this.mFlexibleExChangeToMiniChange = null;
        this.mFullscreenToFreeformAnimationConfig = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSyntheticFullscreenToFreeformAnimation$22(boolean z, ReverseAnimationSession reverseAnimationSession, android.view.SurfaceControl surfaceControl, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig) {
        android.view.SurfaceControl surfaceControl2;
        if (!z || reverseAnimationSession == null) {
            surfaceControl2 = null;
        } else {
            BaseAnimationConfig baseAnimationConfig = reverseAnimationSession.mCurrentConfig;
            surfaceControl2 = baseAnimationConfig.mScreenshotLayer;
            baseAnimationConfig.mScreenshotLayer = surfaceControl;
        }
        updateLayerInExChangeAnimating(this.mFlexibleExChangeToMiniChange, fullscreenToFreeformAnimationConfig, surfaceControl2, surfaceControl);
        this.mFlexibleExChangeToMiniChange = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSyntheticMaximizedAnimation$21() {
        updateLayerInExChangeAnimating(this.mFlexibleExChangeToMiniChange, this.mFullscreenToFreeformAnimationConfig, null, null);
        this.mFlexibleExChangeToMiniChange = null;
        this.mFullscreenToFreeformAnimationConfig = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryReverseSpringAnimation$18(boolean z, ReverseAnimationSession reverseAnimationSession, TransitionInfo.Change change) {
        android.view.SurfaceControl surfaceControl;
        if (z) {
            BaseAnimationConfig baseAnimationConfig = reverseAnimationSession.mCurrentConfig;
            surfaceControl = baseAnimationConfig.mScreenshotLayer;
            baseAnimationConfig.mScreenshotLayer = change.getSnapshot();
        } else {
            surfaceControl = null;
        }
        updateLayerInExChangeAnimating(this.mFlexibleExChangeToMiniChange, this.mFullscreenToFreeformAnimationConfig, surfaceControl, reverseAnimationSession.mCurrentConfig.mScreenshotLayer);
        this.mFlexibleExChangeToMiniChange = null;
    }

    private void mergeExchangeAnimIfNeed(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, Map<String, TransitionInfo.Change> map, ArrayList<Object> arrayList) {
        if (FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation() && map.size() == 2) {
            ShellExecutor shellExecutor = this.mAnimExecutor;
            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda39 flexibleTaskTransitionHandler$$ExternalSyntheticLambda39 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda39();
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda39.f$0 = this;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda39.f$1 = map;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda39.f$2 = transaction;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda39.f$3 = iBinder;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda39.f$4 = arrayList;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda39.f$5 = transitionInfo;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda39.f$6 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda39);
        }
    }

    public static void modifyLeashScale(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, TransitionInfo.Change change, float f, boolean z) {
        if (transitionInfo == null || transaction == null || change == null || f == 0.0f) {
            return;
        }
        if (z && change.getStartRotation() != change.getEndRotation()) {
            Log.d(TAG, "modifyLeashScale no need remove change, will be used by DefaultTransitionHandler:" + change);
            return;
        }
        android.view.SurfaceControl leash = change.getLeash();
        if (leash != null) {
            Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
            if (FlexibleTaskTransitionUtils.isFlexibleExChangeTransition(transitionInfo) || (transitionInfo.getType() == 6 && FlexibleTransitionUtils.isFlexibleActivityTransition(flexibleTaskBundleFromChange))) {
                if (change.getMode() == 2 || change.getMode() == 4) {
                    transaction.setAlpha(leash, 0.0f);
                }
                Log.d(TAG, "modifyLeashScale no need remove change for exchangeAnim: " + change);
                return;
            }
            transaction.setMatrix(leash, f, 0.0f, 0.0f, f);
            if (FlexibleTransitionUtils.isFlexibleActivityTransition(flexibleTaskBundleFromChange)) {
                if (change.getMode() == 2) {
                    transaction.hide(leash);
                    Log.d(TAG, "modifyLeashScale hide closing flexible activity: " + change);
                } else {
                    Rect startAbsBounds = change.getStartAbsBounds();
                    float flexibleTaskCornerRadius = FlexibleTaskTransitionUtils.getFlexibleTaskCornerRadius(flexibleTaskBundleFromChange);
                    transaction.setWindowCrop(leash, startAbsBounds.width(), startAbsBounds.height());
                    FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, leash, flexibleTaskCornerRadius);
                }
            }
            Log.d(TAG, "remove change form info " + change);
            transitionInfo.getChanges().remove(change);
        }
    }

    private static boolean multiSpringAnimHasAbort(MultiSpringAnimation multiSpringAnimation) {
        if (multiSpringAnimation == null) {
            return false;
        }
        return multiSpringAnimation.mIsAbort;
    }

    private boolean performAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction2) {
        boolean z;
        int i;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25 flexibleTaskTransitionHandler$$ExternalSyntheticLambda25;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda51 flexibleTaskTransitionHandler$$ExternalSyntheticLambda51;
        FlexibleTaskTransitionHandler flexibleTaskTransitionHandler;
        FlexibleTaskTransitionHandler flexibleTaskTransitionHandler2 = this;
        TransitionInfo transitionInfo2 = transitionInfo;
        if (DEBUG) {
            Log.d(TAG, " performAnimation transition:" + iBinder + " ,info:" + transitionInfo2);
        }
        boolean z2 = false;
        if (flexibleTaskTransitionHandler2.mAnimations.containsKey(iBinder)) {
            Log.w(TAG, " Got a duplicate startAnimation call for " + iBinder);
            return false;
        }
        if (!flexibleTaskTransitionHandler2.consumedByThisHandler(transitionInfo2)) {
            Log.d(TAG, " no need handler this transitionInfo: " + transitionInfo2);
            return false;
        }
        ArrayList<Object> arrayList = new ArrayList<>();
        flexibleTaskTransitionHandler2.mAnimations.put(iBinder, arrayList);
        int i2 = 2;
        if (transitionInfo2.getFlags() == 0 && (transitionInfo2.getType() == 2 || transitionInfo2.getType() == 4)) {
            flexibleTaskTransitionHandler2.mIsFlexibleClosingAnims.put(iBinder, Boolean.TRUE);
        }
        if (transitionInfo2.getFlags() == 0 && transitionInfo2.getType() == 6) {
            flexibleTaskTransitionHandler2.mIsFlexibleChangingAnims.put(iBinder, Boolean.TRUE);
        }
        if (FlexibleTaskTransitionUtils.isFlexibleExChangeTransition(transitionInfo2)) {
            synchronized (flexibleTaskTransitionHandler2.mShouldNotifyLogicEnd) {
                flexibleTaskTransitionHandler2.mShouldNotifyLogicEnd.put(iBinder, Boolean.TRUE);
            }
        }
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda51 flexibleTaskTransitionHandler$$ExternalSyntheticLambda512 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda51();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda512.f$0 = flexibleTaskTransitionHandler2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda512.f$1 = arrayList;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda512.f$2 = iBinder;
        Transitions.TransitionFinishCallback transitionFinishCallback2 = transitionFinishCallback;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda512.f$3 = transitionFinishCallback2;
        VarHandle.storeStoreFence();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25 flexibleTaskTransitionHandler$$ExternalSyntheticLambda252 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25(i2);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda252.f$0 = flexibleTaskTransitionHandler2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda252.f$1 = iBinder;
        VarHandle.storeStoreFence();
        int size = transitionInfo2.getChanges().size();
        boolean z3 = true;
        boolean z4 = OplusFlexibleTaskRotationController.getInstance().enableFlexibleSeamlessTransition(transitionInfo2, iBinder) && isSeamlessDisplayChangeTransition(transitionInfo2, flexibleTaskTransitionHandler2.mDisplayController);
        int i3 = size - 1;
        boolean z5 = false;
        while (i3 >= 0) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo2.getChanges().get(i3);
            Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
            float flexibleTaskScale = FlexibleTaskTransitionUtils.getFlexibleTaskScale(flexibleTaskBundleFromChange);
            boolean z6 = z2;
            boolean zIsFlexibleTaskChanging = FlexibleTaskTransitionUtils.isFlexibleTaskChanging(flexibleTaskBundleFromChange);
            if (change.getTaskInfo() != null) {
                z = z3;
                i = change.getTaskInfo().taskId;
            } else {
                z = z3;
                i = -1;
            }
            ArrayList<Object> arrayList2 = arrayList;
            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda51 flexibleTaskTransitionHandler$$ExternalSyntheticLambda513 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda512;
            ChildHelper$$ExternalSyntheticOutline0.m(flexibleTaskScale, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("taskId: ", i, " isFlexibleChangingAnim ", " startAnimation() scale: ", zIsFlexibleTaskChanging));
            if (!flexibleTaskTransitionHandler2.isFlexibleTaskMaximizedWithoutRotation(flexibleTaskBundleFromChange, transitionInfo2, change)) {
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda25 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda252;
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda512 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda513;
                if (zIsFlexibleTaskChanging && FlexibleTaskTransitionUtils.isFlexibleTaskFullToDefaultAnim(flexibleTaskBundleFromChange)) {
                    Log.d(TAG, "start full to default changingAnim " + change);
                    if (FlexibleTaskTransitionUtils.isFlexibleTaskCornerToDefaultAnim(flexibleTaskBundleFromChange)) {
                        float flexibleTaskStartScale = FlexibleTaskTransitionUtils.getFlexibleTaskStartScale(flexibleTaskBundleFromChange);
                        if (FlexibleTaskTransitionUtils.getFlexibleTaskScaleIconSurface(flexibleTaskBundleFromChange) != null) {
                            flexibleTaskTransitionHandler$$ExternalSyntheticLambda51 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda512;
                            startSpringFlexibleChangeAnim(transaction, arrayList2, flexibleTaskTransitionHandler$$ExternalSyntheticLambda51, change, flexibleTaskScale);
                            flexibleTaskTransitionHandler = this;
                        } else {
                            isFlexibleTaskChangingAnimationInNormal(transaction, arrayList2, change, flexibleTaskStartScale, FlexibleTaskTransitionUtils.getFlexibleTaskAfterRotatedScale(flexibleTaskBundleFromChange), flexibleTaskTransitionHandler$$ExternalSyntheticLambda512, transitionInfo);
                            flexibleTaskTransitionHandler$$ExternalSyntheticLambda51 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda512;
                            flexibleTaskTransitionHandler = this;
                        }
                        arrayList = arrayList2;
                        flexibleTaskTransitionHandler2 = flexibleTaskTransitionHandler;
                        transitionInfo2 = transitionInfo;
                        flexibleTaskTransitionHandler$$ExternalSyntheticLambda512 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda51;
                    } else {
                        if (transitionInfo.getType() != 1107 && !FlexibleTaskTransitionUtils.isFlexibleExChangeV2(transitionInfo)) {
                            this.mTaskOperations.handleFullscreenToFreeformAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback2);
                            this.mAnimations.remove(iBinder);
                            Log.d(TAG, "start default full to flexibleTask anim success");
                            return z;
                        }
                        arrayList = arrayList2;
                        flexibleTaskTransitionHandler$$ExternalSyntheticLambda512 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda512;
                        performExchangeFullToFlexibleAnim(iBinder, transitionInfo, transaction, arrayList, change, flexibleTaskTransitionHandler$$ExternalSyntheticLambda512, flexibleTaskTransitionHandler$$ExternalSyntheticLambda25);
                        flexibleTaskTransitionHandler$$ExternalSyntheticLambda25 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda25;
                        flexibleTaskTransitionHandler2 = this;
                        transitionInfo2 = transitionInfo;
                    }
                } else if (zIsFlexibleTaskChanging) {
                    arrayList = arrayList2;
                    transitionInfo2 = transitionInfo;
                    if (isFlexibleTaskChangingAnimationInNormal(transaction, arrayList2, change, flexibleTaskScale, FlexibleTaskTransitionUtils.getFlexibleTaskAfterRotatedScale(flexibleTaskBundleFromChange), flexibleTaskTransitionHandler$$ExternalSyntheticLambda512, transitionInfo)) {
                        Log.d(TAG, "FlexibleTaskChangingAnimationInNormal success");
                    } else {
                        Log.d(TAG, "FlexibleTaskChangingAnimation some leash is null");
                        modifyLeashScale(transitionInfo2, transaction, change, flexibleTaskScale, z4);
                    }
                    flexibleTaskTransitionHandler2 = this;
                } else {
                    arrayList = arrayList2;
                    transitionInfo2 = transitionInfo;
                    if (FlexibleTaskTransitionUtils.isFlexibleTaskHasDefaultAnimation(flexibleTaskBundleFromChange)) {
                        flexibleTaskTransitionHandler$$ExternalSyntheticLambda51 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda512;
                        flexibleTaskTransitionHandler2 = this;
                        flexibleTaskTransitionHandler2.startSpringFlexibleDefaultAnim(transaction, arrayList, flexibleTaskTransitionHandler$$ExternalSyntheticLambda51, change, flexibleTaskScale, transitionInfo2);
                        arrayList = arrayList;
                        transitionInfo2 = transitionInfo2;
                        flexibleTaskTransitionHandler$$ExternalSyntheticLambda512 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda51;
                    } else {
                        flexibleTaskTransitionHandler2 = this;
                        if (FlexibleTaskTransitionUtils.isFlexibleTask(flexibleTaskBundleFromChange) || FlexibleTransitionUtils.isFlexibleActivityTransition(flexibleTaskBundleFromChange)) {
                            modifyLeashScale(transitionInfo2, transaction, change, flexibleTaskScale, z4);
                        }
                    }
                }
            } else if (FlexibleTaskTransitionUtils.getFlexibleTaskExitReason(flexibleTaskBundleFromChange) != 2) {
                FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25 flexibleTaskTransitionHandler$$ExternalSyntheticLambda253 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda252;
                arrayList = arrayList2;
                flexibleTaskTransitionHandler2.startSpringFlexibleTaskMaximizedAnimation(iBinder, transitionInfo2, transaction, arrayList, change, flexibleTaskScale, flexibleTaskTransitionHandler$$ExternalSyntheticLambda513, flexibleTaskTransitionHandler$$ExternalSyntheticLambda253);
                flexibleTaskTransitionHandler2 = this;
                transitionInfo2 = transitionInfo;
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda512 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda513;
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda25 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda253;
            } else {
                flexibleTaskTransitionHandler2 = this;
                transitionInfo2 = transitionInfo;
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda25 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda252;
                z5 = z;
                arrayList = arrayList2;
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda512 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda513;
            }
            i3--;
            transitionFinishCallback2 = transitionFinishCallback;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda252 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda25;
            z2 = z6;
            z3 = z;
        }
        boolean z7 = z2;
        boolean z8 = z3;
        if (arrayList.isEmpty() && !z5) {
            if (DEBUG) {
                Log.d(TAG, "other TransitionHandler work");
            }
            return z7;
        }
        transaction.apply();
        ShellExecutor shellExecutor = flexibleTaskTransitionHandler2.mAnimExecutor;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0 flexibleTaskTransitionHandler$$ExternalSyntheticLambda0 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0(2);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = arrayList;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda0);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda512.run();
        return z8;
    }

    private void performExchangeFullToFlexibleAnim(IBinder iBinder, final TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, final TransitionInfo.Change change, Runnable runnable, Runnable runnable2) {
        final FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfigStartFullscreenToFreeformSpringAnimation = startFullscreenToFreeformSpringAnimation(iBinder, transitionInfo, transaction, arrayList, change, runnable, runnable2);
        Boolean bool = (Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_NAME_TRANSITION_EXTENDED_INFO_HAS_FLAG, new Class[]{Integer.TYPE}, 256);
        AnimationStateManager.AnimationState animationState = this.mAnimationStateManager.getAnimationState(this.mFlexibleExChangeToFullTransition);
        Log.d(TAG, "performExchangeFullToFlexibleAnim isExchangeRotaion:" + bool + " ,toFullAnimState:" + animationState);
        if (animationState == null && FlexibleUtils.FLEXIBLE_EX_CHANGE_V2) {
            this.mFlexibleExChangeToMiniChange = change;
            this.mFullscreenToFreeformAnimationConfig = fullscreenToFreeformAnimationConfigStartFullscreenToFreeformSpringAnimation;
        }
        if ((bool == null || !bool.booleanValue()) && animationState != null && !animationState.hasNotifiedThreshold) {
            Slog.d(TAG, " exchange will delay set z layer." + change);
            this.mAnimationStateManager.addProgressCallback(this.mFlexibleExChangeToFullTransition, new ITransitionProgressCallback() { // from class: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.1
                @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.ITransitionProgressCallback
                public void onProgressThresholdReached() {
                    if (FlexibleUtils.FLEXIBLE_EX_CHANGE_V2) {
                        FlexibleTaskTransitionHandler.this.setExChangeToMiniLayerZ(transitionInfo, fullscreenToFreeformAnimationConfigStartFullscreenToFreeformSpringAnimation, change);
                        return;
                    }
                    Slog.d(FlexibleTaskTransitionHandler.TAG, " onProgressThresholdReached start set z layer." + change);
                    FlexibleTaskTransitionHandler.this.startLayerZChangeAnimation(transitionInfo, fullscreenToFreeformAnimationConfigStartFullscreenToFreeformSpringAnimation, change);
                }
            });
        } else if (!FlexibleUtils.FLEXIBLE_EX_CHANGE_V2) {
            Slog.d(TAG, " exchange will immediate set z layer:" + change);
            startLayerZChangeAnimation(transitionInfo, fullscreenToFreeformAnimationConfigStartFullscreenToFreeformSpringAnimation, change);
        }
        Log.d(TAG, "start exchange full to flexibleTask anim success");
    }

    private ExchangeAnimationEndpoint registerExchangeAnimationEndpoint(ReverseAnimationSession reverseAnimationSession) {
        int currChangeTaskId = getCurrChangeTaskId(reverseAnimationSession.mCurrentConfig.mChange);
        ArrayMap<Integer, ExchangeAnimationEndpoint> arrayMap = this.mExchangeAnimationEndpoints.get(reverseAnimationSession.mTransition);
        if (arrayMap == null) {
            arrayMap = new ArrayMap<>();
            this.mExchangeAnimationEndpoints.put(reverseAnimationSession.mTransition, arrayMap);
        }
        ExchangeAnimationEndpoint exchangeAnimationEndpoint = arrayMap.get(Integer.valueOf(currChangeTaskId));
        if (exchangeAnimationEndpoint == null) {
            exchangeAnimationEndpoint = new ExchangeAnimationEndpoint(reverseAnimationSession.mTransition, currChangeTaskId);
            arrayMap.put(Integer.valueOf(currChangeTaskId), exchangeAnimationEndpoint);
        } else if (exchangeAnimationEndpoint.mCurrentProfile != reverseAnimationSession.mCurrentProfile) {
            return exchangeAnimationEndpoint;
        }
        Log.d(TAG, "registerExchangeAnimationEndpoint will update endpoint ");
        exchangeAnimationEndpoint.mChange = reverseAnimationSession.mCurrentConfig.mChange;
        exchangeAnimationEndpoint.mAnimations = reverseAnimationSession.mAnimations;
        exchangeAnimationEndpoint.mFinishCallback = reverseAnimationSession.mFinishCallback;
        exchangeAnimationEndpoint.mFullscreenBounds = new Rect(reverseAnimationSession.mFullscreenBounds);
        exchangeAnimationEndpoint.mFlexibleTaskBounds = new Rect(reverseAnimationSession.mFlexibleTaskBounds);
        exchangeAnimationEndpoint.mFlexibleScale = reverseAnimationSession.mFlexibleScale;
        exchangeAnimationEndpoint.mAlpha = reverseAnimationSession.mAlpha;
        exchangeAnimationEndpoint.mCornerRadius = reverseAnimationSession.mCornerRadius;
        exchangeAnimationEndpoint.mShadowRadius = reverseAnimationSession.mShadowRadius;
        exchangeAnimationEndpoint.mUseCrop = reverseAnimationSession.mUseCrop;
        exchangeAnimationEndpoint.mCropPreferRight = reverseAnimationSession.mCropPreferRight;
        exchangeAnimationEndpoint.mIsExchangeAnim = reverseAnimationSession.mIsExchangeAnim;
        exchangeAnimationEndpoint.mScaleIconSurface = reverseAnimationSession.mScaleIconSurface;
        exchangeAnimationEndpoint.mScaleIconSize = reverseAnimationSession.mScaleIconSize;
        exchangeAnimationEndpoint.mRunningSession = reverseAnimationSession;
        exchangeAnimationEndpoint.mCurrentProfile = reverseAnimationSession.mCurrentProfile;
        return exchangeAnimationEndpoint;
    }

    private void releaseChangingAnim(ArrayList<Object> arrayList, Runnable runnable, final android.view.SurfaceControl surfaceControl, final SurfaceControl.Transaction transaction, final ValueAnimator valueAnimator, final ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        final FlexibleTaskTransitionHandler$$ExternalSyntheticLambda35 flexibleTaskTransitionHandler$$ExternalSyntheticLambda35 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda35(0);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$1 = transaction;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$2 = arrayList;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$3 = valueAnimator;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$4 = runnable;
        VarHandle.storeStoreFence();
        valueAnimator.addListener(new FlexibleTaskAnimatorListenerAdapter(this) { // from class: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.FlexibleTaskAnimatorListenerAdapter
            public void onAnimationFinished() {
                super.onAnimationFinished();
                android.view.SurfaceControl surfaceControl2 = surfaceControl;
                if (surfaceControl2 != null && surfaceControl2.isValid()) {
                    transaction.remove(surfaceControl).apply();
                }
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.run();
                valueAnimator.removeUpdateListener(animatorUpdateListener);
            }
        });
    }

    private void removeOldSnapAndShowCurrSnapShot(android.view.SurfaceControl surfaceControl, ReverseAnimationSession reverseAnimationSession) {
        if (isFlexibleSurfacesValid(surfaceControl)) {
            reverseAnimationSession.mTransaction.remove(surfaceControl);
        }
        if (isFlexibleSurfacesValid(reverseAnimationSession.mCurrentConfig.mScreenshotLayer)) {
            reverseAnimationSession.mTransaction.show(reverseAnimationSession.mCurrentConfig.mScreenshotLayer);
        }
    }

    private void replaceSpringHolders(MultiSpringAnimation multiSpringAnimation, BaseAnimationConfig baseAnimationConfig) {
        multiSpringAnimation.getOplusSpringHolders().clear();
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = baseAnimationConfig.mLeashHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda17 flexibleTaskTransitionHandler$$ExternalSyntheticLambda17 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda17(0);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda17.f$0 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda17.f$1 = baseAnimationConfig;
        VarHandle.storeStoreFence();
        propertys.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda17);
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys2 = baseAnimationConfig.mScreenshotHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda17 flexibleTaskTransitionHandler$$ExternalSyntheticLambda172 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda17(1);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda172.f$0 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda172.f$1 = baseAnimationConfig;
        VarHandle.storeStoreFence();
        propertys2.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda172);
        multiSpringAnimation.getOplusSpringHolders().forEach(new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda19());
    }

    private float resolveMaximizedStartCornerRadius(Bundle bundle, TransitionInfo.Change change) {
        if (bundle != null) {
            float flexibleTaskStartCornerRadius = FlexibleTaskTransitionUtils.getFlexibleTaskStartCornerRadius(bundle);
            if (flexibleTaskStartCornerRadius > 0.0f) {
                return flexibleTaskStartCornerRadius;
            }
            float flexibleTaskCornerRadius = FlexibleTaskTransitionUtils.getFlexibleTaskCornerRadius(bundle);
            if (flexibleTaskCornerRadius > 0.0f) {
                return flexibleTaskCornerRadius;
            }
            Bundle bundle2 = bundle.getBundle(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_TRANSITION_START_PARAMS);
            if (bundle2 != null) {
                float f = bundle2.getFloat(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_TRANSITION_START_CORNERRADIUS, 0.0f);
                if (f > 0.0f) {
                    return f;
                }
            }
        }
        if (change != null && change.getTaskInfo() != null) {
            float flexibleTaskCornerRadius2 = FlexibleUtils.getFlexibleTaskCornerRadius(change.getTaskInfo());
            if (flexibleTaskCornerRadius2 > 0.0f) {
                return flexibleTaskCornerRadius2;
            }
        }
        return OplusFlexibleWindowAnimationUtils.getDisplayCornerRadius(this.mContext.getDisplay());
    }

    private android.view.SurfaceControl resolveSyntheticScreenshotLayer(ExchangeAnimationEndpoint exchangeAnimationEndpoint, SurfaceControl.Transaction transaction) {
        android.view.SurfaceControl snapshot = exchangeAnimationEndpoint.mChange.getSnapshot();
        if (isFlexibleSurfacesValid(snapshot)) {
            return snapshot;
        }
        ReverseAnimationSession reverseAnimationSession = exchangeAnimationEndpoint.mRunningSession;
        if (reverseAnimationSession != null && isFlexibleSurfacesValid(reverseAnimationSession.mCurrentConfig.mScreenshotLayer)) {
            return exchangeAnimationEndpoint.mRunningSession.mCurrentConfig.mScreenshotLayer;
        }
        TransitionInfo.Change change = exchangeAnimationEndpoint.mChange;
        return getOrCreateScreenshot(change, change, transaction);
    }

    private float safeDiv(float f, float f2) {
        if (f2 == 0.0f) {
            return 1.0f;
        }
        return f / f2;
    }

    private void scaleBoundsWithFixLeftTop(float f, Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        rect.scale(f);
        rect.offsetTo(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExChangeToMiniLayerZ(TransitionInfo transitionInfo, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, TransitionInfo.Change change) {
        if (!FlexibleTaskTransitionUtils.isFlexibleExChangeV2(transitionInfo) || fullscreenToFreeformAnimationConfig == null) {
            return;
        }
        enableLeftTopCropAtLayerSwitch(fullscreenToFreeformAnimationConfig);
        MultiSpringAnimation multiSpringAnimation = fullscreenToFreeformAnimationConfig.mSpringAnimation;
        int flexibleTaskLayerZ = FlexibleTaskTransitionUtils.getFlexibleTaskLayerZ(FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
        int size = flexibleTaskLayerZ > 0 ? transitionInfo.getChanges().size() + flexibleTaskLayerZ : Integer.MAX_VALUE;
        Log.i(TAG, "startLayerZChangeAnimation " + change.getLeash() + ", layerZ=" + size);
        if (multiSpringAnimation != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setLayer(change.getLeash(), size);
            setLayerAndAlphaAnimating(fullscreenToFreeformAnimationConfig, change, transaction, multiSpringAnimation);
            return;
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        if (change.getLeash() == null) {
            Log.e(TAG, "startLayerZChangeAnimation change is null");
            return;
        }
        transactionAcquire.setLayer(change.getLeash(), size);
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    private void setLayerAndAlphaAnimating(FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, TransitionInfo.Change change, SurfaceControl.Transaction transaction, MultiSpringAnimation multiSpringAnimation) {
        SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
        surfaceAnimValueHolder.setAlpha(0.4f, FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo())).setAlphaSpringForce(FlexibleUtils.BOUNCE_0_TO_DAMPING_RATIO, FlexibleUtils.RESPONSE_0_30_TO_STIFFNESS, 0.0f).setAlphaMinimumVisibleChange(0.00390625f).initialize();
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = surfaceAnimValueHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3 flexibleTaskTransitionHandler$$ExternalSyntheticLambda3 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3(4);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda3.f$1 = surfaceAnimValueHolder;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda3.f$0 = multiSpringAnimation;
        VarHandle.storeStoreFence();
        propertys.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda3);
        fullscreenToFreeformAnimationConfig.mRootLeash = change.getLeash();
        fullscreenToFreeformAnimationConfig.mRootLeashHolder = surfaceAnimValueHolder;
        fullscreenToFreeformAnimationConfig.mRootStartT = transaction;
    }

    private void setupAnimationLifecycleListeners(MultiSpringAnimation multiSpringAnimation, final MaximizedAnimationConfig maximizedAnimationConfig, final SurfaceControl.Transaction transaction, MultiSpringAnimation.OnMultiAnimationUpdateListener onMultiAnimationUpdateListener) {
        int i = 1;
        final FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5 flexibleTaskTransitionHandler$$ExternalSyntheticLambda5 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5(i);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$1 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$2 = onMultiAnimationUpdateListener;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$3 = transaction;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$4 = maximizedAnimationConfig;
        VarHandle.storeStoreFence();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda29 flexibleTaskTransitionHandler$$ExternalSyntheticLambda29 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda29(i);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda29.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda29.f$1 = maximizedAnimationConfig;
        VarHandle.storeStoreFence();
        multiSpringAnimation.addStartListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda29);
        multiSpringAnimation.addEndListener(new FlexibleTaskSpringAnimatorListenerAdapter() { // from class: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
            @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.FlexibleTaskSpringAnimatorListenerAdapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onAnimationFinished() {
                /*
                    r5 = this;
                    java.lang.String r0 = "startSpringFlexibleTaskMaximizedAnimation onAnimationEnd"
                    java.lang.String r1 = "FlexibleTaskTransitionHandler"
                    android.util.Log.d(r1, r0)
                    super.onAnimationFinished()
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler r0 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.this
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$MaximizedAnimationConfig r2 = r2
                    android.view.SurfaceControl r2 = r2.mLeashLayer
                    r3 = 0
                    r4 = 20105(0x4e89, float:2.8173E-41)
                    r0.setFrameRateIfNeed(r2, r3, r4)
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$MaximizedAnimationConfig r0 = r2
                    android.view.SurfaceControl r0 = r0.mScreenshotLayer
                    if (r0 == 0) goto L45
                    boolean r0 = r0.isValid()
                    if (r0 == 0) goto L45
                    boolean r0 = com.oplus.flexibletask.utils.FlexibleUtils.FLEXIBLE_EX_CHANGE_V2
                    if (r0 == 0) goto L3c
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$MaximizedAnimationConfig r0 = r2
                    boolean r2 = r0.mIsExChangeAnim
                    if (r2 == 0) goto L3c
                    android.window.TransitionInfo$Change r0 = r0.mChange
                    android.view.SurfaceControl r0 = r0.getSnapshot()
                    if (r0 == 0) goto L3c
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$MaximizedAnimationConfig r0 = r2
                    android.view.SurfaceControl r0 = r0.mScreenshotLayer
                    r0.release()
                    goto L45
                L3c:
                    android.view.SurfaceControl$Transaction r0 = r3
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$MaximizedAnimationConfig r2 = r2
                    android.view.SurfaceControl r2 = r2.mScreenshotLayer
                    r0.remove(r2)
                L45:
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$MaximizedAnimationConfig r0 = r2
                    android.view.SurfaceControl r0 = r0.mFlexibleTaskScaleIconSurface
                    if (r0 == 0) goto L5a
                    boolean r0 = r0.isValid()
                    if (r0 == 0) goto L5a
                    android.view.SurfaceControl$Transaction r0 = r3
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$MaximizedAnimationConfig r2 = r2
                    android.view.SurfaceControl r2 = r2.mFlexibleTaskScaleIconSurface
                    r0.remove(r2)
                L5a:
                    android.view.SurfaceControl$Transaction r0 = r3
                    r0.apply()
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler r0 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.this
                    android.os.IBinder r0 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.m7694$$Nest$fgetmFlexibleExChangeToFullTransition(r0)
                    if (r0 == 0) goto L80
                    java.lang.String r0 = " has exchange to full transition onAnimationEnd."
                    android.util.Log.d(r1, r0)
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler r0 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.this
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$AnimationStateManager r0 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.m7693$$Nest$fgetmAnimationStateManager(r0)
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler r1 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.this
                    android.os.IBinder r1 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.m7694$$Nest$fgetmFlexibleExChangeToFullTransition(r1)
                    r0.finishAnimation(r1)
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler r0 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.this
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.m7695$$Nest$fputmFlexibleExChangeToFullTransition(r0)
                L80:
                    java.lang.Runnable r5 = r4
                    r5.run()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.AnonymousClass8.onAnimationFinished():void");
            }
        });
        if (shouldCalLogicEnd(maximizedAnimationConfig)) {
            multiSpringAnimation.setStartCalLogic(true);
            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda30 flexibleTaskTransitionHandler$$ExternalSyntheticLambda30 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda30(i);
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda30.f$0 = maximizedAnimationConfig;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda30.f$1 = multiSpringAnimation;
            VarHandle.storeStoreFence();
            multiSpringAnimation.addLogicEndListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda30);
        }
    }

    private void setupFullscreenToFreeformAnimationLifecycleListeners(MultiSpringAnimation multiSpringAnimation, final FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, final SurfaceControl.Transaction transaction, MultiSpringAnimation.OnMultiAnimationUpdateListener onMultiAnimationUpdateListener) {
        final FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5 flexibleTaskTransitionHandler$$ExternalSyntheticLambda5 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5(0);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$1 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$2 = onMultiAnimationUpdateListener;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$3 = transaction;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$4 = fullscreenToFreeformAnimationConfig;
        VarHandle.storeStoreFence();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda6 flexibleTaskTransitionHandler$$ExternalSyntheticLambda6 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda6();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda6.f$0 = fullscreenToFreeformAnimationConfig;
        VarHandle.storeStoreFence();
        multiSpringAnimation.addStartListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda6);
        multiSpringAnimation.addEndListener(new FlexibleTaskSpringAnimatorListenerAdapter() { // from class: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
            @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.FlexibleTaskSpringAnimatorListenerAdapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onAnimationFinished() {
                /*
                    r4 = this;
                    super.onAnimationFinished()
                    java.lang.String r0 = "FlexibleTaskTransitionHandler"
                    java.lang.String r1 = "startFullscreenToFreeformSpringAnimation onAnimationEnd"
                    android.util.Log.d(r0, r1)
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$FullscreenToFreeformAnimationConfig r0 = r2
                    android.view.SurfaceControl r0 = r0.mLeashLayer
                    r1 = 0
                    r2 = 20106(0x4e8a, float:2.8175E-41)
                    com.oplus.flexibletask.utils.FlexibleUtils.setFrameRateIfNeed(r0, r1, r2)
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler r0 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.this
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$FullscreenToFreeformAnimationConfig r1 = r2
                    android.view.SurfaceControl r1 = r1.mScreenshotLayer
                    boolean r0 = com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.m7698$$Nest$misFlexibleSurfacesValid(r0, r1)
                    if (r0 == 0) goto L43
                    boolean r0 = com.oplus.flexibletask.utils.FlexibleUtils.FLEXIBLE_EX_CHANGE_V2
                    if (r0 == 0) goto L3a
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$FullscreenToFreeformAnimationConfig r0 = r2
                    boolean r1 = r0.mIsExChangeAnim
                    if (r1 == 0) goto L3a
                    android.window.TransitionInfo$Change r0 = r0.mChange
                    android.view.SurfaceControl r0 = r0.getSnapshot()
                    if (r0 == 0) goto L3a
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$FullscreenToFreeformAnimationConfig r0 = r2
                    android.view.SurfaceControl r0 = r0.mScreenshotLayer
                    r0.release()
                    goto L43
                L3a:
                    android.view.SurfaceControl$Transaction r0 = r3
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$FullscreenToFreeformAnimationConfig r1 = r2
                    android.view.SurfaceControl r1 = r1.mScreenshotLayer
                    r0.remove(r1)
                L43:
                    boolean r0 = com.oplus.flexibletask.utils.FlexibleUtils.FLEXIBLE_EX_CHANGE_V2
                    if (r0 == 0) goto L72
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$FullscreenToFreeformAnimationConfig r0 = r2
                    boolean r1 = r0.mIsExChangeAnim
                    if (r1 == 0) goto L72
                    android.view.SurfaceControl$Transaction r1 = r3
                    android.view.SurfaceControl r2 = r0.mLeashLayer
                    android.graphics.Rect r0 = r0.mEndBounds
                    int r3 = r0.left
                    float r3 = (float) r3
                    int r0 = r0.top
                    float r0 = (float) r0
                    android.view.SurfaceControl$Transaction r0 = r1.setPosition(r2, r3, r0)
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$FullscreenToFreeformAnimationConfig r1 = r2
                    android.view.SurfaceControl r2 = r1.mLeashLayer
                    float r1 = r1.mEndScale
                    android.view.SurfaceControl$Transaction r0 = r0.setScale(r2, r1, r1)
                    com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$FullscreenToFreeformAnimationConfig r1 = r2
                    android.view.SurfaceControl r2 = r1.mLeashLayer
                    int r3 = r1.mEndW
                    int r1 = r1.mEndH
                    r0.setWindowCrop(r2, r3, r1)
                L72:
                    android.view.SurfaceControl$Transaction r0 = r3
                    r0.apply()
                    java.lang.Runnable r4 = r4
                    r4.run()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.AnonymousClass9.onAnimationFinished():void");
            }
        });
    }

    private void setupFullscreenToFreeformAnimationListeners(IBinder iBinder, MultiSpringAnimation multiSpringAnimation, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, SurfaceControl.Transaction transaction) {
        if (!FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation()) {
            setupFullscreenToFreeformAnimationListenersLegacy(multiSpringAnimation, fullscreenToFreeformAnimationConfig, transaction);
            return;
        }
        ReverseAnimationSession reverseAnimationSessionCreateReverseAnimationSession = createReverseAnimationSession(iBinder, multiSpringAnimation, fullscreenToFreeformAnimationConfig, transaction);
        this.mReverseAnimationSessions.put(multiSpringAnimation, reverseAnimationSessionCreateReverseAnimationSession);
        setupReverseSessionAnimationListeners(multiSpringAnimation, reverseAnimationSessionCreateReverseAnimationSession, fullscreenToFreeformAnimationConfig);
    }

    private void setupFullscreenToFreeformAnimationListenersLegacy(MultiSpringAnimation multiSpringAnimation, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, SurfaceControl.Transaction transaction) {
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda48 flexibleTaskTransitionHandler$$ExternalSyntheticLambda48 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda48();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda48.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda48.f$1 = fullscreenToFreeformAnimationConfig;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda48.f$2 = transaction;
        VarHandle.storeStoreFence();
        multiSpringAnimation.addUpdateListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda48);
        setupFullscreenToFreeformAnimationLifecycleListeners(multiSpringAnimation, fullscreenToFreeformAnimationConfig, transaction, flexibleTaskTransitionHandler$$ExternalSyntheticLambda48);
        if (shouldCalLogicEnd(fullscreenToFreeformAnimationConfig)) {
            multiSpringAnimation.setStartCalLogic(true);
            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda30 flexibleTaskTransitionHandler$$ExternalSyntheticLambda30 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda30(2);
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda30.f$0 = fullscreenToFreeformAnimationConfig;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda30.f$1 = multiSpringAnimation;
            VarHandle.storeStoreFence();
            multiSpringAnimation.addLogicEndListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda30);
        }
    }

    private void setupFullscreenToFreeformSurfaceHierarchy(SurfaceControl.Transaction transaction, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, boolean z, boolean z2) {
        if (isFlexibleSurfacesValid(fullscreenToFreeformAnimationConfig.mScreenshotLayer)) {
            transaction.reparent(fullscreenToFreeformAnimationConfig.mScreenshotLayer, fullscreenToFreeformAnimationConfig.mChange.getLeash()).setPosition(fullscreenToFreeformAnimationConfig.mScreenshotLayer, 0.0f, 0.0f);
            if (z) {
                transaction.show(fullscreenToFreeformAnimationConfig.mScreenshotLayer);
            }
        }
        applyFullScreenToFreeform(fullscreenToFreeformAnimationConfig, transaction, z2);
    }

    private void setupMaximizedAnimationListeners(IBinder iBinder, MultiSpringAnimation multiSpringAnimation, MaximizedAnimationConfig maximizedAnimationConfig, SurfaceControl.Transaction transaction, ArrayList<AnimationUpdateStrategy> arrayList) {
        if (FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation() && maximizedAnimationConfig.mIsExChangeAnim) {
            ReverseAnimationSession reverseAnimationSessionCreateReverseAnimationSession = createReverseAnimationSession(iBinder, multiSpringAnimation, maximizedAnimationConfig, arrayList, transaction);
            this.mReverseAnimationSessions.put(multiSpringAnimation, reverseAnimationSessionCreateReverseAnimationSession);
            setupReverseSessionAnimationListeners(multiSpringAnimation, reverseAnimationSessionCreateReverseAnimationSession, maximizedAnimationConfig);
            return;
        }
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda10 flexibleTaskTransitionHandler$$ExternalSyntheticLambda10 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda10();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda10.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda10.f$1 = maximizedAnimationConfig;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda10.f$2 = transaction;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda10.f$3 = arrayList;
        VarHandle.storeStoreFence();
        multiSpringAnimation.addUpdateListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda10);
        setupAnimationLifecycleListeners(multiSpringAnimation, maximizedAnimationConfig, transaction, flexibleTaskTransitionHandler$$ExternalSyntheticLambda10);
    }

    private void setupMaximizedSurfaceHierarchy(SurfaceControl.Transaction transaction, MaximizedAnimationConfig maximizedAnimationConfig, ArrayList<AnimationUpdateStrategy> arrayList) {
        android.view.SurfaceControl leash = maximizedAnimationConfig.mChange.getLeash();
        if (!FlexibleUtils.FLEXIBLE_EX_CHANGE_V2 || !maximizedAnimationConfig.mIsExChangeAnim) {
            transaction.setLayer(leash, Integer.MAX_VALUE);
        }
        if (isFlexibleSurfacesValid(maximizedAnimationConfig.mScreenshotLayer)) {
            transaction.reparent(maximizedAnimationConfig.mScreenshotLayer, leash).setPosition(maximizedAnimationConfig.mScreenshotLayer, 0.0f, 0.0f).setMetadata(maximizedAnimationConfig.mScreenshotLayer, 100, 1).show(maximizedAnimationConfig.mScreenshotLayer);
        }
        android.view.SurfaceControl surfaceControl = maximizedAnimationConfig.mFlexibleTaskScaleIconSurface;
        if (surfaceControl != null && isFlexibleSurfacesValid(surfaceControl)) {
            transaction.reparent(maximizedAnimationConfig.mFlexibleTaskScaleIconSurface, leash).setLayer(maximizedAnimationConfig.mFlexibleTaskScaleIconSurface, Integer.MAX_VALUE);
        }
        applyMaximizedAnimation(maximizedAnimationConfig, transaction, arrayList);
    }

    private void setupReverseSessionAnimationListeners(final MultiSpringAnimation multiSpringAnimation, final ReverseAnimationSession reverseAnimationSession, BaseAnimationConfig baseAnimationConfig) {
        final FlexibleTaskTransitionHandler$$ExternalSyntheticLambda28 flexibleTaskTransitionHandler$$ExternalSyntheticLambda28 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda28();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda28.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda28.f$1 = reverseAnimationSession;
        VarHandle.storeStoreFence();
        multiSpringAnimation.addUpdateListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda28);
        int i = 0;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda29 flexibleTaskTransitionHandler$$ExternalSyntheticLambda29 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda29(i);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda29.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda29.f$1 = reverseAnimationSession;
        VarHandle.storeStoreFence();
        multiSpringAnimation.addStartListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda29);
        multiSpringAnimation.addEndListener(new FlexibleTaskSpringAnimatorListenerAdapter() { // from class: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.FlexibleTaskSpringAnimatorListenerAdapter
            public void onAnimationFinished() {
                super.onAnimationFinished();
                FlexibleTaskTransitionHandler.this.finishReverseSession(reverseAnimationSession, multiSpringAnimation, flexibleTaskTransitionHandler$$ExternalSyntheticLambda28);
            }
        });
        if (shouldCalLogicEnd(baseAnimationConfig)) {
            multiSpringAnimation.setStartCalLogic(true);
            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda30 flexibleTaskTransitionHandler$$ExternalSyntheticLambda30 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda30(i);
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda30.f$0 = baseAnimationConfig;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda30.f$1 = multiSpringAnimation;
            VarHandle.storeStoreFence();
            multiSpringAnimation.addLogicEndListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda30);
        }
    }

    private boolean shouldCalLogicEnd(BaseAnimationConfig baseAnimationConfig) {
        return FlexibleUtils.FLEXIBLE_EX_CHANGE_V2 && baseAnimationConfig.mIsExChangeAnim && baseAnimationConfig.mIsLockRotation;
    }

    private static void snapshotCoverResizedTaskAnim(SurfaceControl.Transaction transaction, float f, android.view.SurfaceControl surfaceControl, android.view.SurfaceControl surfaceControl2, Rect rect, float f2, boolean z) {
        transaction.show(surfaceControl2).setPosition(surfaceControl2, rect.left, rect.top).setScale(surfaceControl2, f, f);
        if (!z) {
            transaction.hide(surfaceControl);
        }
        FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, surfaceControl2, f2).setLayer(surfaceControl2, Integer.MAX_VALUE).setLayer(surfaceControl, SplitLayout.RESTING_DIM_LAYER).apply();
    }

    private void startFlexibleAnimation(final ActivityManager.RunningTaskInfo runningTaskInfo, ArrayList<Animator> arrayList, Animation animation, final TransitionInfo.Change change, float f, Runnable runnable) {
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(animation.getDuration());
        Transformation transformation = new Transformation();
        Point endRelOffset = change.getEndRelOffset();
        valueAnimatorOfFloat.setDuration(animation.computeDurationHint());
        int duration = ((int) valueAnimatorOfFloat.getDuration()) + 34;
        final int i = MAX_NOTIFY_SF_ANIMATION;
        if (duration <= MAX_NOTIFY_SF_ANIMATION) {
            i = duration;
        }
        float[] fArr = new float[9];
        final android.view.SurfaceControl leash = change.getLeash();
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        int i2 = flexibleTaskBundleFromChange.getInt("flexible_task_Shadow_Radius", 0);
        boolean z = flexibleTaskBundleFromChange.getBoolean("flexible_tilingTask_remove_from_recent", false);
        float alpha = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
        float f2 = alpha < 1.0f ? SHOULD_ADJUST_ALPHA * alpha : NOT_ADJUST_ALPHA;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction(transactionAcquire);
        final FlexibleTaskTransitionHandler$$ExternalSyntheticLambda36 flexibleTaskTransitionHandler$$ExternalSyntheticLambda36 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda36();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$1 = leash;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$2 = valueAnimatorOfFloat;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$3 = transformation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$4 = animation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$5 = endRelOffset;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$6 = f;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$7 = transactionAcquire;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$8 = fArr;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$9 = z;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$10 = i2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$11 = transaction;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$12 = f2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda36.f$13 = alpha;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda36);
        final FlexibleTaskTransitionHandler$$ExternalSyntheticLambda35 flexibleTaskTransitionHandler$$ExternalSyntheticLambda35 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda35(1);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$1 = transactionAcquire;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$2 = arrayList;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$3 = valueAnimatorOfFloat;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.f$4 = runnable;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(new FlexibleTaskAnimatorListenerAdapter() { // from class: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.FlexibleTaskAnimatorListenerAdapter
            public void onAnimationFinished() {
                super.onAnimationFinished();
                FlexibleTaskTransitionHandler.this.setFrameRateIfNeed(leash, false, 20105);
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda35.run();
                valueAnimatorOfFloat.removeUpdateListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda36);
                ReflectionHelper.FlexibleWindowManager_notifyFlexibleTaskEvent(runningTaskInfo.taskId, change.getMode() + 200);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Log.d(FlexibleTaskTransitionHandler.TAG, "startFlexibleAnimation  onAnimationStart animator = " + animator);
                ShellPerformanceUtils.notifySfAnimating(i);
                ReflectionHelper.FlexibleWindowManager_notifyFlexibleTaskEvent(runningTaskInfo.taskId, change.getMode() + 100);
                FlexibleTaskTransitionHandler.this.setFrameRateIfNeed(leash, true, 20105);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
    }

    private void startFlexibleDefaultAnim(SurfaceControl.Transaction transaction, ArrayList<Animator> arrayList, Runnable runnable, TransitionInfo.Change change, float f, TransitionInfo transitionInfo) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        int mode = change.getMode();
        Animation animationCreateFlexibleStartEnterAnimation = taskInfo != null ? createFlexibleStartEnterAnimation(mode, f, change) : null;
        if (animationCreateFlexibleStartEnterAnimation != null) {
            if (DEBUG) {
                StringBuilder sb = new StringBuilder("create animation: ");
                Intent intent = taskInfo.baseIntent;
                if (intent != null) {
                    sb.append(intent.getComponent());
                }
                Log.d(TAG, " create animation: " + ((Object) sb));
            }
            if (!animationCreateFlexibleStartEnterAnimation.isInitialized()) {
                Rect startAbsBounds = TransitionUtil.isClosingType(change.getMode()) ? change.getStartAbsBounds() : change.getEndAbsBounds();
                animationCreateFlexibleStartEnterAnimation.initialize(startAbsBounds.width(), startAbsBounds.height(), change.getEndAbsBounds().width(), change.getEndAbsBounds().height());
            }
            android.view.SurfaceControl leash = change.getLeash();
            transaction.setLayer(leash, Integer.MAX_VALUE);
            if (mode == 3 && transitionInfo.getType() == 4) {
                transaction.hide(leash);
                Log.d(TAG, "hide flexible change " + change);
            }
            animationCreateFlexibleStartEnterAnimation.restrictDuration(3000L);
            startFlexibleAnimation(taskInfo, arrayList, animationCreateFlexibleStartEnterAnimation, change, f, runnable);
        }
    }

    private FullscreenToFreeformAnimationConfig startFullscreenToFreeformSpringAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, TransitionInfo.Change change, Runnable runnable, Runnable runnable2) {
        Log.d(TAG, "startFullscreenToFreeformSpringAnimation change=" + change);
        FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig = createFullscreenToFreeformAnimationConfig(iBinder, transitionInfo, transaction, arrayList, change, runnable, runnable2);
        if (fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig == null) {
            Log.d(TAG, "startFullscreenToFreeformSpringAnimation no valid config.");
            return null;
        }
        setupFullscreenToFreeformSurfaceHierarchy(transaction, fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig, true, true);
        executeFullscreenToFreeformSpringAnimation(iBinder, fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig);
        return fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLayerZChangeAnimation(TransitionInfo transitionInfo, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, TransitionInfo.Change change) {
        if (fullscreenToFreeformAnimationConfig == null) {
            Log.e(TAG, " some error for startLayerZChangeAnimation.");
            return;
        }
        android.view.SurfaceControl leash = transitionInfo.getRoot(transitionInfo.findRootIndex(change.getEndDisplayId())).getLeash();
        if (leash == null || !leash.isValid()) {
            Log.e(TAG, " no valid rootLeash for startLayerZChangeAnimation " + leash);
            return;
        }
        MultiSpringAnimation multiSpringAnimation = fullscreenToFreeformAnimationConfig.mSpringAnimation;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        int i = 1;
        Integer num = (Integer) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, OplusAnimationController.METHOD_GET_ROOT_LAYER_Z_ORDER, new Class[]{Integer.TYPE}, Integer.valueOf(change.getEndDisplayId()));
        int iIntValue = num != null ? num.intValue() : 0;
        ChildHelper$$ExternalSyntheticOutline0.m(TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(iIntValue, " startLayerZChangeAnimation rootZOrder: ", " ,has runningAnim:"), multiSpringAnimation != null);
        if (iIntValue <= 0) {
            iIntValue = Integer.MAX_VALUE;
        }
        transaction.setLayer(leash, iIntValue);
        if (multiSpringAnimation == null) {
            transaction.apply();
            return;
        }
        SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
        surfaceAnimValueHolder.setAlpha(1.0f - fullscreenToFreeformAnimationConfig.mScreenshotHolder.getAlpha(), 1.0f).setAlphaSpringForce(FlexibleUtils.BOUNCE_0_TO_DAMPING_RATIO, FlexibleUtils.RESPONSE_0_30_TO_STIFFNESS, 0.0f).setAlphaMinimumVisibleChange(0.00390625f).initialize();
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = surfaceAnimValueHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3 flexibleTaskTransitionHandler$$ExternalSyntheticLambda3 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3(i);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda3.f$1 = surfaceAnimValueHolder;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda3.f$0 = multiSpringAnimation;
        VarHandle.storeStoreFence();
        propertys.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda3);
        fullscreenToFreeformAnimationConfig.mRootLeash = leash;
        fullscreenToFreeformAnimationConfig.mRootLeashHolder = surfaceAnimValueHolder;
        fullscreenToFreeformAnimationConfig.mRootStartT = transaction;
    }

    private void startSpringFlexibleAnimation(final ActivityManager.RunningTaskInfo runningTaskInfo, ArrayList<Object> arrayList, final SurfaceAnimValueHolder surfaceAnimValueHolder, final TransitionInfo.Change change, float f, Runnable runnable) {
        final SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        MultiSpringAnimation multiSpringAnimation = new MultiSpringAnimation();
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = surfaceAnimValueHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3 flexibleTaskTransitionHandler$$ExternalSyntheticLambda3 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3(0);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda3.f$0 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda3.f$1 = surfaceAnimValueHolder;
        VarHandle.storeStoreFence();
        propertys.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda3);
        final float[] fArr = new float[9];
        final android.view.SurfaceControl leash = change.getLeash();
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        final boolean zIsPenGestureHiddenAlphaLaunch = FlexibleTaskTransitionUtils.isPenGestureHiddenAlphaLaunch(flexibleTaskBundleFromChange);
        final int i = flexibleTaskBundleFromChange.getInt("flexible_task_Shadow_Radius", 0);
        final float alpha = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
        final float f2 = alpha < 1.0f ? SHOULD_ADJUST_ALPHA * alpha : NOT_ADJUST_ALPHA;
        final Rect rect = new Rect(change.getEndAbsBounds());
        final float fWidth = (((rect.width() * 0.5f) * f) + rect.left) - (rect.width() * 0.5f);
        final float fHeight = (((rect.height() * 0.5f) * f) + rect.top) - (rect.height() * 0.5f);
        final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction(transactionAcquire);
        final Matrix matrix = new Matrix();
        multiSpringAnimation.addUpdateListener(new MultiSpringAnimation.OnMultiAnimationUpdateListener() { // from class: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.3
            @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationUpdateListener
            public void onAnimationUpdate(MultiSpringAnimation multiSpringAnimation2) {
                if (!FlexibleTaskTransitionHandler.this.isFlexibleSurfacesValid(leash)) {
                    Log.w(FlexibleTaskTransitionHandler.TAG, " startSpringFlexibleAnimation current leash is not valid.");
                    return;
                }
                float alpha2 = surfaceAnimValueHolder.getAlpha();
                float scale = surfaceAnimValueHolder.getScale();
                matrix.setScale(scale, scale, rect.width() * 0.5f, rect.height() * 0.5f);
                matrix.postTranslate(fWidth, fHeight);
                transactionAcquire.setMatrix(leash, matrix, fArr);
                transactionAcquire.setAlpha(leash, alpha2);
                Log.d(FlexibleTaskTransitionHandler.TAG, " startSpringFlexibleAnimation alpha=" + alpha2 + " ,scale=" + scale);
                int i2 = i;
                if (i2 > 0) {
                    transaction.setShadowParams(leash, i2, FlexibleTaskTransitionHandler.FLEXIBLE_SHADOW_OFFSET_X, FlexibleTaskTransitionHandler.FLEXIBLE_SHADOW_OFFSET_Y, (alpha2 / alpha) * f2);
                }
                transactionAcquire.apply();
            }
        });
        final FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5 flexibleTaskTransitionHandler$$ExternalSyntheticLambda5 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5(3);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$3 = transactionAcquire;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$2 = arrayList;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$1 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$4 = runnable;
        VarHandle.storeStoreFence();
        multiSpringAnimation.addStartListener(new MultiSpringAnimation.OnMultiAnimationStartListener() { // from class: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.4
            @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationStartListener
            public void onAnimationStart(MultiSpringAnimation multiSpringAnimation2) {
                Log.d(FlexibleTaskTransitionHandler.TAG, "startSpringFlexibleAnimation  onAnimationStart animator = " + multiSpringAnimation2);
                ReflectionHelper.FlexibleWindowManager_notifyFlexibleTaskEvent(runningTaskInfo.taskId, change.getMode() + 100);
                FlexibleTaskTransitionHandler.this.setFrameRateIfNeed(leash, true, 20105);
            }
        });
        multiSpringAnimation.addEndListener(new FlexibleTaskSpringAnimatorListenerAdapter() { // from class: com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.FlexibleTaskSpringAnimatorListenerAdapter
            public void onAnimationFinished() {
                android.view.SurfaceControl surfaceControl;
                Log.d(FlexibleTaskTransitionHandler.TAG, "startSpringFlexibleAnimation  onAllAnimationEnd");
                if (change.getMode() == 2 && (surfaceControl = leash) != null && surfaceControl.isValid()) {
                    transactionAcquire.setBorderSettings(leash, new BorderSettings());
                    transactionAcquire.setShadowRadius(leash, 0.0f);
                    transactionAcquire.apply();
                    Log.i(FlexibleTaskTransitionHandler.TAG, "startSpringFlexibleAnimation onAllAnimationEnd, clear border for closing task");
                }
                if (zIsPenGestureHiddenAlphaLaunch && FlexibleTaskTransitionHandler.this.isFlexibleSurfacesValid(leash)) {
                    float alpha2 = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
                    transactionAcquire.setAlpha(leash, alpha2);
                    int i2 = i;
                    if (i2 > 0) {
                        transaction.setShadowParams(leash, i2, FlexibleTaskTransitionHandler.FLEXIBLE_SHADOW_OFFSET_X, FlexibleTaskTransitionHandler.FLEXIBLE_SHADOW_OFFSET_Y, f2);
                    }
                    transactionAcquire.apply();
                    Log.d(FlexibleTaskTransitionHandler.TAG, "startSpringFlexibleAnimation pen hidden alpha end, alpha=" + alpha2);
                }
                FlexibleTaskTransitionHandler.this.setFrameRateIfNeed(leash, false, 20105);
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.run();
                ReflectionHelper.FlexibleWindowManager_notifyFlexibleTaskEvent(runningTaskInfo.taskId, change.getMode() + 200);
            }
        });
        arrayList.add(multiSpringAnimation);
    }

    private void startSpringFlexibleChangeAnim(SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, Runnable runnable, TransitionInfo.Change change, float f) {
        if (change.getTaskInfo() == null) {
            return;
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        android.view.SurfaceControl snapshot = change.getSnapshot();
        android.view.SurfaceControl leash = change.getLeash();
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        Rect flexibleTaskVisibleBounds = getFlexibleTaskVisibleBounds(f, change.getEndAbsBounds());
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        android.view.SurfaceControl flexibleTaskScaleIconSurface = FlexibleTaskTransitionUtils.getFlexibleTaskScaleIconSurface(flexibleTaskBundleFromChange);
        float flexibleTaskStartScale = FlexibleTaskTransitionUtils.getFlexibleTaskStartScale(flexibleTaskBundleFromChange);
        float flexibleTaskScale2FullscreenScaleX = FlexibleTaskTransitionUtils.getFlexibleTaskScale2FullscreenScaleX(flexibleTaskBundleFromChange);
        int flexibleTaskScaleIconSize = FlexibleTaskTransitionUtils.getFlexibleTaskScaleIconSize(flexibleTaskBundleFromChange);
        Rect rect = new Rect(startAbsBounds);
        int i = startAbsBounds.left;
        rect.set(i, startAbsBounds.top, ((int) (startAbsBounds.width() * flexibleTaskScale2FullscreenScaleX)) + i, startAbsBounds.top + ((int) (startAbsBounds.height() * flexibleTaskStartScale)));
        float fWidth = (rect.width() * 1.0f) / endAbsBounds.width();
        float fHeight = (rect.height() * 1.0f) / endAbsBounds.height();
        float f2 = flexibleTaskScaleIconSize * 0.5f;
        int iWidth = (int) ((endAbsBounds.width() * 0.5f) - (f2 / fWidth));
        int iHeight = (int) ((endAbsBounds.height() * 0.5f) - (f2 / fHeight));
        float flexibleTaskStartCornerRadius = FlexibleTaskTransitionUtils.getFlexibleTaskStartCornerRadius(flexibleTaskBundleFromChange);
        float displayCornerRadius = flexibleTaskStartCornerRadius > 0.0f ? flexibleTaskStartCornerRadius : OplusFlexibleWindowAnimationUtils.getDisplayCornerRadius(this.mContext.getDisplay());
        float flexibleTaskCornerRadius = FlexibleTaskTransitionUtils.getFlexibleTaskCornerRadius(flexibleTaskBundleFromChange);
        SpringAnimation springAnimation = new SpringAnimation(new FloatValueHolder(0.0f));
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(FlexibleUtils.RESPONSE_0_35_TO_STIFFNESS).setDampingRatio(FlexibleUtils.BOUNCE_0_TO_DAMPING_RATIO);
        springAnimation.setMinimumVisibleChange(0.002f);
        springForce.setFinalPosition(1.0f);
        springAnimation.setSpring(springForce);
        Rect rect2 = new Rect(rect);
        Rect rect3 = new Rect(flexibleTaskVisibleBounds);
        StringBuilder sb = new StringBuilder("startSpringFlexibleChangeAnim startVisibleBounds = ");
        sb.append(rect);
        sb.append(" targetVisibleBounds = ");
        sb.append(rect3);
        sb.append(" flexibleTaskScale2FullScreenScaleX=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, flexibleTaskScale2FullscreenScaleX, " startY=", flexibleTaskStartScale, "startCornerRadius=");
        sb.append(displayCornerRadius);
        sb.append(" startCorner=");
        sb.append(flexibleTaskStartCornerRadius);
        Slog.d(TAG, sb.toString());
        float fWidth2 = (rect.width() * 1.0f) / endAbsBounds.width();
        float fHeight2 = (rect.height() * 1.0f) / endAbsBounds.height();
        float fWidth3 = flexibleTaskVisibleBounds.width() / (rect.width() / 1.0f);
        float fHeight3 = flexibleTaskVisibleBounds.height() / (rect.height() / 1.0f);
        float fMin = Math.min(fWidth2, fHeight2);
        if (isFlexibleSurfacesValid(flexibleTaskScaleIconSurface)) {
            transaction.reparent(flexibleTaskScaleIconSurface, leash).setPosition(flexibleTaskScaleIconSurface, iWidth, iHeight).setLayer(flexibleTaskScaleIconSurface, Integer.MAX_VALUE).setScale(flexibleTaskScaleIconSurface, 1.0f / fWidth2, 1.0f / fHeight2);
        }
        if (isFlexibleSurfacesValid(leash)) {
            transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height());
        }
        if (isFlexibleSurfacesValid(snapshot) && isFlexibleSurfacesValid(leash)) {
            transaction.setScale(snapshot, 1.0f / fWidth2, 1.0f / fHeight2);
            FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, snapshot, displayCornerRadius).setShadowRadius(snapshot, 0.0f).setPosition(snapshot, 0.0f, 0.0f).reparent(snapshot, leash).setScale(leash, fWidth2, fHeight2);
            FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, leash, displayCornerRadius / fMin);
        }
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5 flexibleTaskTransitionHandler$$ExternalSyntheticLambda5 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5(2);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$3 = transactionAcquire;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$1 = arrayList;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$2 = springAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda5.f$4 = runnable;
        VarHandle.storeStoreFence();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda45 flexibleTaskTransitionHandler$$ExternalSyntheticLambda45 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda45();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$0 = rect;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$1 = rect3;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$2 = rect2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$4 = fWidth3;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$6 = fHeight3;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$7 = fWidth2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$8 = f;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$9 = fHeight2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$10 = displayCornerRadius;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$11 = fMin;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$12 = flexibleTaskCornerRadius;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$13 = snapshot;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$14 = transactionAcquire;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$15 = endAbsBounds;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$16 = f2;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$17 = flexibleTaskScaleIconSurface;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda45.f$18 = leash;
        VarHandle.storeStoreFence();
        springAnimation.addUpdateListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda45);
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda46 flexibleTaskTransitionHandler$$ExternalSyntheticLambda46 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda46();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda46.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda46.f$1 = snapshot;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda46.f$2 = transactionAcquire;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda46.f$3 = flexibleTaskScaleIconSurface;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda46.f$4 = leash;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda46.f$5 = rect3;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda46.f$6 = endAbsBounds;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda46.f$7 = f;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda46.f$8 = flexibleTaskTransitionHandler$$ExternalSyntheticLambda5;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(flexibleTaskTransitionHandler$$ExternalSyntheticLambda46);
        arrayList.add(springAnimation);
        springAnimation.start();
    }

    private void startSpringFlexibleDefaultAnim(SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, Runnable runnable, TransitionInfo.Change change, float f, TransitionInfo transitionInfo) {
        ActivityManager.RunningTaskInfo taskInfo;
        int mode = change.getMode();
        if (TransitionUtil.isOpenOrCloseMode(mode) && (taskInfo = change.getTaskInfo()) != null) {
            Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
            boolean zIsPenGestureHiddenAlphaLaunch = FlexibleTaskTransitionUtils.isPenGestureHiddenAlphaLaunch(flexibleTaskBundleFromChange);
            SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
            float alpha = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
            if (TransitionUtil.isClosingType(mode)) {
                if (FlexibleTaskTransitionUtils.getFlexibleTaskExitReason(flexibleTaskBundleFromChange) == 1) {
                    FlexibleTaskLingGuangTipsManager.notifyFlexibleTaskExitByBottom(this.mContext, 3);
                }
                SurfaceAnimValueHolder alpha2 = surfaceAnimValueHolder.setScale(f, 0.3f * f).setAlpha(alpha, 0.0f);
                float f2 = FlexibleUtils.BOUNCE_0_TO_DAMPING_RATIO;
                alpha2.setAlphaSpringForce(f2, FlexibleUtils.RESPONSE_0_30_TO_STIFFNESS, 0.0f).setScaleSpringForce(f2, FlexibleUtils.RESPONSE_0_4_TO_STIFFNESS, 0.0f);
            } else if (zIsPenGestureHiddenAlphaLaunch) {
                surfaceAnimValueHolder.setScale(0.0f, f).setAlpha(0.0f, 0.0f).setScaleSpringForce(FlexibleUtils.BOUNCE_0_TO_DAMPING_RATIO, FlexibleUtils.RESPONSE_0_35_TO_STIFFNESS, 0.0f);
            } else {
                boolean z = OplusShellStartingWindowUtils.LIGHT_OS_ANIM_LEVEL && OplusFlexibleRotationHelper.isPhoneDevice();
                float f3 = z ? FlexibleUtils.RESPONSE_0_20_TO_STIFFNESS : FlexibleUtils.RESPONSE_0_25_TO_STIFFNESS;
                float f4 = z ? FlexibleUtils.RESPONSE_0_20_TO_STIFFNESS : FlexibleUtils.RESPONSE_0_35_TO_STIFFNESS;
                SurfaceAnimValueHolder alpha3 = surfaceAnimValueHolder.setScale(0.0f, f).setAlpha(0.0f, alpha);
                float f5 = FlexibleUtils.BOUNCE_0_TO_DAMPING_RATIO;
                alpha3.setAlphaSpringForce(f5, f3, 0.0f).setScaleSpringForce(f5, f4, 0.0f);
            }
            surfaceAnimValueHolder.setAlphaMinimumVisibleChange(0.00390625f).setScaleMinimumVisibleChange(0.002f).initialize();
            android.view.SurfaceControl leash = change.getLeash();
            transaction.setLayer(leash, Integer.MAX_VALUE);
            if (TransitionUtil.isOpeningMode(mode)) {
                Log.d(TAG, "set alpha 0 flexible change " + change);
                transaction.setAlpha(leash, 0.0f);
            }
            if (mode == 3 && transitionInfo.getType() == 4) {
                transaction.hide(leash);
                Log.d(TAG, "hide flexible change " + change);
            }
            startSpringFlexibleAnimation(taskInfo, arrayList, surfaceAnimValueHolder, change, f, runnable);
        }
    }

    private void startSpringFlexibleTaskMaximizedAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, TransitionInfo.Change change, float f, Runnable runnable, Runnable runnable2) {
        Log.d(TAG, "startSpringFlexibleTaskMaximizedAnimation change=" + change);
        MaximizedAnimationConfig maximizedAnimationConfigCreateMaximizedAnimationConfig = createMaximizedAnimationConfig(iBinder, arrayList, change, transitionInfo, runnable, runnable2);
        if (maximizedAnimationConfigCreateMaximizedAnimationConfig == null) {
            return;
        }
        ArrayList<AnimationUpdateStrategy> arrayListBuildMaximizedUpdateStrategies = buildMaximizedUpdateStrategies(maximizedAnimationConfigCreateMaximizedAnimationConfig);
        setupMaximizedSurfaceHierarchy(transaction, maximizedAnimationConfigCreateMaximizedAnimationConfig, arrayListBuildMaximizedUpdateStrategies);
        executeMaximizedSpringAnimation(iBinder, maximizedAnimationConfigCreateMaximizedAnimationConfig, arrayListBuildMaximizedUpdateStrategies);
        if (this.mFlexibleExChangeToMiniChange == null || this.mFullscreenToFreeformAnimationConfig == null) {
            return;
        }
        AnimationStateManager animationStateManager = this.mAnimationStateManager;
        IBinder iBinder2 = this.mFlexibleExChangeToFullTransition;
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda1 flexibleTaskTransitionHandler$$ExternalSyntheticLambda1 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda1();
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda1.f$0 = this;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda1.f$1 = transitionInfo;
        VarHandle.storeStoreFence();
        animationStateManager.addProgressCallback(iBinder2, flexibleTaskTransitionHandler$$ExternalSyntheticLambda1);
    }

    private void startSyntheticFullscreenToFreeformAnimation(ExchangeAnimationEndpoint exchangeAnimationEndpoint, ReverseAnimationSession reverseAnimationSession, Map<String, android.view.SurfaceControl> map, Map<String, TransitionInfo.Change> map2, TransitionInfo transitionInfo) {
        TransitionInfo.Change change = map2.get(FULLSCREEN_TO_FLEXIBLE);
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig = createFullscreenToFreeformAnimationConfig(null, transitionInfo, transaction, reverseAnimationSession.mAnimations, change, reverseAnimationSession.mFinishCallback, reverseAnimationSession.mCurrentConfig.mLogicEndCallback);
        if (fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig == null) {
            Log.e(TAG, "startSyntheticFullscreenToFreeformAnimation error config is null");
            return;
        }
        boolean zIsNotSameRectSnapShotAndStartAbs = isNotSameRectSnapShotAndStartAbs(change, FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
        android.view.SurfaceControl surfaceControl = map.get(FULLSCREEN_TO_FLEXIBLE);
        android.view.SurfaceControl surfaceControl2 = fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig.mScreenshotLayer;
        StringBuilder sb = new StringBuilder("startSyntheticFullscreenToFreeformAnimation sf=");
        sb.append(surfaceControl);
        sb.append(" needRemove=");
        sb.append(map);
        sb.append(" isValid=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" isRever", " newSnapshot=", sb, isFlexibleSurfacesValid(surfaceControl), zIsNotSameRectSnapShotAndStartAbs);
        sb.append(surfaceControl2);
        Log.d(TAG, sb.toString());
        if (zIsNotSameRectSnapShotAndStartAbs) {
            fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig.mScreenshotLayer = surfaceControl;
        } else if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.remove(surfaceControl);
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        int i = 1;
        setupFullscreenToFreeformSurfaceHierarchy(transaction, fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig, !zIsNotSameRectSnapShotAndStartAbs, true);
        MultiSpringAnimation multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform = createMultiSpringAnimationForFullscreenToFreeform(fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig);
        setupFullscreenToFreeformAnimationListeners(reverseAnimationSession.mTransition, multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform, fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig, transactionAcquire);
        this.mFlexibleExChangeToMiniChange = change;
        ReverseAnimationSession reverseAnimationSession2 = this.mReverseAnimationSessions.get(multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform);
        if (this.mFlexibleExChangeToMiniChange != null) {
            Log.i(TAG, "startSyntheticFullscreenToFreeformAnimation mFlexibleExChangeToMiniChange=" + this.mFlexibleExChangeToMiniChange + " mFlexibleExChangeToFullTransition=" + this.mFlexibleExChangeToFullTransition);
            AnimationStateManager animationStateManager = this.mAnimationStateManager;
            IBinder iBinder = this.mFlexibleExChangeToFullTransition;
            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda13 flexibleTaskTransitionHandler$$ExternalSyntheticLambda13 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda13();
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda13.f$0 = this;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda13.f$1 = zIsNotSameRectSnapShotAndStartAbs;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda13.f$2 = reverseAnimationSession2;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda13.f$3 = surfaceControl2;
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda13.f$4 = fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig;
            VarHandle.storeStoreFence();
            animationStateManager.addProgressCallback(iBinder, flexibleTaskTransitionHandler$$ExternalSyntheticLambda13);
        }
        fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig.mSpringAnimation = multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform;
        fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformAnimationConfig.mAnimations.add(multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform);
        ShellExecutor shellExecutor = this.mAnimExecutor;
        Objects.requireNonNull(multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform);
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9 flexibleTaskTransitionHandler$$ExternalSyntheticLambda9 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9(i);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda9.f$0 = multiSpringAnimationCreateMultiSpringAnimationForFullscreenToFreeform;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda9);
    }

    private void startSyntheticMaximizedAnimation(ExchangeAnimationEndpoint exchangeAnimationEndpoint, TransitionInfo transitionInfo, ReverseAnimationSession reverseAnimationSession, Map<String, android.view.SurfaceControl> map, Map<String, TransitionInfo.Change> map2) {
        TransitionInfo.Change change = map2.get(FLEXIBLE_TO_FULLSCREEN);
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        android.view.SurfaceControl surfaceControl = map.get(FLEXIBLE_TO_FULLSCREEN);
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.remove(surfaceControl);
        }
        MaximizedAnimationConfig maximizedAnimationConfigCreateMaximizedAnimationConfig = createMaximizedAnimationConfig(null, reverseAnimationSession.mAnimations, change, transitionInfo, reverseAnimationSession.mFinishCallback, reverseAnimationSession.mCurrentConfig.mLogicEndCallback);
        if (maximizedAnimationConfigCreateMaximizedAnimationConfig == null) {
            Log.e(TAG, "startSyntheticMaximizedAnimation error config is null");
            return;
        }
        ArrayList<AnimationUpdateStrategy> arrayListBuildMaximizedUpdateStrategies = buildMaximizedUpdateStrategies(maximizedAnimationConfigCreateMaximizedAnimationConfig);
        setupMaximizedSurfaceHierarchy(transaction, maximizedAnimationConfigCreateMaximizedAnimationConfig, arrayListBuildMaximizedUpdateStrategies);
        transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        transaction.apply();
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        MultiSpringAnimation multiSpringAnimationCreateMaximizedAnimationSet = createMaximizedAnimationSet(maximizedAnimationConfigCreateMaximizedAnimationConfig);
        setupMaximizedAnimationListeners(reverseAnimationSession.mTransition, multiSpringAnimationCreateMaximizedAnimationSet, maximizedAnimationConfigCreateMaximizedAnimationConfig, transactionAcquire, arrayListBuildMaximizedUpdateStrategies);
        if (!this.mAnimationStateManager.hasRegisterAnimation(reverseAnimationSession.mTransition)) {
            IBinder iBinder = reverseAnimationSession.mTransition;
            this.mFlexibleExChangeToFullTransition = iBinder;
            this.mAnimationStateManager.registerAnimation(iBinder);
        }
        if (this.mFlexibleExChangeToMiniChange != null) {
            AnimationStateManager animationStateManager = this.mAnimationStateManager;
            IBinder iBinder2 = this.mFlexibleExChangeToFullTransition;
            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda27 flexibleTaskTransitionHandler$$ExternalSyntheticLambda27 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda27();
            flexibleTaskTransitionHandler$$ExternalSyntheticLambda27.f$0 = this;
            VarHandle.storeStoreFence();
            animationStateManager.addProgressCallback(iBinder2, flexibleTaskTransitionHandler$$ExternalSyntheticLambda27);
        }
        maximizedAnimationConfigCreateMaximizedAnimationConfig.mSpringAnimation = multiSpringAnimationCreateMaximizedAnimationSet;
        maximizedAnimationConfigCreateMaximizedAnimationConfig.mAnimations.add(multiSpringAnimationCreateMaximizedAnimationSet);
        ShellExecutor shellExecutor = this.mAnimExecutor;
        Objects.requireNonNull(multiSpringAnimationCreateMaximizedAnimationSet);
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9 flexibleTaskTransitionHandler$$ExternalSyntheticLambda9 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9(1);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda9.f$0 = multiSpringAnimationCreateMaximizedAnimationSet;
        VarHandle.storeStoreFence();
        shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda9);
    }

    private static float toFlexibleChangingLayerCornerRadius(float f, float f2) {
        return f2 == 0.0f ? f : f / f2;
    }

    private boolean tryReverseSpringAnimation(MultiSpringAnimation multiSpringAnimation, IBinder iBinder, Map<String, TransitionInfo.Change> map, Map<String, android.view.SurfaceControl> map2) {
        ReverseAnimationSession reverseAnimationSession = this.mReverseAnimationSessions.get(multiSpringAnimation);
        if (reverseAnimationSession == null || !multiSpringAnimation.isRunning()) {
            Log.e(TAG, "tryReverseSpringAnimation spring running=" + multiSpringAnimation.isRunning() + " session=" + reverseAnimationSession);
            return false;
        }
        CurrentVisualState currentVisualStateCaptureCurrentVisualState = captureCurrentVisualState(reverseAnimationSession);
        Log.i(TAG, "tryReverseSpringAnimation ToFlexible session.mCurrentProfile=" + reverseAnimationSession.mCurrentProfile + "  session.mCurrentConfig=" + reverseAnimationSession.mCurrentConfig.mChange);
        ReverseAnimationProfile reverseAnimationProfile = reverseAnimationSession.mCurrentProfile;
        ReverseAnimationProfile reverseAnimationProfile2 = ReverseAnimationProfile.MAXIMIZED;
        if (reverseAnimationProfile == reverseAnimationProfile2) {
            reverseAnimationSession.mCurrentProfile = ReverseAnimationProfile.FULLSCREEN_TO_FLEXIBLE;
            TransitionInfo.Change change = map.get(FULLSCREEN_TO_FLEXIBLE);
            android.view.SurfaceControl surfaceControl = map2.get(FULLSCREEN_TO_FLEXIBLE);
            FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformConfigForReverse = createFullscreenToFreeformConfigForReverse(reverseAnimationSession, currentVisualStateCaptureCurrentVisualState, change);
            this.mFullscreenToFreeformAnimationConfig = fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformConfigForReverse;
            reverseAnimationSession.mCurrentConfig = fullscreenToFreeformAnimationConfigCreateFullscreenToFreeformConfigForReverse;
            reverseAnimationSession.mMaximizedStrategies = null;
            this.mFlexibleExChangeToMiniChange = change;
            this.mFlexibleExChangeToFullTransition = iBinder;
            boolean zIsNotSameRectSnapShotAndStartAbs = isNotSameRectSnapShotAndStartAbs(change, FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change));
            Log.i(TAG, "tryReverseSpringAnimation sf=" + surfaceControl + " needRemove=" + map2 + " isValid=" + isFlexibleSurfacesValid(surfaceControl) + " newSnapShot=" + reverseAnimationSession.mCurrentConfig.mScreenshotLayer + " isReverse=" + zIsNotSameRectSnapShotAndStartAbs);
            if (zIsNotSameRectSnapShotAndStartAbs) {
                reverseAnimationSession.mCurrentConfig.mScreenshotLayer = surfaceControl;
            } else {
                removeOldSnapAndShowCurrSnapShot(surfaceControl, reverseAnimationSession);
            }
            if (this.mFlexibleExChangeToMiniChange != null) {
                AnimationStateManager animationStateManager = this.mAnimationStateManager;
                IBinder iBinder2 = this.mFlexibleExChangeToFullTransition;
                FlexibleTaskTransitionHandler$$ExternalSyntheticLambda23 flexibleTaskTransitionHandler$$ExternalSyntheticLambda23 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda23();
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda23.f$0 = this;
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda23.f$1 = zIsNotSameRectSnapShotAndStartAbs;
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda23.f$2 = reverseAnimationSession;
                flexibleTaskTransitionHandler$$ExternalSyntheticLambda23.f$3 = change;
                VarHandle.storeStoreFence();
                animationStateManager.addProgressCallback(iBinder2, flexibleTaskTransitionHandler$$ExternalSyntheticLambda23);
            }
        } else {
            MaximizedAnimationConfig maximizedAnimationConfigCreateMaximizedConfigForReverse = createMaximizedConfigForReverse(reverseAnimationSession, currentVisualStateCaptureCurrentVisualState, map.get(FLEXIBLE_TO_FULLSCREEN));
            reverseAnimationSession.mCurrentConfig = maximizedAnimationConfigCreateMaximizedConfigForReverse;
            reverseAnimationSession.mCurrentProfile = reverseAnimationProfile2;
            reverseAnimationSession.mMaximizedStrategies = buildMaximizedUpdateStrategies(maximizedAnimationConfigCreateMaximizedConfigForReverse);
            this.mFlexibleExChangeToFullTransition = iBinder;
            if (!this.mAnimationStateManager.hasRegisterAnimation(iBinder)) {
                this.mAnimationStateManager.registerAnimation(iBinder);
            }
            android.view.SurfaceControl surfaceControl2 = map2.get(FLEXIBLE_TO_FULLSCREEN);
            Log.d(TAG, "tryReverseSpringAnimation maxing oldSnapshot=" + surfaceControl2 + " needRemove=" + map2 + " isValie=" + isFlexibleSurfacesValid(surfaceControl2) + " newSnap=" + reverseAnimationSession.mCurrentConfig.mScreenshotLayer);
            removeOldSnapAndShowCurrSnapShot(surfaceControl2, reverseAnimationSession);
        }
        BaseAnimationConfig baseAnimationConfig = reverseAnimationSession.mCurrentConfig;
        MultiSpringAnimation multiSpringAnimation2 = reverseAnimationSession.mAnimation;
        baseAnimationConfig.mSpringAnimation = multiSpringAnimation2;
        replaceSpringHolders(multiSpringAnimation2, baseAnimationConfig);
        applyReverseSessionFrame(reverseAnimationSession);
        return true;
    }

    private Map<String, android.view.SurfaceControl> updateCurrTransitionInfoByReadyTransition(IBinder iBinder, Map<String, TransitionInfo.Change> map) {
        HashMap map2 = new HashMap();
        TransitionInfo.Change change = map.get(FLEXIBLE_TO_FULLSCREEN);
        TransitionInfo.Change change2 = map.get(FULLSCREEN_TO_FLEXIBLE);
        ArrayMap<Integer, ExchangeAnimationEndpoint> arrayMap = this.mExchangeAnimationEndpoints.get(iBinder);
        updateRunningSessionSnapshots(change, change2, map2);
        Log.i(TAG, "updateCurrTransitionInfoByReadyTransition  soldScreenshotLayersToRemove=" + map2);
        TransitionInfo.Change singleRunningSessionChange = getSingleRunningSessionChange();
        if (arrayMap == null) {
            Log.w(TAG, "updateCurrTransitionInfoByReadyTransition endpoints is null");
            return map2;
        }
        collectOldScreenshotFromEndpoints(arrayMap, singleRunningSessionChange, map2);
        updateEndpointSnapshots(arrayMap, change, change2);
        Log.i(TAG, "updateCurrTransitionInfoByReadyTransition 1264 soldScreenshotLayersToRemove=" + map2);
        return map2;
    }

    private void updateEndpointSnapshots(ArrayMap<Integer, ExchangeAnimationEndpoint> arrayMap, TransitionInfo.Change change, TransitionInfo.Change change2) {
        int currChangeTaskId = getCurrChangeTaskId(change);
        int currChangeTaskId2 = getCurrChangeTaskId(change2);
        for (ExchangeAnimationEndpoint exchangeAnimationEndpoint : arrayMap.values()) {
            if (exchangeAnimationEndpoint.mTaskId == currChangeTaskId) {
                exchangeAnimationEndpoint.mChange.setSnapshot(change.getSnapshot(), change.getSnapshotLuma());
            }
            if (exchangeAnimationEndpoint.mTaskId == currChangeTaskId2) {
                exchangeAnimationEndpoint.mChange.setSnapshot(change2.getSnapshot(), change2.getSnapshotLuma());
            }
        }
    }

    private void updateLayerInExChangeAnimating(TransitionInfo.Change change, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, android.view.SurfaceControl surfaceControl, android.view.SurfaceControl surfaceControl2) {
        TransitionInfo.Change change2 = null;
        for (ReverseAnimationSession reverseAnimationSession : this.mReverseAnimationSessions.values()) {
            if (reverseAnimationSession.mCurrentProfile == ReverseAnimationProfile.MAXIMIZED) {
                change2 = reverseAnimationSession.mCurrentConfig.mChange;
            }
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        if (change == null || change2 == null) {
            Log.e(TAG, "startLayerZChangeAnimation change is null");
            return;
        }
        if (isFlexibleSurfacesValid(surfaceControl) && isFlexibleSurfacesValid(surfaceControl2)) {
            transaction.remove(surfaceControl).show(surfaceControl2);
        }
        enableLeftTopCropAtLayerSwitch(fullscreenToFreeformAnimationConfig);
        Log.d(TAG, "startLayerZChangeAnimation " + change.getLeash() + " oldSnapshot=" + surfaceControl + " newSnapshot=" + surfaceControl2);
        transaction.setLayer(change.getLeash(), Integer.MAX_VALUE).setLayer(change2.getLeash(), SplitLayout.RESTING_DIM_LAYER);
        setLayerAndAlphaAnimating(fullscreenToFreeformAnimationConfig, change, transaction, fullscreenToFreeformAnimationConfig.mSpringAnimation);
    }

    private void updateRunningSessionSnapshots(TransitionInfo.Change change, TransitionInfo.Change change2, Map<String, android.view.SurfaceControl> map) {
        for (ReverseAnimationSession reverseAnimationSession : this.mReverseAnimationSessions.values()) {
            android.view.SurfaceControl surfaceControl = reverseAnimationSession.mCurrentConfig.mScreenshotLayer;
            Log.i(TAG, "updateCurrTransitionInfoByReadyTransition  session.mCurrentConfig.mScreenshotLayer=" + reverseAnimationSession.mCurrentConfig.mScreenshotLayer + " isFlexibleSurfacesValid(oldScreenshotLayer)=" + isFlexibleSurfacesValid(surfaceControl));
            ReverseAnimationProfile reverseAnimationProfile = reverseAnimationSession.mCurrentProfile;
            ReverseAnimationProfile reverseAnimationProfile2 = ReverseAnimationProfile.MAXIMIZED;
            BaseAnimationConfig baseAnimationConfig = reverseAnimationSession.mCurrentConfig;
            if (reverseAnimationProfile == reverseAnimationProfile2) {
                baseAnimationConfig.mScreenshotLayer = change2.getSnapshot();
                if (isFlexibleSurfacesValid(surfaceControl) && surfaceControl != reverseAnimationSession.mCurrentConfig.mScreenshotLayer) {
                    map.put(FULLSCREEN_TO_FLEXIBLE, surfaceControl);
                }
            } else {
                baseAnimationConfig.mScreenshotLayer = change.getSnapshot();
                if (isFlexibleSurfacesValid(surfaceControl) && surfaceControl != reverseAnimationSession.mCurrentConfig.mScreenshotLayer) {
                    map.put(FLEXIBLE_TO_FULLSCREEN, surfaceControl);
                }
            }
        }
    }

    public boolean adjustAnimationForChanges(TransitionInfo transitionInfo, TransitionInfo.Change change, SurfaceControl.Transaction transaction, ArrayList<Object> arrayList, Consumer<WindowAnimation> consumer, ArrayList<WindowAnimation> arrayList2) {
        Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        float flexibleTaskScale = FlexibleTaskTransitionUtils.getFlexibleTaskScale(flexibleTaskBundleFromChange);
        if (!OplusPanoramaWorkBranchAnimController.getInstance().isPanoramaFlexibleTaskHasDefaultAnimation(flexibleTaskBundleFromChange)) {
            return false;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(0L);
        WindowAnimation windowAnimation = new WindowAnimation(change, 0.0f, null, valueAnimatorOfFloat);
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25 flexibleTaskTransitionHandler$$ExternalSyntheticLambda25 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25(1);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda25.f$0 = consumer;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda25.f$1 = windowAnimation;
        VarHandle.storeStoreFence();
        startSpringFlexibleDefaultAnim(transaction, arrayList, flexibleTaskTransitionHandler$$ExternalSyntheticLambda25, change, flexibleTaskScale, transitionInfo);
        Log.d(TAG, "adjustAnimationForChanges scale" + flexibleTaskScale + " change:" + change + " , animations.isEmpty = " + arrayList.isEmpty());
        if (!arrayList.isEmpty()) {
            arrayList2.add(windowAnimation);
        }
        return true;
    }

    public Rect getFlexibleTaskVisibleBounds(float f, Rect rect) {
        Rect rect2 = new Rect(rect);
        scaleBoundsWithFixLeftTop(f, rect2);
        return rect2;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if (DEBUG) {
            Log.d(TAG, "handleRequest() called with: transitionRequestInfo = [" + transitionRequestInfo + "]");
        }
        if (transitionRequestInfo.getTriggerTask() != null && FlexibleUtils.isFlexibleTaskAndHasCaption(transitionRequestInfo.getTriggerTask())) {
            RemoteTransition remoteTransition = transitionRequestInfo.getRemoteTransition();
            boolean z = remoteTransition != null && "QuickstepLaunch".equals(remoteTransition.getDebugName());
            if (!z && (remoteTransition == null || (transitionRequestInfo.getTriggerTask().isVisible() && !TransitionAnimationUtil.isNoInsensibleTaskInfo(transitionRequestInfo.getTriggerTask()) && transitionRequestInfo.getType() == 1))) {
                StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, "handle this request. ", " request.getRemoteTransition()=");
                sbM.append(transitionRequestInfo.getRemoteTransition());
                sbM.append(" !request.getTriggerTask().isVisible()=");
                sbM.append(!transitionRequestInfo.getTriggerTask().isVisible());
                sbM.append(" isQuickstepRemote ");
                sbM.append(z);
                Log.d(TAG, sbM.toString());
                this.mTransition = iBinder;
                return new WindowContainerTransaction();
            }
            Log.d(TAG, "remoteTransition, no need handle this request. " + transitionRequestInfo.getRemoteTransition());
        }
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo transitionInfo2;
        ArrayList<Object> arrayList = this.mAnimations.get(iBinder2);
        Boolean bool = this.mIsFlexibleClosingAnims.get(iBinder2);
        Boolean bool2 = this.mIsFlexibleChangingAnims.get(iBinder2);
        int i = 0;
        boolean z = ((transitionInfo.getFlags() & 2048) == 0 || (transitionInfo.getFlags() & 64) == 0) ? false : true;
        Map<String, TransitionInfo.Change> flexibleTaskExchangeChangesMap = getFlexibleTaskExchangeChangesMap(transitionInfo, transaction);
        Log.d(TAG, "mergeAnimation mapList info = " + transitionInfo + " mapList=" + flexibleTaskExchangeChangesMap + " startT=" + transaction + " id=" + transaction.getId());
        mergeExchangeAnimIfNeed(transitionInfo, transaction, iBinder2, transitionFinishCallback, flexibleTaskExchangeChangesMap, arrayList);
        if (z) {
            this.mTaskOperations.skipToEndForFullAnimas(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
            transitionInfo2 = transitionInfo;
        } else {
            transitionInfo2 = transitionInfo;
        }
        if (arrayList == null || arrayList.isEmpty() || ((bool == null || !bool.booleanValue()) && (bool2 == null || !bool2.booleanValue()))) {
            this.mIsFlexibleClosingAnims.clear();
            this.mIsFlexibleChangingAnims.clear();
            return;
        }
        int i2 = 3;
        boolean z2 = transitionInfo2.getType() == 1 || transitionInfo2.getType() == 3;
        boolean z3 = transitionInfo2.getType() == 1021;
        if (z2 && z3) {
            if (AdaptiveSmoothShellAnimManager.getInstance().isRemoteFrom(iBinder, transitionInfo2, "QuickstepLaunch") || consumedByThisHandler(transitionInfo2)) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Object obj = arrayList.get(size);
                    if (obj instanceof ValueAnimator) {
                        ValueAnimator valueAnimator = (ValueAnimator) obj;
                        if (valueAnimator.isRunning()) {
                            ShellExecutor shellExecutor = this.mAnimExecutor;
                            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0 flexibleTaskTransitionHandler$$ExternalSyntheticLambda0 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0(i2);
                            flexibleTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = valueAnimator;
                            VarHandle.storeStoreFence();
                            shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda0);
                            Log.d(TAG, "mergeAnimation anim = " + valueAnimator + " end while flexible closing anims size = " + arrayList.size());
                        }
                    } else if (obj instanceof MultiSpringAnimation) {
                        MultiSpringAnimation multiSpringAnimation = (MultiSpringAnimation) obj;
                        if (multiSpringAnimation.isRunning()) {
                            ShellExecutor shellExecutor2 = this.mAnimExecutor;
                            FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9 flexibleTaskTransitionHandler$$ExternalSyntheticLambda9 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9(i);
                            flexibleTaskTransitionHandler$$ExternalSyntheticLambda9.f$0 = multiSpringAnimation;
                            VarHandle.storeStoreFence();
                            shellExecutor2.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda9);
                            Log.d(TAG, "mergeAnimation anim = " + multiSpringAnimation + " end while flexible closing anims size = " + arrayList.size());
                        }
                    }
                }
                this.mIsFlexibleClosingAnims.clear();
                this.mIsFlexibleChangingAnims.clear();
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        Log.d(TAG, " onTransitionConsumed transition:" + iBinder + " ,aborted:" + z);
        if (z) {
            ArrayList<Object> arrayList = this.mAnimations.get(iBinder);
            if (arrayList == null) {
                this.mIsFlexibleClosingAnims.remove(iBinder);
                this.mIsFlexibleChangingAnims.remove(iBinder);
                return;
            }
            int i = 1;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof Animator) {
                    Slog.d(TAG, "onTransitionConsumed , cancel animations size=" + arrayList.size() + ", caller: " + Debug.getCallers(5));
                    ShellExecutor shellExecutor = this.mAnimExecutor;
                    FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0 flexibleTaskTransitionHandler$$ExternalSyntheticLambda0 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0(i);
                    flexibleTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = (Animator) obj;
                    VarHandle.storeStoreFence();
                    shellExecutor.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda0);
                } else if (obj instanceof MultiSpringAnimation) {
                    MultiSpringAnimation multiSpringAnimation = (MultiSpringAnimation) obj;
                    int type = multiSpringAnimation.getType();
                    int i2 = 2;
                    if (type == 2 || type == 4) {
                        multiSpringAnimation.mIsAbort = true;
                        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(type, "onTransitionConsumed , immediate abort spring:", ", caller: ");
                        sbM.append(Debug.getCallers(5));
                        Slog.d(TAG, sbM.toString());
                    }
                    ShellExecutor shellExecutor2 = this.mAnimExecutor;
                    FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9 flexibleTaskTransitionHandler$$ExternalSyntheticLambda9 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9(i2);
                    flexibleTaskTransitionHandler$$ExternalSyntheticLambda9.f$0 = multiSpringAnimation;
                    VarHandle.storeStoreFence();
                    shellExecutor2.execute(flexibleTaskTransitionHandler$$ExternalSyntheticLambda9);
                }
            }
            this.mIsFlexibleClosingAnims.remove(iBinder);
            this.mIsFlexibleChangingAnims.remove(iBinder);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void setAnimScaleSetting(float f) {
        super.setAnimScaleSetting(f);
    }

    public void setFrameRateIfNeed(android.view.SurfaceControl surfaceControl, boolean z, int i) {
        boolean frameRate;
        try {
            if (this.mDynamicFramerType == 0) {
                return;
            }
            if (!DynamicFrameRateManager.isTypeEnable(i)) {
                Slog.d(TAG, "setFrameRateEnd invalid typeId return!");
                return;
            }
            if (surfaceControl != null && surfaceControl.isValid() && i == 20105) {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                if (surfaceControl.isValid()) {
                    frameRate = DynamicFrameRateManager.setFrameRate(surfaceControl, transaction, i, z ? -1 : -2, (Bundle) null);
                } else {
                    frameRate = false;
                }
                transaction.apply();
                Slog.d(TAG, "setFrameRateIfNeed frResult = " + frameRate + " start = " + z + " animationTypeId= " + i);
            }
        } catch (Exception e) {
            Slog.e(TAG, "setFrameRateIfNeed error e=" + e);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return performAnimation(iBinder, transitionInfo, transaction, transitionFinishCallback, transaction2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class LeashUpdateStrategy implements AnimationUpdateStrategy {
        private LeashUpdateStrategy() {
        }

        @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.AnimationUpdateStrategy
        public void onUpdate(MaximizedAnimationConfig maximizedAnimationConfig, SurfaceControl.Transaction transaction) {
            if (FlexibleTaskTransitionHandler.this.isFlexibleSurfacesValid(maximizedAnimationConfig.mLeashLayer)) {
                float crop = maximizedAnimationConfig.mLeashHolder.getCrop();
                float cropH = maximizedAnimationConfig.mLeashHolder.getCropH();
                float f = (crop * 1.0f) / maximizedAnimationConfig.mEndW;
                float f2 = (cropH * 1.0f) / maximizedAnimationConfig.mEndH;
                if (f <= 0.0f || f2 <= 0.0f) {
                    Log.e(FlexibleTaskTransitionHandler.TAG, "Invalid scale: sx:" + f + ", sy:" + f2);
                    return;
                }
                if (FlexibleTaskTransitionHandler.this.mFlexibleExChangeToFullTransition != null) {
                    float f3 = maximizedAnimationConfig.mFinalDistanceHeight;
                    if (f3 != 0.0f) {
                        FlexibleTaskTransitionHandler.this.mAnimationStateManager.updateProgress(FlexibleTaskTransitionHandler.this.mFlexibleExChangeToFullTransition, Math.max(Math.min((cropH - maximizedAnimationConfig.mStartH) / f3, 1.0f), 0.0f));
                    }
                }
                transaction.setWindowCrop(maximizedAnimationConfig.mLeashLayer, maximizedAnimationConfig.mEndW, maximizedAnimationConfig.mEndH).setScale(maximizedAnimationConfig.mLeashLayer, f, f2).setPosition(maximizedAnimationConfig.mLeashLayer, maximizedAnimationConfig.mLeashHolder.getX(), maximizedAnimationConfig.mLeashHolder.getY()).setAlpha(maximizedAnimationConfig.mLeashLayer, maximizedAnimationConfig.mLeashHolder.getAlpha());
                FlexibleTaskTransitionHandler.this.applyMaximizedLockRotationCornerCompensation(maximizedAnimationConfig, transaction, f, f2);
            }
        }

        public /* synthetic */ LeashUpdateStrategy(FlexibleTaskTransitionHandler flexibleTaskTransitionHandler, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class ScaleIconUpdateStrategy implements AnimationUpdateStrategy {
        private ScaleIconUpdateStrategy() {
        }

        @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.AnimationUpdateStrategy
        public void onUpdate(MaximizedAnimationConfig maximizedAnimationConfig, SurfaceControl.Transaction transaction) {
            if (FlexibleTaskTransitionHandler.this.isFlexibleSurfacesValid(maximizedAnimationConfig.mFlexibleTaskScaleIconSurface)) {
                float crop = (maximizedAnimationConfig.mLeashHolder.getCrop() * 1.0f) / maximizedAnimationConfig.mEndW;
                float cropH = (maximizedAnimationConfig.mLeashHolder.getCropH() * 1.0f) / maximizedAnimationConfig.mEndH;
                float alpha = maximizedAnimationConfig.mScreenshotHolder.getAlpha();
                int i = maximizedAnimationConfig.mFlexibleTaskScaleIconSize;
                transaction.setPosition(maximizedAnimationConfig.mFlexibleTaskScaleIconSurface, (int) ((maximizedAnimationConfig.mEndW * 0.5f) - ((i * 0.5f) / crop)), (int) ((maximizedAnimationConfig.mEndH * 0.5f) - ((i * 0.5f) / cropH))).setScale(maximizedAnimationConfig.mFlexibleTaskScaleIconSurface, 1.0f / crop, 1.0f / cropH).setAlpha(maximizedAnimationConfig.mFlexibleTaskScaleIconSurface, alpha);
            }
        }

        public /* synthetic */ ScaleIconUpdateStrategy(FlexibleTaskTransitionHandler flexibleTaskTransitionHandler, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class ScreenshotUpdateStrategy implements AnimationUpdateStrategy {
        private ScreenshotUpdateStrategy() {
        }

        @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.AnimationUpdateStrategy
        public void onUpdate(MaximizedAnimationConfig maximizedAnimationConfig, SurfaceControl.Transaction transaction) {
            if (FlexibleTaskTransitionHandler.this.isFlexibleSurfacesValid(maximizedAnimationConfig.mScreenshotLayer)) {
                float alpha = maximizedAnimationConfig.mScreenshotHolder.getAlpha();
                float alpha2 = maximizedAnimationConfig.mLeashHolder.getAlpha();
                transaction.setScale(maximizedAnimationConfig.mScreenshotLayer, maximizedAnimationConfig.mScaleXScreenshot, maximizedAnimationConfig.mScaleYScreenshot);
                if (!FlexibleUtils.FLEXIBLE_EX_CHANGE_V2 || !maximizedAnimationConfig.mIsExChangeAnim) {
                    transaction.setAlpha(maximizedAnimationConfig.mScreenshotLayer, alpha);
                }
                if (alpha2 > 0.0f) {
                    SurfaceControl.Transaction.setShadowParams(transaction, maximizedAnimationConfig.mScreenshotLayer, maximizedAnimationConfig.mShadowRadius, FlexibleTaskTransitionHandler.FLEXIBLE_SHADOW_OFFSET_X, FlexibleTaskTransitionHandler.FLEXIBLE_SHADOW_OFFSET_Y, (alpha / alpha2) * maximizedAnimationConfig.mAdjustAlpha);
                }
            }
        }

        public /* synthetic */ ScreenshotUpdateStrategy(FlexibleTaskTransitionHandler flexibleTaskTransitionHandler, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class FlexibleTaskAnimatorListenerAdapter extends AnimatorListenerAdapter {
        private boolean mFinished;

        private FlexibleTaskAnimatorListenerAdapter() {
            this.mFinished = false;
        }

        private void onFinish() {
            if (this.mFinished) {
                return;
            }
            this.mFinished = true;
            onAnimationFinished();
            TransitionAnimationUtil.setAnimationThreadUx(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            onFinish();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onFinish();
        }

        public void onAnimationFinished() {
            Log.d(FlexibleTaskTransitionHandler.TAG, " onAnimationFinished.");
        }

        public /* synthetic */ FlexibleTaskAnimatorListenerAdapter(int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class FlexibleTaskSpringAnimatorListenerAdapter implements MultiSpringAnimation.OnMultiAnimationEndListener {
        private boolean mFinished;

        private FlexibleTaskSpringAnimatorListenerAdapter() {
            this.mFinished = false;
        }

        private void onFinish() {
            if (this.mFinished) {
                return;
            }
            this.mFinished = true;
            onAnimationFinished();
            TransitionAnimationUtil.setAnimationThreadUx(false);
        }

        @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationEndListener
        public void onAnimationEnd(MultiSpringAnimation multiSpringAnimation, boolean z) {
            onFinish();
        }

        public void onAnimationFinished() {
            Log.d(FlexibleTaskTransitionHandler.TAG, " onAnimationFinished.");
        }

        public /* synthetic */ FlexibleTaskSpringAnimatorListenerAdapter(int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class MaximizedAnimationConfig extends BaseAnimationConfig {
        final float mCornerRadius;
        final float mFinalDistanceHeight;
        final int mFlexibleTaskScaleIconSize;
        final android.view.SurfaceControl mFlexibleTaskScaleIconSurface;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Builder extends BaseAnimationConfig.BaseBuilder<Builder> {
            private float mCornerRadius;
            private int mFlexibleTaskScaleIconSize;
            private android.view.SurfaceControl mFlexibleTaskScaleIconSurface;

            public MaximizedAnimationConfig build() {
                return new MaximizedAnimationConfig(this, 0);
            }

            public Builder setCornerRadius(float f) {
                this.mCornerRadius = f;
                return this;
            }

            public Builder setFlexibleTaskScaleIconSize(int i) {
                this.mFlexibleTaskScaleIconSize = i;
                return this;
            }

            public Builder setFlexibleTaskScaleIconSurface(android.view.SurfaceControl surfaceControl) {
                this.mFlexibleTaskScaleIconSurface = surfaceControl;
                return this;
            }
        }

        private MaximizedAnimationConfig(Builder builder) {
            super(builder);
            this.mFlexibleTaskScaleIconSurface = builder.mFlexibleTaskScaleIconSurface;
            this.mFlexibleTaskScaleIconSize = builder.mFlexibleTaskScaleIconSize;
            this.mCornerRadius = builder.mCornerRadius;
            this.mFinalDistanceHeight = this.mEndH - this.mStartH;
        }

        public /* synthetic */ MaximizedAnimationConfig(Builder builder, int i) {
            this(builder);
        }
    }

    private MultiSpringAnimation createMaximizedAnimationSet(SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceAnimValueHolder surfaceAnimValueHolder2) {
        MultiSpringAnimation multiSpringAnimation = new MultiSpringAnimation();
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = surfaceAnimValueHolder.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3 flexibleTaskTransitionHandler$$ExternalSyntheticLambda3 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3(2);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda3.f$0 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda3.f$1 = surfaceAnimValueHolder;
        VarHandle.storeStoreFence();
        propertys.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda3);
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys2 = surfaceAnimValueHolder2.getPropertys();
        FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3 flexibleTaskTransitionHandler$$ExternalSyntheticLambda32 = new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda3(3);
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda32.f$0 = multiSpringAnimation;
        flexibleTaskTransitionHandler$$ExternalSyntheticLambda32.f$1 = surfaceAnimValueHolder2;
        VarHandle.storeStoreFence();
        propertys2.forEach(flexibleTaskTransitionHandler$$ExternalSyntheticLambda32);
        return multiSpringAnimation;
    }

    private ReverseAnimationSession createReverseAnimationSession(IBinder iBinder, MultiSpringAnimation multiSpringAnimation, FullscreenToFreeformAnimationConfig fullscreenToFreeformAnimationConfig, SurfaceControl.Transaction transaction) {
        ReverseAnimationSession reverseAnimationSession = new ReverseAnimationSession(iBinder, multiSpringAnimation, transaction, fullscreenToFreeformAnimationConfig, ReverseAnimationProfile.FULLSCREEN_TO_FLEXIBLE, null, fullscreenToFreeformAnimationConfig.mStartBounds, fullscreenToFreeformAnimationConfig.mEndBounds, fullscreenToFreeformAnimationConfig.mEndScale, fullscreenToFreeformAnimationConfig.mAlpha, fullscreenToFreeformAnimationConfig.mCornerRadius, fullscreenToFreeformAnimationConfig.mShadowRadius, fullscreenToFreeformAnimationConfig.mUseCrop, fullscreenToFreeformAnimationConfig.mCropPreferRight, fullscreenToFreeformAnimationConfig.mIsExChangeAnim, null, 0);
        reverseAnimationSession.mEndpoint = registerExchangeAnimationEndpoint(reverseAnimationSession);
        return reverseAnimationSession;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class FullscreenToFreeformAnimationConfig extends BaseAnimationConfig {
        final float mAlpha;
        final float mCornerRadius;
        final boolean mCropPreferRight;
        final float mEndScale;
        final int mLeftTopCropH;
        final int mLeftTopCropW;
        final float mLeftTopUniformScale;
        volatile boolean mPendingLeftTopCrop;
        android.view.SurfaceControl mRootLeash;
        SurfaceAnimValueHolder mRootLeashHolder;
        SurfaceControl.Transaction mRootStartT;
        final float mStartScaleX;
        final float mStartScaleY;
        volatile boolean mUseCrop;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Builder extends BaseAnimationConfig.BaseBuilder<Builder> {
            private float mAlpha;
            private float mCornerRadius;
            private boolean mCropPreferRight;
            private float mEndScale;
            private boolean mPendingLeftTopCrop;
            private float mStartScaleX;
            private float mStartScaleY;
            private boolean mUseCrop;

            public FullscreenToFreeformAnimationConfig build() {
                return new FullscreenToFreeformAnimationConfig(this, 0);
            }

            public Builder setAlpha(float f) {
                this.mAlpha = f;
                return this;
            }

            public Builder setCornerRadius(float f) {
                this.mCornerRadius = f;
                return this;
            }

            public Builder setCropPreferRight(boolean z) {
                this.mCropPreferRight = z;
                return this;
            }

            public Builder setEndScale(float f) {
                this.mEndScale = f;
                return this;
            }

            public Builder setPendingLeftTopCrop(boolean z) {
                this.mPendingLeftTopCrop = z;
                return this;
            }

            public Builder setStartScaleX(float f) {
                this.mStartScaleX = f;
                return this;
            }

            public Builder setStartScaleY(float f) {
                this.mStartScaleY = f;
                return this;
            }

            public Builder setUseCrop(boolean z) {
                this.mUseCrop = z;
                return this;
            }
        }

        private FullscreenToFreeformAnimationConfig(Builder builder) {
            super(builder);
            this.mCornerRadius = builder.mCornerRadius;
            this.mAlpha = builder.mAlpha;
            this.mStartScaleX = builder.mStartScaleX;
            this.mStartScaleY = builder.mStartScaleY;
            this.mEndScale = builder.mEndScale;
            this.mUseCrop = builder.mUseCrop;
            this.mCropPreferRight = builder.mCropPreferRight;
            this.mPendingLeftTopCrop = builder.mPendingLeftTopCrop;
            if (!builder.mPendingLeftTopCrop && (!builder.mUseCrop || builder.mCropPreferRight)) {
                this.mLeftTopCropW = 1;
                this.mLeftTopCropH = 1;
                this.mLeftTopUniformScale = 1.0f;
            } else {
                int[] iArr = new int[2];
                FlexibleTaskTransitionUtils.computePreferLeftTopCoverCropSize(this.mStartW, this.mStartH, this.mEndW, this.mEndH, iArr);
                int iMax = Math.max(1, iArr[0]);
                this.mLeftTopCropW = iMax;
                this.mLeftTopCropH = Math.max(1, iArr[1]);
                this.mLeftTopUniformScale = this.mEndW / iMax;
            }
        }

        public /* synthetic */ FullscreenToFreeformAnimationConfig(Builder builder, int i) {
            this(builder);
        }
    }

    private void setExChangeToMiniLayerZ(TransitionInfo.Change change) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
        Log.i(TAG, "startLayerZChangeAnimation 2 " + change.getLeash() + ", layerZ=2147483647");
        transaction.setLayer(change.getLeash(), Integer.MAX_VALUE);
        transaction.apply();
    }

    public static void modifyLeashScale(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, TransitionInfo.Change change, float f) {
        modifyLeashScale(transitionInfo, transaction, change, f, false);
    }
}
