package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.ColorSpace;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.HardwareBuffer;
import android.hardware.input.InputManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.Log;
import android.util.Slog;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import android.view.View;
import android.window.WindowContainerTransaction;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellBackgroundThread;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.fullscreen.OplusFlexibleWindowAnimationUtils;
import com.android.wm.shell.shared.annotations.ShellAnimationThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.android.wm.shell.windowdecor.DragDetector;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.settings.FlexibleSettingsObserver;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.wrapper.view.SurfaceControl;
import com.oplus.zoom.common.ZoomUtil;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FullscreenTaskIndicatorManager implements DragDetector.MotionEventHandler, View.OnTouchListener, FlexibleWindowManager.IFullscreenDragAnimationCallback {
    private static final float DIRECTION_CHECK_DISTANCE_DP = 32.0f;
    private static final float DIVIDER_HALF = 0.5f;
    private static final long DRAG_DELAY_MS = 100;
    private static final long GAME_MISTOUCH_PREVENTION_RETRY_TIMEOUT_MS = 2000;
    private static final long IN_TRANSITION_TIMEOUT_MS = 5000;
    private static final String KEY_CAN_START_DRAG_FULL_SCREEN_ANIM = "canStartDragFullscreenAnim";
    public static final String KEY_FULLSCREEN_TASK_INDICATOR_TRANSACTION = "fullscreen_task_indicator_transaction";
    public static final String KEY_LAUNCH_TASK_DRAG_FROM_CORNER = "drag_from_corner";
    public static final String KEY_LAUNCH_TASK_DRAG_FROM_CORNER_DRAG_SURFACE = "drag_from_corner_drag_surface";
    public static final String KEY_LAUNCH_TASK_DRAG_FROM_CORNER_ICON_SIZE = "drag_from_corner_icon_size";
    public static final String KEY_LAUNCH_TASK_DRAG_FROM_CORNER_ICON_SURFACE = "drag_from_corner_icon_surface";
    public static final String KEY_LAUNCH_TASK_DRAG_FROM_CORNER_MASK_SHOW = "drag_from_corner_mask_show";
    public static final String KEY_LAUNCH_TASK_DRAG_FROM_CORNER_POSITION = "drag_from_corner_position";
    public static final String KEY_LAUNCH_TASK_DRAG_FROM_CORNER_RADIUS = "drag_from_corner_radius";
    public static final String KEY_LAUNCH_TASK_DRAG_FROM_CORNER_WHOLE_BACK_SURFACE = "drag_from_corner_whole_back_surface";
    private static final String KEY_TASK_ID = "task_id";
    private static final String PERSIST_PANORAMA_BRANCH_ENABLE = "persist.oplus.panorama.branch.enable";
    private static final String PERSIST_PANORAMA_BRANCH_FOLDABLE_ENABLE = "persist.oplus.panorama.branch.foldable.enable";
    private static final long SET_FRAME_RATE_TIMEOUT_MS = 4000;
    private static final long START_DRAG_OVER_TIMEOUT_MS = 3000;
    private static final String TAG = "FullscreenTaskIndicatorManager";

    @ShellAnimationThread
    private final ShellExecutor mAnimExecutor;
    private final Context mContext;
    private final FullscreenTaskWindowDecoration mDecoration;
    private boolean mDirectionCheckFailed;
    private boolean mDirectionCheckPassed;
    private float mDownX;
    private float mDownY;

    @ShellMainThread
    private final Handler mHandler;
    private final FullscreenTaskImageView mIndicatorView;
    private final InputManager mInputManager;
    private boolean mIsCompatMode;
    private boolean mIsExternalDisplay;
    private boolean mIsWaitingLauncherShown;
    private long mLastDownTime;
    private long mLastSetFrameRateTime;
    private long mLastUpTime;
    private final Runnable mLeftGameMistouchPreventionTimeoutRunnable;
    private final MotionEventItem mMotionEventItem;
    private boolean mResultOfDownAction;
    private final Runnable mRightGameMistouchPreventionTimeoutRunnable;
    private final View mRootView;
    private final SpringDragManager mSpringDragManager;
    private volatile ActivityManager.RunningTaskInfo mTaskInfo;
    private final ShellTaskOrganizer mTaskOrganizer;
    private int mWaitingGameMistouchPreventionPositionMask;
    public static final boolean DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int FLEXIBLE_SHADOW_OFFSET_X = SystemProperties.getInt("persist.flexible.shadows.offsetX", 0);
    private static final int FLEXIBLE_SHADOW_OFFSET_Y = SystemProperties.getInt("persist.flexible.shadows.offsetY", 0);
    private static final float FLEXIBLE_SHADOW_SPOT_ALPHA = SystemProperties.getInt("persist.flexible.shadows.spotAlpha", 22) / 100.0f;
    private static final String FEATURE_PANORAMA_WORKSTATION = "oplus.software.wms.panorama_work_station";
    private static final boolean sHasPanoramaWorkBranchFeature = OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_PANORAMA_WORKSTATION);
    private static long sLastTransitionsIdleTime = 0;
    private final AtomicBoolean mIsDragEndAnimationInProgress = new AtomicBoolean(false);
    private final AtomicBoolean mIsTaskAttachToWholeBack = new AtomicBoolean(false);
    private final AtomicBoolean mIsLaunchTaskBehind = new AtomicBoolean(false);
    private final DragDetector mDragDetector = new DragDetector(this, 0, 6);
    private volatile boolean mIsSupportFlexibleTask = getSupportFlexibleTask();
    private SurfaceControl.Transaction mAnimationTransaction = new SurfaceControl.Transaction();
    private SplitScreenController mSplitScreenController = SplitToggleHelper.getInstance().mDivider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class SpringDragManager {
        private static final int DEFAULT_HALF_WIDTH = 128;
        private static final float DEFAULT_MAX_SCALE = 0.9f;
        private static final float DEFAULT_MIN_IN_MOVE_SCALE = 0.8f;
        private static final float DEFAULT_MIN_SCALE = 0.25f;
        private static final float FOLD_MIN_SCALE = 0.35f;
        private static final int METADATA_ZOOM_MODE = 100;
        private static final int METADATA_ZOOM_VALUE = 1;
        private static final int TABLET_HALF_WIDTH = 240;
        private static final float TABLET_LANDSCAPE_MIN_SCALE_X = 0.25f;
        private static final float TABLET_LANDSCAPE_MIN_SCALE_Y = 0.4f;
        private static final float TABLET_PORTRAIT_MIN_SCALE_X = 0.35f;
        private static final float TABLET_PORTRAIT_MIN_SCALE_Y = 0.25f;
        private static final String TAG = "FullscreenTaskIndicator.SpringDragManager";
        private static volatile int sBackColor;
        private static volatile int sDisplayHeight;
        private static volatile int sDisplayWidth;
        private static volatile int sIconSize;
        private static volatile SurfaceControl sIconSurface;
        private static volatile SurfaceControl sTaskBlurSurface;
        private static volatile SurfaceControl sWholeBackSurface;
        private final Runnable mApplyDrawSurfaceRunnable;
        private final Context mContext;
        private int mDownX;
        private int mDownY;
        private SpringAnimation mDragMaskSpringAnimation;
        private HardwareBuffer mIconBuffer;
        private HardwareBuffer mPendingBlurBuffer;
        private long mPendingDrawSurfaceT0;
        private HardwareBuffer mPendingIconBuffer;
        private SpringAnimation mSpringAnimationX;
        private SpringAnimation mSpringAnimationY;
        private final SurfaceSession mSurfaceSession;
        private HardwareBuffer mTaskBlurBuffer;
        private final SurfaceControl mTaskSurface;
        public static final float DAMPING_RATIO_FROM_BOUNCE = FlexibleUtils.getDampingRatioFromBounce(0.1f);
        public static final float STIFFNESS_FROM_RESPONSE = FlexibleUtils.getStiffnessFromResponse(0.3f);
        private final Object mLock = new Object();
        private boolean mTaskMaskShowing = false;
        private boolean mIsFullscreenRatioSupport = false;
        private Point mTempPoint = new Point();
        private boolean mIsDragging = false;
        private boolean mIsCanceling = false;
        private int mDragPosition = 1;
        private boolean mIsCancelWithNoAnimation = false;
        private boolean mIsReturnFullscreen = true;
        private boolean mIsAnimationXFinished = false;
        private boolean mIsAnimationYFinished = false;
        private final Region mReturnFullscreenRegion = new Region();
        private final Region mProportionalDragRegion = new Region();
        private float mMinScaleX = 0.25f;
        private float mMinScaleY = 0.25f;
        private float mMinScaleXInMove = 0.2f;
        private float mMinScaleYInMove = 0.2f;
        private float mMaxScale = 0.9f;
        private float mRadius = 0.0f;
        private boolean mIsShouldShowTaskMask = false;
        private volatile boolean mBufferReady = false;
        private volatile boolean mDrawSurfaceTaskPending = false;

        public SpringDragManager(Context context, SurfaceControl surfaceControl) {
            FullscreenTaskIndicatorManager$$ExternalSyntheticLambda2 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda2 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda2(2);
            fullscreenTaskIndicatorManager$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            this.mApplyDrawSurfaceRunnable = fullscreenTaskIndicatorManager$$ExternalSyntheticLambda2;
            this.mContext = context;
            this.mTaskSurface = surfaceControl;
            this.mSurfaceSession = new SurfaceSession();
        }

        private void attachTaskMask() {
            if (!isSurfaceValid(sWholeBackSurface) || !isSurfaceValid(sTaskBlurSurface) || !isSurfaceValid(sIconSurface) || !isSurfaceValid(this.mTaskSurface)) {
                cancelDrag("attachTaskMask");
                return;
            }
            FullscreenTaskIndicatorManager.this.mSplitScreenController.attachToDisplayArea(0, sWholeBackSurface, FullscreenTaskIndicatorManager.this.mAnimationTransaction);
            FullscreenTaskIndicatorManager.this.mAnimationTransaction.setLayer(sWholeBackSurface, SplitLayout.RESTING_DIM_LAYER);
            FullscreenTaskIndicatorManager.this.mAnimationTransaction.reparent(this.mTaskSurface, sWholeBackSurface).reparent(sTaskBlurSurface, sWholeBackSurface).reparent(sIconSurface, sWholeBackSurface).setLayer(this.mTaskSurface, 1).setLayer(sTaskBlurSurface, 2).setLayer(sIconSurface, 3);
            FullscreenTaskIndicatorManager.this.mAnimationTransaction.show(sTaskBlurSurface).show(sIconSurface).setAlpha(sTaskBlurSurface, 0.0f).setAlpha(sIconSurface, 0.0f);
            FullscreenTaskIndicatorManager.this.mAnimationTransaction.apply();
            FullscreenTaskIndicatorManager.this.mIsTaskAttachToWholeBack.set(true);
            Slog.d(TAG, "attachTaskMask applied");
        }

        private static void closeHardwareBufferQuietly(HardwareBuffer hardwareBuffer) {
            if (hardwareBuffer != null) {
                try {
                    hardwareBuffer.close();
                } catch (Exception e) {
                    Slog.w(TAG, "close HardwareBuffer failed", e);
                }
            }
        }

        private float[] computeProportionalTouch(float f, float f2) {
            float width = this.mContext.getDisplay().getWidth();
            float f3 = f / width;
            float height = this.mContext.getDisplay().getHeight();
            float f4 = f2 / height;
            int i = this.mDragPosition;
            if (i != 1 && i == 0) {
                f3 = (width - f) / width;
            }
            if (f4 >= f3) {
                f = i == 1 ? width * f4 : (1.0f - f4) * width;
            } else {
                f2 = height * f3;
            }
            return new float[]{f, f2};
        }

        private float[] computeRealScale(float f, float f2) {
            float fMax;
            double changeDumping;
            int width = this.mContext.getDisplay().getWidth();
            int height = this.mContext.getDisplay().getHeight();
            float f3 = width;
            if (f >= f3 / 2.0f) {
                f = f3 - f;
            }
            float changeDumping2 = 1.0f - ((f * 2.0f) / f3);
            float f4 = height;
            if (f2 >= f4 / 2.0f) {
                f2 = f4 - f2;
            }
            float f5 = 1.0f - ((f2 * 2.0f) / f4);
            boolean z = this.mIsShouldShowTaskMask;
            float f6 = this.mMinScaleX;
            if (z) {
                if (changeDumping2 < f6) {
                    float f7 = this.mMinScaleXInMove;
                    changeDumping2 = f6 - ((float) FlexibleUtils.getChangeDumping(f6 - changeDumping2, f6 - f7, f7));
                }
                fMax = this.mMinScaleY;
                if (f5 < fMax) {
                    float f8 = this.mMinScaleYInMove;
                    changeDumping = FlexibleUtils.getChangeDumping(fMax - f5, fMax - f8, f8);
                    f5 = fMax - ((float) changeDumping);
                }
            } else {
                fMax = Math.max(f6, this.mMinScaleY);
                float fMax2 = Math.max(this.mMinScaleXInMove, this.mMinScaleYInMove);
                if (changeDumping2 < fMax) {
                    changeDumping2 = fMax - ((float) FlexibleUtils.getChangeDumping(fMax - changeDumping2, fMax - fMax2, fMax2));
                }
                if (f5 < fMax) {
                    changeDumping = FlexibleUtils.getChangeDumping(fMax - f5, fMax - fMax2, fMax2);
                    f5 = fMax - ((float) changeDumping);
                }
            }
            return new float[]{changeDumping2, f5};
        }

        private float[] computeScale(float f, float f2) {
            int width = this.mContext.getDisplay().getWidth();
            int height = this.mContext.getDisplay().getHeight();
            float f3 = width;
            if (f >= f3 / 2.0f) {
                f = f3 - f;
            }
            float f4 = 1.0f - ((f * 2.0f) / f3);
            float f5 = height;
            if (f2 >= f5 / 2.0f) {
                f2 = f5 - f2;
            }
            return new float[]{f4, 1.0f - ((f2 * 2.0f) / f5)};
        }

        private boolean forbidStartFlexibleWindowIfNeed() {
            if (FullscreenTaskIndicatorManager.this.mDecoration != null && FullscreenTaskIndicatorManager.this.mDecoration.isIndicatorTransitionRunning()) {
                Slog.d(TAG, "forbidStartFlexibleWindowIfNeed: Transition Running");
                return true;
            }
            if (!FullscreenTaskIndicatorManager.this.isSupportFlexibleTask()) {
                Slog.d(TAG, "forbidStartFlexibleWindowIfNeed: not support flexible");
                return true;
            }
            if (!isDeviceFoldingOrFolded()) {
                return false;
            }
            Slog.d(TAG, "forbidStartFlexibleWindowIfNeed: isDeviceFoldingOrFolded");
            return true;
        }

        private void handleMoveInAnim(int i, int i2) {
            synchronized (this.mLock) {
                try {
                    if (this.mIsCancelWithNoAnimation) {
                        Slog.d(TAG, "handleMoveInAnim return mIsCancelWithNoAnimation:" + this.mIsCancelWithNoAnimation);
                        return;
                    }
                    if (isSurfaceValid(this.mTaskSurface) && isSurfaceValid(sWholeBackSurface)) {
                        float displayCornerRadius = OplusFlexibleWindowAnimationUtils.getDisplayCornerRadius(this.mContext.getDisplay());
                        int width = this.mContext.getDisplay().getWidth();
                        int height = this.mContext.getDisplay().getHeight();
                        float[] fArrComputeRealScale = computeRealScale(i, i2);
                        float f = fArrComputeRealScale[0];
                        float f2 = fArrComputeRealScale[1];
                        this.mRadius = Math.max(displayCornerRadius * Math.max(f, f2), Math.max(this.mMinScaleXInMove, this.mMinScaleYInMove) * displayCornerRadius);
                        if (this.mIsShouldShowTaskMask) {
                            showTaskMask();
                        } else {
                            hideTaskMask();
                        }
                        int i3 = (int) (width * f);
                        int i4 = (int) (height * f2);
                        logD("handleMoveInAnim x: " + i + " y: " + i2);
                        FullscreenTaskIndicatorManager.this.mAnimationTransaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
                        FullscreenTaskIndicatorManager.this.mAnimationTransaction.setScale(sTaskBlurSurface, f, f2).setScale(this.mTaskSurface, f, f2);
                        FullscreenTaskIndicatorManager.this.mAnimationTransaction.setPosition(sWholeBackSurface, (float) ((width - i3) / 2), (float) ((height - i4) / 2)).setWindowCrop(sWholeBackSurface, i3, i4);
                        ReflectionHelper.setCornerRadiusExt(FullscreenTaskIndicatorManager.this.mAnimationTransaction, sWholeBackSurface, this.mRadius, 2.0f);
                        if (FullscreenTaskIndicatorManager.this.mIsCompatMode || this.mIsCanceling) {
                            FullscreenTaskIndicatorManager.this.mAnimationTransaction.setShadowRadius(sWholeBackSurface, 0.0f);
                            FullscreenTaskIndicatorManager.this.mAnimationTransaction.setMetadata(sWholeBackSurface, 100, 0);
                        } else {
                            new SurfaceControl.Transaction(FullscreenTaskIndicatorManager.this.mAnimationTransaction).setShadowParams(sWholeBackSurface, 200.0f, FullscreenTaskIndicatorManager.FLEXIBLE_SHADOW_OFFSET_X, FullscreenTaskIndicatorManager.FLEXIBLE_SHADOW_OFFSET_Y, FullscreenTaskIndicatorManager.FLEXIBLE_SHADOW_SPOT_ALPHA);
                            FullscreenTaskIndicatorManager.this.mAnimationTransaction.setMetadata(sWholeBackSurface, 100, 1);
                        }
                        updateDragIconPosition(i3, i4, 1.0f, FullscreenTaskIndicatorManager.this.mAnimationTransaction);
                        FullscreenTaskIndicatorManager.this.mAnimationTransaction.apply();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void handleUpInAnim(int i, int i2) {
            synchronized (this.mLock) {
                try {
                    if (!this.mIsDragging && this.mIsAnimationYFinished && this.mIsAnimationXFinished && !this.mIsCancelWithNoAnimation) {
                        android.view.SurfaceControl surfaceControl = this.mTaskSurface;
                        if (surfaceControl != null && surfaceControl.isValid()) {
                            FlexibleUtils.setFrameRateIfNeed(this.mTaskSurface, false, FlexibleUtils.ANIMATION_TYPE_STATE_CHANGE);
                        }
                        Slog.d(TAG, "handleUpInAnim x: " + i + " y: " + i2);
                        int width = this.mContext.getDisplay().getWidth();
                        int height = this.mContext.getDisplay().getHeight();
                        float[] fArrComputeRealScale = computeRealScale((float) i, (float) i2);
                        int i3 = (int) (((float) width) * fArrComputeRealScale[0]);
                        int i4 = (int) (height * fArrComputeRealScale[1]);
                        int i5 = (width - i3) / 2;
                        int i6 = (height - i4) / 2;
                        Rect rect = new Rect(i5, i6, i3 + i5, i4 + i6);
                        if (this.mIsReturnFullscreen) {
                            hideTaskMask();
                            FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = FullscreenTaskIndicatorManager.this;
                            fullscreenTaskIndicatorManager.startFlexibleWindowDragOver(fullscreenTaskIndicatorManager.mTaskInfo.taskId, 0, null, this.mDragPosition, null, null, null, sIconSize, this.mTaskMaskShowing, 0.0f);
                        } else {
                            Slog.d(TAG, "handleUpInAnim ready start Flexible Task launchBounds:" + rect);
                            readyTaskForFlexibleWindow(rect);
                        }
                        return;
                    }
                    Slog.d(TAG, "handleUpInAnim return mIsDragging: " + this.mIsDragging + " mIsAnimationYFinished:" + this.mIsAnimationYFinished + " mIsAnimationXFinished:" + this.mIsAnimationXFinished + " mIsCancelWithNoAnimation:" + this.mIsCancelWithNoAnimation);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void hideTaskMask() {
            if (this.mTaskMaskShowing) {
                this.mTaskMaskShowing = false;
                if (isSurfaceValid(sTaskBlurSurface) && isSurfaceValid(sIconSurface)) {
                    startDragMaskAlphaAnimation(1.0f, 0.0f, new DynamicAnimation.OnAnimationEndListener(this) { // from class: com.android.wm.shell.windowdecor.FullscreenTaskIndicatorManager.SpringDragManager.2
                        public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                            Slog.i(SpringDragManager.TAG, "hideTaskMask anim end");
                        }
                    });
                }
            }
        }

        private void initMiniAndMaxScaleLimit() {
            int width = this.mContext.getDisplay().getWidth();
            int height = this.mContext.getDisplay().getHeight();
            boolean z = width > height;
            this.mMinScaleX = 0.25f;
            this.mMinScaleY = 0.25f;
            if (FlexibleUtils.isFoldDevice()) {
                this.mMinScaleX = 0.35f;
                this.mMinScaleY = 0.35f;
            } else if (FlexibleUtils.isTabletDevice()) {
                this.mMinScaleX = z ? 0.25f : 0.35f;
                this.mMinScaleY = z ? 0.4f : 0.25f;
            }
            int fullScreenRatioMinWidth = FlexibleUtils.getFullScreenRatioMinWidth(FullscreenTaskIndicatorManager.this.mTaskInfo);
            int fullScreenRatioMinHeight = FlexibleUtils.getFullScreenRatioMinHeight(FullscreenTaskIndicatorManager.this.mTaskInfo);
            float f = fullScreenRatioMinWidth > 0 ? fullScreenRatioMinWidth / width : this.mMinScaleX;
            this.mMinScaleX = f;
            float f2 = fullScreenRatioMinHeight > 0 ? fullScreenRatioMinHeight / height : this.mMinScaleY;
            this.mMinScaleY = f2;
            this.mMinScaleXInMove = f * 0.8f;
            this.mMinScaleYInMove = f2 * 0.8f;
            int fullScreenRatioMaxVisualWidth = FlexibleUtils.getFullScreenRatioMaxVisualWidth(FullscreenTaskIndicatorManager.this.mTaskInfo);
            this.mMaxScale = fullScreenRatioMaxVisualWidth > 0 ? fullScreenRatioMaxVisualWidth / width : 0.9f;
            float f3 = height;
            this.mMaxScale = Math.min(this.mMaxScale, Math.max(0.0f, ((f3 - (SystemBarUtils.getStatusBarHeight(this.mContext) * 2.0f)) - 1.0f) / f3));
            this.mIsFullscreenRatioSupport = FlexibleUtils.isFullscreenRatioSupport(FullscreenTaskIndicatorManager.this.mTaskInfo);
        }

        private void initProportionalDragRegion(int i) {
            this.mProportionalDragRegion.setEmpty();
            int width = this.mContext.getDisplay().getWidth();
            int height = this.mContext.getDisplay().getHeight();
            int iDpToPx = OplusFlexibleWindowAnimationUtils.dpToPx(FlexibleUtils.isTabletDevice() ? TABLET_HALF_WIDTH : 128, this.mContext.getResources());
            Path path = new Path();
            double dAtan2 = Math.atan2(height, width);
            double d = iDpToPx;
            float fSin = (float) (Math.sin(dAtan2) * d);
            float fCos = (float) (Math.cos(dAtan2) * d);
            if (i == 0) {
                float f = width;
                path.moveTo(f, -fCos);
                path.lineTo(f + fSin, 0.0f);
                float f2 = height;
                path.lineTo(0.0f, fCos + f2);
                path.lineTo(-fSin, f2);
            } else {
                path.moveTo(0.0f, -fCos);
                float f3 = width;
                float f4 = height;
                path.lineTo(f3 + fSin, f4);
                path.lineTo(f3, f4 + fCos);
                path.lineTo(-fSin, 0.0f);
            }
            path.close();
            this.mProportionalDragRegion.setPath(path, new Region(0, 0, width + 1, height + 1));
        }

        private void initReturnFullscreenRegion() {
            this.mReturnFullscreenRegion.setEmpty();
            int width = this.mContext.getDisplay().getWidth();
            int height = this.mContext.getDisplay().getHeight();
            int iDpToPx = OplusFlexibleWindowAnimationUtils.dpToPx(24.0f, this.mContext.getResources());
            int i = height + 1;
            Rect rect = new Rect(0, 0, iDpToPx, i);
            int i2 = width + 1;
            Rect rect2 = new Rect(0, 0, i2, iDpToPx);
            Rect rect3 = new Rect(width - iDpToPx, 0, i2, i);
            Rect rect4 = new Rect(0, height - iDpToPx, i2, i);
            this.mReturnFullscreenRegion.union(rect);
            this.mReturnFullscreenRegion.union(rect2);
            this.mReturnFullscreenRegion.union(rect3);
            this.mReturnFullscreenRegion.union(rect4);
            Slog.d(TAG, "Updating Return Fullscreen Region=" + this.mReturnFullscreenRegion);
        }

        private void initSpringAnimationOnHorizontal() {
            SpringAnimation springAnimation = this.mSpringAnimationX;
            if (springAnimation != null && springAnimation.isRunning()) {
                Slog.d(TAG, "spring animation on horizontal is running");
                return;
            }
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(STIFFNESS_FROM_RESPONSE).setDampingRatio(DAMPING_RATIO_FROM_BOUNCE);
            SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(this.mDownX));
            this.mSpringAnimationX = springAnimation2;
            springAnimation2.setMinimumVisibleChange(1.0f);
            this.mSpringAnimationX.setSpring(springForce);
            FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2 fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2 = new FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2(2);
            fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4 fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4 = new FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4(1);
            fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            this.mSpringAnimationX.addUpdateListener(fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2);
            this.mSpringAnimationX.addEndListener(fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4);
            this.mSpringAnimationX.setStartValue(this.mDownX);
            this.mSpringAnimationX.animateToFinalPosition(this.mDownX);
            this.mSpringAnimationX.start();
        }

        private void initSpringAnimationOnVertical() {
            SpringAnimation springAnimation = this.mSpringAnimationY;
            if (springAnimation != null && springAnimation.isRunning()) {
                Slog.d(TAG, "spring animation on vertical is running");
                return;
            }
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(STIFFNESS_FROM_RESPONSE).setDampingRatio(DAMPING_RATIO_FROM_BOUNCE);
            SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(this.mDownY));
            this.mSpringAnimationY = springAnimation2;
            springAnimation2.setMinimumVisibleChange(1.0f);
            this.mSpringAnimationY.setSpring(springForce);
            FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2 fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2 = new FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2(1);
            fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4 fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4 = new FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4(0);
            fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            this.mSpringAnimationY.addUpdateListener(fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2);
            this.mSpringAnimationY.addEndListener(fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda4);
            this.mSpringAnimationY.setStartValue(this.mDownY);
            this.mSpringAnimationY.animateToFinalPosition(this.mDownY);
            this.mSpringAnimationY.start();
        }

        private void initTaskMask() {
            Slog.d(TAG, "initTaskMask mDrawSurfaceTaskPending=" + this.mDrawSurfaceTaskPending);
            if (this.mDrawSurfaceTaskPending) {
                return;
            }
            this.mDrawSurfaceTaskPending = true;
            sDisplayWidth = this.mContext.getResources().getConfiguration().windowConfiguration.getMaxBounds().width();
            sDisplayHeight = this.mContext.getResources().getConfiguration().windowConfiguration.getMaxBounds().height();
            sBackColor = OplusFlexibleWindowAnimationUtils.getBackColor(this.mContext.getResources().getConfiguration().uiMode);
            sIconSize = OplusFlexibleWindowAnimationUtils.dpToPx(64.0f, this.mContext.getResources());
            removeAllSurface();
            sWholeBackSurface = OplusFlexibleWindowAnimationUtils.buildContainerSurface(this.mSurfaceSession, "whole_back", "drag_start");
            sTaskBlurSurface = OplusFlexibleWindowAnimationUtils.buildBufferSurface(sWholeBackSurface, sDisplayWidth, sDisplayHeight, this.mSurfaceSession, "blur_snapshot", "dragStart");
            sIconSurface = OplusFlexibleWindowAnimationUtils.buildBufferSurface(sWholeBackSurface, sIconSize, sIconSize, this.mSurfaceSession, "icon_surface", "buildIconSurface");
            ShellExecutor shellExecutor = FullscreenTaskIndicatorManager.this.mAnimExecutor;
            FullscreenTaskIndicatorManager$$ExternalSyntheticLambda2 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda2 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda2(1);
            fullscreenTaskIndicatorManager$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(fullscreenTaskIndicatorManager$$ExternalSyntheticLambda2);
        }

        private boolean isDeviceFoldingOrFolded() {
            return AdaptiveSmoothShellAnimManager.getInstance().isDeviceFolded() || AdaptiveSmoothShellAnimManager.getInstance().getDeviceFolding();
        }

        private boolean isSurfaceValid(android.view.SurfaceControl surfaceControl) {
            return surfaceControl != null && surfaceControl.isValid();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$initSpringAnimationOnHorizontal$1(DynamicAnimation dynamicAnimation, float f, float f2) {
            if (FullscreenTaskIndicatorManager.this.mDecoration != null && FullscreenTaskIndicatorManager.this.mDecoration.isIndicatorTransitionRunning()) {
                dynamicAnimation.cancel();
                Slog.d(TAG, "initSpringAnimationOnHorizontal: Cancel animation due to indicator transition running");
            } else {
                if (isDeviceFoldingOrFolded()) {
                    dynamicAnimation.cancel();
                    Slog.d(TAG, "initSpringAnimationOnHorizontal: Cancel animation due to isDeviceFoldingOrFolded");
                    return;
                }
                Point point = this.mTempPoint;
                point.set((int) f, point.y);
                this.mIsAnimationXFinished = false;
                Point point2 = this.mTempPoint;
                handleMoveInAnim(point2.x, point2.y);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$initSpringAnimationOnHorizontal$2(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            Point point = this.mTempPoint;
            point.set((int) f, point.y);
            this.mIsAnimationXFinished = true;
            Point point2 = this.mTempPoint;
            handleUpInAnim(point2.x, point2.y);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$initSpringAnimationOnVertical$3(DynamicAnimation dynamicAnimation, float f, float f2) {
            if (FullscreenTaskIndicatorManager.this.mDecoration != null && FullscreenTaskIndicatorManager.this.mDecoration.isIndicatorTransitionRunning()) {
                dynamicAnimation.cancel();
                Slog.d(TAG, "initSpringAnimationOnVertical: Cancel animation due to indicator transition running");
            } else {
                if (isDeviceFoldingOrFolded()) {
                    dynamicAnimation.cancel();
                    Slog.d(TAG, "initSpringAnimationOnVertical: Cancel animation due to isDeviceFoldingOrFolded");
                    return;
                }
                Point point = this.mTempPoint;
                point.set(point.x, (int) f);
                this.mIsAnimationYFinished = false;
                Point point2 = this.mTempPoint;
                handleMoveInAnim(point2.x, point2.y);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$initSpringAnimationOnVertical$4(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            Point point = this.mTempPoint;
            point.set(point.x, (int) f);
            this.mIsAnimationYFinished = true;
            Point point2 = this.mTempPoint;
            handleUpInAnim(point2.x, point2.y);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$initTaskMask$5() {
            try {
                try {
                    if (isSurfaceValid(sTaskBlurSurface) && isSurfaceValid(sIconSurface)) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        Slog.d(TAG, "drawSurfaceForIndicator start");
                        ZoomUtil.setAnimationThreadUx(true);
                        HardwareBuffer hardwareBufferDrawSurfaceForIndicator = OplusFlexibleWindowAnimationUtils.drawSurfaceForIndicator(sBackColor, null, this.mTaskSurface, new Rect(0, 0, sDisplayWidth, sDisplayHeight), sDisplayWidth, sDisplayHeight, FullscreenTaskIndicatorManager.this.mAnimationTransaction, null, this.mContext, 0, sTaskBlurSurface);
                        HardwareBuffer hardwareBufferDrawSurfaceForIndicator2 = OplusFlexibleWindowAnimationUtils.drawSurfaceForIndicator(0, OplusFlexibleWindowAnimationUtils.generateSurfacePkgNameByUserId(FullscreenTaskIndicatorManager.this.mTaskInfo.baseActivity.getPackageName(), FullscreenTaskIndicatorManager.this.mTaskInfo.userId), null, null, sIconSize, sIconSize, FullscreenTaskIndicatorManager.this.mAnimationTransaction, sIconSurface, this.mContext, 0, null);
                        FullscreenTaskIndicatorManager.this.mHandler.removeCallbacks(this.mApplyDrawSurfaceRunnable);
                        synchronized (this.mLock) {
                            closeHardwareBufferQuietly(this.mPendingBlurBuffer);
                            closeHardwareBufferQuietly(this.mPendingIconBuffer);
                            this.mPendingBlurBuffer = hardwareBufferDrawSurfaceForIndicator;
                            this.mPendingIconBuffer = hardwareBufferDrawSurfaceForIndicator2;
                            this.mPendingDrawSurfaceT0 = jUptimeMillis;
                        }
                        if (!FullscreenTaskIndicatorManager.this.mHandler.post(this.mApplyDrawSurfaceRunnable)) {
                            closeHardwareBufferQuietly(hardwareBufferDrawSurfaceForIndicator);
                            closeHardwareBufferQuietly(hardwareBufferDrawSurfaceForIndicator2);
                            synchronized (this.mLock) {
                                this.mPendingBlurBuffer = null;
                                this.mPendingIconBuffer = null;
                            }
                        }
                        Slog.d(TAG, "drawSurfaceForIndicator end costMs=" + (SystemClock.uptimeMillis() - jUptimeMillis));
                    } else {
                        Slog.d(TAG, "drawSurfaceForIndicator surface was invalid");
                    }
                } catch (Exception e) {
                    Slog.e(TAG, "draw surface fail", e);
                }
                ZoomUtil.setAnimationThreadUx(false);
                this.mDrawSurfaceTaskPending = false;
            } catch (Throwable th) {
                ZoomUtil.setAnimationThreadUx(false);
                this.mDrawSurfaceTaskPending = false;
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0() {
            synchronized (this.mLock) {
                try {
                    HardwareBuffer hardwareBuffer = this.mPendingBlurBuffer;
                    HardwareBuffer hardwareBuffer2 = this.mPendingIconBuffer;
                    this.mPendingBlurBuffer = null;
                    this.mPendingIconBuffer = null;
                    if (isSurfaceValid(sTaskBlurSurface) && isSurfaceValid(sIconSurface) && hardwareBuffer != null && hardwareBuffer2 != null) {
                        closeHardwareBufferQuietly(this.mTaskBlurBuffer);
                        closeHardwareBufferQuietly(this.mIconBuffer);
                        this.mTaskBlurBuffer = hardwareBuffer;
                        this.mIconBuffer = hardwareBuffer2;
                        boolean z = true;
                        this.mBufferReady = true;
                        SurfaceControl.Transaction buffer = FullscreenTaskIndicatorManager.this.mAnimationTransaction.setBuffer(sTaskBlurSurface, hardwareBuffer).setBuffer(sIconSurface, hardwareBuffer2);
                        android.view.SurfaceControl surfaceControl = sTaskBlurSurface;
                        ColorSpace.Named named = ColorSpace.Named.SRGB;
                        buffer.setColorSpace(surfaceControl, ColorSpace.get(named)).setColorSpace(sIconSurface, ColorSpace.get(named));
                        Slog.d(TAG, "drawSurfaceForIndicator setBuffer costMs=" + (SystemClock.uptimeMillis() - this.mPendingDrawSurfaceT0));
                        if (!this.mIsDragging || !this.mIsShouldShowTaskMask || this.mTaskMaskShowing) {
                            z = false;
                        }
                        if (z) {
                            showTaskMask();
                            return;
                        }
                        return;
                    }
                    Slog.d(TAG, "drawSurfaceForIndicator in mHandler surface was invalid");
                    closeHardwareBufferQuietly(hardwareBuffer);
                    closeHardwareBufferQuietly(hardwareBuffer2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startDragMaskAlphaAnimation$6(DynamicAnimation dynamicAnimation, float f, float f2) {
            if (isSurfaceValid(sTaskBlurSurface)) {
                FullscreenTaskIndicatorManager.this.mAnimationTransaction.setAlpha(sTaskBlurSurface, f);
            }
            if (isSurfaceValid(sIconSurface)) {
                FullscreenTaskIndicatorManager.this.mAnimationTransaction.setAlpha(sIconSurface, f);
            }
            FullscreenTaskIndicatorManager.this.mAnimationTransaction.apply();
        }

        private void logD(String str) {
            if (FullscreenTaskIndicatorManager.DEBUG_PANIC) {
                Slog.d(TAG, str);
            }
        }

        private void readyTaskForFlexibleWindow(Rect rect) {
            float alpha = FlexibleSeekBarManager.getInstance().getAlpha(FullscreenTaskIndicatorManager.this.mTaskInfo.taskId);
            android.view.SurfaceControl surfaceControl = this.mTaskSurface;
            if (surfaceControl != null && surfaceControl.isValid()) {
                FullscreenTaskIndicatorManager.this.mAnimationTransaction.setAlpha(this.mTaskSurface, alpha);
                FullscreenTaskIndicatorManager.this.mAnimationTransaction.apply();
            }
            if (forbidStartFlexibleWindowIfNeed()) {
                cancelDrag("endDrag");
            } else {
                FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = FullscreenTaskIndicatorManager.this;
                fullscreenTaskIndicatorManager.startFlexibleWindowDragOver(fullscreenTaskIndicatorManager.mTaskInfo.taskId, 1, rect, this.mDragPosition, sTaskBlurSurface, sIconSurface, sWholeBackSurface, sIconSize, this.mTaskMaskShowing, this.mRadius);
            }
        }

        private void releaseTaskMask() {
            if (isSurfaceValid(sTaskBlurSurface)) {
                sTaskBlurSurface.release();
            }
            if (isSurfaceValid(sIconSurface)) {
                sIconSurface.release();
            }
        }

        private void removeAllSurface() {
            if (isSurfaceValid(sWholeBackSurface)) {
                FullscreenTaskIndicatorManager.this.mAnimationTransaction.remove(sWholeBackSurface);
            }
            removeTaskMask();
            FullscreenTaskIndicatorManager.this.mAnimationTransaction.apply();
        }

        private void removeTaskMask() {
            synchronized (this.mLock) {
                closeHardwareBufferQuietly(this.mTaskBlurBuffer);
                closeHardwareBufferQuietly(this.mIconBuffer);
            }
            if (isSurfaceValid(sTaskBlurSurface)) {
                FullscreenTaskIndicatorManager.this.mAnimationTransaction.remove(sTaskBlurSurface);
            }
            if (isSurfaceValid(sIconSurface)) {
                FullscreenTaskIndicatorManager.this.mAnimationTransaction.remove(sIconSurface);
            }
        }

        private void showTaskMask() {
            if (this.mTaskMaskShowing || !this.mBufferReady) {
                return;
            }
            Slog.d(TAG, "showTaskMask");
            this.mTaskMaskShowing = true;
            if (isSurfaceValid(sTaskBlurSurface) && isSurfaceValid(sIconSurface)) {
                startDragMaskAlphaAnimation(0.0f, 1.0f, new DynamicAnimation.OnAnimationEndListener(this) { // from class: com.android.wm.shell.windowdecor.FullscreenTaskIndicatorManager.SpringDragManager.1
                    public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                        Slog.i(SpringDragManager.TAG, "showTaskMask anim end");
                    }
                });
            }
        }

        private void startDragMaskAlphaAnimation(float f, float f2, DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            Slog.i(TAG, Protection$$ExternalSyntheticOutline0.m(f2, "startAlphaAnimation targetAlpha="), new Throwable());
            SpringAnimation springAnimation = this.mDragMaskSpringAnimation;
            if (springAnimation != null && springAnimation.isRunning()) {
                this.mDragMaskSpringAnimation.animateToFinalPosition(f2);
                this.mDragMaskSpringAnimation.addEndListener(onAnimationEndListener);
                return;
            }
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(FlexibleUtils.getStiffnessFromResponse(0.2f)).setDampingRatio(FlexibleUtils.getDampingRatioFromBounce(0.0f)).setFinalPosition(f2);
            SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(f));
            this.mDragMaskSpringAnimation = springAnimation2;
            springAnimation2.setMinimumVisibleChange(0.00390625f);
            this.mDragMaskSpringAnimation.setSpring(springForce);
            SpringAnimation springAnimation3 = this.mDragMaskSpringAnimation;
            FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2 fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2 = new FullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2(0);
            fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            springAnimation3.addUpdateListener(fullscreenTaskIndicatorManager$SpringDragManager$$ExternalSyntheticLambda2);
            this.mDragMaskSpringAnimation.addEndListener(onAnimationEndListener);
            this.mDragMaskSpringAnimation.start();
        }

        private void updateDragIconPosition(int i, int i2, float f, SurfaceControl.Transaction transaction) {
            if (isSurfaceValid(sIconSurface)) {
                float f2 = sIconSize * 0.5f * f;
                transaction.setMatrix(sIconSurface, f, 0.0f, 0.0f, f);
                transaction.setPosition(sIconSurface, (int) ((i * 0.5f) - f2), (int) ((i2 * 0.5f) - f2));
            }
        }

        public void beforeDrag() {
            this.mBufferReady = false;
            initTaskMask();
        }

        public void beginDrag(float f, float f2) {
            synchronized (this.mLock) {
                try {
                    android.view.SurfaceControl surfaceControl = this.mTaskSurface;
                    if (surfaceControl != null && surfaceControl.isValid()) {
                        this.mIsDragging = true;
                        this.mIsCanceling = false;
                        this.mIsReturnFullscreen = true;
                        this.mIsCancelWithNoAnimation = false;
                        this.mDragPosition = FullscreenTaskIndicatorManager.this.mIndicatorView.getPosition();
                        this.mIsShouldShowTaskMask = false;
                        initReturnFullscreenRegion();
                        initProportionalDragRegion(this.mDragPosition);
                        initMiniAndMaxScaleLimit();
                        int i = (int) f;
                        this.mDownX = i;
                        int i2 = (int) f2;
                        this.mDownY = i2;
                        this.mTempPoint.set(i, i2);
                        initSpringAnimationOnHorizontal();
                        initSpringAnimationOnVertical();
                        FullscreenTaskIndicatorManager.this.mLastSetFrameRateTime = SystemClock.uptimeMillis();
                        FlexibleUtils.setFrameRateIfNeed(this.mTaskSurface, true, FlexibleUtils.ANIMATION_TYPE_STATE_CHANGE);
                        attachTaskMask();
                        Slog.d(TAG, "beginDrag touch = " + f + ", " + f2);
                        return;
                    }
                    Slog.d(TAG, "beginDrag, task surface is invalid");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void cancelDrag(String str) {
            this.mBufferReady = false;
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("cancelDrag, because of ", str, ", isLaunchTaskBehind = ");
            sbM.append(FullscreenTaskIndicatorManager.this.mIsLaunchTaskBehind.get());
            sbM.append(", isTaskAttachToWholeBack = ");
            sbM.append(FullscreenTaskIndicatorManager.this.mIsTaskAttachToWholeBack.get());
            Slog.d(TAG, sbM.toString());
            synchronized (this.mLock) {
                try {
                    android.view.SurfaceControl surfaceControl = this.mTaskSurface;
                    if (surfaceControl != null && surfaceControl.isValid()) {
                        FlexibleUtils.setFrameRateIfNeed(this.mTaskSurface, false, FlexibleUtils.ANIMATION_TYPE_STATE_CHANGE);
                    }
                    if (!isDragging()) {
                        Slog.e(TAG, "cancelDrag, because of " + str + " ,but not dragging");
                        if (FullscreenTaskIndicatorManager.this.mIsLaunchTaskBehind.get()) {
                            this.mIsCancelWithNoAnimation = true;
                            FullscreenTaskIndicatorManager.this.mIsDragEndAnimationInProgress.set(true);
                            this.mIsReturnFullscreen = true;
                            FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = FullscreenTaskIndicatorManager.this;
                            fullscreenTaskIndicatorManager.startFlexibleWindowDragOver(fullscreenTaskIndicatorManager.mTaskInfo.taskId, 0, null, this.mDragPosition, null, null, null, sIconSize, this.mTaskMaskShowing, 0.0f);
                        }
                        return;
                    }
                    FullscreenTaskIndicatorManager.this.mIsDragEndAnimationInProgress.set(true);
                    this.mIsDragging = false;
                    this.mIsCanceling = true;
                    this.mIsReturnFullscreen = true;
                    SpringAnimation springAnimation = this.mSpringAnimationX;
                    if (springAnimation != null) {
                        springAnimation.animateToFinalPosition(this.mContext.getDisplay().getWidth());
                        this.mSpringAnimationX.skipToEnd();
                    }
                    SpringAnimation springAnimation2 = this.mSpringAnimationY;
                    if (springAnimation2 != null) {
                        springAnimation2.animateToFinalPosition(this.mContext.getDisplay().getHeight());
                        this.mSpringAnimationY.skipToEnd();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void endDrag(float f, float f2) {
            float f3 = f;
            float f4 = f2;
            synchronized (this.mLock) {
                try {
                    if (FullscreenTaskIndicatorManager.this.mIsDragEndAnimationInProgress.get()) {
                        Slog.w(TAG, "endDrag, return animation in progress ");
                        return;
                    }
                    FullscreenTaskIndicatorManager.this.mIsDragEndAnimationInProgress.set(true);
                    if (!isDragging()) {
                        Slog.e(TAG, "endDrag, but not dragging");
                        FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = FullscreenTaskIndicatorManager.this;
                        fullscreenTaskIndicatorManager.startFlexibleWindowDragOver(fullscreenTaskIndicatorManager.mTaskInfo.taskId, 0, null, this.mDragPosition, null, null, null, sIconSize, this.mTaskMaskShowing, 0.0f);
                        return;
                    }
                    this.mIsDragging = false;
                    int i = (int) f3;
                    int i2 = (int) f4;
                    this.mIsReturnFullscreen = this.mReturnFullscreenRegion.contains(i, i2);
                    Slog.d(TAG, "endDrag start touch = " + f3 + ", " + f4 + ", inReturnRegion: " + this.mIsReturnFullscreen);
                    int width = this.mContext.getDisplay().getWidth();
                    int height = this.mContext.getDisplay().getHeight();
                    boolean z = this.mProportionalDragRegion.contains(i, i2) && !this.mIsShouldShowTaskMask;
                    if (z || this.mIsFullscreenRatioSupport) {
                        float[] fArrComputeProportionalTouch = computeProportionalTouch(f, f2);
                        float f5 = fArrComputeProportionalTouch[0];
                        f4 = fArrComputeProportionalTouch[1];
                        f3 = f5;
                    }
                    float[] fArrComputeScale = computeScale((int) f3, (int) f4);
                    float f6 = fArrComputeScale[0];
                    float f7 = fArrComputeScale[1];
                    if (!this.mIsReturnFullscreen && z) {
                        float f8 = this.mMinScaleX;
                        if (f6 < f8) {
                            float f9 = width;
                            f3 = f3 >= f9 / 2.0f ? (f9 * f8) + (((1.0f - f8) * f9) / 2.0f) : ((1.0f - f8) * f9) / 2.0f;
                            float f10 = height;
                            f4 = f4 >= f10 / 2.0f ? (f8 * f10) + (((1.0f - f8) * f10) / 2.0f) : ((1.0f - f8) * f10) / 2.0f;
                        }
                        float f11 = this.mMaxScale;
                        if (f6 > f11) {
                            float f12 = width;
                            f3 = f3 >= f12 / 2.0f ? (f12 * f11) + (((1.0f - f11) * f12) / 2.0f) : ((1.0f - f11) * f12) / 2.0f;
                            float f13 = height;
                            float f14 = ((1.0f - f11) * f13) / 2.0f;
                            f4 = f4 >= f13 / 2.0f ? (f11 * f13) + f14 : f14;
                        }
                    } else if (f6 < this.mMinScaleX || f7 < this.mMinScaleY) {
                        Point point = this.mTempPoint;
                        float f15 = point.x;
                        f4 = point.y;
                        f3 = f15;
                    }
                    this.mIsReturnFullscreen = this.mReturnFullscreenRegion.contains((int) f3, (int) f4);
                    Slog.d(TAG, "endDrag end touch = " + f3 + ", " + f4 + ", inReturnRegion: " + this.mIsReturnFullscreen + " scale: " + f6 + "|" + f7);
                    boolean z2 = this.mIsReturnFullscreen;
                    SpringAnimation springAnimation = this.mSpringAnimationX;
                    if (z2) {
                        springAnimation.animateToFinalPosition(this.mDragPosition == 1 ? this.mContext.getDisplay().getWidth() : 0.0f);
                        this.mSpringAnimationY.animateToFinalPosition(this.mContext.getDisplay().getHeight());
                    } else {
                        springAnimation.animateToFinalPosition(f3);
                        this.mSpringAnimationY.animateToFinalPosition(f4);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public Point getDownPoint() {
            Point point;
            synchronized (this.mLock) {
                point = new Point(this.mDownX, this.mDownY);
            }
            return point;
        }

        public boolean isDragging() {
            boolean z;
            synchronized (this.mLock) {
                z = this.mIsDragging;
            }
            return z;
        }

        public void onAnimationFinished() {
            android.view.SurfaceControl taskSurfaceByTaskOrganizer;
            boolean z;
            synchronized (this.mLock) {
                try {
                    if (this.mIsReturnFullscreen && FullscreenTaskIndicatorManager.this.mIsTaskAttachToWholeBack.get()) {
                        android.view.SurfaceControl surfaceControl = this.mTaskSurface;
                        if (surfaceControl != null && surfaceControl.isValid()) {
                            taskSurfaceByTaskOrganizer = this.mTaskSurface;
                        }
                        z = true;
                        taskSurfaceByTaskOrganizer = null;
                    } else {
                        taskSurfaceByTaskOrganizer = null;
                    }
                    z = false;
                } finally {
                }
            }
            if (z) {
                taskSurfaceByTaskOrganizer = FullscreenTaskIndicatorManager.this.mDecoration.getTaskSurfaceByTaskOrganizer();
            }
            synchronized (this.mLock) {
                try {
                    Slog.d(TAG, "onAnimationFinished mIsReturnFullscreen = " + this.mIsReturnFullscreen + " isTaskAttachToWholeBack = " + FullscreenTaskIndicatorManager.this.mIsTaskAttachToWholeBack.get());
                    if (FullscreenTaskIndicatorManager.this.mIsTaskAttachToWholeBack.get() && this.mIsReturnFullscreen && taskSurfaceByTaskOrganizer != null && taskSurfaceByTaskOrganizer.isValid()) {
                        FullscreenTaskIndicatorManager.this.mSplitScreenController.attachToDisplayArea(0, taskSurfaceByTaskOrganizer, FullscreenTaskIndicatorManager.this.mAnimationTransaction);
                        FullscreenTaskIndicatorManager.this.mAnimationTransaction.setPosition(taskSurfaceByTaskOrganizer, 0.0f, 0.0f).setScale(taskSurfaceByTaskOrganizer, 1.0f, 1.0f).setCrop(taskSurfaceByTaskOrganizer, null);
                        FullscreenTaskIndicatorManager.this.mAnimationTransaction.setCornerRadius(taskSurfaceByTaskOrganizer, 0.0f);
                        FullscreenTaskIndicatorManager.this.mAnimationTransaction.setShadowRadius(taskSurfaceByTaskOrganizer, 0.0f);
                        FullscreenTaskIndicatorManager.this.mAnimationTransaction.setMetadata(taskSurfaceByTaskOrganizer, 100, 0);
                        FullscreenTaskIndicatorManager.this.mIsTaskAttachToWholeBack.set(false);
                    }
                    if (sWholeBackSurface != null && sWholeBackSurface.isValid()) {
                        FullscreenTaskIndicatorManager.this.mAnimationTransaction.remove(sWholeBackSurface);
                    }
                    removeTaskMask();
                    FullscreenTaskIndicatorManager.this.mAnimationTransaction.apply();
                    releaseTaskMask();
                    this.mBufferReady = false;
                    if (this.mIsReturnFullscreen) {
                        FullscreenTaskIndicatorManager.this.mIsDragEndAnimationInProgress.set(false);
                    }
                } finally {
                }
            }
        }

        public void onDrag(float f, float f2) {
            synchronized (this.mLock) {
                try {
                    this.mIsDragging = true;
                    int i = (int) f;
                    int i2 = (int) f2;
                    boolean zContains = this.mReturnFullscreenRegion.contains(i, i2);
                    if (zContains != this.mIsReturnFullscreen) {
                        ZoomUtil.performHapticFeedback(this.mContext, 0, true);
                    }
                    this.mIsReturnFullscreen = zContains;
                    if ((!this.mProportionalDragRegion.contains(i, i2) || this.mIsShouldShowTaskMask) && !this.mIsFullscreenRatioSupport) {
                        this.mIsShouldShowTaskMask = true;
                    } else {
                        float[] fArrComputeProportionalTouch = computeProportionalTouch(f, f2);
                        float f3 = fArrComputeProportionalTouch[0];
                        f2 = fArrComputeProportionalTouch[1];
                        f = f3;
                    }
                    this.mSpringAnimationX.animateToFinalPosition(f);
                    this.mSpringAnimationY.animateToFinalPosition(f2);
                    if (SystemClock.uptimeMillis() - FullscreenTaskIndicatorManager.this.mLastSetFrameRateTime >= FullscreenTaskIndicatorManager.SET_FRAME_RATE_TIMEOUT_MS) {
                        FullscreenTaskIndicatorManager.this.mLastSetFrameRateTime = SystemClock.uptimeMillis();
                        android.view.SurfaceControl surfaceControl = this.mTaskSurface;
                        if (surfaceControl != null && surfaceControl.isValid()) {
                            FlexibleUtils.setFrameRateIfNeed(this.mTaskSurface, true, FlexibleUtils.ANIMATION_TYPE_STATE_CHANGE);
                        }
                    }
                    logD("onDrag touch = " + f + ", " + f2 + ", inReturnRegion: " + this.mIsReturnFullscreen);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public FullscreenTaskIndicatorManager(View view, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration, ShellTaskOrganizer shellTaskOrganizer, Handler handler, ShellExecutor shellExecutor) {
        int i = 0;
        this.mMotionEventItem = new MotionEventItem(this, i);
        this.mContext = context;
        this.mRootView = view;
        this.mTaskInfo = runningTaskInfo;
        this.mDecoration = fullscreenTaskWindowDecoration;
        this.mSpringDragManager = new SpringDragManager(context, fullscreenTaskWindowDecoration.getLeash());
        this.mHandler = handler;
        this.mAnimExecutor = shellExecutor;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mIndicatorView = (FullscreenTaskImageView) view.requireViewById(getIndicatorId());
        this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        this.mIsCompatMode = com.oplus.compatui.ReflectionHelper.RunningTaskInfo_inOplusCompatMode(this.mTaskInfo);
        int i2 = 1;
        this.mIsExternalDisplay = this.mTaskInfo.displayId != 0 && FlexibleUtils.isExternalDisplay(this.mTaskInfo.displayId, context);
        FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda0 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0(i);
        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLeftGameMistouchPreventionTimeoutRunnable = fullscreenTaskIndicatorManager$$ExternalSyntheticLambda0;
        FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda02 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0(i2);
        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRightGameMistouchPreventionTimeoutRunnable = fullscreenTaskIndicatorManager$$ExternalSyntheticLambda02;
    }

    private boolean checkDirectionAndDistance(float f, float f2) {
        float f3 = f - this.mDownX;
        double d = f3;
        float fHypot = (float) Math.hypot(d, f2 - this.mDownY);
        float fDpToPx = OplusFlexibleWindowAnimationUtils.dpToPx(DIRECTION_CHECK_DISTANCE_DP, this.mContext.getResources());
        double degrees = Math.toDegrees(Math.atan2(-r10, d));
        boolean z = fHypot <= fDpToPx;
        if (this.mIndicatorView.getPosition() != 0 ? !(degrees < 97.5d || degrees > 172.5d) : !(degrees < 7.5d || degrees > 82.5d)) {
            logD("direction check successes: angle=" + degrees + " distance=" + fHypot);
            return true;
        }
        if (!z) {
            logD("direction check fail: angle=" + degrees + " distance=" + fHypot);
            this.mDirectionCheckFailed = true;
        }
        return false;
    }

    private boolean checkInTransitionWithTimeout() {
        if (AdaptiveSmoothShellAnimManager.getInstance().isTransitionsIdle()) {
            sLastTransitionsIdleTime = 0L;
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = sLastTransitionsIdleTime;
        if (j == 0) {
            sLastTransitionsIdleTime = jUptimeMillis;
            return true;
        }
        if (jUptimeMillis - j < IN_TRANSITION_TIMEOUT_MS) {
            return true;
        }
        Slog.d(TAG, "Pending transition leak !");
        return AdaptiveSmoothShellAnimManager.getInstance().isTransitionAnimating();
    }

    private int getGameMistouchPreventionPosition(MotionEvent motionEvent) {
        return motionEvent.getRawX() < ((float) this.mContext.getDisplay().getWidth()) / 2.0f ? 0 : 1;
    }

    private int getGameMistouchPreventionPositionMask(int i) {
        return 1 << i;
    }

    private Runnable getGameMistouchPreventionTimeoutRunnable(int i) {
        return i == 0 ? this.mLeftGameMistouchPreventionTimeoutRunnable : this.mRightGameMistouchPreventionTimeoutRunnable;
    }

    private boolean getSupportFlexibleTask() {
        return FlexibleUtils.isSupportFreeform(this.mTaskInfo, this.mTaskInfo.userId, null);
    }

    public static boolean isPanoramaWorkBranchEnable() {
        return (SystemProperties.getBoolean(PERSIST_PANORAMA_BRANCH_ENABLE, false) || SystemProperties.getBoolean(PERSIST_PANORAMA_BRANCH_FOLDABLE_ENABLE, false) || sHasPanoramaWorkBranchFeature) && !FullscreenTaskWindowDecorController.sGeminiSwitchEnable && (FlexibleUtils.isTabletDevice() || FlexibleUtils.isFoldDevice()) && !FlexibleUtils.isFlipDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleMotionEvent$2(int i) {
        this.mSpringDragManager.beginDrag(i, this.mContext.getDisplay().getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleMotionEvent$3(float f, float f2) {
        this.mSpringDragManager.onDrag(f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleMotionEvent$4() {
        this.mSpringDragManager.cancelDrag("Action_up_in_transition");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleMotionEvent$5(float f, float f2) {
        this.mSpringDragManager.endDrag(f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleMotionEvent$6() {
        this.mSpringDragManager.cancelDrag("Action_cancel");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        onGameMistouchPreventionTimeout(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        onGameMistouchPreventionTimeout(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSupportFlexibleTaskAsyncIfNeeded$7(ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean zIsSupportFreeform = FlexibleUtils.isSupportFreeform(runningTaskInfo, runningTaskInfo.userId, null);
        if (this.mTaskInfo == null || this.mTaskInfo.taskId != runningTaskInfo.taskId) {
            return;
        }
        this.mIsSupportFlexibleTask = zIsSupportFreeform;
    }

    private boolean launchTaskBehind() {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("androidx.activity.LaunchTaskBehind", true);
            bundle.putBoolean(KEY_LAUNCH_TASK_DRAG_FROM_CORNER, true);
            FlexibleWindowManager.getInstance().startDragFullscreenAnimation(bundle, this);
            if (!bundle.getBoolean(KEY_CAN_START_DRAG_FULL_SCREEN_ANIM, true)) {
                return false;
            }
            this.mIsLaunchTaskBehind.set(true);
            return true;
        } catch (Exception e) {
            Log.w(TAG, "launchTaskBehind error " + e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logD(String str) {
        if (DEBUG_PANIC) {
            Slog.d(TAG, str);
        }
    }

    private void moveTaskToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo.isFocused) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reorder(runningTaskInfo.token, true);
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    private void onGameMistouchPreventionTimeout(int i) {
        int gameMistouchPreventionPositionMask = getGameMistouchPreventionPositionMask(i);
        int i2 = this.mWaitingGameMistouchPreventionPositionMask;
        if ((i2 & gameMistouchPreventionPositionMask) == 0) {
            return;
        }
        this.mWaitingGameMistouchPreventionPositionMask = (~gameMistouchPreventionPositionMask) & i2;
        KeyguardService$$ExternalSyntheticOutline0.m(i, "game mistouch prevention timeout, hide indicator position=", TAG);
        resetDragState();
        FullscreenTaskImageView fullscreenTaskImageView = this.mIndicatorView;
        if (fullscreenTaskImageView != null) {
            if (fullscreenTaskImageView.getPosition() != i) {
                KeyguardService$$ExternalSyntheticOutline0.m(i, "game mistouch prevention timeout, will not hide reason not same possition:", TAG);
            } else {
                this.mIndicatorView.setAlphaByAnimation(0.0f);
            }
        }
    }

    private void refreshGameMistouchPreventionTimeout(int i) {
        Runnable gameMistouchPreventionTimeoutRunnable = getGameMistouchPreventionTimeoutRunnable(i);
        this.mHandler.removeCallbacks(gameMistouchPreventionTimeoutRunnable);
        this.mHandler.postDelayed(gameMistouchPreventionTimeoutRunnable, GAME_MISTOUCH_PREVENTION_RETRY_TIMEOUT_MS);
    }

    private void resetDragState() {
        this.mDirectionCheckPassed = false;
        this.mResultOfDownAction = false;
        this.mIsWaitingLauncherShown = false;
        this.mLastDownTime = 0L;
    }

    private void resetGameMistouchPreventionState() {
        if (this.mWaitingGameMistouchPreventionPositionMask == 0) {
            return;
        }
        this.mWaitingGameMistouchPreventionPositionMask = 0;
        this.mHandler.removeCallbacks(this.mLeftGameMistouchPreventionTimeoutRunnable);
        this.mHandler.removeCallbacks(this.mRightGameMistouchPreventionTimeoutRunnable);
    }

    private boolean shouldBlockGameMistouchPrevention(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        if (!FlexibleSettingsObserver.getInstance().getGestureMistouchPreventionSideEnable()) {
            resetGameMistouchPreventionState();
            return false;
        }
        int gameMistouchPreventionPosition = getGameMistouchPreventionPosition(motionEvent);
        int gameMistouchPreventionPositionMask = getGameMistouchPreventionPositionMask(gameMistouchPreventionPosition);
        int i = this.mWaitingGameMistouchPreventionPositionMask;
        if ((i & gameMistouchPreventionPositionMask) != 0) {
            refreshGameMistouchPreventionTimeout(gameMistouchPreventionPosition);
            Slog.d(TAG, "onTouch game mistouch prevention retry down in timeout, position=" + gameMistouchPreventionPosition + ", allow drag");
            return false;
        }
        this.mWaitingGameMistouchPreventionPositionMask = gameMistouchPreventionPositionMask | i;
        resetDragState();
        refreshGameMistouchPreventionTimeout(gameMistouchPreventionPosition);
        Slog.d(TAG, "onTouch game mistouch prevention first down, position=" + gameMistouchPreventionPosition + ", return false");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startFlexibleWindowDragOver(int i, int i2, Rect rect, int i3, android.view.SurfaceControl surfaceControl, android.view.SurfaceControl surfaceControl2, android.view.SurfaceControl surfaceControl3, int i4, boolean z, float f) {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("startFlexibleWindowDragOver taskId:", i, i2, " mLaunchScenario:", " launchBounds:");
        sbM.append(rect);
        sbM.append(" maskShow:");
        sbM.append(z);
        Log.d(TAG, sbM.toString());
        FlexibleUtils.notifyFullscreenTaskIndicatorStatus(i2, new Bundle());
        try {
            Bundle bundle = new Bundle();
            bundle.putInt(FlexibleUtils.KEY_LAUNCH_TASK_SCENARIO, i2);
            bundle.putInt("androidx.activity.LaunchFlexibleTaskId", i);
            bundle.putBoolean(KEY_LAUNCH_TASK_DRAG_FROM_CORNER, true);
            bundle.putInt(KEY_LAUNCH_TASK_DRAG_FROM_CORNER_POSITION, i3);
            bundle.putInt(KEY_LAUNCH_TASK_DRAG_FROM_CORNER_ICON_SIZE, i4);
            bundle.putFloat(KEY_LAUNCH_TASK_DRAG_FROM_CORNER_RADIUS, f);
            if (i2 == 1 && rect != null) {
                if (surfaceControl != null && surfaceControl2 != null && surfaceControl3 != null) {
                    bundle.putBoolean(KEY_LAUNCH_TASK_DRAG_FROM_CORNER_MASK_SHOW, z);
                    bundle.putParcelable(KEY_LAUNCH_TASK_DRAG_FROM_CORNER_DRAG_SURFACE, surfaceControl);
                    bundle.putParcelable(KEY_LAUNCH_TASK_DRAG_FROM_CORNER_ICON_SURFACE, surfaceControl2);
                    bundle.putParcelable(KEY_LAUNCH_TASK_DRAG_FROM_CORNER_WHOLE_BACK_SURFACE, surfaceControl3);
                }
                bundle.putParcelable("androidx.flexible.LaunchBounds", rect);
                bundle.putParcelable(KEY_FULLSCREEN_TASK_INDICATOR_TRANSACTION, this.mAnimationTransaction);
            }
            FlexibleWindowManager.getInstance().startDragFullscreenAnimation(bundle, this);
            this.mIsLaunchTaskBehind.set(false);
        } catch (Exception e) {
            Log.w(TAG, "onDragEnd startDragFullscreenAnimation error " + e);
            this.mIsDragEndAnimationInProgress.set(false);
        }
    }

    private void updateSupportFlexibleTaskAsyncIfNeeded() {
        if (AdaptiveSmoothShellAnimManager.getInstance().isTransitionsIdle()) {
            this.mIsSupportFlexibleTask = getSupportFlexibleTask();
            return;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        ShellExecutor executor = ShellBackgroundThread.getExecutor();
        FullscreenTaskIndicatorManager$$ExternalSyntheticLambda3 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda3 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda3();
        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda3.f$0 = this;
        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda3.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        executor.execute(fullscreenTaskIndicatorManager$$ExternalSyntheticLambda3);
    }

    public void cancelDrag(String str) {
        if (!isPanoramaWorkBranchEnable() || this.mIsExternalDisplay) {
            return;
        }
        Slog.d(TAG, "cancelDrag reason = " + str);
        resetGameMistouchPreventionState();
        this.mSpringDragManager.cancelDrag(str);
    }

    public final int getIndicatorId() {
        return R.id.fullscreen_indicator;
    }

    @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
    public boolean handleMotionEvent(View view, MotionEvent motionEvent) {
        if (isPanoramaWorkBranchEnable() && !this.mIsExternalDisplay) {
            if (!this.mIsSupportFlexibleTask) {
                if (this.mMotionEventItem.isMoveMotionEvent(motionEvent)) {
                    SplitToggleHelper.getInstance().showNotSupportFlexibleTaskToast(this.mContext.getString(R.string.full_tips_not_support_zoom));
                }
                return false;
            }
            if (this.mDecoration.isTransitionDragActive()) {
                Slog.d(TAG, "decor is dragging");
                return false;
            }
            if (shouldBlockGameMistouchPrevention(motionEvent)) {
                return false;
            }
            if (FlexibleUtils.isFullScreenSplitInnerAnimation(this.mTaskInfo)) {
                Slog.d(TAG, "decor is splitInnerAnimation");
                return false;
            }
            if (motionEvent.getActionMasked() != 0 && !this.mResultOfDownAction) {
                Slog.d(TAG, "check DownAction false");
                return false;
            }
            if (SystemClock.uptimeMillis() - this.mLastUpTime >= START_DRAG_OVER_TIMEOUT_MS) {
                this.mIsDragEndAnimationInProgress.set(false);
            }
            if (this.mIsDragEndAnimationInProgress.get()) {
                Slog.d(TAG, "animation in progress, ignore drag event");
                return false;
            }
            android.view.SurfaceControl leash = this.mDecoration.getLeash();
            if (leash != null && leash.isValid()) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                int actionMasked = motionEvent.getActionMasked();
                int i = 1;
                if (actionMasked == 0) {
                    if (checkInTransitionWithTimeout() && !this.mDecoration.isOpenTransitionCanBeCancel()) {
                        Slog.d(TAG, "indicator transition running, not drag");
                        this.mResultOfDownAction = false;
                        return false;
                    }
                    if (this.mResultOfDownAction) {
                        Slog.d(TAG, "down_action is true");
                        this.mResultOfDownAction = false;
                        return false;
                    }
                    this.mLastDownTime = SystemClock.uptimeMillis();
                    this.mIsWaitingLauncherShown = true;
                    Bundle bundle = new Bundle();
                    bundle.putInt("task_id", this.mTaskInfo.taskId);
                    FlexibleUtils.notifyFullscreenTaskIndicatorStatus(-1, bundle);
                    if (!launchTaskBehind()) {
                        return false;
                    }
                    this.mResultOfDownAction = true;
                    logD("start DownAction");
                    moveTaskToFront(this.mTaskInfo);
                    this.mSpringDragManager.beforeDrag();
                    return true;
                }
                int i2 = 2;
                if (actionMasked == 1) {
                    this.mLastUpTime = SystemClock.uptimeMillis();
                    try {
                        Slog.d(TAG, "handleMotionEvent up");
                        boolean zCheckInTransitionWithTimeout = checkInTransitionWithTimeout();
                        Handler handler = this.mHandler;
                        if (zCheckInTransitionWithTimeout) {
                            FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda0 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0(i2);
                            fullscreenTaskIndicatorManager$$ExternalSyntheticLambda0.f$0 = this;
                            VarHandle.storeStoreFence();
                            handler.post(fullscreenTaskIndicatorManager$$ExternalSyntheticLambda0);
                        } else {
                            FullscreenTaskIndicatorManager$$ExternalSyntheticLambda5 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda5 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda5(i);
                            fullscreenTaskIndicatorManager$$ExternalSyntheticLambda5.f$0 = this;
                            fullscreenTaskIndicatorManager$$ExternalSyntheticLambda5.f$1 = rawX;
                            fullscreenTaskIndicatorManager$$ExternalSyntheticLambda5.f$2 = rawY;
                            VarHandle.storeStoreFence();
                            handler.post(fullscreenTaskIndicatorManager$$ExternalSyntheticLambda5);
                        }
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (actionMasked != 2) {
                    int i3 = 3;
                    if (actionMasked == 3) {
                        this.mLastUpTime = SystemClock.uptimeMillis();
                        try {
                            Handler handler2 = this.mHandler;
                            FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda02 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0(i3);
                            fullscreenTaskIndicatorManager$$ExternalSyntheticLambda02.f$0 = this;
                            VarHandle.storeStoreFence();
                            handler2.post(fullscreenTaskIndicatorManager$$ExternalSyntheticLambda02);
                            return true;
                        } finally {
                            resetDragState();
                        }
                    }
                } else {
                    if (!this.mResultOfDownAction) {
                        logD("check DownAction false");
                        return false;
                    }
                    if (checkInTransitionWithTimeout()) {
                        Slog.d(TAG, "indicator transition running, not start drag");
                        return true;
                    }
                    InputManager inputManager = this.mInputManager;
                    if (inputManager != null) {
                        inputManager.pilferPointers(view.getViewRootImpl().getInputToken());
                    }
                    if (!this.mDirectionCheckPassed) {
                        logD("direction or distance check not passed");
                        return true;
                    }
                    if (SystemClock.uptimeMillis() - this.mLastDownTime < 100 && this.mIsWaitingLauncherShown) {
                        logD("drag delay");
                        return true;
                    }
                    if (isDragging()) {
                        logD("drag on drag");
                        Handler handler3 = this.mHandler;
                        FullscreenTaskIndicatorManager$$ExternalSyntheticLambda5 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda52 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda5(width);
                        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda52.f$0 = this;
                        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda52.f$1 = rawX;
                        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda52.f$2 = rawY;
                        VarHandle.storeStoreFence();
                        handler3.post(fullscreenTaskIndicatorManager$$ExternalSyntheticLambda52);
                    } else {
                        logD("drag begin, is launcher waiting shown:" + this.mIsWaitingLauncherShown);
                        resetGameMistouchPreventionState();
                        FullScreenCornerGuideTipManager.getsInstance().postHideTips("drag_begin");
                        width = rawX > ((float) this.mContext.getDisplay().getWidth()) / 2.0f ? this.mContext.getDisplay().getWidth() : 0;
                        Handler handler4 = this.mHandler;
                        FullscreenTaskIndicatorManager$$ExternalSyntheticLambda4 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda4 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda4();
                        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda4.f$0 = this;
                        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda4.f$1 = width;
                        VarHandle.storeStoreFence();
                        handler4.post(fullscreenTaskIndicatorManager$$ExternalSyntheticLambda4);
                    }
                }
                return true;
            }
            Slog.d(TAG, "taskSurface not Valid");
        }
        return false;
    }

    public boolean isDragging() {
        if (!isPanoramaWorkBranchEnable() || this.mIsExternalDisplay) {
            return false;
        }
        return this.mSpringDragManager.isDragging();
    }

    public boolean isSupportFlexibleTask() {
        return this.mIsSupportFlexibleTask;
    }

    public void notifyLauncherShown() {
        this.mIsWaitingLauncherShown = false;
    }

    public void onAnimationFinished() {
        logD("onAnimationFinished");
        Handler handler = this.mHandler;
        SpringDragManager springDragManager = this.mSpringDragManager;
        Objects.requireNonNull(springDragManager);
        FullscreenTaskIndicatorManager$$ExternalSyntheticLambda2 fullscreenTaskIndicatorManager$$ExternalSyntheticLambda2 = new FullscreenTaskIndicatorManager$$ExternalSyntheticLambda2(0);
        fullscreenTaskIndicatorManager$$ExternalSyntheticLambda2.f$0 = springDragManager;
        VarHandle.storeStoreFence();
        handler.post(fullscreenTaskIndicatorManager$$ExternalSyntheticLambda2);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!isPanoramaWorkBranchEnable() || this.mIsExternalDisplay) {
            return false;
        }
        if (motionEvent.isStylusPointer() && FlexibleSettingsObserver.getInstance().getIpePalmSwitchEnable()) {
            Slog.d(TAG, "onTouch stylus pointer, return false event.getAction()=" + motionEvent.getAction());
            return false;
        }
        if (motionEvent.getActionMasked() == 0 && FlexibleSettingsObserver.getInstance().getGamePreventTouchEnable()) {
            Slog.d(TAG, "onTouch in game prevent touch, return false event.getAction()=" + motionEvent.getAction());
            return false;
        }
        if (this.mIsSupportFlexibleTask) {
            this.mIndicatorView.handleTouchEvent(motionEvent);
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (motionEvent.getAction() == 0) {
            this.mDownX = rawX;
            this.mDownY = rawY;
            this.mDirectionCheckPassed = false;
            this.mDirectionCheckFailed = false;
        } else if (!this.mDirectionCheckPassed && !this.mDirectionCheckFailed && checkDirectionAndDistance(rawX, rawY)) {
            this.mDirectionCheckPassed = true;
        }
        return this.mDragDetector.onMotionEvent(view, motionEvent);
    }

    public void setDragEndAnimationInProgress(boolean z) {
        this.mIsDragEndAnimationInProgress.set(z);
    }

    public void updateTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (isPanoramaWorkBranchEnable()) {
            this.mTaskInfo = runningTaskInfo;
            updateSupportFlexibleTaskAsyncIfNeeded();
            this.mIsCompatMode = com.oplus.compatui.ReflectionHelper.RunningTaskInfo_inOplusCompatMode(this.mTaskInfo);
            this.mIsExternalDisplay = this.mTaskInfo.displayId != 0 && FlexibleUtils.isExternalDisplay(this.mTaskInfo.displayId, this.mContext);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class MotionEventItem {
        private static final int MIN_VALID_DISTANCE = 30;
        private boolean mEventValid;
        private float mMoveStartX;
        private float mMoveStartY;

        private MotionEventItem() {
            this.mMoveStartX = 0.0f;
            this.mMoveStartY = 0.0f;
            this.mEventValid = false;
        }

        private void reset() {
            this.mMoveStartX = 0.0f;
            this.mMoveStartY = 0.0f;
            this.mEventValid = false;
        }

        public boolean isMoveMotionEvent(MotionEvent motionEvent) {
            if (motionEvent != null) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    reset();
                    this.mMoveStartX = motionEvent.getRawX();
                    this.mMoveStartY = motionEvent.getRawY();
                    this.mEventValid = true;
                    return false;
                }
                if (actionMasked == 1) {
                    if (this.mEventValid) {
                        float rawX = motionEvent.getRawX() - this.mMoveStartX;
                        float rawY = motionEvent.getRawY() - this.mMoveStartY;
                        float fSqrt = (float) Math.sqrt((rawY * rawY) + (rawX * rawX));
                        z = fSqrt >= 30.0f;
                        FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = FullscreenTaskIndicatorManager.this;
                        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("isMoveMotionEvent result:", z, ",distance:", fSqrt, ",x{");
                        sbM.append(this.mMoveStartX);
                        sbM.append("->");
                        sbM.append(motionEvent.getRawX());
                        sbM.append(",dx:");
                        sbM.append(rawX);
                        sbM.append("},y{");
                        sbM.append(this.mMoveStartY);
                        sbM.append("->");
                        sbM.append(motionEvent.getRawX());
                        sbM.append(",dy:");
                        sbM.append(rawY);
                        sbM.append("}");
                        fullscreenTaskIndicatorManager.logD(sbM.toString());
                    }
                    reset();
                    return z;
                }
                if (actionMasked == 3) {
                    reset();
                    return false;
                }
            }
            return false;
        }

        public /* synthetic */ MotionEventItem(FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager, int i) {
            this();
        }
    }
}
