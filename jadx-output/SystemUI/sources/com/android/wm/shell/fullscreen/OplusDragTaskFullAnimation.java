package com.android.wm.shell.fullscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Picture;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import android.view.animation.BaseInterpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.animation.COUISpringInterpolator;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
public class OplusDragTaskFullAnimation implements FlexibleWindowManager.IFullscreenDragAnimationCallback {
    private static final String ANIMATION_THREAD = "full_drag";
    private static final float CORNER_RADIUS_WEIGHT = 1.7f;
    private static final String DARK_PANLE_COLOR = "#FF191919";
    private static final int DIM_ANIMATION_DURATION = 400;
    private static final int DIM_ANIMATION_POST_DELAY = 100;
    private static final float DRAG_CORNER_RADIUS = 16.0f;
    private static final int DRAG_FULL_DURATION = 600;
    public static final int DRAG_FULL_SCREEN_TASK = 5;
    protected static final int DRAG_MASK_SWITCH_DURATION = 800;
    public static final int DRAG_OVER = 11;
    protected static final int DRAG_OVER_DURATION = 800;
    private static final float DRAG_TASK_SCALE = 0.95f;
    protected static final int DRAG_TASK_TO_MASK_DURATION = 600;
    private static final float ENTER_FULL_SCREEN_HEIGHT = 0.15f;
    private static final float ENTER_SPLIT_SCREEN_WIDTH = 0.35f;
    private static final String FEATURE_LMVIBRATOR_SUPPORT = "oplus.software.vibrator_lmvibrator";
    private static final float FLEXIBLE_DEFAULT_WEIGHT = 1.7f;
    private static final int FLEXIBLE_TASK = 8;
    private static final int FULL_SCREEN_DIM = 9;
    private static final float FULL_SCREEN_HEIGHT_RATIO = 0.08f;
    private static final int FULL_TOP = 0;
    private static final float ICON_SURFACE_ALPHA = 0.3f;
    private static final int LEFT_SPLIT_SCREEN = 6;
    private static final String NORMAL_PANLE_COLOR = "#FFF0F8F5";
    public static final int NO_ANIMATION = 0;
    private static final int ONE = 1;
    private static final float ONE_FOURTH = 0.25f;
    public static final int PREPARE_ANIMATION = 2;
    public static final int PREPARE_OK = 4;
    private static final int RIGHT_SPLIT_SCREEN = 7;
    private static final int SHADOW_RADIUS = 40;
    private static final int SPLIT_BOTTOM = 4;
    private static final int SPLIT_LEFT = 1;
    private static final int SPLIT_RIGHT = 2;
    private static final int SPLIT_TOP = 3;
    protected static final int STEP_DIFF = 1;
    private static final String TAG = "OplusFullAnimationState";
    private static final int THREE = 3;
    private static final int TIMEOUT_RESET = 2500;
    private static final int TO_FLEXIBLE_SCALE_DURATION = 600;
    private static final int TWO = 2;
    private static final long[] VIBRATOR_ONCE = {0, 50};
    public static final int WAIT_NO_ANIMATION = 12;
    public static final int WAIT_SCHEDULE = 1;
    private static final int WHOLE_BACK_BLURRADIUS = 240;
    private Handler mAnimationHandler;
    private HandlerThread mAnimationThread;
    private int mBackColor;
    private Context mContext;
    private float mCornerRadius;
    private float mCurrentBlurSurfaceAlpha;
    private float mCurrentScale;
    private Animator mCurrentTransferAnimation;
    private int mDisplayHeight;
    private int mDisplayWidth;
    protected SurfaceControl mDragContainerSurface;
    private SurfaceControl mDragMaskSurface;
    private DragCropAnimation mDragOverAnimation;
    private OplusDragTaskAnimationController mDragTaskController;
    private int mFlexibleCornerRadius;
    private float mFlexibleTargetScale;
    private DragCropAnimation mFlexibleTaskAnimation;
    private DragCropAnimation mFullDimAnimation;
    private SurfaceControl mFullTask;
    private SurfaceControl mFullTaskLeash;
    private int mHalfStatusHeight;
    private IconAndTextSurface mIconAndTextSurface;
    private int mIconSize;
    private SurfaceControl mIconTextContainer;
    private volatile boolean mInitSuccess;
    private int mLaunchScenario;
    private LinearmotorVibrator mLinearmotorVibrator;
    private boolean mLongPress;
    private int mMinimizedCornerRadius;
    private Animator mNextTransferAnimation;
    private boolean mPortraitMode;
    private DragCropAnimation mSplitScreenAnimation;
    private SurfaceControl mTaskBlurSurface;
    private DragCropAnimation mTaskDragAnimation;
    private ActivityManager.RunningTaskInfo mTaskInfo;
    private ShellTaskOrganizer mTaskOrganizer;
    private SurfaceControl mTaskSnapShotSurface;
    private Vibrator mVibrator;
    private SurfaceControl mWholeBackSurface;
    private boolean mIsFullTaskDrag = true;
    private Rect mFlexibleTaskRect = new Rect();
    private Rect mLeftSplitScreenRect = new Rect();
    private Rect mRigthSplitScreenRect = new Rect();
    private Rect mFullScreenRect = new Rect();
    private Rect mFlexibleTargetCrop = new Rect();
    private Rect mMinimizedRect = new Rect();
    private Point mCurrentPosition = new Point();
    private Object mLock = new Object();
    private Object mInitLock = new Object();
    private int mState = 0;
    private int mBeforeState = 0;
    private boolean mAlreadyUp = false;
    private Point mTmpMovePoint = new Point();
    private boolean mCancelCurrentAnimation = false;
    private Rect mCurrentWindowCrop = new Rect();
    private PointF mDragPosition = new PointF();
    private float mCurrentTaskDimAlpha = 0.0f;
    private float mCurrentIconAlpha = 0.0f;
    private float mFlexibleCropScale = 1.0f;
    private COUISpringInterpolator mMaskSwitchInterpolator = new COUISpringInterpolator(Math.pow(10.471975511965978d, 2.0d), 1.0d, 0.0d, 1.0f, 15000.0f);
    private COUISpringInterpolator mFullDimInterpolator = new COUISpringInterpolator(Math.pow(10.471975511965978d, 2.0d), 0.75d, 0.0d, 1.0f, 15000.0f);
    private COUISpringInterpolator mFullScaleInterpolator = new COUISpringInterpolator(Math.pow(10.471975511965978d, 2.0d), 1.0d, 0.0d, 1.0f, 15000.0f);
    private COUISpringInterpolator mSpringEnlargeInterpolator = new COUISpringInterpolator(Math.pow(10.471975511965978d, 2.0d), 0.75d, 0.0d, 1.0f, 15000.0f);
    private COUISpringInterpolator mToSplitMiniInterpolator = new COUISpringInterpolator(Math.pow(8.975979010256552d, 2.0d), 0.8d, 0.0d, 1.0f, 15000.0f);
    private COUISpringInterpolator mToFlexibleInterpolator = new COUISpringInterpolator(Math.pow(10.471975511965978d, 2.0d), 0.8d, 0.0d, 1.0f, 15000.0f);
    private COUISpringInterpolator mFlexibleMaskInterpolator = new COUISpringInterpolator(Math.pow(7.853981633974483d, 2.0d), 1.0d, 0.0d, 1.0f, 15000.0f);
    private ExecutorService mExecutor = Executors.newFixedThreadPool(1);
    private Runnable mResetAllTimeout = new Runnable() { // from class: com.android.wm.shell.fullscreen.OplusDragTaskFullAnimation.2
        @Override // java.lang.Runnable
        public void run() {
            OplusDragTaskFullAnimation.this.startFlexibleWindowDragOver(5, false);
            OplusDragTaskFullAnimation oplusDragTaskFullAnimation = OplusDragTaskFullAnimation.this;
            oplusDragTaskFullAnimation.resetAll(oplusDragTaskFullAnimation.mAnimationTransaction, false);
        }
    };
    private SplitScreenController mSplitScreenController = SplitToggleHelper.getInstance().mDivider;
    private SurfaceSession mSurfaceSession = new SurfaceSession();
    private SurfaceControl.Transaction mAnimationTransaction = new SurfaceControl.Transaction();
    private boolean mIsTabletDevice = FlexibleUtils.isTabletDevice();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DragCropAnimation {
        public static final float MASK_FLEXIBLE_SCALE = 0.5f;
        public static final float MASK_SCALE = 0.8f;
        public static final float SPLIT_CROP_RATIO = 0.5f;
        public SurfaceControl mBlurSurface;
        private Context mContext;
        public SurfaceControl mDragSurface;
        public SurfaceControl mFullBackSurface;
        public SurfaceControl mIconSurface;
        private int mMode;
        public float mTargetBlurSurfaceAlpha;
        public float mTargetDimAlpha;
        public float mTargetScale;
        public SurfaceControl mTaskDimSurface;
        public float mTmpBlurSurfaceAlpha;
        public float mTmpScale;
        public Rect mTargetWindowCrop = new Rect();
        public Rect mTmpWindowCrop = new Rect();
        public Point mTargetPoint = new Point(0, 0);
        public Point mTmpPoint = new Point(0, 0);
        public float mTmpCorner = 0.0f;
        public float mTargetCorner = 0.0f;
        public int mTmpWholeBlur = 0;
        public int mTargetWholeBlur = 0;
        public float mTmpDimAlpha = 1.0f;
        public float mTmpIconAlpha = 1.0f;
        public float mTargetIconAlpha = 1.0f;
        private Rect mChangeCrop = new Rect();

        public DragCropAnimation(Context context, int i) {
            this.mTargetDimAlpha = 1.0f;
            this.mContext = context;
            this.mMode = i;
            switch (i) {
                case 5:
                    this.mTargetWindowCrop.set(0, 0, OplusDragTaskFullAnimation.this.mDisplayWidth, OplusDragTaskFullAnimation.this.mDisplayHeight);
                    this.mTargetScale = 0.95f;
                    break;
                case 6:
                case 7:
                    if (OplusDragTaskFullAnimation.this.mIsTabletDevice && OplusDragTaskFullAnimation.this.mPortraitMode) {
                        this.mTargetWindowCrop.set(0, (int) (OplusDragTaskFullAnimation.this.mDisplayHeight * 0.25f), OplusDragTaskFullAnimation.this.mDisplayWidth, (int) (OplusDragTaskFullAnimation.this.mDisplayHeight * 0.75f));
                    } else {
                        this.mTargetWindowCrop.set((int) (OplusDragTaskFullAnimation.this.mDisplayWidth * 0.25f), 0, (int) (OplusDragTaskFullAnimation.this.mDisplayWidth * 0.75f), OplusDragTaskFullAnimation.this.mDisplayHeight);
                    }
                    this.mTargetScale = 0.8f;
                    this.mTargetDimAlpha = 0.3f;
                    break;
                case 8:
                    int i2 = (int) ((OplusDragTaskFullAnimation.this.mDisplayWidth - r8) / 2.0f);
                    int i3 = (int) ((OplusDragTaskFullAnimation.this.mDisplayHeight - r9) / 2.0f);
                    this.mTargetWindowCrop.set(i2, i3, Math.round(OplusDragTaskFullAnimation.this.mFlexibleCropScale * OplusDragTaskFullAnimation.this.mFlexibleTargetCrop.width()) + i2, Math.round(OplusDragTaskFullAnimation.this.mFlexibleCropScale * OplusDragTaskFullAnimation.this.mFlexibleTargetCrop.height()) + i3);
                    float f = 0.5f;
                    if (OplusDragTaskFullAnimation.this.mFlexibleCropScale > 0.0f && OplusDragTaskFullAnimation.this.mFlexibleCropScale < 1.0f) {
                        f = 0.5f / OplusDragTaskFullAnimation.this.mFlexibleCropScale;
                    }
                    this.mTargetScale = Math.min(1.0f, f);
                    this.mTargetDimAlpha = 0.3f;
                    break;
                case 9:
                    this.mTargetWindowCrop.set(0, 0, OplusDragTaskFullAnimation.this.mDisplayWidth, OplusDragTaskFullAnimation.this.mDisplayHeight);
                    this.mTargetScale = 0.8f;
                    this.mTargetDimAlpha = 0.3f;
                    break;
            }
        }

        public void adjustCurrentProperty() {
            this.mTmpIconAlpha = OplusDragTaskFullAnimation.this.mCurrentIconAlpha;
            this.mTmpWindowCrop.set(OplusDragTaskFullAnimation.this.mCurrentWindowCrop);
            this.mTmpScale = OplusDragTaskFullAnimation.this.mCurrentScale;
            this.mTmpDimAlpha = OplusDragTaskFullAnimation.this.mCurrentTaskDimAlpha;
            this.mTmpBlurSurfaceAlpha = OplusDragTaskFullAnimation.this.mCurrentBlurSurfaceAlpha;
            this.mTmpPoint.set((int) ((OplusDragTaskFullAnimation.this.mCurrentPosition.x - ((OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.width()) * 0.5f)) - (OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.left)), (int) ((OplusDragTaskFullAnimation.this.mCurrentPosition.y - (OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.top)) - (OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mHalfStatusHeight)));
        }

        public void adjustTargetProperty(int i) {
            int i2 = this.mMode;
            if (i2 > 5 && i2 < 11) {
                this.mTargetDimAlpha = 0.3f;
                this.mTaskDimSurface = OplusDragTaskFullAnimation.this.mDragMaskSurface;
                this.mTargetIconAlpha = 1.0f;
                this.mTargetBlurSurfaceAlpha = 1.0f;
            }
            int i3 = this.mMode;
            if (i3 < 6 || i3 > 9) {
                return;
            }
            this.mTargetPoint.set((int) ((OplusDragTaskFullAnimation.this.mCurrentPosition.x - ((OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.width()) * 0.5f)) - (OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.left)), (int) (OplusDragTaskFullAnimation.this.mCurrentPosition.y - (OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.top)));
        }

        public float calculateProgress() {
            float fAbs = Math.abs(((this.mTargetWindowCrop.height() - this.mTmpWindowCrop.height()) * 1.0f) / this.mTargetWindowCrop.height());
            float fAbs2 = Math.abs(((this.mTargetWindowCrop.width() - this.mTmpWindowCrop.width()) * 1.0f) / this.mTargetWindowCrop.width());
            if (fAbs <= fAbs2) {
                fAbs = fAbs2;
            }
            float f = this.mTargetScale;
            float fAbs3 = Math.abs((f - this.mTmpScale) / f);
            return fAbs > fAbs3 ? fAbs : fAbs3;
        }

        public void changePointAndScaleProperty(float f, SurfaceControl.Transaction transaction) {
            if (this.mDragSurface != null && !this.mTargetWindowCrop.equals(this.mTmpWindowCrop)) {
                this.mChangeCrop.set((int) OplusFlexibleWindowAnimationUtils.calculationStep(f, this.mTargetWindowCrop.left, this.mTmpWindowCrop.left), (int) OplusFlexibleWindowAnimationUtils.calculationStep(f, this.mTargetWindowCrop.top, this.mTmpWindowCrop.top), (int) OplusFlexibleWindowAnimationUtils.calculationStep(f, this.mTargetWindowCrop.right, this.mTmpWindowCrop.right), (int) OplusFlexibleWindowAnimationUtils.calculationStep(f, this.mTargetWindowCrop.bottom, this.mTmpWindowCrop.bottom));
                transaction.setCrop(this.mDragSurface, this.mChangeCrop);
                OplusDragTaskFullAnimation.this.mCurrentWindowCrop.set(this.mChangeCrop);
            }
            if (this.mDragSurface != null) {
                float f2 = this.mTargetScale;
                float f3 = this.mTmpScale;
                if (f2 != f3) {
                    float fCalculationStep = OplusFlexibleWindowAnimationUtils.calculationStep(f, f2, f3);
                    transaction.setScale(this.mDragSurface, fCalculationStep, fCalculationStep);
                    ReflectionHelper.setCornerRadiusExt(transaction, this.mDragSurface, OplusDragTaskFullAnimation.this.mCornerRadius / fCalculationStep, 1.7f);
                    OplusDragTaskFullAnimation.this.mCurrentScale = fCalculationStep;
                }
            }
            if (this.mDragSurface == null || this.mTargetPoint.equals(this.mTmpPoint)) {
                return;
            }
            float fCalculationStep2 = OplusFlexibleWindowAnimationUtils.calculationStep(f, this.mTargetPoint.x, this.mTmpPoint.x);
            float fCalculationStep3 = OplusFlexibleWindowAnimationUtils.calculationStep(f, this.mTargetPoint.y, this.mTmpPoint.y);
            transaction.setPosition(this.mDragSurface, fCalculationStep2, fCalculationStep3);
            OplusDragTaskFullAnimation.this.mDragPosition.set(fCalculationStep2, fCalculationStep3);
        }

        public void changeProperty(float f, SurfaceControl.Transaction transaction) {
            int i;
            int i2;
            if (OplusDragTaskFullAnimation.this.getState() != 11 || (OplusDragTaskFullAnimation.this.mBeforeState != 6 && OplusDragTaskFullAnimation.this.mBeforeState != 7 && OplusDragTaskFullAnimation.this.mBeforeState != 8)) {
                changePointAndScaleProperty(f, transaction);
            }
            if (this.mDragSurface != null) {
                float f2 = this.mTmpCorner;
                float f3 = this.mTargetCorner;
                if (f2 != f3) {
                    ReflectionHelper.setCornerRadiusExt(transaction, this.mDragSurface, OplusFlexibleWindowAnimationUtils.calculationStep(f, f3, f2) / OplusDragTaskFullAnimation.this.mCurrentScale, 1.7f);
                }
            }
            if (this.mFullBackSurface != null && (i = this.mTmpWholeBlur) != (i2 = this.mTargetWholeBlur)) {
                transaction.setBackgroundBlurRadius(this.mFullBackSurface, Math.max((int) OplusFlexibleWindowAnimationUtils.calculationStep(f, i2, i), 0));
            }
            if (this.mBlurSurface != null) {
                float f4 = this.mTmpBlurSurfaceAlpha;
                float f5 = this.mTargetBlurSurfaceAlpha;
                if (f4 != f5) {
                    float fCalculationStep = OplusFlexibleWindowAnimationUtils.calculationStep(f, f5, f4);
                    transaction.setAlpha(this.mBlurSurface, fCalculationStep);
                    OplusDragTaskFullAnimation.this.mCurrentBlurSurfaceAlpha = fCalculationStep;
                }
            }
            if (this.mTaskDimSurface != null) {
                float f6 = this.mTmpDimAlpha;
                float f7 = this.mTargetDimAlpha;
                if (f6 != f7) {
                    float fCalculationStep2 = OplusFlexibleWindowAnimationUtils.calculationStep(f, f7, f6);
                    transaction.setAlpha(this.mTaskDimSurface, fCalculationStep2);
                    OplusDragTaskFullAnimation.this.mCurrentTaskDimAlpha = fCalculationStep2;
                }
            }
            if (this.mIconSurface != null) {
                float f8 = this.mTmpIconAlpha;
                float f9 = this.mTargetIconAlpha;
                if (f8 != f9) {
                    float fCalculationStep3 = OplusFlexibleWindowAnimationUtils.calculationStep(f, f9, f8);
                    OplusDragTaskFullAnimation.this.mCurrentIconAlpha = fCalculationStep3;
                    transaction.setAlpha(this.mIconSurface, fCalculationStep3);
                }
            }
        }

        public void initializeAnimationSource(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, SurfaceControl surfaceControl4) {
            this.mDragSurface = surfaceControl;
            this.mFullBackSurface = surfaceControl2;
            this.mTaskDimSurface = surfaceControl3;
            this.mIconSurface = surfaceControl4;
        }

        public void resetAll() {
            this.mDragSurface = null;
            this.mFullBackSurface = null;
            this.mTaskDimSurface = null;
        }

        public String toString() {
            return "DragCropAnimation{mode=" + this.mMode + " targetCrop:" + this.mTargetWindowCrop + " tmpCrop:" + this.mTmpWindowCrop + " tmpScale:" + this.mTmpScale + " targetScale:" + this.mTargetScale + " mTmpPoint:" + this.mTmpPoint + " mTargetPoint:" + this.mTargetPoint + " mTmpCorner:" + this.mTmpCorner + " mTargetCorner:" + this.mTargetCorner + " mTmpWholeBlur:" + this.mTmpWholeBlur + " mTargetWholeBlur:" + this.mTargetWholeBlur + " mTmpDimAlpha:" + this.mTmpDimAlpha + " mTargetDimAlpha:" + this.mTargetDimAlpha + " mTmpIconAlpha:" + this.mTmpIconAlpha + " mTargetIconAlpha:" + this.mTargetIconAlpha + " mTaskDimSurface:" + this.mTaskDimSurface + " mFullBackSurface:" + this.mFullBackSurface + "}";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class IconAndTextSurface {
        private static final int TEXT_BOTTOM_PADDING = 16;
        private static final int TEXT_LINE_SPACE = 20;
        public static final int TEXT_MARGIN = 20;
        private static final int TEXT_MARGIN_LEFT = 12;
        public SurfaceControl mIconSurface;
        public SurfaceControl mTextFlexibleSurface;
        public SurfaceControl mTextFullSurface;
        public SurfaceControl mTextSplitScreenSurface;
        public int[] mFlexibleTextBound = new int[2];
        public int[] mFullTextBound = new int[2];
        public int[] mSplitScreenTextBound = new int[2];

        public IconAndTextSurface(String str, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
            this.mIconSurface = OplusFlexibleWindowAnimationUtils.buildBufferSurface(surfaceControl, OplusDragTaskFullAnimation.this.mIconSize, OplusDragTaskFullAnimation.this.mIconSize, OplusDragTaskFullAnimation.this.mSurfaceSession, "icon_surface", "buildIconSurface");
            OplusFlexibleWindowAnimationUtils.drawSurface(0, str, null, null, null, OplusDragTaskFullAnimation.this.mIconSize, OplusDragTaskFullAnimation.this.mIconSize, transaction, this.mIconSurface, OplusDragTaskFullAnimation.this.mContext, 0, null);
            this.mTextFullSurface = createTextSurfaceControl("text_full", transaction, surfaceControl, OplusDragTaskFullAnimation.this.mContext.getResources().getString(R.string.flexible_task_menu_full), this.mFullTextBound, (int) (OplusDragTaskFullAnimation.this.mDisplayWidth * 0.8f));
            this.mTextSplitScreenSurface = createTextSurfaceControl("text_split", transaction, surfaceControl, !OplusDragTaskFullAnimation.this.mDragTaskController.isPocketStudioMultiWindowSupported() ? OplusDragTaskFullAnimation.this.mContext.getResources().getString(R.string.zoom_tips_not_support_split) : OplusDragTaskFullAnimation.this.mContext.getResources().getString(R.string.caption_menu_text_split), this.mSplitScreenTextBound, (int) (((OplusDragTaskFullAnimation.this.mDisplayWidth * 0.5f) * 0.8f) - ((OplusDragTaskFullAnimation.this.mContext.getResources().getDisplayMetrics().density * 12.0f) * 2.0f)));
            this.mTextFlexibleSurface = createTextSurfaceControl("text_flexible", transaction, surfaceControl, !OplusDragTaskFullAnimation.this.mDragTaskController.allowEnterZoomMode() ? OplusDragTaskFullAnimation.this.mContext.getResources().getString(R.string.full_tips_not_support_zoom) : OplusDragTaskFullAnimation.this.mContext.getResources().getString(R.string.caption_menu_text_zoom), this.mFlexibleTextBound, (int) ((OplusDragTaskFullAnimation.this.mFlexibleTargetCrop.width() * 0.5f) - ((OplusDragTaskFullAnimation.this.mContext.getResources().getDisplayMetrics().density * 12.0f) * 2.0f)));
            float f = (((OplusDragTaskFullAnimation.this.mDisplayHeight - OplusDragTaskFullAnimation.this.mIconSize) - 20) - this.mFullTextBound[1]) / 2.0f;
            transaction.setLayer(this.mIconSurface, 4).setAlpha(this.mIconSurface, 0.0f).setPosition(this.mIconSurface, (OplusDragTaskFullAnimation.this.mDisplayWidth - OplusDragTaskFullAnimation.this.mIconSize) / 2, f);
            transaction.setLayer(this.mTextFullSurface, 5).setAlpha(this.mTextFullSurface, 0.0f).show(this.mTextFullSurface);
            transaction.setLayer(this.mTextSplitScreenSurface, 6).setAlpha(this.mTextSplitScreenSurface, 0.0f).show(this.mTextSplitScreenSurface);
            transaction.setLayer(this.mTextFlexibleSurface, 7).setAlpha(this.mTextFlexibleSurface, 0.0f).show(this.mTextFlexibleSurface);
            transaction.setPosition(this.mTextFullSurface, OplusDragTaskFullAnimation.this.mDisplayWidth / 2, OplusDragTaskFullAnimation.this.mIconSize + f + 20.0f).setPosition(this.mTextSplitScreenSurface, OplusDragTaskFullAnimation.this.mDisplayWidth / 2, OplusDragTaskFullAnimation.this.mIconSize + f + 20.0f).setPosition(this.mTextFlexibleSurface, OplusDragTaskFullAnimation.this.mDisplayWidth / 2, f + OplusDragTaskFullAnimation.this.mIconSize + 20.0f);
        }

        private SurfaceControl createTextSurfaceControl(String str, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, String str2, int[] iArr, int i) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(OplusDragTaskFullAnimation.this.mContext.getResources().getDisplayMetrics().density * OplusDragTaskFullAnimation.DRAG_CORNER_RADIUS);
            textPaint.setColor(OplusDragTaskFullAnimation.getTextColor(OplusDragTaskFullAnimation.this.mContext.getResources().getConfiguration().uiMode));
            textPaint.setAntiAlias(true);
            textPaint.setSubpixelText(true);
            textPaint.setFilterBitmap(true);
            textPaint.setLinearText(true);
            textPaint.setHinting(1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            float f = OplusDragTaskFullAnimation.this.mContext.getResources().getDisplayMetrics().density;
            int iCeil = (int) Math.ceil(textPaint.measureText(str2) + f);
            if (iCeil <= i) {
                i = iCeil;
            }
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str2, 0, str2.length(), textPaint, i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(20.0f, 1.0f).setEllipsize(TextUtils.TruncateAt.END).setMaxLines(str.equals("text_flexible") ? (int) Math.floor(((((OplusDragTaskFullAnimation.this.mFlexibleTaskRect.height() / 4.0f) - ((OplusDragTaskFullAnimation.this.mIconSize + 20) / 2.0f)) - OplusDragTaskFullAnimation.DRAG_CORNER_RADIUS) - (f * 12.0f)) / ((textPaint.getFontMetrics().descent - textPaint.getFontMetrics().ascent) + 20.0f)) : 6).setIncludePad(false).build();
            int height = staticLayoutBuild.getHeight() + 32;
            iArr[0] = i;
            iArr[1] = height;
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName(str).setParent(surfaceControl).setBufferSize(i, height).build();
            Picture picture = new Picture();
            Canvas canvasBeginRecording = picture.beginRecording(i, height);
            canvasBeginRecording.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            canvasBeginRecording.translate(0.0f, OplusDragTaskFullAnimation.DRAG_CORNER_RADIUS);
            staticLayoutBuild.draw(canvasBeginRecording);
            picture.endRecording();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
            if (bitmapCreateBitmap != null) {
                transaction.setBuffer(surfaceControlBuild, bitmapCreateBitmap.getHardwareBuffer()).setDataSpace(surfaceControlBuild, 142671872);
                StringBuilder sb = new StringBuilder("drawSurface:");
                sb.append(surfaceControlBuild);
                sb.append(" over, width=");
                sb.append(i);
                sb.append(", height=");
                Fragment$5$$ExternalSyntheticOutline0.m(height, OplusDragTaskFullAnimation.TAG, sb);
            }
            return surfaceControlBuild;
        }

        public void changeTextAlphaProp(int i, int i2, float f, SurfaceControl.Transaction transaction) {
            if (i == 5) {
                return;
            }
            SurfaceControl surfaceByState = getSurfaceByState(i);
            SurfaceControl surfaceByState2 = getSurfaceByState(i2);
            if (i == 11) {
                SurfaceControl surfaceByState3 = getSurfaceByState(i2);
                if (surfaceByState3 != null) {
                    transaction.setAlpha(surfaceByState3, 1.0f);
                    return;
                }
                return;
            }
            if (surfaceByState != null) {
                transaction.setAlpha(surfaceByState, f);
            }
            if (surfaceByState2 != null) {
                transaction.setAlpha(surfaceByState2, 1.0f - f);
            }
        }

        public SurfaceControl getSurfaceByState(int i) {
            switch (i) {
                case 6:
                case 7:
                    return this.mTextSplitScreenSurface;
                case 8:
                    return this.mTextFlexibleSurface;
                case 9:
                    return this.mTextFullSurface;
                default:
                    return null;
            }
        }

        public void resetAll(SurfaceControl.Transaction transaction) {
            SurfaceControl surfaceControl = this.mIconSurface;
            if (surfaceControl != null && surfaceControl.isValid()) {
                transaction.remove(this.mIconSurface);
            }
            SurfaceControl surfaceControl2 = this.mTextFlexibleSurface;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                transaction.remove(this.mTextFlexibleSurface);
            }
            SurfaceControl surfaceControl3 = this.mTextFullSurface;
            if (surfaceControl3 != null && surfaceControl3.isValid()) {
                transaction.remove(this.mTextFullSurface);
            }
            SurfaceControl surfaceControl4 = this.mTextSplitScreenSurface;
            if (surfaceControl4 == null || !surfaceControl4.isValid()) {
                return;
            }
            transaction.remove(this.mTextSplitScreenSurface);
        }

        public void setIconAndTextPosition(float f, SurfaceControl.Transaction transaction, Point point) {
            int i = point.x - (OplusDragTaskFullAnimation.this.mIconSize / 2);
            int iM = (int) ChangeSize$$ExternalSyntheticOutline0.m(OplusDragTaskFullAnimation.this.mCurrentWindowCrop.height() * f, OplusDragTaskFullAnimation.this.mIconSize + this.mFullTextBound[1] + 20, 2.0f, point.y);
            transaction.setPosition(this.mIconSurface, i, iM);
            int i2 = point.x;
            float f2 = OplusDragTaskFullAnimation.this.mIconSize + iM + 20;
            transaction.setPosition(this.mTextFlexibleSurface, i2 - (this.mFlexibleTextBound[0] / 2), f2).setPosition(this.mTextFullSurface, i2 - (this.mFullTextBound[0] / 2), f2).setPosition(this.mTextSplitScreenSurface, i2 - (this.mSplitScreenTextBound[0] / 2), f2);
        }

        public void showTextSurface(int i, int i2, SurfaceControl.Transaction transaction) {
            if (i == 5) {
                return;
            }
            SurfaceControl surfaceByState = getSurfaceByState(i);
            SurfaceControl surfaceByState2 = getSurfaceByState(i2);
            if (surfaceByState != null) {
                transaction.setAlpha(surfaceByState, 1.0f);
            }
            if (surfaceByState2 != null) {
                transaction.setAlpha(surfaceByState2, 0.0f);
            }
        }
    }

    public OplusDragTaskFullAnimation(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, OplusDragTaskAnimationController oplusDragTaskAnimationController, ShellTaskOrganizer shellTaskOrganizer) {
        this.mContext = context;
        this.mTaskInfo = runningTaskInfo;
        this.mFullTask = surfaceControl;
        this.mDragTaskController = oplusDragTaskAnimationController;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mLinearmotorVibrator = (LinearmotorVibrator) this.mContext.getSystemService("linearmotor");
        this.mVibrator = (Vibrator) this.mContext.getSystemService(Vibrator.class);
        this.mDisplayWidth = this.mContext.getResources().getConfiguration().windowConfiguration.getMaxBounds().width();
        this.mDisplayHeight = this.mContext.getResources().getConfiguration().windowConfiguration.getMaxBounds().height();
        this.mBackColor = OplusFlexibleWindowAnimationUtils.getBackColor(this.mContext.getResources().getConfiguration().uiMode);
        this.mHalfStatusHeight = oplusDragTaskAnimationController.getStatusBarHeight() / 2;
    }

    private BaseInterpolator getAnimationInterpolator(int i, int i2) {
        return i != 5 ? i != 11 ? this.mMaskSwitchInterpolator : this.mBeforeState == 9 ? this.mFullDimInterpolator : i2 == 5 ? this.mSpringEnlargeInterpolator : this.mMaskSwitchInterpolator : this.mFullScaleInterpolator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getChangeStateByPoint(int i, int i2) {
        if (this.mFullScreenRect.contains(i, i2)) {
            return this.mIsFullTaskDrag ? 5 : 9;
        }
        if (this.mLeftSplitScreenRect.contains(i, i2)) {
            this.mIsFullTaskDrag = false;
            return 6;
        }
        if (this.mRigthSplitScreenRect.contains(i, i2)) {
            this.mIsFullTaskDrag = false;
            return 7;
        }
        if (!this.mFlexibleTaskRect.contains(i, i2)) {
            return 5;
        }
        this.mIsFullTaskDrag = false;
        return 8;
    }

    private void getDisplayInfo() {
        this.mDisplayWidth = this.mContext.getResources().getConfiguration().windowConfiguration.getMaxBounds().width();
        this.mDisplayHeight = this.mContext.getResources().getConfiguration().windowConfiguration.getMaxBounds().height();
        this.mPortraitMode = this.mContext.getResources().getDisplayMetrics().heightPixels > this.mContext.getResources().getDisplayMetrics().widthPixels;
    }

    private long getDurationByState(int i, int i2) {
        if (i != 5) {
            return i != 11 ? i2 == 5 ? 600L : 800L : (i2 == 5 || i2 == 8) ? 600L : 800L;
        }
        return 600L;
    }

    private int getFlexibleTaskTopPosition(int i) {
        int iHeight = (int) (this.mFlexibleTargetCrop.height() * this.mFlexibleTargetScale * 0.3f);
        int i2 = this.mDisplayHeight;
        return i > i2 - iHeight ? i2 - iHeight : i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getInitSuccess() {
        boolean z;
        synchronized (this.mInitLock) {
            z = this.mInitSuccess;
        }
        return z;
    }

    private BaseInterpolator getScaleInterpolator(int i, int i2) {
        if (i != 11) {
            return this.mMaskSwitchInterpolator;
        }
        if (i2 == 6 || i2 == 7) {
            return this.mToSplitMiniInterpolator;
        }
        if (i2 == 8) {
            return this.mToFlexibleInterpolator;
        }
        return null;
    }

    private ValueAnimator getScaleSpringAnimation(float f, int i) {
        if (i != 11) {
            return null;
        }
        int i2 = this.mBeforeState;
        if (i2 != 6 && i2 != 7 && i2 != 8) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f);
        valueAnimatorOfFloat.setDuration(getDurationByState(i, this.mBeforeState));
        valueAnimatorOfFloat.setInterpolator(getScaleInterpolator(i, this.mBeforeState));
        OplusDragTaskFullAnimation$$ExternalSyntheticLambda2 oplusDragTaskFullAnimation$$ExternalSyntheticLambda2 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda2();
        oplusDragTaskFullAnimation$$ExternalSyntheticLambda2.f$0 = this;
        oplusDragTaskFullAnimation$$ExternalSyntheticLambda2.f$1 = i;
        oplusDragTaskFullAnimation$$ExternalSyntheticLambda2.f$2 = f;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusDragTaskFullAnimation$$ExternalSyntheticLambda2);
        return valueAnimatorOfFloat;
    }

    public static int getTextColor(int i) {
        return (i & 32) == 0 ? Color.parseColor(DARK_PANLE_COLOR) : Color.parseColor(NORMAL_PANLE_COLOR);
    }

    private void handleDragOver(int i) {
        if (i != 11) {
            return;
        }
        restoreFullScreen();
    }

    private boolean initializeFullAnimationSource() {
        Log.d(TAG, "initializeFullAnimationSource begin");
        ActivityManager.RunningTaskInfo visibleStandardFullscreenTaskInfo = this.mTaskOrganizer.getVisibleStandardFullscreenTaskInfo();
        if (visibleStandardFullscreenTaskInfo == null) {
            visibleStandardFullscreenTaskInfo = this.mTaskOrganizer.getCompactModeTaskInfo();
        }
        if (visibleStandardFullscreenTaskInfo == null || !visibleStandardFullscreenTaskInfo.isVisible) {
            Log.d(TAG, "initializeFullAnimationSource error");
            return false;
        }
        if ((TransitionAnimationUtil.getOplusFlags(visibleStandardFullscreenTaskInfo.baseIntent) & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
            Log.d(TAG, "initializeFullAnimationSource error canvas task !");
            return false;
        }
        initialPrepareArea();
        SurfaceControl surfaceControlBuildContainerSurface = OplusFlexibleWindowAnimationUtils.buildContainerSurface(this.mSurfaceSession, "full_leash", "drag_start");
        this.mFullTaskLeash = surfaceControlBuildContainerSurface;
        try {
            this.mAnimationTransaction.reparent(this.mFullTask, surfaceControlBuildContainerSurface);
            setInitSuccess(false);
            ComponentName component = this.mTaskInfo.baseIntent.getComponent();
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            String packageName = component != null ? runningTaskInfo.baseIntent.getComponent().getPackageName() : runningTaskInfo.baseIntent.getPackage();
            SurfaceControl surfaceControlBuildContainerSurface2 = OplusFlexibleWindowAnimationUtils.buildContainerSurface(this.mSurfaceSession, "whole_back", "drag_start");
            this.mWholeBackSurface = surfaceControlBuildContainerSurface2;
            this.mSplitScreenController.attachToDisplayArea(0, surfaceControlBuildContainerSurface2, this.mAnimationTransaction);
            this.mAnimationTransaction.reparent(this.mFullTaskLeash, this.mWholeBackSurface);
            this.mDragContainerSurface = OplusFlexibleWindowAnimationUtils.buildContainerSurface(this.mSurfaceSession, "drag_container", "drag_start");
            this.mIconTextContainer = OplusFlexibleWindowAnimationUtils.buildContainerSurface(this.mSurfaceSession, "icon_container", "drag_start");
            this.mAnimationTransaction.reparent(this.mDragContainerSurface, this.mWholeBackSurface).reparent(this.mIconTextContainer, this.mWholeBackSurface).setLayer(this.mDragContainerSurface, 1).setLayer(this.mIconTextContainer, 2);
            this.mAnimationTransaction.setLayer(this.mWholeBackSurface, SplitLayout.RESTING_DIM_LAYER);
            this.mTaskDragAnimation = new DragCropAnimation(this.mContext, 5);
            this.mFullDimAnimation = new DragCropAnimation(this.mContext, 9);
            this.mSplitScreenAnimation = new DragCropAnimation(this.mContext, 6);
            this.mFlexibleTaskAnimation = new DragCropAnimation(this.mContext, 8);
            this.mDragOverAnimation = new DragCropAnimation(this.mContext, 11);
            this.mTaskDragAnimation.initializeAnimationSource(this.mFullTaskLeash, null, null, null);
            ExecutorService executorService = this.mExecutor;
            OplusDragTaskFullAnimation$$ExternalSyntheticLambda0 oplusDragTaskFullAnimation$$ExternalSyntheticLambda0 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda0(1);
            oplusDragTaskFullAnimation$$ExternalSyntheticLambda0.f$0 = this;
            oplusDragTaskFullAnimation$$ExternalSyntheticLambda0.f$1 = packageName;
            VarHandle.storeStoreFence();
            executorService.submit(oplusDragTaskFullAnimation$$ExternalSyntheticLambda0);
            this.mAnimationTransaction.hide(this.mDragContainerSurface).show(this.mWholeBackSurface).hide(this.mIconTextContainer);
            this.mAnimationTransaction.setBackgroundBlurRadius(this.mWholeBackSurface, WHOLE_BACK_BLURRADIUS);
            this.mAnimationTransaction.apply();
            Log.d(TAG, "initialize animation source over");
            return true;
        } catch (Exception e) {
            Log.e(TAG, "task " + this.mFullTask + " is valid " + e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDragToFlexibleTaskUnsupported(int i) {
        return !this.mDragTaskController.allowEnterZoomMode() && i == 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDragToPocketStudioUnsupported(int i) {
        if (this.mDragTaskController.isPocketStudioMultiWindowSupported()) {
            return false;
        }
        return i == 6 || i == 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSurfaceControlValid(SurfaceControl surfaceControl) {
        return surfaceControl != null && surfaceControl.isValid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$changeToState$6() {
        startFlexibleWindowDragOver(this.mBeforeState, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getScaleSpringAnimation$7(int i, float f, ValueAnimator valueAnimator) {
        if (this.mCancelCurrentAnimation) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "changeAnimation already cancel:", " before cancel:");
            sbM.append(getState());
            Slog.d(TAG, sbM.toString());
            return;
        }
        this.mDragOverAnimation.changePointAndScaleProperty(((Float) valueAnimator.getAnimatedValue()).floatValue() / f, this.mAnimationTransaction);
        Point point = this.mTmpMovePoint;
        float f2 = this.mDragPosition.x;
        float fWidth = this.mCurrentWindowCrop.width();
        float f3 = this.mCurrentScale;
        float fM$1 = Cam$$ExternalSyntheticOutline0.m$1(fWidth, f3, 2.0f, f2);
        Rect rect = this.mCurrentWindowCrop;
        point.x = (int) ((rect.left * f3) + fM$1);
        Point point2 = this.mTmpMovePoint;
        point2.y = (int) ((rect.top * f3) + this.mDragPosition.y);
        this.mIconAndTextSurface.setIconAndTextPosition(f3, this.mAnimationTransaction, point2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleUp$0(int i, int i2) {
        int state = getState();
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i2, TAG, FloatList$$ExternalSyntheticOutline0.m("handleUp nowState:", state, i, " x:", " y:"));
        if (state <= 2) {
            Slog.d(TAG, "handleUp and over");
            this.mAlreadyUp = true;
            return;
        }
        this.mAlreadyUp = true;
        if (getInitSuccess()) {
            sendStateMessage(11, i, i2);
        } else {
            sendStateMessage(5, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeFullAnimationSource$3() {
        this.mAlreadyUp = true;
        setInitSuccess(true);
        if (getState() >= 4) {
            startFlexibleWindowDragOver(5, false);
        }
        resetAll(this.mAnimationTransaction, true ^ this.mFullTaskLeash.isValid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeFullAnimationSource$4() {
        int changeStateByPoint;
        if (this.mAlreadyUp) {
            changeStateByPoint = 11;
        } else {
            Point point = this.mCurrentPosition;
            changeStateByPoint = getChangeStateByPoint(point.x, point.y);
        }
        Log.d(TAG, "init surface mAlreadyUp:" + this.mAlreadyUp + " mCurrentPosition:" + this.mCurrentPosition);
        Point point2 = this.mCurrentPosition;
        sendStateMessage(changeStateByPoint, point2.x, point2.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeFullAnimationSource$5(String str) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        this.mTaskSnapShotSurface = OplusFlexibleWindowAnimationUtils.buildBufferSurface(this.mDragContainerSurface, this.mDisplayWidth, this.mDisplayHeight, this.mSurfaceSession, "snapshot_drag", "dragStart");
        this.mTaskBlurSurface = OplusFlexibleWindowAnimationUtils.buildBufferSurface(this.mDragContainerSurface, this.mDisplayWidth, this.mDisplayHeight, this.mSurfaceSession, "blur_snapshot", "dragStart");
        int i = 3;
        try {
            OplusFlexibleWindowAnimationUtils.drawSurface(this.mBackColor, null, this.mFullTask, new Rect(0, 0, this.mDisplayWidth, this.mDisplayHeight), null, this.mDisplayWidth, this.mDisplayHeight, transaction, this.mTaskSnapShotSurface, this.mContext, 0, this.mTaskBlurSurface);
            SurfaceControl surfaceControlBuildBufferSurface = OplusFlexibleWindowAnimationUtils.buildBufferSurface(this.mDragContainerSurface, this.mDisplayWidth, this.mDisplayHeight, this.mSurfaceSession, "mask_drag", "dragStart");
            this.mDragMaskSurface = surfaceControlBuildBufferSurface;
            OplusFlexibleWindowAnimationUtils.drawSurface(this.mBackColor, null, null, null, null, this.mDisplayWidth, this.mDisplayHeight, transaction, surfaceControlBuildBufferSurface, this.mContext, 0, null);
            transaction.setLayer(this.mTaskSnapShotSurface, 1).setLayer(this.mTaskBlurSurface, 2).setLayer(this.mDragMaskSurface, 3).setAlpha(this.mDragMaskSurface, 0.0f).setAlpha(this.mTaskBlurSurface, 0.0f);
            this.mIconAndTextSurface = new IconAndTextSurface(OplusFlexibleWindowAnimationUtils.generateSurfacePkgNameByUserId(str, this.mTaskInfo.userId), transaction, this.mIconTextContainer);
            transaction.setAlpha(this.mDragMaskSurface, 0.3f);
            ReflectionHelper.setCornerRadiusExt(transaction, this.mDragContainerSurface, this.mCornerRadius, 1.7f);
            this.mFullDimAnimation.initializeAnimationSource(this.mDragContainerSurface, this.mWholeBackSurface, this.mDragMaskSurface, this.mIconAndTextSurface.mIconSurface);
            this.mFullDimAnimation.mBlurSurface = this.mTaskBlurSurface;
            this.mFlexibleTaskAnimation.initializeAnimationSource(this.mDragContainerSurface, this.mWholeBackSurface, this.mDragMaskSurface, this.mIconAndTextSurface.mIconSurface);
            this.mFlexibleTaskAnimation.mBlurSurface = this.mTaskBlurSurface;
            this.mSplitScreenAnimation.initializeAnimationSource(this.mDragContainerSurface, this.mWholeBackSurface, this.mDragMaskSurface, this.mIconAndTextSurface.mIconSurface);
            this.mSplitScreenAnimation.mBlurSurface = this.mTaskBlurSurface;
            this.mDragOverAnimation.initializeAnimationSource(this.mDragContainerSurface, this.mWholeBackSurface, null, this.mIconAndTextSurface.mIconSurface);
            transaction.apply();
            setInitSuccess(true);
            if (getState() == 0) {
                resetAll(this.mAnimationTransaction, false);
                return;
            }
            Handler handler = this.mAnimationHandler;
            OplusDragTaskFullAnimation$$ExternalSyntheticLambda1 oplusDragTaskFullAnimation$$ExternalSyntheticLambda1 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda1(4);
            oplusDragTaskFullAnimation$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(oplusDragTaskFullAnimation$$ExternalSyntheticLambda1);
        } catch (Exception e) {
            Log.e(TAG, "task " + this.mFullTask + " is valid " + e);
            Handler handler2 = this.mAnimationHandler;
            OplusDragTaskFullAnimation$$ExternalSyntheticLambda1 oplusDragTaskFullAnimation$$ExternalSyntheticLambda12 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda1(i);
            oplusDragTaskFullAnimation$$ExternalSyntheticLambda12.f$0 = this;
            VarHandle.storeStoreFence();
            handler2.post(oplusDragTaskFullAnimation$$ExternalSyntheticLambda12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$interruptDrag$1() {
        KeyguardService$$ExternalSyntheticOutline0.m(getState(), "interruptDrag nowState:", TAG);
        this.mAlreadyUp = true;
        startFlexibleWindowDragOver(9, false);
        resetAll(this.mAnimationTransaction, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAnimationFinished$8(SurfaceControl.Transaction transaction) {
        resetAll(transaction, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAnimationFinished$9() {
        if (getState() == 11) {
            if (this.mBeforeState != 8 || !this.mDragTaskController.allowEnterZoomMode()) {
                resetAll(this.mAnimationTransaction, false);
                return;
            }
            OplusDragTaskFullAnimation$$ExternalSyntheticLambda9 oplusDragTaskFullAnimation$$ExternalSyntheticLambda9 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda9();
            oplusDragTaskFullAnimation$$ExternalSyntheticLambda9.f$0 = this;
            VarHandle.storeStoreFence();
            startDimAnimationForFlexibleTask(oplusDragTaskFullAnimation$$ExternalSyntheticLambda9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetAllVanish$2(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Slog.d(TAG, "resetAllVanish " + runningTaskInfo.taskId + " nowState:" + getState());
        this.mAlreadyUp = true;
        startFlexibleWindowDragOver(9, false);
        resetAll(this.mAnimationTransaction, true);
    }

    private void launchTaskBehind() {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("androidx.activity.LaunchTaskBehind", true);
            FlexibleWindowManager.getInstance().startDragFullscreenAnimation(bundle, this);
        } catch (Exception e) {
            Log.w(TAG, "launchTaskBehind error " + e);
        }
    }

    private void prepareNextAnimation(final float f, final int i) {
        Slog.d(TAG, "prepareNextAnimation full:" + getAnimationProp(i) + " progress:" + f + " state:" + i);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.fullscreen.OplusDragTaskFullAnimation.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (OplusDragTaskFullAnimation.this.mCancelCurrentAnimation) {
                    Slog.d(OplusDragTaskFullAnimation.TAG, "changeAnimation already cancel:" + i + " before cancel:" + OplusDragTaskFullAnimation.this.getState());
                    return;
                }
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() / f;
                switch (i) {
                    case 5:
                        OplusDragTaskFullAnimation.this.mTaskDragAnimation.changeProperty(fFloatValue, OplusDragTaskFullAnimation.this.mAnimationTransaction);
                        break;
                    case 6:
                    case 7:
                        OplusDragTaskFullAnimation.this.mSplitScreenAnimation.changeProperty(fFloatValue, OplusDragTaskFullAnimation.this.mAnimationTransaction);
                        break;
                    case 8:
                        OplusDragTaskFullAnimation.this.mFlexibleTaskAnimation.changeProperty(fFloatValue, OplusDragTaskFullAnimation.this.mAnimationTransaction);
                        break;
                    case 9:
                        OplusDragTaskFullAnimation.this.mFullDimAnimation.changeProperty(fFloatValue, OplusDragTaskFullAnimation.this.mAnimationTransaction);
                        break;
                    case 11:
                        OplusDragTaskFullAnimation.this.mDragOverAnimation.changeProperty(fFloatValue, OplusDragTaskFullAnimation.this.mAnimationTransaction);
                        if (OplusDragTaskFullAnimation.this.mBeforeState == 9) {
                            IconAndTextSurface iconAndTextSurface = OplusDragTaskFullAnimation.this.mIconAndTextSurface;
                            OplusDragTaskFullAnimation oplusDragTaskFullAnimation = OplusDragTaskFullAnimation.this;
                            float f2 = 1.0f - fFloatValue;
                            float f3 = 1.0f - (fFloatValue * 2.0f);
                            OplusDragTaskFullAnimation.this.mAnimationTransaction.setAlpha(OplusDragTaskFullAnimation.this.mTaskSnapShotSurface, f2).setAlpha(OplusDragTaskFullAnimation.this.mTaskBlurSurface, f2).setAlpha(OplusDragTaskFullAnimation.this.mDragMaskSurface, f2 * 0.3f).setAlpha(iconAndTextSurface.getSurfaceByState(oplusDragTaskFullAnimation.getChangeStateByPoint(oplusDragTaskFullAnimation.mCurrentPosition.x, OplusDragTaskFullAnimation.this.mCurrentPosition.y)), Math.max(0.0f, f3)).setAlpha(OplusDragTaskFullAnimation.this.mIconAndTextSurface.mIconSurface, Math.max(0.0f, f3)).setAlpha(OplusDragTaskFullAnimation.this.mFullTaskLeash, 1.0f);
                            break;
                        }
                        break;
                }
                int i2 = i;
                if (i2 != 5 && (i2 != 11 || OplusDragTaskFullAnimation.this.mBeforeState != 9)) {
                    OplusDragTaskFullAnimation.this.mIconAndTextSurface.changeTextAlphaProp(i, OplusDragTaskFullAnimation.this.mBeforeState, fFloatValue, OplusDragTaskFullAnimation.this.mAnimationTransaction);
                }
                int i3 = i;
                if (i3 == 5) {
                    OplusDragTaskFullAnimation.this.mAnimationTransaction.setPosition(OplusDragTaskFullAnimation.this.mFullTaskLeash, ((int) ((OplusDragTaskFullAnimation.this.mCurrentPosition.x - ((OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.width()) * 0.5f)) - (OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.left))) * fFloatValue, ((int) ((OplusDragTaskFullAnimation.this.mCurrentPosition.y - (OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.top)) - (OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mHalfStatusHeight))) * fFloatValue);
                } else if (i3 != 11) {
                    OplusDragTaskFullAnimation oplusDragTaskFullAnimation2 = OplusDragTaskFullAnimation.this;
                    oplusDragTaskFullAnimation2.moveDragToTargetPosition(oplusDragTaskFullAnimation2.mCurrentPosition, i, false);
                }
                if (i == 11 && OplusDragTaskFullAnimation.this.mBeforeState != 6 && OplusDragTaskFullAnimation.this.mBeforeState != 7 && OplusDragTaskFullAnimation.this.mBeforeState != 8) {
                    OplusDragTaskFullAnimation.this.mTmpMovePoint.x = (int) ((OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.left) + ((OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.width()) / 2.0f) + OplusDragTaskFullAnimation.this.mDragPosition.x);
                    OplusDragTaskFullAnimation.this.mTmpMovePoint.y = (int) ((OplusDragTaskFullAnimation.this.mCurrentScale * OplusDragTaskFullAnimation.this.mCurrentWindowCrop.top) + OplusDragTaskFullAnimation.this.mDragPosition.y);
                    OplusDragTaskFullAnimation.this.mIconAndTextSurface.setIconAndTextPosition(OplusDragTaskFullAnimation.this.mCurrentScale, OplusDragTaskFullAnimation.this.mAnimationTransaction, OplusDragTaskFullAnimation.this.mTmpMovePoint);
                }
                OplusDragTaskFullAnimation.this.mAnimationTransaction.apply();
            }
        });
        valueAnimatorOfFloat.setDuration(getDurationByState(i, this.mBeforeState));
        valueAnimatorOfFloat.setInterpolator(getAnimationInterpolator(i, this.mBeforeState));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.fullscreen.OplusDragTaskFullAnimation.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i, OplusDragTaskFullAnimation.TAG, new StringBuilder("### transferAnimation Cancel:"));
                OplusDragTaskFullAnimation.this.mCancelCurrentAnimation = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                int state = OplusDragTaskFullAnimation.this.getState();
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(state, "changeAnimation :", " before end:");
                sbM.append(OplusDragTaskFullAnimation.this.mBeforeState);
                sbM.append(" cancel:");
                sbM.append(OplusDragTaskFullAnimation.this.mCancelCurrentAnimation);
                sbM.append(" up:");
                sbM.append(OplusDragTaskFullAnimation.this.mAlreadyUp);
                Slog.d(OplusDragTaskFullAnimation.TAG, sbM.toString());
                if (state > 5) {
                    OplusDragTaskFullAnimation.this.mIconAndTextSurface.showTextSurface(state, OplusDragTaskFullAnimation.this.mBeforeState, OplusDragTaskFullAnimation.this.mAnimationTransaction);
                }
                if (!OplusDragTaskFullAnimation.this.mCancelCurrentAnimation && state != 11 && OplusDragTaskFullAnimation.this.mAlreadyUp && OplusDragTaskFullAnimation.this.getInitSuccess()) {
                    LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(i, OplusDragTaskFullAnimation.TAG, new StringBuilder("animation end and over to:"));
                    OplusDragTaskFullAnimation oplusDragTaskFullAnimation = OplusDragTaskFullAnimation.this;
                    oplusDragTaskFullAnimation.changeToState(11, oplusDragTaskFullAnimation.mCurrentPosition);
                }
                if (state == 11) {
                    OplusDragTaskFullAnimation oplusDragTaskFullAnimation2 = OplusDragTaskFullAnimation.this;
                    if (!oplusDragTaskFullAnimation2.isDragToPocketStudioUnsupported(oplusDragTaskFullAnimation2.mBeforeState)) {
                        OplusDragTaskFullAnimation oplusDragTaskFullAnimation3 = OplusDragTaskFullAnimation.this;
                        if (!oplusDragTaskFullAnimation3.isDragToFlexibleTaskUnsupported(oplusDragTaskFullAnimation3.mBeforeState)) {
                            OplusDragTaskFullAnimation oplusDragTaskFullAnimation4 = OplusDragTaskFullAnimation.this;
                            oplusDragTaskFullAnimation4.startFlexibleWindowDragOver(oplusDragTaskFullAnimation4.mBeforeState, false);
                            return;
                        }
                    }
                    OplusDragTaskFullAnimation.this.startFlexibleWindowDragOver(9, false);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                int state = OplusDragTaskFullAnimation.this.getState();
                Slog.d(OplusDragTaskFullAnimation.TAG, "changeAnimation start:" + i + " progress:" + f);
                if (state <= 2) {
                    onAnimationCancel(null);
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(valueAnimatorOfFloat);
        ValueAnimator scaleSpringAnimation = getScaleSpringAnimation(f, i);
        if (scaleSpringAnimation != null) {
            arrayList.add(scaleSpringAnimation);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.mNextTransferAnimation = animatorSet;
    }

    private void setInitSuccess(boolean z) {
        synchronized (this.mInitLock) {
            this.mInitSuccess = z;
        }
    }

    private void startDimAnimationForFlexibleTask(final Consumer<SurfaceControl.Transaction> consumer) {
        SurfaceControl taskSurface;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        if (runningTaskInfo != null && (taskSurface = this.mTaskOrganizer.getTaskSurface(runningTaskInfo.taskId)) != null && taskSurface.isValid()) {
            this.mAnimationTransaction.setAlpha(taskSurface, FlexibleSeekBarManager.getInstance().getAlpha(this.mTaskInfo.taskId)).setAlpha(this.mTaskSnapShotSurface, 0.0f).setRelativeLayer(this.mDragContainerSurface, taskSurface, 1).apply();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.fullscreen.OplusDragTaskFullAnimation.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                OplusDragTaskFullAnimation oplusDragTaskFullAnimation = OplusDragTaskFullAnimation.this;
                if (oplusDragTaskFullAnimation.isSurfaceControlValid(oplusDragTaskFullAnimation.mDragContainerSurface)) {
                    OplusDragTaskFullAnimation oplusDragTaskFullAnimation2 = OplusDragTaskFullAnimation.this;
                    if (oplusDragTaskFullAnimation2.isSurfaceControlValid(oplusDragTaskFullAnimation2.mWholeBackSurface)) {
                        float f = 1.0f - fFloatValue;
                        OplusDragTaskFullAnimation.this.mAnimationTransaction.setAlpha(OplusDragTaskFullAnimation.this.mDragContainerSurface, f);
                        OplusDragTaskFullAnimation.this.mAnimationTransaction.setAlpha(OplusDragTaskFullAnimation.this.mIconTextContainer, f);
                        SurfaceControl.Transaction transaction = OplusDragTaskFullAnimation.this.mAnimationTransaction;
                        OplusDragTaskFullAnimation oplusDragTaskFullAnimation3 = OplusDragTaskFullAnimation.this;
                        ReflectionHelper.setCornerRadiusExt(transaction, oplusDragTaskFullAnimation3.mDragContainerSurface, ((OplusDragTaskFullAnimation.this.mFlexibleCornerRadius - OplusDragTaskFullAnimation.this.mCornerRadius) * fFloatValue) + oplusDragTaskFullAnimation3.mCornerRadius, (fFloatValue * 0.0f) + 1.7f);
                        OplusDragTaskFullAnimation.this.mAnimationTransaction.apply();
                    }
                }
            }
        });
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(this.mFlexibleMaskInterpolator);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.fullscreen.OplusDragTaskFullAnimation.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Slog.d(OplusDragTaskFullAnimation.TAG, "##### dimAnimation cancel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Slog.d(OplusDragTaskFullAnimation.TAG, "##### dimAnimation over");
                consumer.accept(OplusDragTaskFullAnimation.this.mAnimationTransaction);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Slog.d(OplusDragTaskFullAnimation.TAG, "##### dimAnimation start");
            }
        });
        valueAnimatorOfFloat.start();
    }

    private void vibrateWidthSpecialEffect(int i) {
        try {
            if (Settings.System.getIntForUser(this.mContext.getContentResolver(), CommonSettingsValueProxy.KEY_HAPTIC_FEEDBACK, 0, -2) == 0) {
                return;
            }
            if (!OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_LMVIBRATOR_SUPPORT)) {
                this.mVibrator.vibrate(VibrationEffect.createWaveform(VIBRATOR_ONCE, -1));
                return;
            }
            WaveformEffect waveformEffectBuild = new WaveformEffect.Builder().setEffectType(i).setAsynchronous(true).build();
            Slog.d(TAG, "LinearmotorVibrator mLinearmotorVibrator : " + this.mLinearmotorVibrator + " , effect : " + waveformEffectBuild);
            LinearmotorVibrator linearmotorVibrator = this.mLinearmotorVibrator;
            if (linearmotorVibrator == null || waveformEffectBuild == null) {
                return;
            }
            linearmotorVibrator.vibrate(waveformEffectBuild);
        } catch (Exception unused) {
            Slog.e(TAG, " vibrateWidthSpecilEffect vibrator exception ");
        }
    }

    public void adaptiveTargetWhenDragOver(DragCropAnimation dragCropAnimation, int i) {
        DragCropAnimation dragCropAnimation2;
        float fHeight;
        float fWidth;
        DragCropAnimation dragCropAnimation3;
        Point point = new Point();
        Point point2 = this.mCurrentPosition;
        if (isDragToFlexibleTaskUnsupported(getChangeStateByPoint(point2.x, point2.y))) {
            SplitToggleHelper.getInstance().showNotSupportFlexibleTaskToast(this.mContext.getString(R.string.full_tips_not_support_zoom));
        }
        Point point3 = this.mCurrentPosition;
        if (isDragToPocketStudioUnsupported(getChangeStateByPoint(point3.x, point3.y))) {
            SplitToggleHelper.getInstance().showNotSupportFlexibleTaskToast(this.mContext.getString(R.string.zoom_tips_not_support_split));
        }
        float fHeight2 = 1.0f;
        switch (i) {
            case 6:
                dragCropAnimation2 = this.mSplitScreenAnimation;
                if (this.mIsTabletDevice && this.mPortraitMode) {
                    fHeight = (this.mMinimizedRect.width() * 1.0f) / dragCropAnimation2.mTargetWindowCrop.width();
                    float f = this.mMinimizedRect.left;
                    Rect rect = dragCropAnimation2.mTargetWindowCrop;
                    point.x = (int) (f - (rect.left * fHeight));
                    point.y = (int) ((r7.bottom - (rect.height() * fHeight)) - (dragCropAnimation2.mTargetWindowCrop.top * fHeight));
                } else {
                    fHeight = (this.mMinimizedRect.height() * 1.0f) / dragCropAnimation2.mTargetWindowCrop.height();
                    Rect rect2 = dragCropAnimation2.mTargetWindowCrop;
                    point.x = (int) ((this.mMinimizedRect.right - (dragCropAnimation2.mTargetWindowCrop.width() * fHeight)) - (rect2.left * fHeight));
                    point.y = (int) (this.mMinimizedRect.top - (rect2.top * fHeight));
                }
                dragCropAnimation.mTmpCorner = this.mCornerRadius / this.mCurrentScale;
                dragCropAnimation.mTargetCorner = this.mMinimizedCornerRadius;
                dragCropAnimation.mTmpWholeBlur = WHOLE_BACK_BLURRADIUS;
                dragCropAnimation.mTargetWholeBlur = 0;
                dragCropAnimation.mTaskDimSurface = this.mDragMaskSurface;
                dragCropAnimation.mTmpDimAlpha = this.mCurrentTaskDimAlpha;
                dragCropAnimation.mTargetDimAlpha = 1.0f;
                dragCropAnimation3 = dragCropAnimation2;
                fHeight2 = fHeight;
                break;
            case 7:
                int iWidth = this.mDisplayWidth - this.mMinimizedRect.width();
                DragCropAnimation dragCropAnimation4 = this.mSplitScreenAnimation;
                if (this.mIsTabletDevice && this.mPortraitMode) {
                    fWidth = (this.mMinimizedRect.width() * 1.0f) / dragCropAnimation4.mTargetWindowCrop.width();
                    Rect rect3 = this.mMinimizedRect;
                    point.x = (int) (rect3.left - (dragCropAnimation4.mTargetWindowCrop.left * fWidth));
                    point.y = (int) ((this.mDisplayHeight - rect3.height()) - (dragCropAnimation4.mTargetWindowCrop.top * fWidth));
                } else {
                    float fHeight3 = (this.mMinimizedRect.height() * 1.0f) / dragCropAnimation4.mTargetWindowCrop.height();
                    Rect rect4 = dragCropAnimation4.mTargetWindowCrop;
                    point.x = (int) (iWidth - (rect4.left * fHeight3));
                    point.y = (int) (this.mMinimizedRect.top - (rect4.top * fHeight3));
                    fWidth = fHeight3;
                }
                dragCropAnimation.mTmpCorner = this.mCornerRadius / this.mCurrentScale;
                dragCropAnimation.mTargetCorner = this.mMinimizedCornerRadius;
                dragCropAnimation.mTmpWholeBlur = WHOLE_BACK_BLURRADIUS;
                dragCropAnimation.mTargetWholeBlur = 0;
                dragCropAnimation.mTaskDimSurface = this.mDragMaskSurface;
                dragCropAnimation.mTmpDimAlpha = this.mCurrentTaskDimAlpha;
                dragCropAnimation.mTargetDimAlpha = 1.0f;
                fHeight2 = fWidth;
                dragCropAnimation3 = dragCropAnimation4;
                break;
            case 8:
                dragCropAnimation2 = this.mFlexibleTaskAnimation;
                fHeight = this.mFlexibleTargetScale;
                point.x = (int) ((this.mCurrentPosition.x - ((dragCropAnimation2.mTargetWindowCrop.width() * fHeight) * 0.5f)) - (dragCropAnimation2.mTargetWindowCrop.left * fHeight));
                point.y = (int) (getFlexibleTaskTopPosition(this.mCurrentPosition.y) - (dragCropAnimation2.mTargetWindowCrop.top * fHeight));
                dragCropAnimation.mTaskDimSurface = this.mDragMaskSurface;
                dragCropAnimation.mTmpDimAlpha = this.mCurrentTaskDimAlpha;
                dragCropAnimation.mTargetDimAlpha = 1.0f;
                dragCropAnimation.mTmpWholeBlur = WHOLE_BACK_BLURRADIUS;
                dragCropAnimation.mTargetWholeBlur = 0;
                dragCropAnimation3 = dragCropAnimation2;
                fHeight2 = fHeight;
                break;
            case 9:
                DragCropAnimation dragCropAnimation5 = this.mFullDimAnimation;
                fHeight2 = (this.mDisplayHeight * 1.0f) / dragCropAnimation5.mTargetWindowCrop.height();
                Rect rect5 = dragCropAnimation5.mTargetWindowCrop;
                point.x = (int) (0.0f - (rect5.left * fHeight2));
                point.y = (int) (0.0f - (rect5.top * fHeight2));
                dragCropAnimation.mTmpWholeBlur = WHOLE_BACK_BLURRADIUS;
                dragCropAnimation.mTargetWholeBlur = 0;
                dragCropAnimation3 = dragCropAnimation5;
                break;
            default:
                dragCropAnimation3 = null;
                break;
        }
        if (dragCropAnimation3 == null) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "adaptiveTargetWhenDragOver beforeState ", TAG);
            return;
        }
        dragCropAnimation.mTargetWindowCrop.set(dragCropAnimation3.mTargetWindowCrop);
        dragCropAnimation.mTargetScale = fHeight2;
        float f2 = this.mCurrentPosition.x;
        float fWidth2 = this.mCurrentWindowCrop.width();
        float f3 = this.mCurrentScale;
        Rect rect6 = this.mCurrentWindowCrop;
        dragCropAnimation.mTmpPoint.set((int) ((f2 - ((fWidth2 * f3) * 0.5f)) - (rect6.left * f3)), (int) ((this.mCurrentPosition.y - (rect6.top * f3)) - (this.mHalfStatusHeight * f3)));
        dragCropAnimation.mTargetPoint.set(point);
        StringBuilder sb = new StringBuilder("DragOverAnimation:");
        sb.append(dragCropAnimation.mTmpPoint);
        sb.append(" ");
        sb.append(dragCropAnimation.mTargetPoint);
        sb.append(" crop:");
        sb.append(dragCropAnimation.mTmpWindowCrop);
        sb.append(" ");
        sb.append(dragCropAnimation.mTargetWindowCrop);
        sb.append(" scale:");
        sb.append(dragCropAnimation.mTmpScale);
        sb.append(" ");
        ChildHelper$$ExternalSyntheticOutline0.m(dragCropAnimation.mTargetScale, TAG, sb);
    }

    public void cancelCurrentAnimation() {
        if (isCurrentAnimationRun()) {
            this.mCurrentTransferAnimation.cancel();
            this.mCurrentTransferAnimation.removeAllListeners();
        }
        this.mCurrentTransferAnimation = null;
    }

    public void changeToState(int i, Point point) {
        int state = getState();
        this.mCurrentPosition.set(point);
        if (state == i) {
            moveDragToTargetPosition(point, i, !isCurrentAnimationRun());
            return;
        }
        int i2 = 0;
        if (!this.mLongPress && i == 5) {
            this.mBeforeState = getState();
            setState(i);
            this.mAnimationTransaction.setCrop(this.mFullTaskLeash, new Rect(0, 0, this.mDisplayWidth, this.mDisplayHeight));
            ReflectionHelper.setCornerRadiusExt(this.mAnimationTransaction, this.mFullTaskLeash, this.mCornerRadius, 1.7f);
            moveDragToTargetPosition(point, i, true);
            return;
        }
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("change to state:", i, state, " currentState:", " position:");
        sbM.append(point);
        sbM.append(" mCurrentWindowCrop:");
        sbM.append(this.mCurrentWindowCrop);
        sbM.append(" currentScale:");
        sbM.append(this.mCurrentScale);
        sbM.append(" mLongPress:");
        ChildHelper$$ExternalSyntheticOutline0.m(TAG, sbM, this.mLongPress);
        float fCalculateProgress = 1.0f;
        if (i > 5 && state <= 5 && i < 11) {
            this.mAnimationTransaction.setAlpha(this.mFullTaskLeash, 0.01f).setPosition(this.mFullTaskLeash, 0.0f, 0.0f).setCrop(this.mFullTaskLeash, null).setScale(this.mFullTaskLeash, 1.0f, 1.0f).reparent(this.mFullTaskLeash, this.mDragContainerSurface).setLayer(this.mFullTaskLeash, 0);
            ReflectionHelper.setCornerRadiusExt(this.mAnimationTransaction, this.mDragContainerSurface, this.mCornerRadius / this.mCurrentScale, 1.7f);
            this.mAnimationTransaction.show(this.mDragContainerSurface).setCrop(this.mDragContainerSurface, this.mCurrentWindowCrop);
            this.mAnimationTransaction.show(this.mIconTextContainer);
            moveDragToTargetPosition(point, i, false);
        }
        if (i > 5 && i < 11) {
            vibrateWidthSpecialEffect(0);
        }
        cancelCurrentAnimation();
        int state2 = getState();
        this.mBeforeState = state2;
        if (i == 11 && (isDragToPocketStudioUnsupported(state2) || isDragToFlexibleTaskUnsupported(this.mBeforeState))) {
            this.mBeforeState = 9;
        }
        setState(i);
        int state3 = getState();
        switch (state3) {
            case 5:
                this.mTaskDragAnimation.adjustCurrentProperty();
                this.mTaskDragAnimation.mTmpPoint.set(0, 0);
                this.mTaskDragAnimation.mTargetPoint.set(0, 0);
                DragCropAnimation dragCropAnimation = this.mTaskDragAnimation;
                dragCropAnimation.mTmpCorner = 0.0f;
                dragCropAnimation.mTargetCorner = this.mCornerRadius;
                this.mCurrentTaskDimAlpha = 0.0f;
                this.mCurrentIconAlpha = 0.0f;
                this.mCurrentBlurSurfaceAlpha = 0.0f;
                break;
            case 6:
            case 7:
                this.mSplitScreenAnimation.adjustCurrentProperty();
                this.mSplitScreenAnimation.adjustTargetProperty(this.mBeforeState);
                fCalculateProgress = this.mSplitScreenAnimation.calculateProgress();
                break;
            case 8:
                this.mFlexibleTaskAnimation.adjustCurrentProperty();
                this.mFlexibleTaskAnimation.adjustTargetProperty(this.mBeforeState);
                fCalculateProgress = this.mFlexibleTaskAnimation.calculateProgress();
                break;
            case 9:
                this.mFullDimAnimation.adjustCurrentProperty();
                this.mFullDimAnimation.adjustTargetProperty(this.mBeforeState);
                fCalculateProgress = this.mFullDimAnimation.calculateProgress();
                break;
            case 11:
                int i3 = this.mBeforeState;
                if (i3 <= 5) {
                    if (i3 == 5) {
                        this.mDragOverAnimation.adjustCurrentProperty();
                        DragCropAnimation dragCropAnimation2 = this.mDragOverAnimation;
                        dragCropAnimation2.mDragSurface = this.mFullTaskLeash;
                        dragCropAnimation2.mTaskDimSurface = null;
                        dragCropAnimation2.mTargetScale = 1.0f;
                        dragCropAnimation2.mTargetPoint.set(0, 0);
                        this.mDragOverAnimation.mTargetWindowCrop.set(0, 0, this.mDisplayWidth, this.mDisplayHeight);
                        break;
                    }
                } else {
                    this.mDragOverAnimation.adjustCurrentProperty();
                    adaptiveTargetWhenDragOver(this.mDragOverAnimation, this.mBeforeState);
                    break;
                }
            case 10:
            default:
                fCalculateProgress = 0.0f;
                break;
        }
        float fAbs = Math.abs(fCalculateProgress);
        if (fAbs > 0.0f) {
            prepareNextAnimation(fAbs, state3);
            startNextAnimation();
        } else if (getState() == 11) {
            Slog.d(TAG, "resetAll directly");
            handleDragOver(state3);
        }
        if (i == 11) {
            int i4 = this.mBeforeState;
            if (i4 == 6 || i4 == 7) {
                Handler mainThreadHandler = this.mContext.getMainThreadHandler();
                OplusDragTaskFullAnimation$$ExternalSyntheticLambda1 oplusDragTaskFullAnimation$$ExternalSyntheticLambda1 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda1(i2);
                oplusDragTaskFullAnimation$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                mainThreadHandler.post(oplusDragTaskFullAnimation$$ExternalSyntheticLambda1);
            }
        }
    }

    public DragCropAnimation getAnimationProp(int i) {
        switch (i) {
            case 5:
                return this.mTaskDragAnimation;
            case 6:
            case 7:
                return this.mSplitScreenAnimation;
            case 8:
                return this.mFlexibleTaskAnimation;
            case 9:
                return this.mFullDimAnimation;
            case 10:
            default:
                return null;
            case 11:
                return this.mDragOverAnimation;
        }
    }

    public int getState() {
        int i;
        synchronized (this.mLock) {
            i = this.mState;
        }
        return i;
    }

    public void handleDragFullScreen() {
        if (getState() != 5) {
            this.mAnimationTransaction.setAlpha(this.mFullTaskLeash, 1.0f);
            this.mAnimationTransaction.setCrop(this.mFullTaskLeash, new Rect(0, 0, this.mDisplayWidth, this.mDisplayHeight));
            this.mAnimationTransaction.apply();
        }
    }

    public void handleMove(int i, int i2) {
        if (this.mAlreadyUp || this.mAnimationHandler == null) {
            return;
        }
        sendStateMessage(getInitSuccess() ? getChangeStateByPoint(i, i2) : 5, i, i2);
    }

    public void handleState(int i) {
        if (i == 0) {
            setState(0);
            return;
        }
        if (i == 1) {
            this.mAlreadyUp = false;
            setState(1);
            launchTaskBehind();
        } else {
            if (i != 2) {
                return;
            }
            if (this.mAlreadyUp) {
                startFlexibleWindowDragOver(5, false);
                return;
            }
            setState(2);
            vibrateWidthSpecialEffect(0);
            initAnimationThread();
            Message messageObtainMessage = this.mAnimationHandler.obtainMessage();
            messageObtainMessage.what = 2;
            this.mAnimationHandler.sendMessage(messageObtainMessage);
        }
    }

    public void handleUp(int i, int i2) {
        Handler handler = this.mAnimationHandler;
        if (handler == null) {
            Slog.d(TAG, "handleUp not initial over");
            this.mAlreadyUp = true;
            return;
        }
        OplusDragTaskFullAnimation$$ExternalSyntheticLambda3 oplusDragTaskFullAnimation$$ExternalSyntheticLambda3 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda3();
        oplusDragTaskFullAnimation$$ExternalSyntheticLambda3.f$0 = this;
        oplusDragTaskFullAnimation$$ExternalSyntheticLambda3.f$1 = i;
        oplusDragTaskFullAnimation$$ExternalSyntheticLambda3.f$2 = i2;
        VarHandle.storeStoreFence();
        handler.post(oplusDragTaskFullAnimation$$ExternalSyntheticLambda3);
        this.mAnimationHandler.postDelayed(this.mResetAllTimeout, 2500L);
    }

    public void initAnimationThread() {
        HandlerThread handlerThread = new HandlerThread(ANIMATION_THREAD);
        this.mAnimationThread = handlerThread;
        handlerThread.start();
        this.mAnimationHandler = new Handler(this.mAnimationThread.getLooper()) { // from class: com.android.wm.shell.fullscreen.OplusDragTaskFullAnimation.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(message.what, OplusDragTaskFullAnimation.TAG, new StringBuilder("handleMessage:"));
                int i = message.what;
                if (i == 2) {
                    OplusDragTaskFullAnimation.this.prepareAnimationSource();
                    return;
                }
                if (i == 11) {
                    OplusDragTaskFullAnimation.this.mAlreadyUp = true;
                    OplusDragTaskFullAnimation.this.changeToState(11, (Point) message.obj);
                    return;
                }
                switch (i) {
                    case 5:
                        OplusDragTaskFullAnimation.this.changeToState(5, (Point) message.obj);
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        OplusDragTaskFullAnimation.this.changeToState(i, (Point) message.obj);
                        break;
                }
            }
        };
    }

    public void initialPrepareArea() {
        float fMin;
        if (!this.mIsTabletDevice) {
            int i = this.mDisplayWidth;
            int i2 = (int) (i * ENTER_SPLIT_SCREEN_WIDTH);
            int i3 = (int) (i * 0.65f);
            int i4 = this.mDisplayHeight;
            int i5 = (int) (i4 * ENTER_FULL_SCREEN_HEIGHT);
            this.mLeftSplitScreenRect.set(0, 0, i2, i4);
            this.mFlexibleTaskRect.set(i2, i5, i3, this.mDisplayHeight);
            this.mRigthSplitScreenRect.set(i3, 0, this.mDisplayWidth, this.mDisplayHeight);
            this.mFullScreenRect.set(i2, 0, i3, i5);
        } else if (this.mPortraitMode) {
            int i6 = this.mDisplayHeight;
            int i7 = (int) (i6 * 0.25f);
            int i8 = (int) (i6 * 0.75f);
            this.mLeftSplitScreenRect.set(0, 0, this.mDisplayWidth, i7);
            this.mFlexibleTaskRect.set(0, i7, this.mDisplayWidth, i8);
            this.mRigthSplitScreenRect.set(0, i8, this.mDisplayWidth, this.mDisplayHeight);
            Rect rect = this.mFullScreenRect;
            int i9 = this.mDisplayWidth;
            rect.set((int) (i9 * 0.375f), 0, (int) (i9 * 0.625f), (int) (this.mDisplayHeight * FULL_SCREEN_HEIGHT_RATIO));
        } else {
            int i10 = this.mDisplayWidth;
            int i11 = (int) (i10 * 0.25f);
            int i12 = (int) (i10 * 0.75f);
            this.mLeftSplitScreenRect.set(0, 0, i11, this.mDisplayHeight);
            this.mFlexibleTaskRect.set(i11, 0, i12, this.mDisplayHeight);
            this.mRigthSplitScreenRect.set(i12, 0, this.mDisplayWidth, this.mDisplayHeight);
            Rect rect2 = this.mFullScreenRect;
            int i13 = this.mDisplayWidth;
            rect2.set((int) (i13 * 0.4f), 0, (int) (i13 * 0.6f), (int) (this.mDisplayHeight * 0.1d));
        }
        this.mCurrentWindowCrop.set(0, 0, this.mDisplayWidth, this.mDisplayHeight);
        this.mCurrentScale = 1.0f;
        this.mCurrentIconAlpha = 0.0f;
        this.mCurrentBlurSurfaceAlpha = 0.0f;
        this.mCurrentTaskDimAlpha = 0.0f;
        this.mIconSize = (int) (this.mContext.getResources().getDisplayMetrics().density * 64.0f);
        this.mCornerRadius = this.mContext.getResources().getDisplayMetrics().density * DRAG_CORNER_RADIUS;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        Intent intent = runningTaskInfo.baseIntent;
        intent.putExtra("androidx.activity.LaunchFlexibleTaskId", runningTaskInfo.taskId);
        intent.putExtra(FlexibleUtils.KEY_LAUNCH_TASK_SCENARIO, 1);
        Bundle bundleCalculateFlexibleWindowBounds = FlexibleWindowManager.getInstance().calculateFlexibleWindowBounds(intent, -2, 0);
        this.mFlexibleCornerRadius = bundleCalculateFlexibleWindowBounds.getInt("androidx.activity.LaunchCornerRadius");
        this.mFlexibleTargetCrop.set((Rect) bundleCalculateFlexibleWindowBounds.getParcelable("androidx.flexible.LaunchBounds", Rect.class));
        if (this.mFlexibleTargetCrop.isEmpty()) {
            this.mFlexibleTargetCrop.set(0, 0, 1000, 1800);
        }
        this.mIsFullTaskDrag = true;
        this.mFlexibleTargetScale = bundleCalculateFlexibleWindowBounds.getFloat(FlexibleUtils.KEY_LAUNCH_TASK_SCALE, 1.0f);
        int iWidth = this.mFlexibleTargetCrop.width();
        int iHeight = this.mFlexibleTargetCrop.height();
        if (iWidth <= 0 || iHeight <= 0) {
            fMin = 1.0f;
        } else {
            int i14 = this.mDisplayWidth;
            float f = iWidth > i14 ? (i14 * 1.0f) / iWidth : 1.0f;
            int i15 = this.mDisplayHeight;
            fMin = Math.min(1.0f, Math.min(f, iHeight > i15 ? (i15 * 1.0f) / iHeight : 1.0f));
        }
        this.mFlexibleCropScale = fMin > 0.0f ? fMin : 1.0f;
        this.mMinimizedRect.set((Rect) FlexibleWindowManager.getInstance().getMinimizedInfo(this.mContext).getParcelable("androidx.flexible.minimized.location.rect", Rect.class));
        this.mMinimizedCornerRadius = (int) (r0.getInt("androidx.flexible.minimized.corner.radius") * 0.89f);
        Slog.d(TAG, "initialPrepareArea mFlexibleTargetCrop:" + this.mFlexibleTargetCrop + " minimizedRect:" + this.mMinimizedRect + " flexibleCornerRadius:" + this.mFlexibleCornerRadius + " scale:" + this.mFlexibleTargetScale + " flexibleCropScale:" + this.mFlexibleCropScale);
    }

    public void interruptDrag() {
        Handler handler = this.mAnimationHandler;
        int i = 1;
        if (handler == null) {
            Slog.d(TAG, "interruptDrag not initial over");
            this.mAlreadyUp = true;
        } else {
            OplusDragTaskFullAnimation$$ExternalSyntheticLambda1 oplusDragTaskFullAnimation$$ExternalSyntheticLambda1 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda1(i);
            oplusDragTaskFullAnimation$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(oplusDragTaskFullAnimation$$ExternalSyntheticLambda1);
        }
    }

    public boolean isCurrentAnimationRun() {
        Animator animator = this.mCurrentTransferAnimation;
        if (animator != null) {
            return animator.isStarted() || this.mCurrentTransferAnimation.isPaused() || this.mCurrentTransferAnimation.isRunning();
        }
        return false;
    }

    public void moveDragToTargetPosition(Point point, int i, boolean z) {
        if (getState() == 11) {
            return;
        }
        float f = point.x;
        float fWidth = this.mCurrentWindowCrop.width();
        float f2 = this.mCurrentScale;
        float f3 = f - ((fWidth * f2) * 0.5f);
        Rect rect = this.mCurrentWindowCrop;
        int i2 = (int) (f3 - (rect.left * f2));
        int i3 = (int) ((point.y - (rect.top * f2)) - (this.mHalfStatusHeight * f2));
        SurfaceControl.Transaction transaction = this.mAnimationTransaction;
        if (i == 5) {
            transaction.setPosition(this.mFullTaskLeash, i2, i3);
        } else {
            transaction.setPosition(this.mDragContainerSurface, i2, i3);
        }
        if (i > 5) {
            this.mIconAndTextSurface.setIconAndTextPosition(this.mCurrentScale, this.mAnimationTransaction, this.mCurrentPosition);
        }
        if (z) {
            this.mAnimationTransaction.apply();
        }
    }

    public void onAnimationFinished() {
        StringBuilder sb = new StringBuilder("onAnimationFinished ");
        sb.append(getState());
        sb.append(" before:");
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mBeforeState, TAG, sb);
        if (this.mAnimationHandler == null || getState() != 11) {
            return;
        }
        int i = this.mBeforeState == 8 ? 100 : 0;
        Handler handler = this.mAnimationHandler;
        OplusDragTaskFullAnimation$$ExternalSyntheticLambda1 oplusDragTaskFullAnimation$$ExternalSyntheticLambda1 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda1(2);
        oplusDragTaskFullAnimation$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(oplusDragTaskFullAnimation$$ExternalSyntheticLambda1, i);
    }

    public void prepareAnimationSource() {
        if (this.mAlreadyUp) {
            startFlexibleWindowDragOver(5, false);
            resetAll(this.mAnimationTransaction, false);
            return;
        }
        getDisplayInfo();
        if (!initializeFullAnimationSource()) {
            startFlexibleWindowDragOver(5, false);
            resetAll(this.mAnimationTransaction, true);
            return;
        }
        Log.d(TAG, "initializeFullAnimationSource alreadyUp:" + this.mAlreadyUp);
        setState(4);
        handleDragFullScreen();
        Point downPoint = this.mDragTaskController.getDownPoint();
        changeToState(getInitSuccess() ? getChangeStateByPoint(downPoint.x, downPoint.y) : 5, downPoint);
    }

    public void resetAll(SurfaceControl.Transaction transaction, boolean z) {
        if (this.mCurrentTransferAnimation != null && isCurrentAnimationRun()) {
            cancelCurrentAnimation();
        }
        setState(12);
        setInitSuccess(false);
        DragCropAnimation dragCropAnimation = this.mFullDimAnimation;
        if (dragCropAnimation != null) {
            dragCropAnimation.resetAll();
        }
        DragCropAnimation dragCropAnimation2 = this.mSplitScreenAnimation;
        if (dragCropAnimation2 != null) {
            dragCropAnimation2.resetAll();
        }
        DragCropAnimation dragCropAnimation3 = this.mFlexibleTaskAnimation;
        if (dragCropAnimation3 != null) {
            dragCropAnimation3.resetAll();
        }
        DragCropAnimation dragCropAnimation4 = this.mDragOverAnimation;
        if (dragCropAnimation4 != null) {
            dragCropAnimation4.resetAll();
        }
        IconAndTextSurface iconAndTextSurface = this.mIconAndTextSurface;
        if (iconAndTextSurface != null) {
            iconAndTextSurface.resetAll(transaction);
        }
        SurfaceControl surfaceControl = this.mTaskSnapShotSurface;
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.remove(this.mTaskSnapShotSurface);
        }
        SurfaceControl surfaceControl2 = this.mDragMaskSurface;
        if (surfaceControl2 != null && surfaceControl2.isValid()) {
            transaction.remove(this.mDragMaskSurface);
        }
        SurfaceControl surfaceControl3 = this.mTaskBlurSurface;
        if (surfaceControl3 != null && surfaceControl3.isValid()) {
            transaction.remove(this.mTaskBlurSurface);
        }
        SurfaceControl surfaceControl4 = this.mIconTextContainer;
        if (surfaceControl4 != null && surfaceControl4.isValid()) {
            transaction.remove(this.mIconTextContainer);
        }
        SurfaceControl surfaceControl5 = this.mDragContainerSurface;
        if (surfaceControl5 != null && surfaceControl5.isValid()) {
            transaction.remove(this.mDragContainerSurface);
        }
        if (!z) {
            this.mSplitScreenController.attachToDisplayArea(0, this.mFullTask, transaction);
        }
        SurfaceControl surfaceControl6 = this.mFullTaskLeash;
        if (surfaceControl6 != null && surfaceControl6.isValid()) {
            transaction.remove(this.mFullTaskLeash);
        }
        SurfaceControl surfaceControl7 = this.mWholeBackSurface;
        if (surfaceControl7 != null && surfaceControl7.isValid()) {
            transaction.remove(this.mWholeBackSurface);
        }
        transaction.apply();
        this.mDragTaskController.resetAnimation();
        setState(0);
        if (this.mAnimationThread != null) {
            this.mAnimationHandler.removeCallbacksAndMessages(null);
            this.mAnimationHandler = null;
            this.mAnimationThread.quit();
            this.mAnimationThread = null;
        }
    }

    public void resetAllVanish(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Handler handler = this.mAnimationHandler;
        if (handler == null) {
            Slog.d(TAG, "reset vanish not initial over");
            this.mAlreadyUp = true;
            return;
        }
        OplusDragTaskFullAnimation$$ExternalSyntheticLambda0 oplusDragTaskFullAnimation$$ExternalSyntheticLambda0 = new OplusDragTaskFullAnimation$$ExternalSyntheticLambda0(0);
        oplusDragTaskFullAnimation$$ExternalSyntheticLambda0.f$0 = this;
        oplusDragTaskFullAnimation$$ExternalSyntheticLambda0.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        handler.post(oplusDragTaskFullAnimation$$ExternalSyntheticLambda0);
    }

    public void restoreFullScreen() {
        this.mAnimationTransaction.setPosition(this.mFullTaskLeash, 0.0f, 0.0f).setScale(this.mFullTaskLeash, 1.0f, 1.0f).setAlpha(this.mFullTaskLeash, 1.0f);
        resetAll(this.mAnimationTransaction, false);
    }

    public void sendStateMessage(int i, int i2, int i3) {
        Message messageObtainMessage = this.mAnimationHandler.obtainMessage();
        messageObtainMessage.what = i;
        messageObtainMessage.obj = new Point(i2, i3);
        KeyguardService$$ExternalSyntheticOutline0.m(i, "sendStateMessage:", TAG);
        this.mAnimationHandler.sendMessage(messageObtainMessage);
    }

    public void setState(int i) {
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setState:", " caller:");
        sbM.append(Debug.getCallers(4));
        Log.d(TAG, sbM.toString());
        synchronized (this.mLock) {
            this.mState = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startFlexibleWindowDragOver(int r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.fullscreen.OplusDragTaskFullAnimation.startFlexibleWindowDragOver(int, boolean):void");
    }

    public void startNextAnimation() {
        this.mCancelCurrentAnimation = false;
        Animator animatorClone = this.mNextTransferAnimation.clone();
        this.mCurrentTransferAnimation = animatorClone;
        this.mNextTransferAnimation = null;
        animatorClone.start();
    }

    public void updateTaskInfo(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, boolean z) {
        this.mContext = context;
        this.mTaskInfo = runningTaskInfo;
        this.mFullTask = surfaceControl;
        this.mLongPress = z;
        this.mBackColor = OplusFlexibleWindowAnimationUtils.getBackColor(context.getResources().getConfiguration().uiMode);
    }
}
