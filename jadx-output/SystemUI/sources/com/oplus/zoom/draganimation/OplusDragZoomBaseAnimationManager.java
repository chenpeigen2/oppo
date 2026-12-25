package com.oplus.zoom.draganimation;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.GraphicBuffer;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.provider.Settings;
import android.util.Slog;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.splitscreen.OplusMultiWindowUtils;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.zoomstate.ZoomStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusDragZoomBaseAnimationManager {
    protected static final int ANIMATION_DURATION = 150;
    protected static final float BLUR_RADIUS_WALLPAPER_RATIO = 0.1f;
    protected static final float CORNER_RADIUS = 66.0f;
    protected static final int DIM_HIDE_ALPHA = 0;
    protected static final int DIM_SHOW_ALPHA = 1;
    protected static final int DIVISION_EQUAL = 2;
    protected static final int GAP_LAYER_1 = 1;
    protected static final int GAP_LAYER_2 = 2;
    protected static final int GAP_LAYER_3 = 3;
    protected static final int GAP_LAYER_4 = 4;
    private static final int INITIAL_DRAGSTATE = -1;
    public static final int INITIAL_STATE = 0;
    protected static final int INVALID_TASK_ID = -1;
    protected static final int MSG_FINISH_GESTURE_ANIMATION = 2;
    protected static final int MSG_START_GESTURE_ANIMATION = 0;
    protected static final int MSG_TRANSFER_STATE = 1;
    protected static final int NOT_REMIND = 1;
    public static final int PREPARE_OVER_STATE = 2;
    public static final int PREPARE_STATE = 1;
    protected static final int RELATIVE_LAYER = 1;
    private static final String REMIND_MODE = "remind_mode";
    protected static final float SCALE_INITAL = 1.0f;
    protected static final int SPLIT_BOTTOM_STATE = 19;
    protected static final float SPLIT_CHILD_CORNER_RADIUS = 88.0f;
    protected static final float SPLIT_DIM_ALPHA = 0.5f;
    protected static final int SPLIT_LEFT_STATE = 13;
    protected static final int SPLIT_RIGHT_STATE = 15;
    protected static final int SPLIT_TOP_STATE = 17;
    private static final int STATE_NOT_SUPPORT = 1;
    private static final int STATE_SUPPORT = 0;
    private static final String TAG = "OplusDragZoomBaseAnimationManager";
    protected static final float TOTAL_DIM_ALPHA = 0.5f;
    protected static final int TO_SPLIT_BOTTOM_STATE = 20;
    protected static final int TO_SPLIT_DELAY = 300;
    protected static final int TO_SPLIT_LEFT_STATE = 14;
    protected static final int TO_SPLIT_RIGHT_STATE = 16;
    protected static final int TO_SPLIT_TOP_STATE = 18;
    protected static final int TO_ZOOM_NO_REMIND_STATE = 4;
    protected static final int TO_ZOOM_REMIND_BOTTOM_STATE = 12;
    protected static final int TO_ZOOM_REMIND_LEFT_STATE = 6;
    protected static final int TO_ZOOM_REMIND_RIGHT_STATE = 8;
    protected static final int TO_ZOOM_REMIND_TOP_STATE = 10;
    protected static final int TRANSFER_ANIMATION_DURATION = 200;
    protected static final float TRANSFER_ANIMATION_PROGRESS = 1.0f;
    protected static final float ZOOM_CORNER_RADIUS = 61.0f;
    protected static final int ZOOM_NO_REMIND_STATE = 3;
    protected static final int ZOOM_REMIND_BOTTOM_STATE = 11;
    protected static final int ZOOM_REMIND_LEFT_STATE = 5;
    protected static final int ZOOM_REMIND_RIGHT_STATE = 7;
    protected static final int ZOOM_REMIND_TOP_STATE = 9;
    protected boolean mAllReadyInHotArea;
    protected int mBottomDistance;
    protected Context mContext;
    protected DisplayLayout mDisplayLayout;
    protected int mDividerSize;
    protected Handler mHandler;
    protected int mLeftDistance;
    protected OplusDragZoomAnimationStateRecorder mRecorder;
    protected int mRemindBootomDistance;
    protected int mRemindLeftDistance;
    protected int mRemindRightDistance;
    protected int mRemindTopDistance;
    protected int mRightDistance;
    protected int mScreenHeight;
    protected boolean mScreenVerticalState;
    protected int mScreenWidth;
    protected SplitScreenController mSplitScreenController;
    protected int mStableSplitHeight;
    protected int mStableSplitWidth;
    protected ZoomStateManager mStateManager;
    protected int mTopDistance;
    protected int mTotalShift;
    protected final SurfaceControl.Transaction mAnimationTransaction = new SurfaceControl.Transaction();
    protected SurfaceSession mSurfaceSession = new SurfaceSession();
    protected boolean mAlreadyAnalysisSplitEnable = false;
    private boolean mSplitEnable = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class OplusDragZoomAnimationStateRecorder {
        protected int mCurrentAnimationState;
        protected float mCurrentZoomDimAlpha;
        protected float mCurrentZoomDimScale;
        protected SurfaceControl mDragFullSurface;
        protected SurfaceControl mDragZoomSurface;
        protected SurfaceControl mFullDimSurface;
        protected SurfaceControl mFullSurface;
        protected float mInitialZoomScale;
        protected int mLeftPosition;
        protected SurfaceControl mMainDimSurface;
        protected SurfaceControl mMainSurface;
        protected SurfaceControl mMainTopLeashSurface;
        protected SurfaceControl mMainTopSurface;
        protected ActivityManager.RunningTaskInfo mMainTopTaskInfo;
        protected int mOriginalDiffX;
        protected int mOriginalDiffY;
        protected int mRightPosition;
        protected SurfaceControl mSideDimSurface;
        protected SurfaceControl mSideSurface;
        protected SurfaceControl mSideTopLeashSurface;
        protected SurfaceControl mSideTopSurface;
        protected ActivityManager.RunningTaskInfo mSideTopTaskInfo;
        protected SurfaceControl mTargetDimSurface;
        protected SurfaceControl mTargetLeashSurface;
        protected SurfaceControl mTargetSurface;
        protected SurfaceControl mTotalAinmationSurface;
        protected SurfaceControl mTotalDimSurface;
        protected SurfaceControl mZoomDimSurface;
        protected float mZoomScale;
        protected SurfaceControl mZoomTopSurface;
        protected boolean mIsSplitMode = false;
        protected boolean mIsSideOnLeftOrTop = false;
        protected boolean mEndDrag = true;
        protected boolean mLastMoveToSplit = false;
        protected int mMoveOverMode = -1;
        protected boolean mFinishGestureAnimation = false;
        protected int mZoomTopTaskId = -1;
        protected Rect mInitialZoomCrop = new Rect();
        protected Rect mCurrentZoomDimCrop = new Rect();
        protected int mFullTaskId = -1;
        protected Rect mInitialFullCrop = new Rect();
        protected Rect mCurrentFullCrop = new Rect();
        protected Rect mCurrentFullDimCrop = new Rect();
        protected Rect mFullLeftCrop = new Rect();
        protected Rect mFullRightCrop = new Rect();
        protected Point mCurrentFullPosition = new Point();
        protected float mCurrentFullCorner = 0.0f;
        protected float mCurrentFullDimAlpha = 0.0f;
        protected int mRootSplitId = -1;
        protected int mSideTopId = -1;
        protected int mMainTopId = -1;
        protected Rect mSideLeashInitialRect = new Rect();
        protected Rect mMainLeashInitialRect = new Rect();
        protected float mSideCurrentCornerRadius = 0.0f;
        protected float mMainCurrentCornerRadius = 0.0f;
        protected Point mCurrentDragPosition = new Point();
        protected Point mCurrentDragSurfacePosition = new Point();
        protected boolean mCancleCurrentAnimation = false;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public class OplusDragZoomAnimationOperation {
            protected ValueAnimator mCurrentTransferAnimation;
            protected ValueAnimator mNextTransferAnimation;
            protected OplusDragZoomAnimationStateRecorder mZoomAnimationStateRecorder;

            public OplusDragZoomAnimationOperation(OplusDragZoomAnimationStateRecorder oplusDragZoomAnimationStateRecorder) {
                this.mZoomAnimationStateRecorder = oplusDragZoomAnimationStateRecorder;
            }

            public void cancleCurrentAnimation() {
                if (isCurrentAnimationRun()) {
                    this.mCurrentTransferAnimation.cancel();
                }
                this.mCurrentTransferAnimation = null;
            }

            public boolean isCurrentAnimationRun() {
                ValueAnimator valueAnimator = this.mCurrentTransferAnimation;
                if (valueAnimator != null) {
                    return valueAnimator.isStarted() || this.mCurrentTransferAnimation.isRunning();
                }
                return false;
            }

            public void startNextAnimation() {
                OplusDragZoomAnimationStateRecorder.this.mCancleCurrentAnimation = false;
                ValueAnimator valueAnimatorClone = this.mNextTransferAnimation.clone();
                this.mCurrentTransferAnimation = valueAnimatorClone;
                this.mNextTransferAnimation = null;
                valueAnimatorClone.start();
            }
        }

        public OplusDragZoomAnimationStateRecorder() {
        }

        private void setCurrentDragSurfacePosition(int i, int i2) {
            this.mCurrentDragSurfacePosition.set(i, i2);
        }

        public void adjustDimPosition(SurfaceControl surfaceControl, float f, float f2, Rect rect, Rect rect2, Rect rect3, SurfaceControl.Transaction transaction) {
            transaction.setPosition(surfaceControl, ((((rect3.width() * f2) - ((rect.width() * f) * f2)) / 2.0f) + ((((rect2.right - rect3.right) + (rect2.left - rect3.left)) * f2) / 2.0f)) / f2, ((((rect3.height() * f2) - ((rect.height() * f) * f2)) / 2.0f) + ((((rect2.bottom - rect3.bottom) + (rect2.top - rect3.top)) * f2) / 2.0f)) / f2);
        }

        public void finishDragAnimationUnCheck() {
        }

        public void finishGestureAnimation() {
        }

        public int getCurrentAnimationState() {
            return this.mCurrentAnimationState;
        }

        public boolean getDragState() {
            return this.mEndDrag;
        }

        public void prepareToNormalAnimation() {
        }

        public void prepareTransferAnimation(int i) {
        }

        public void prepareZoomToSplitAnimation() {
        }

        public void recordDownInfo(int i, int i2, float f, Rect rect) {
            this.mCurrentDragPosition.set(i, i2);
            this.mZoomScale = f;
            Point point = this.mCurrentDragPosition;
            int i3 = point.x;
            int i4 = (int) ((i3 - rect.left) / f);
            this.mOriginalDiffX = i4;
            int i5 = point.y;
            int i6 = (int) ((i5 - rect.top) / f);
            this.mOriginalDiffY = i6;
            setCurrentDragSurfacePosition((int) (i3 - (i4 * f)), (int) (i5 - (i6 * f)));
        }

        public void resetAllState() {
        }

        public void resetAnimationSurface() {
        }

        public void setAnimationState(int i) {
            Slog.d(OplusDragZoomBaseAnimationManager.TAG, "transfer to:" + i);
            int i2 = i + 1;
            this.mCurrentAnimationState = i2;
            prepareTransferAnimation(i2);
        }

        public void setCurrentAnimationState(int i) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "setCurrentAnimationState: ", OplusDragZoomBaseAnimationManager.TAG);
            this.mCurrentAnimationState = i;
        }

        public void setDragState(boolean z) {
            this.mEndDrag = z;
        }

        public void setMovePosition(int i, int i2) {
            this.mCurrentDragPosition.set(i, i2);
            float f = this.mCurrentDragPosition.x;
            float f2 = this.mOriginalDiffX;
            float f3 = this.mZoomScale;
            setCurrentDragSurfacePosition((int) (f - (f2 * f3)), (int) (r3.y - (this.mOriginalDiffY * f3)));
        }

        public void startGestureAnimation() {
        }

        public void transferToNormal(int i) {
        }

        public void transferToSplit(int i) {
        }

        public void transferToState(int i) {
            int i2 = this.mCurrentAnimationState;
            if (i2 == i || i2 == i + 1) {
                return;
            }
            setAnimationState(i);
        }

        public void vibrateWidthSpecilEffect(int i) {
            ZoomUtil.performHapticFeedback(OplusDragZoomBaseAnimationManager.this.mContext, i, true);
        }
    }

    public OplusDragZoomBaseAnimationManager(Context context, ZoomStateManager zoomStateManager, SplitScreenController splitScreenController) {
        this.mContext = context;
        boolean z = Settings.Secure.getInt(context.getContentResolver(), REMIND_MODE, 0) == 0;
        OplusZoomAnimationControlThread.getInstance();
        OplusZoomAnimationControlThread.setRemindMode(z);
        this.mStateManager = zoomStateManager;
        this.mSplitScreenController = splitScreenController;
        this.mDividerSize = DividerUtils.getDividerSize(this.mContext.getResources());
    }

    public static String getTopAppPackageName(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName component = runningTaskInfo.topActivity;
        if (component == null) {
            component = runningTaskInfo.baseIntent.getComponent();
        }
        if (component != null) {
            return component.getPackageName();
        }
        return null;
    }

    public boolean allowEnterSplitMode() {
        if (this.mAlreadyAnalysisSplitEnable) {
            return this.mSplitEnable;
        }
        try {
            ZoomStateManager zoomStateManager = this.mStateManager;
            ActivityManager.RunningTaskInfo childTaskInfo = zoomStateManager.getChildTaskInfo(zoomStateManager.getTopVisibleTaskId());
            if ((childTaskInfo != null ? !SplitToggleHelper.getInstance().isSplitScreenAvailable(0, childTaskInfo, true) ? 1 : 0 : -1) != 0) {
                this.mAlreadyAnalysisSplitEnable = true;
                this.mSplitEnable = false;
                return false;
            }
            SplitToggleHelper.getInstance().getClass();
            ActivityManager.RunningTaskInfo visibleStandardFullscreenTaskInfo = this.mSplitScreenController.getVisibleStandardFullscreenTaskInfo();
            if (visibleStandardFullscreenTaskInfo == null) {
                visibleStandardFullscreenTaskInfo = this.mSplitScreenController.getCompactModeTaskInfo();
            }
            if (visibleStandardFullscreenTaskInfo != null && visibleStandardFullscreenTaskInfo.isVisible && SplitToggleHelper.getInstance().isSplitScreenAvailable(0, visibleStandardFullscreenTaskInfo, true)) {
                this.mAlreadyAnalysisSplitEnable = true;
                this.mSplitEnable = true;
                return true;
            }
            this.mAlreadyAnalysisSplitEnable = true;
            this.mSplitEnable = false;
            return false;
        } catch (Exception e) {
            Slog.e(TAG, "judge split mode error :" + e);
            this.mAlreadyAnalysisSplitEnable = true;
            this.mSplitEnable = false;
            return false;
        }
    }

    public boolean getLastDragToSplit() {
        return this.mRecorder.mLastMoveToSplit;
    }

    public OplusDragZoomAnimationStateRecorder getZoomAnimationStateRecorder() {
        return this.mRecorder;
    }

    public void handleEvent(MotionEvent motionEvent) {
    }

    public void handleUpEvent(int i, int i2) {
    }

    public void initDimSurfaceBuffer(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, int i2, int i3) {
        Picture picture = new Picture();
        picture.beginRecording(i, i2).drawColor(i3);
        picture.endRecording();
        transaction.setBuffer(surfaceControl, GraphicBuffer.createFromHardwareBuffer(Bitmap.createBitmap(picture).getHardwareBuffer()));
        transaction.setColorSpace(surfaceControl, ColorSpace.get(ColorSpace.Named.SRGB));
    }

    public void initDisplayInfo(int i, int i2) {
        DisplayLayout displayLayout = ZoomDisplayController.getInstance().getDisplayLayout();
        this.mDisplayLayout = displayLayout;
        this.mScreenWidth = displayLayout.width();
        int iHeight = this.mDisplayLayout.height();
        this.mScreenHeight = iHeight;
        this.mScreenVerticalState = iHeight > this.mScreenWidth;
        this.mRecorder.recordDownInfo(i, i2, this.mStateManager.getCurrentScale(), this.mStateManager.getCurrentScaleRect());
    }

    public boolean initIconDimSurface(SurfaceControl.Transaction transaction, int i, int i2, SurfaceControl surfaceControl, String str, int i3, boolean z) throws PackageManager.NameNotFoundException {
        Bitmap defaultPackageIcon = OplusMultiWindowUtils.getDefaultPackageIcon(this.mContext, str);
        if (defaultPackageIcon == null) {
            return false;
        }
        int width = defaultPackageIcon.getWidth();
        int height = defaultPackageIcon.getHeight();
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i, i2);
        if (z) {
            if ((i3 & 32) != 0) {
                canvasBeginRecording.drawColor(-9868951);
            } else {
                canvasBeginRecording.drawColor(-1);
            }
        } else if ((i3 & 32) != 0) {
            canvasBeginRecording.drawColor(-15792374);
        } else {
            canvasBeginRecording.drawColor(-984843);
        }
        canvasBeginRecording.drawBitmap(defaultPackageIcon, (i - width) / 2, (i2 - height) / 2, (Paint) null);
        picture.endRecording();
        transaction.setBuffer(surfaceControl, GraphicBuffer.createFromHardwareBuffer(Bitmap.createBitmap(picture).getHardwareBuffer()));
        transaction.setColorSpace(surfaceControl, ColorSpace.get(ColorSpace.Named.SRGB));
        return true;
    }

    public boolean isInChangeState() {
        return false;
    }

    public boolean isInRemindMode() {
        OplusZoomAnimationControlThread.getInstance();
        return OplusZoomAnimationControlThread.getRemindMode();
    }

    public void setRemindMode(int i) {
        KeyguardService$$ExternalSyntheticOutline0.m(i, "setRemindMode:", TAG);
        Settings.Secure.putInt(this.mContext.getContentResolver(), REMIND_MODE, i);
        OplusZoomAnimationControlThread.getInstance();
        OplusZoomAnimationControlThread.setRemindMode(i == 0);
    }
}
