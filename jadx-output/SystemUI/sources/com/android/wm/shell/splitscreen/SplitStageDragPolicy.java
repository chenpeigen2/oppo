package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.GraphicBuffer;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellMainThread;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;
import com.oplus.splitscreen.SplitScreenVibrator;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.util.LogUtil;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.util.ArrayList;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class SplitStageDragPolicy implements OplusDragSplitAnimationManager.DragLeashHandler {
    private static final float BACK_ALPHA = 0.5f;
    private static final float BLUR_RADIUS_RATIO = 0.1f;
    private static final int CROP_ANIMATION_DURATION = 200;
    private static final int DIM_ANIMATION_DURATION = 400;
    private static final int DIM_HIDE_ALPHA = 0;
    private static final int DIM_SHOW_ALPHA = 1;
    private static final int DIVISION_EQUAL = 2;
    private static final int NON_ANIMATION = 0;
    private static final int PREPARE_ANIMATION = 1;
    private static final int READY_ANIMATION = 2;
    private static final int RELATIVE_LAYER = 1;
    public static final float SPLIT_CORNERRADIUS = 40.0f;
    private static final String TAG = "SplitStageDragPolicy";
    private OplusDragSplitAnimationManager mAnimationManager;
    private SurfaceControl mBackSurface;
    private Context mContext;
    private ValueAnimator mCurrentTransferAnimation;
    private final Rect mDisplayBounds;
    private int mHeight;
    private SurfaceControl mMotionDimLeash;
    private final StageTaskListener mMotionStage;
    private SurfaceControl mMotionStageLeash;
    private final Rect mMotionStageStartBounds;
    private final SplitMotionTaskPositioner mMotionTaskPositioner;
    private ValueAnimator mNextTransferAnimation;
    private SurfaceControl mNonDragTopTaskSurface;
    private SurfaceControl mNonMotionDimLeash;
    private final StageTaskListener mNonMotionStage;
    private SurfaceControl mNonMotionStageLeash;
    private final Rect mNonMotionStageStartBounds;
    private final SplitDragHandler mSplitDragHandler;
    private final Supplier<SplitLayout> mSplitLayoutSupplier;
    private LinearmotorVibrator mVibrator;
    private int mWidth;
    private Rect mZoomCrop;
    private Rect mZoomRect;
    private float mZoomScale;
    private SurfaceControl mZoomTaskLeash;
    private SurfaceControl mZoomTaskSurface;
    private final SurfaceSession mSurfaceSession = new SurfaceSession();
    private final SurfaceControl.Transaction mAnimationTransaction = new SurfaceControl.Transaction();
    private int mDragAnimationState = 0;
    private PointF mInitialOffset = new PointF();
    private boolean mCancleCurrentAnimation = false;
    private Rect mInitialMotionStageStartCrop = new Rect();
    private ArrayList<Integer> mMaintainStateList = new ArrayList<>();
    private boolean mIsChildSurfaceValid = true;
    private boolean mAlreadyHandleUpEvent = false;
    private boolean mIsDimAnimating = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SplitDragHandler {
        default void attachToDisplayArea(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        }

        default void attachToSplitContainerLayer(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        }

        default void cancelDividerFadeAnimator() {
        }

        default SurfaceControl getSurfaceForTask(int i) {
            return null;
        }

        default SurfaceControl getZoomTaskSurface() {
            return null;
        }

        default void maintainSplitToZoomTaskState(int i, boolean z) {
        }

        default void notifySplitDragAnimationEnd(boolean z) {
        }

        default void notifySplitDragAnimationStart(boolean z) {
        }

        default void resetDragState() {
        }

        default void runInSync(SyncTransactionQueue.TransactionRunnable transactionRunnable) {
        }

        default void setAnimationState(boolean z) {
        }

        default void setDividerShown(boolean z, SurfaceControl.Transaction transaction) {
        }

        default void setWallpaperVisible(boolean z) {
        }

        default void swapSplitStages(StageTaskListener stageTaskListener, Rect rect, Rect rect2) {
        }

        default void switchToZoom(StageTaskListener stageTaskListener, Rect rect, float f) {
        }
    }

    public SplitStageDragPolicy(Context context, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, Rect rect, Rect rect2, Supplier<SplitLayout> supplier, SplitDragHandler splitDragHandler) {
        this.mContext = context;
        this.mMotionTaskPositioner = new SplitMotionTaskPositioner(context);
        this.mSplitLayoutSupplier = supplier;
        this.mMotionStage = stageTaskListener;
        this.mNonMotionStage = stageTaskListener2;
        this.mMotionStageStartBounds = rect;
        this.mInitialMotionStageStartCrop.set(rect);
        this.mInitialMotionStageStartCrop.offsetTo(0, 0);
        this.mNonMotionStageStartBounds = rect2;
        Rect rect3 = new Rect();
        this.mDisplayBounds = rect3;
        rect3.union(rect);
        rect3.union(rect2);
        this.mSplitDragHandler = splitDragHandler;
        initZoomParams(rect3);
        this.mAnimationManager = new OplusDragSplitAnimationManager(this);
        this.mVibrator = (LinearmotorVibrator) this.mContext.getSystemService("linearmotor");
    }

    private void adjustAnimationLayerForSplitToZoom(Rect rect, float f) {
        SurfaceControl surfaceForTask = this.mSplitDragHandler.getSurfaceForTask(this.mMotionStage.getTopVisibleChildTaskId());
        SurfaceControl surfaceControl = this.mNonDragTopTaskSurface;
        if (surfaceControl == null || !surfaceControl.isValid() || surfaceForTask == null || !surfaceForTask.isValid()) {
            Log.d(TAG, "##### child surface is invalid");
            this.mIsChildSurfaceValid = false;
            resetDragAnimation(3);
        } else {
            this.mSplitDragHandler.attachToDisplayArea(this.mNonDragTopTaskSurface, this.mAnimationTransaction);
            this.mSplitDragHandler.attachToDisplayArea(surfaceForTask, this.mAnimationTransaction);
            this.mAnimationTransaction.setLayer(this.mNonDragTopTaskSurface, SplitLayout.RESTING_DIM_LAYER).setLayer(this.mMotionStageLeash, Integer.MAX_VALUE).setWindowCrop(this.mNonDragTopTaskSurface, this.mWidth, this.mHeight).reparent(this.mNonMotionDimLeash, this.mNonDragTopTaskSurface).setPosition(this.mMotionStageLeash, rect.left, rect.top).setMatrix(this.mMotionStageLeash, f, 0.0f, 0.0f, f).setWindowCrop(this.mMotionStageLeash, rect.width(), rect.height()).setCornerRadius(this.mMotionStageLeash, 40.0f).setPosition(surfaceForTask, rect.left, rect.top).setMatrix(surfaceForTask, f, 0.0f, 0.0f, f).setWindowCrop(surfaceForTask, rect.width(), rect.height()).setCornerRadius(surfaceForTask, 40.0f).apply();
        }
    }

    private void adjustAnimationLayerForSplitToZoomOnFoldDevice(Rect rect, Rect rect2, float f) {
        SurfaceControl surfaceForTask = this.mSplitDragHandler.getSurfaceForTask(this.mMotionStage.getTopVisibleChildTaskId());
        SurfaceControl surfaceControl = this.mNonDragTopTaskSurface;
        if (surfaceControl == null || !surfaceControl.isValid() || surfaceForTask == null || !surfaceForTask.isValid()) {
            Log.d(TAG, "##### child surface is invalid");
            this.mIsChildSurfaceValid = false;
            resetDragAnimation(3);
        } else {
            this.mSplitDragHandler.attachToDisplayArea(this.mNonDragTopTaskSurface, this.mAnimationTransaction);
            this.mSplitDragHandler.attachToDisplayArea(surfaceForTask, this.mAnimationTransaction);
            this.mAnimationTransaction.setLayer(this.mNonDragTopTaskSurface, SplitLayout.RESTING_DIM_LAYER).setLayer(surfaceForTask, Integer.MAX_VALUE).setLayer(this.mNonMotionStageLeash, 0).setLayer(this.mMotionStageLeash, 0).setWindowCrop(this.mNonDragTopTaskSurface, this.mWidth, this.mHeight).reparent(this.mNonMotionDimLeash, this.mNonDragTopTaskSurface).setPosition(surfaceForTask, rect2.left, rect2.top).setMatrix(surfaceForTask, f, 0.0f, 0.0f, f).setWindowCrop(surfaceForTask, rect).setCornerRadius(surfaceForTask, 40.0f).reparent(this.mMotionDimLeash, surfaceForTask).apply();
        }
    }

    private void adjustDimLayerPosition(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, int i, int i2) {
        transaction.setPosition(surfaceControl, (rect.width() - i) / 2, (rect.height() - i2) / 2);
    }

    private boolean createDimLeash(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(this.mSurfaceSession).setParent(this.mMotionStageLeash).setBufferSize(this.mWidth, this.mHeight).setFormat(-3).setName("drag-dim:" + this.mMotionStage.mRootTaskInfo.taskId).setCallsite("createDimLeash").setHidden(false).build();
        this.mMotionDimLeash = surfaceControlBuild;
        if (!initIconDimSurface(transaction, this.mWidth, this.mHeight, surfaceControlBuild, getTopAppPackageName(this.mMotionStage.mRootTaskInfo), this.mContext.getResources().getConfiguration().uiMode, true)) {
            return false;
        }
        transaction.setLayer(this.mMotionDimLeash, Integer.MAX_VALUE).setAlpha(this.mMotionDimLeash, 0.0f);
        SurfaceControl surfaceControlBuild2 = new SurfaceControl.Builder(this.mSurfaceSession).setParent(this.mNonMotionStageLeash).setBufferSize(this.mWidth, this.mHeight).setFormat(-3).setName("drag-dim:" + this.mNonMotionStage.mRootTaskInfo.taskId).setCallsite("createDimLeash").setHidden(false).build();
        this.mNonMotionDimLeash = surfaceControlBuild2;
        if (!initIconDimSurface(transaction, this.mWidth, this.mHeight, surfaceControlBuild2, getTopAppPackageName(this.mNonMotionStage.mRootTaskInfo), this.mContext.getResources().getConfiguration().uiMode, false)) {
            return false;
        }
        transaction.setLayer(this.mNonMotionDimLeash, Integer.MAX_VALUE).setAlpha(this.mNonMotionDimLeash, 0.0f);
        int i = this.mHeight;
        int i2 = this.mWidth;
        int i3 = (int) ((i > i2 ? i : i2) * 0.1f);
        SurfaceControl surfaceControlBuild3 = new SurfaceControl.Builder(this.mSurfaceSession).setName("backSurface").setHidden(false).setBufferSize(this.mWidth, this.mHeight).setFormat(-3).setCallsite("createDimLeash").build();
        this.mBackSurface = surfaceControlBuild3;
        this.mSplitDragHandler.attachToDisplayArea(surfaceControlBuild3, transaction);
        transaction.setLayer(this.mBackSurface, 0).show(this.mBackSurface).setPosition(this.mBackSurface, 0.0f, 0.0f).setBackgroundBlurRadius(this.mBackSurface, i3).setAlpha(this.mBackSurface, 0.5f);
        initBackSurfaceBuffer(transaction, this.mBackSurface, this.mWidth, this.mHeight);
        return true;
    }

    private void createStageLeash(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(this.mSurfaceSession).setContainerLayer().setName("SplitNonMotionLeash").setHidden(false).setCallsite("createNonMotionStageLeash").build();
        this.mNonMotionStageLeash = surfaceControlBuild;
        this.mSplitDragHandler.attachToDisplayArea(surfaceControlBuild, transaction);
        SurfaceControl.Transaction transactionReparent = transaction.reparent(this.mNonMotionStage.mRootLeash, this.mNonMotionStageLeash);
        SurfaceControl surfaceControl = this.mNonMotionStageLeash;
        Rect rect = this.mNonMotionStageStartBounds;
        transactionReparent.setPosition(surfaceControl, rect.left, rect.top).setPosition(this.mNonMotionStage.mRootLeash, 0.0f, 0.0f).setWindowCrop(this.mNonMotionStageLeash, this.mNonMotionStageStartBounds.width(), this.mNonMotionStageStartBounds.height()).setCornerRadius(this.mNonMotionStageLeash, 40.0f).setLayer(this.mNonMotionStage.mRootLeash, 0).setLayer(this.mNonMotionStageLeash, SplitLayout.RESTING_DIM_LAYER);
        this.mNonDragTopTaskSurface = this.mSplitDragHandler.getSurfaceForTask(this.mNonMotionStage.getTopVisibleChildTaskId());
        SurfaceControl surfaceControlBuild2 = new SurfaceControl.Builder(this.mSurfaceSession).setContainerLayer().setName("SplitMotionLeash").setHidden(false).setCallsite("createMotionStageLeash").build();
        this.mMotionStageLeash = surfaceControlBuild2;
        this.mSplitDragHandler.attachToDisplayArea(surfaceControlBuild2, transaction);
        SurfaceControl.Transaction transactionReparent2 = transaction.reparent(this.mMotionStage.mRootLeash, this.mMotionStageLeash);
        SurfaceControl surfaceControl2 = this.mMotionStageLeash;
        Rect rect2 = this.mMotionStageStartBounds;
        transactionReparent2.setPosition(surfaceControl2, rect2.left, rect2.top).setPosition(this.mMotionStage.mRootLeash, 0.0f, 0.0f).setWindowCrop(this.mMotionStageLeash, this.mMotionStageStartBounds.width(), this.mMotionStageStartBounds.height()).setCornerRadius(this.mMotionStageLeash, 40.0f).setLayer(this.mMotionStage.mRootLeash, 0).setLayer(this.mMotionStageLeash, Integer.MAX_VALUE);
        OplusDragSplitAnimationManager oplusDragSplitAnimationManager = this.mAnimationManager;
        Rect rect3 = this.mMotionStageStartBounds;
        oplusDragSplitAnimationManager.setCurrentDragPosition(rect3.left, rect3.top);
        this.mAnimationManager.setCurrentDragSurfaceScale(1.0f);
        OplusDragSplitAnimationManager oplusDragSplitAnimationManager2 = this.mAnimationManager;
        Rect rect4 = this.mNonMotionStageStartBounds;
        oplusDragSplitAnimationManager2.setCurrentTargetPosition(rect4.left, rect4.top);
    }

    private void createZoomLeash(SurfaceControl.Transaction transaction) {
        SurfaceControl zoomTaskSurface = this.mSplitDragHandler.getZoomTaskSurface();
        this.mZoomTaskSurface = zoomTaskSurface;
        if (zoomTaskSurface == null || !zoomTaskSurface.isValid()) {
            return;
        }
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(this.mSurfaceSession).setContainerLayer().setName("ZoomLeash").setHidden(false).setCallsite("createZoomLeash").build();
        this.mZoomTaskLeash = surfaceControlBuild;
        this.mSplitDragHandler.attachToDisplayArea(surfaceControlBuild, transaction);
        transaction.reparent(this.mZoomTaskSurface, this.mZoomTaskLeash).setPosition(this.mZoomTaskLeash, 0.0f, 0.0f).setLayer(this.mZoomTaskLeash, Integer.MAX_VALUE).setLayer(this.mMotionStageLeash, SplitLayout.RESTING_DIM_LAYER).setLayer(this.mNonMotionStageLeash, 2147483645);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishAnimationUnCheck() {
        switch (this.mAnimationManager.getBeforeUpState()) {
            case 0:
            case 1:
            case 2:
                Log.d(TAG, "### finishAnimationUnCheck NORMAL_STATE");
                resetDragAnimation(1);
                break;
            case 3:
            case 4:
                Log.d(TAG, "### finishAnimationUnCheck ZOOM_STATE");
                if (SplitToggleHelper.getInstance().mIsFoldDevice && !SplitToggleHelper.getInstance().mIsFlipDevice) {
                    prepareToZoomStateOnFoldDevice();
                    break;
                } else {
                    prepareToZoomState();
                    break;
                }
                break;
            case 5:
            case 6:
                Log.d(TAG, "### finishAnimationUnCheck REPLACE_STATE");
                resetDragAnimation(5);
                this.mSplitDragHandler.swapSplitStages(this.mMotionStage, this.mMotionStageStartBounds, this.mNonMotionStageStartBounds);
                vibrateWidthSpecilEffectInner(1);
                break;
        }
    }

    private static String getTopActivityName(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName = runningTaskInfo.topActivity;
        if (componentName != null) {
            return componentName.flattenToShortString();
        }
        Intent intent = runningTaskInfo.baseIntent;
        if (intent == null || intent.getComponent() == null) {
            return null;
        }
        return runningTaskInfo.baseIntent.getComponent().getPackageName();
    }

    private static String getTopAppPackageName(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName component = runningTaskInfo.topActivity;
        if (component == null) {
            component = runningTaskInfo.baseIntent.getComponent();
        }
        if (component != null) {
            return component.getPackageName();
        }
        return null;
    }

    private void initBackSurfaceBuffer(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, int i2) {
        Picture picture = new Picture();
        picture.beginRecording(i, i2).drawColor(-16777216);
        picture.endRecording();
        transaction.setBuffer(surfaceControl, GraphicBuffer.createFromHardwareBuffer(Bitmap.createBitmap(picture).getHardwareBuffer()));
        transaction.setColorSpace(surfaceControl, ColorSpace.get(ColorSpace.Named.SRGB));
    }

    private boolean initIconDimSurface(SurfaceControl.Transaction transaction, int i, int i2, SurfaceControl surfaceControl, String str, int i3, boolean z) throws PackageManager.NameNotFoundException {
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

    private void initZoomParams(Rect rect) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        boolean z = iWidth > iHeight;
        Rect rect2 = new Rect();
        this.mZoomCrop = rect2;
        if (z) {
            this.mZoomScale = 0.6f;
            rect2.set(0, 0, iHeight, (int) (iHeight * 1.45f));
        } else {
            this.mZoomScale = 0.667f;
            rect2.set(0, 0, iWidth, (int) (iWidth * 1.6666666f));
        }
    }

    private boolean initialDragAnimation() {
        if (this.mMotionStageLeash != null && this.mNonMotionStageLeash != null) {
            return false;
        }
        String str = TAG;
        Log.d(str, "initialDragAnimation setWallpaperVisible");
        this.mSplitDragHandler.setWallpaperVisible(true);
        Log.d(str, "initialDragAnimation setWallpaperVisible over");
        createStageLeash(this.mAnimationTransaction);
        if (!createDimLeash(this.mAnimationTransaction)) {
            this.mSplitDragHandler.setWallpaperVisible(false);
            this.mMotionStageLeash = null;
            this.mNonMotionStageLeash = null;
            return false;
        }
        createZoomLeash(this.mAnimationTransaction);
        this.mSplitDragHandler.cancelDividerFadeAnimator();
        this.mSplitDragHandler.setDividerShown(false, this.mAnimationTransaction);
        adjustDimLayerPosition(this.mAnimationTransaction, this.mMotionDimLeash, this.mMotionStageStartBounds, this.mWidth, this.mHeight);
        adjustDimLayerPosition(this.mAnimationTransaction, this.mNonMotionDimLeash, this.mNonMotionStageStartBounds, this.mWidth, this.mHeight);
        this.mAnimationTransaction.apply();
        return true;
    }

    private void prepareToZoomState() {
        int i = (int) (((this.mAnimationManager.getCurrentDragBounds().left - this.mInitialOffset.x) * this.mZoomScale) + this.mAnimationManager.getCurrentMovePosition().x);
        int i2 = (int) (((this.mAnimationManager.getCurrentDragBounds().top - this.mInitialOffset.y) * this.mZoomScale) + this.mAnimationManager.getCurrentMovePosition().y);
        Rect rect = new Rect(this.mZoomRect);
        rect.offsetTo(i, i2);
        String str = TAG;
        StringBuilder sb = new StringBuilder("### zoomInfo zoomCrop: ");
        sb.append(rect);
        sb.append(" zoomScale: ");
        ChildHelper$$ExternalSyntheticOutline0.m(this.mZoomScale, str, sb);
        adjustAnimationLayerForSplitToZoom(rect, this.mZoomScale);
        if (this.mIsChildSurfaceValid) {
            this.mSplitDragHandler.switchToZoom(this.mMotionStage, rect, this.mZoomScale);
        } else {
            this.mIsChildSurfaceValid = true;
        }
    }

    private void prepareToZoomStateOnFoldDevice() {
        int iWidth = (int) (((this.mZoomRect.left - this.mInitialOffset.x) * this.mZoomScale) + this.mAnimationManager.getCurrentMovePosition().x);
        int i = (int) (((this.mZoomRect.top - this.mInitialOffset.y) * this.mZoomScale) + this.mAnimationManager.getCurrentMovePosition().y);
        if (DividerOrientation.isForceHorizontalDivisionMode()) {
            iWidth = (int) (this.mAnimationManager.getCurrentMovePosition().x - ((this.mZoomRect.width() / 2) * this.mZoomScale));
            i = (int) (((this.mZoomRect.top - this.mInitialOffset.y) * this.mZoomScale) + this.mAnimationManager.getCurrentMovePosition().y);
        }
        Rect rect = new Rect(this.mZoomRect);
        rect.offsetTo(iWidth, i);
        Log.d(TAG, "### OnFoldDevice zoomInfo zoomCrop: " + rect + " zoomScale: " + this.mZoomScale);
        Rect rect2 = new Rect();
        boolean zIsForceHorizontalDivisionMode = DividerOrientation.isForceHorizontalDivisionMode();
        OplusDragSplitAnimationManager oplusDragSplitAnimationManager = this.mAnimationManager;
        if (zIsForceHorizontalDivisionMode) {
            Rect currentDragBounds = oplusDragSplitAnimationManager.getCurrentDragBounds();
            int iWidth2 = currentDragBounds.width();
            int iHeight = currentDragBounds.height();
            int i2 = currentDragBounds.top;
            int iWidth3 = (this.mZoomRect.width() - iWidth2) / 2;
            Rect rect3 = new Rect(iWidth3, i2, iWidth2 + iWidth3, iHeight + i2);
            adjustAnimationLayerForSplitToZoomOnFoldDevice(rect3, rect, this.mZoomScale);
            rect2 = rect3;
        } else {
            adjustAnimationLayerForSplitToZoomOnFoldDevice(oplusDragSplitAnimationManager.getCurrentDragBounds(), rect, this.mZoomScale);
        }
        if (!this.mIsChildSurfaceValid) {
            this.mIsChildSurfaceValid = true;
        } else if (DividerOrientation.isForceHorizontalDivisionMode()) {
            startCropAnimationOnFoldDevice(rect2, rect);
        } else {
            startCropAnimationOnFoldDevice(this.mAnimationManager.getCurrentDragBounds(), rect);
        }
    }

    private void recordInitialOffset(SplitControlBarTouchState splitControlBarTouchState) {
        this.mInitialOffset.x = splitControlBarTouchState.getDownTouchPosition().x - this.mMotionStageStartBounds.left;
        this.mInitialOffset.y = splitControlBarTouchState.getDownTouchPosition().y - this.mMotionStageStartBounds.top;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetDragAnimation(int i) {
        this.mSplitDragHandler.setWallpaperVisible(false);
        this.mSplitDragHandler.attachToSplitContainerLayer(this.mNonMotionStage.mRootLeash, this.mAnimationTransaction);
        this.mSplitDragHandler.attachToSplitContainerLayer(this.mMotionStage.mRootLeash, this.mAnimationTransaction);
        this.mAnimationTransaction.remove(this.mMotionDimLeash).remove(this.mMotionStageLeash).remove(this.mNonMotionDimLeash).remove(this.mNonMotionStageLeash).remove(this.mBackSurface);
        SurfaceControl surfaceControl = this.mNonDragTopTaskSurface;
        if (surfaceControl != null && surfaceControl.isValid()) {
            this.mAnimationTransaction.setWindowCrop(this.mNonDragTopTaskSurface, 0, 0);
        }
        if (i == 1 || i == 3) {
            SurfaceControl.Transaction transaction = this.mAnimationTransaction;
            SurfaceControl surfaceControl2 = this.mNonMotionStage.mRootLeash;
            Rect rect = this.mNonMotionStageStartBounds;
            SurfaceControl.Transaction position = transaction.setPosition(surfaceControl2, rect.left, rect.top);
            SurfaceControl surfaceControl3 = this.mMotionStage.mRootLeash;
            Rect rect2 = this.mMotionStageStartBounds;
            position.setPosition(surfaceControl3, rect2.left, rect2.top);
            this.mSplitDragHandler.setDividerShown(true, this.mAnimationTransaction);
        } else if (i == 5) {
            Rect rect3 = this.mMotionStageStartBounds;
            if (rect3.left == 0 && rect3.top == 0) {
                this.mAnimationTransaction.setPosition(this.mNonMotionStage.mRootLeash, 0.0f, 0.0f).setPosition(this.mMotionStage.mRootLeash, this.mWidth - this.mMotionStageStartBounds.width(), this.mHeight - this.mMotionStageStartBounds.height());
            } else {
                this.mAnimationTransaction.setPosition(this.mMotionStage.mRootLeash, 0.0f, 0.0f).setPosition(this.mNonMotionStage.mRootLeash, this.mWidth - this.mNonMotionStageStartBounds.width(), this.mHeight - this.mNonMotionStageStartBounds.height());
            }
        }
        SurfaceControl surfaceControl4 = this.mZoomTaskLeash;
        if (surfaceControl4 != null && surfaceControl4.isValid()) {
            this.mSplitDragHandler.attachToDisplayArea(this.mZoomTaskSurface, this.mAnimationTransaction);
            this.mAnimationTransaction.remove(this.mZoomTaskLeash);
        }
        this.mAnimationTransaction.apply();
        this.mAnimationManager.resetDragState();
        this.mAnimationManager = null;
        int size = this.mMaintainStateList.size() - 1;
        while (true) {
            SplitDragHandler splitDragHandler = this.mSplitDragHandler;
            if (size < 0) {
                splitDragHandler.resetDragState();
                return;
            }
            splitDragHandler.maintainSplitToZoomTaskState(this.mMaintainStateList.get(size).intValue(), false);
            Log.d(TAG, "unmaintain task:" + this.mMaintainStateList.get(size));
            size += -1;
        }
    }

    private void startCropAnimationOnFoldDevice(final Rect rect, final Rect rect2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final SurfaceControl surfaceForTask = this.mSplitDragHandler.getSurfaceForTask(this.mMotionStage.getTopVisibleChildTaskId());
        final Rect rect3 = new Rect();
        final Rect rect4 = new Rect(0, 0, rect2.width(), rect2.height());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.splitscreen.SplitStageDragPolicy.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Rect rect5 = rect4;
                int i = rect5.left;
                Rect rect6 = rect;
                int i2 = (int) (((i - r3) * fFloatValue) + rect6.left);
                int i3 = rect5.top;
                int i4 = (int) (((i3 - r4) * fFloatValue) + rect6.top);
                int i5 = rect5.right;
                int i6 = (int) (((i5 - r5) * fFloatValue) + rect6.right);
                int i7 = rect5.bottom;
                rect3.set(i2, i4, i6, (int) (((i7 - r2) * fFloatValue) + rect6.bottom));
                SplitStageDragPolicy.this.mAnimationTransaction.setWindowCrop(surfaceForTask, rect3).setPosition(SplitStageDragPolicy.this.mMotionDimLeash, (int) ((((SplitStageDragPolicy.this.mInitialMotionStageStartCrop.width() - ((1.0f / SplitStageDragPolicy.this.mZoomScale) * SplitStageDragPolicy.this.mWidth)) + (i2 - SplitStageDragPolicy.this.mInitialMotionStageStartCrop.left)) + (i6 - SplitStageDragPolicy.this.mInitialMotionStageStartCrop.right)) / 2.0f), (int) ((((SplitStageDragPolicy.this.mInitialMotionStageStartCrop.height() - ((1.0f / SplitStageDragPolicy.this.mZoomScale) * SplitStageDragPolicy.this.mHeight)) + (i4 - SplitStageDragPolicy.this.mInitialMotionStageStartCrop.top)) + (r8 - SplitStageDragPolicy.this.mInitialMotionStageStartCrop.bottom)) / 2.0f)).apply();
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.SplitStageDragPolicy.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Log.d(SplitStageDragPolicy.TAG, "##### cropAnimation cancel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Log.d(SplitStageDragPolicy.TAG, "##### cropAnimation over");
                SplitStageDragPolicy.this.mSplitDragHandler.switchToZoom(SplitStageDragPolicy.this.mMotionStage, rect2, SplitStageDragPolicy.this.mZoomScale);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Log.d(SplitStageDragPolicy.TAG, "##### cropAnimation start");
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startDimAnimation() {
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.splitscreen.SplitStageDragPolicy.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (!SplitStageDragPolicy.this.mMotionDimLeash.isValid() || !SplitStageDragPolicy.this.mNonMotionDimLeash.isValid()) {
                    valueAnimatorOfFloat.cancel();
                    return;
                }
                float fFloatValue = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                SplitStageDragPolicy.this.mAnimationTransaction.setAlpha(SplitStageDragPolicy.this.mMotionDimLeash, fFloatValue).setAlpha(SplitStageDragPolicy.this.mNonMotionDimLeash, fFloatValue).apply();
            }
        });
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.SplitStageDragPolicy.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Log.d(SplitStageDragPolicy.TAG, "##### dimAnimation cancel");
                SplitStageDragPolicy.this.mIsDimAnimating = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Log.d(SplitStageDragPolicy.TAG, "##### dimAnimation over");
                if (SplitStageDragPolicy.this.mMotionDimLeash.isValid() && SplitStageDragPolicy.this.mNonMotionDimLeash.isValid()) {
                    SplitStageDragPolicy.this.resetDragAnimation(3);
                }
                SplitStageDragPolicy.this.mIsDimAnimating = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Log.d(SplitStageDragPolicy.TAG, "##### dimAnimation start");
                SplitStageDragPolicy.this.mIsDimAnimating = true;
            }
        });
        valueAnimatorOfFloat.start();
    }

    private void startNextAnimation() {
        this.mCancleCurrentAnimation = false;
        ValueAnimator valueAnimatorClone = this.mNextTransferAnimation.clone();
        this.mCurrentTransferAnimation = valueAnimatorClone;
        this.mNextTransferAnimation = null;
        valueAnimatorClone.start();
    }

    private void vibrateWidthSpecilEffectInner(int i) {
        Context context = this.mContext;
        try {
            if (Settings.System.getIntForUser(context.getContentResolver(), CommonSettingsValueProxy.KEY_HAPTIC_FEEDBACK, 0, -2) == 0) {
                LogUtil.debugD("SplitScreenVibrator", "vibrateEffectId failed, reason=hapticsDisabled");
                return;
            }
            if (!OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.vibrator_lmvibrator")) {
                ((Vibrator) context.getSystemService(Vibrator.class)).vibrate(VibrationEffect.createWaveform(SplitScreenVibrator.VIBRATER_ONCE, -1));
                LogUtil.debugD("SplitScreenVibrator", "vibrateEffectId  SUCCESS but not lmvibrator");
                return;
            }
            LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) context.getSystemService("linearmotor");
            WaveformEffect waveformEffectBuild = new WaveformEffect.Builder().setEffectType(i).setAsynchronous(true).build();
            if (linearmotorVibrator != null && waveformEffectBuild != null) {
                LogUtil.debugD("SplitScreenVibrator", "vibrateEffectId  SUCCESS  effectId=" + i);
                linearmotorVibrator.vibrate(waveformEffectBuild);
                return;
            }
            LogUtil.debugD("SplitScreenVibrator", "vibrateEffectId failed,reason=Parameter vibrator=" + linearmotorVibrator + ",effect=" + waveformEffectBuild);
        } catch (Exception e) {
            LogUtil.debugD("SplitScreenVibrator", "vibrateEffectId failed,reason=Exception ");
            e.printStackTrace();
        }
    }

    @Override // com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager.DragLeashHandler
    public void cancleCurrentAnimation() {
        if (isCurrentAnimationRun()) {
            this.mCurrentTransferAnimation.cancel();
        }
        this.mCurrentTransferAnimation = null;
    }

    public void cleanMaintainSplitToZoomTaskStateUncheck() {
        for (int size = this.mMaintainStateList.size() - 1; size >= 0; size += -1) {
            this.mSplitDragHandler.maintainSplitToZoomTaskState(this.mMaintainStateList.get(size).intValue(), false);
            Log.d(TAG, "cleanMaintainSplitToZoomTaskStateUncheck:" + this.mMaintainStateList.get(size));
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        SurfaceControl surfaceControl = this.mMotionDimLeash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.hide(this.mMotionDimLeash);
        }
        SurfaceControl surfaceControl2 = this.mMotionStageLeash;
        if (surfaceControl2 != null && surfaceControl2.isValid()) {
            transaction.hide(this.mMotionStageLeash);
        }
        SurfaceControl surfaceControl3 = this.mNonMotionStageLeash;
        if (surfaceControl3 != null && surfaceControl3.isValid()) {
            transaction.hide(this.mNonMotionStageLeash);
        }
        SurfaceControl surfaceControl4 = this.mBackSurface;
        if (surfaceControl4 != null && surfaceControl4.isValid()) {
            transaction.hide(this.mBackSurface);
        }
        transaction.apply();
    }

    @Override // com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager.DragLeashHandler
    public void finishAnimation() {
        if (isCurrentAnimationRun()) {
            return;
        }
        finishAnimationUnCheck();
    }

    public StageTaskListener getMotionStage() {
        return this.mMotionStage;
    }

    @Override // com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager.DragLeashHandler
    public String getMotionTopActivityName() {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        StageTaskListener stageTaskListener = this.mMotionStage;
        if (stageTaskListener == null || (runningTaskInfo = stageTaskListener.mRootTaskInfo) == null) {
            return null;
        }
        return getTopActivityName(runningTaskInfo);
    }

    @Override // com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager.DragLeashHandler
    public String getMotionTopAppPackageName() {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        StageTaskListener stageTaskListener = this.mMotionStage;
        if (stageTaskListener == null || (runningTaskInfo = stageTaskListener.mRootTaskInfo) == null) {
            return null;
        }
        return getTopAppPackageName(runningTaskInfo);
    }

    public boolean isCurrentAnimationRun() {
        ValueAnimator valueAnimator = this.mCurrentTransferAnimation;
        if (valueAnimator != null) {
            return valueAnimator.isStarted() || this.mCurrentTransferAnimation.isRunning();
        }
        return false;
    }

    public boolean isDimAnimating() {
        return this.mIsDimAnimating;
    }

    @Override // com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager.DragLeashHandler
    public void moveDragLeash(SplitControlBarTouchState splitControlBarTouchState) {
        SurfaceControl surfaceControl = this.mMotionStageLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float currentDragSurfaceScale = this.mAnimationManager.getCurrentDragSurfaceScale();
        float f = splitControlBarTouchState.getLastTouchPosition().x - (this.mInitialOffset.x * currentDragSurfaceScale);
        float f2 = splitControlBarTouchState.getLastTouchPosition().y - (this.mInitialOffset.y * currentDragSurfaceScale);
        this.mAnimationTransaction.setPosition(this.mMotionStageLeash, f, f2).apply();
        this.mAnimationManager.setCurrentDragPosition((int) f, (int) f2);
    }

    public void onDown(SplitControlBarTouchState splitControlBarTouchState) {
        this.mWidth = splitControlBarTouchState.getDisplayWidth();
        this.mHeight = splitControlBarTouchState.getDisplayHeight();
        OplusZoomInfo zoomInfo = splitControlBarTouchState.getZoomInfo();
        boolean zIsFixedOrientationLandscape = zoomInfo.isFixedOrientationLandscape(this.mMotionStage);
        float zoomScale = zoomInfo.getZoomScale(this.mWidth, this.mHeight, zIsFixedOrientationLandscape);
        this.mZoomScale = zoomScale;
        this.mAnimationManager.setZoomScale(zoomScale);
        Rect rect = new Rect(zoomInfo.getZoomRect(this.mWidth, this.mHeight, zIsFixedOrientationLandscape));
        this.mZoomRect = rect;
        this.mAnimationManager.setZoomRect(rect);
        this.mAnimationManager.setScreenSize(this.mWidth, this.mHeight);
        Rect rect2 = new Rect();
        splitControlBarTouchState.setRecoveryAndReplaceArea(this.mMotionStageStartBounds, this.mNonMotionStageStartBounds, rect2);
        this.mAnimationManager.setInitialBounds(this.mMotionStageStartBounds, this.mNonMotionStageStartBounds, rect2);
    }

    public void onMove(SplitControlBarTouchState splitControlBarTouchState) {
        if (this.mDragAnimationState != 2) {
            Log.d(TAG, "offset for ime, not allow drag");
            return;
        }
        if (splitControlBarTouchState.isDragging()) {
            if (this.mDragAnimationState == 0) {
                this.mDragAnimationState = 1;
                if (!initialDragAnimation()) {
                    this.mDragAnimationState = 0;
                    return;
                }
                this.mSplitDragHandler.setAnimationState(true);
                recordInitialOffset(splitControlBarTouchState);
                this.mDragAnimationState = 2;
                vibrateWidthSpecilEffectInner(1);
                this.mSplitDragHandler.maintainSplitToZoomTaskState(this.mMotionStage.getTopVisibleChildTaskId(), true);
                if (!this.mMaintainStateList.contains(Integer.valueOf(this.mMotionStage.getTopVisibleChildTaskId()))) {
                    this.mMaintainStateList.add(Integer.valueOf(this.mMotionStage.getTopVisibleChildTaskId()));
                }
                this.mSplitDragHandler.maintainSplitToZoomTaskState(this.mNonMotionStage.getTopVisibleChildTaskId(), true);
                if (!this.mMaintainStateList.contains(Integer.valueOf(this.mNonMotionStage.getTopVisibleChildTaskId()))) {
                    this.mMaintainStateList.add(Integer.valueOf(this.mNonMotionStage.getTopVisibleChildTaskId()));
                }
                Log.d(TAG, "maintain tasks:" + this.mMotionStage.getTopVisibleChildTaskId() + " " + this.mNonMotionStage.getTopVisibleChildTaskId());
            }
            if (this.mDragAnimationState == 2) {
                this.mAnimationManager.handleTouchState(splitControlBarTouchState);
            }
        }
    }

    public void onUp(SplitControlBarTouchState splitControlBarTouchState) {
        String str = TAG;
        ChildHelper$$ExternalSyntheticOutline0.m(str, new StringBuilder("onUp:"), this.mAlreadyHandleUpEvent);
        if (this.mAlreadyHandleUpEvent) {
            return;
        }
        this.mAlreadyHandleUpEvent = true;
        if (splitControlBarTouchState.isDragging() && this.mDragAnimationState == 2) {
            this.mAnimationManager.handleTouchState(splitControlBarTouchState);
        } else {
            Log.d(str, "not dragging or not ready");
            this.mSplitDragHandler.resetDragState();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean restoreDragStageLeashIfNeed(@android.annotation.NonNull android.window.TransitionInfo r5, @android.annotation.NonNull android.view.SurfaceControl.Transaction r6, @android.annotation.NonNull android.view.SurfaceControl.Transaction r7, @android.annotation.NonNull com.android.wm.shell.transition.Transitions.TransitionFinishCallback r8) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            r4 = this;
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r4.mMotionStage
            r1 = 0
            if (r0 == 0) goto L94
            android.view.SurfaceControl r0 = r4.mMotionStageLeash
            if (r0 == 0) goto L94
            boolean r0 = r0.isValid()
            if (r0 == 0) goto L94
            int r0 = r4.mDragAnimationState
            r2 = 2
            if (r0 != r2) goto L94
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r4.mMotionStage
            android.view.SurfaceControl r0 = r0.mRootLeash
            android.view.SurfaceControl r2 = r4.mMotionStageLeash
            android.view.SurfaceControl$Transaction r0 = r6.reparent(r0, r2)
            com.android.wm.shell.splitscreen.StageTaskListener r2 = r4.mMotionStage
            android.view.SurfaceControl r2 = r2.mRootLeash
            r3 = 0
            r0.setPosition(r2, r3, r3)
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r4.mMotionStage
            android.view.SurfaceControl r0 = r0.mRootLeash
            android.view.SurfaceControl r2 = r4.mMotionStageLeash
            android.view.SurfaceControl$Transaction r0 = r7.reparent(r0, r2)
            com.android.wm.shell.splitscreen.StageTaskListener r2 = r4.mMotionStage
            android.view.SurfaceControl r2 = r2.mRootLeash
            r0.setPosition(r2, r3, r3)
            r6.apply()
            r7.apply()
            java.util.concurrent.ConcurrentHashMap r6 = com.oplus.splitscreen.ReflectionHelper.sMethodCache
            r6 = 0
            if (r5 != 0) goto L44
        L42:
            r5 = r6
            goto L7c
        L44:
            java.lang.Class r7 = r5.getClass()     // Catch: java.lang.Exception -> L77
            java.lang.reflect.Field r7 = com.oplus.splitscreen.ReflectionHelper.getCachedField(r7)     // Catch: java.lang.Exception -> L77
            java.lang.Object r5 = r7.get(r5)     // Catch: java.lang.Exception -> L77
            if (r5 == 0) goto L42
            java.lang.Class r7 = r5.getClass()     // Catch: java.lang.Exception -> L77
            java.lang.String r0 = "getExtendedInfo"
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L77
            java.lang.reflect.Method r7 = com.oplus.splitscreen.ReflectionHelper.getCachedMethod(r7, r0, r2)     // Catch: java.lang.Exception -> L77
            java.lang.Object r5 = r7.invoke(r5, r6)     // Catch: java.lang.Exception -> L77
            if (r5 == 0) goto L42
            java.lang.Class r7 = r5.getClass()     // Catch: java.lang.Exception -> L77
            java.lang.String r0 = "getTmpFinishT"
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L77
            java.lang.reflect.Method r7 = com.oplus.splitscreen.ReflectionHelper.getCachedMethod(r7, r0, r1)     // Catch: java.lang.Exception -> L77
            java.lang.Object r5 = r7.invoke(r5, r6)     // Catch: java.lang.Exception -> L77
            android.view.SurfaceControl$Transaction r5 = (android.view.SurfaceControl.Transaction) r5     // Catch: java.lang.Exception -> L77
            goto L7c
        L77:
            r5 = move-exception
            r5.printStackTrace()
            goto L42
        L7c:
            if (r5 == 0) goto L8f
            com.android.wm.shell.splitscreen.StageTaskListener r7 = r4.mMotionStage
            android.view.SurfaceControl r7 = r7.mRootLeash
            android.view.SurfaceControl r0 = r4.mMotionStageLeash
            android.view.SurfaceControl$Transaction r5 = r5.reparent(r7, r0)
            com.android.wm.shell.splitscreen.StageTaskListener r4 = r4.mMotionStage
            android.view.SurfaceControl r4 = r4.mRootLeash
            r5.setPosition(r4, r3, r3)
        L8f:
            r8.onTransitionFinished(r6)
            r4 = 1
            return r4
        L94:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.SplitStageDragPolicy.restoreDragStageLeashIfNeed(android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    @Override // com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager.DragLeashHandler
    public void startAnimation(final Point point, final Point point2, final Point point3, final Point point4, final Rect rect, final Rect rect2, final Rect rect3, final Rect rect4, final float f, final float f2, final float f3, int i, final int i2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f3);
        this.mNextTransferAnimation = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.splitscreen.SplitStageDragPolicy.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SplitStageDragPolicy.this.mAnimationManager.getCurrentAnimationState() == 0) {
                    Log.d(SplitStageDragPolicy.TAG, "Animation already over");
                    return;
                }
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (i2 == 4) {
                    SplitStageDragPolicy.this.mAnimationTransaction.setAlpha(SplitStageDragPolicy.this.mNonMotionDimLeash, 1.0f).setAlpha(SplitStageDragPolicy.this.mMotionDimLeash, 1.0f);
                }
                Point point5 = point2;
                int i3 = point5.x;
                Point point6 = point;
                int i4 = point6.x;
                float f4 = f3;
                int i5 = (int) (((fFloatValue / f4) * (i3 - i4)) + i4);
                int i6 = point5.y;
                int i7 = (int) (((fFloatValue / f4) * (i6 - r4)) + point6.y);
                SplitStageDragPolicy.this.mAnimationManager.setCurrentTargetPosition(i5, i7);
                SplitStageDragPolicy.this.mAnimationTransaction.setPosition(SplitStageDragPolicy.this.mNonMotionStageLeash, i5, i7);
                float f5 = f2;
                float f6 = f;
                float f7 = ((fFloatValue / f3) * (f5 - f6)) + f6;
                SplitStageDragPolicy.this.mAnimationManager.setCurrentDragSurfaceScale(f7);
                float f8 = 1.0f / f7;
                if (i2 != 8 || SplitStageDragPolicy.this.mAnimationManager.getBeforeUpState() == 4 || SplitStageDragPolicy.this.mAnimationManager.getBeforeUpState() == 3) {
                    int i8 = (int) (SplitStageDragPolicy.this.mAnimationManager.getCurrentMovePosition().x - (SplitStageDragPolicy.this.mInitialOffset.x * f7));
                    int i9 = (int) (SplitStageDragPolicy.this.mAnimationManager.getCurrentMovePosition().y - (SplitStageDragPolicy.this.mInitialOffset.y * f7));
                    SplitStageDragPolicy.this.mAnimationManager.setCurrentDragPosition(i8, i9);
                    SplitStageDragPolicy.this.mAnimationTransaction.setPosition(SplitStageDragPolicy.this.mMotionStageLeash, i8, i9);
                } else {
                    Point point7 = point4;
                    int i10 = point7.x;
                    Point point8 = point3;
                    int i11 = point8.x;
                    float f9 = f3;
                    int i12 = (int) (((fFloatValue / f9) * (i10 - i11)) + i11);
                    int i13 = point7.y;
                    int i14 = (int) (((fFloatValue / f9) * (i13 - r2)) + point8.y);
                    SplitStageDragPolicy.this.mAnimationManager.setCurrentDragPosition(i12, i14);
                    SplitStageDragPolicy.this.mAnimationTransaction.setPosition(SplitStageDragPolicy.this.mMotionStageLeash, i12, i14);
                }
                Rect rect5 = rect2;
                int i15 = rect5.left;
                Rect rect6 = rect;
                int i16 = rect6.left;
                float f10 = f3;
                int i17 = (int) (((fFloatValue / f10) * (i15 - i16)) + i16);
                int i18 = rect5.top;
                int i19 = (int) (((fFloatValue / f10) * (i18 - r5)) + rect6.top);
                int i20 = rect5.right;
                int i21 = (int) (((fFloatValue / f10) * (i20 - r6)) + rect6.right);
                int i22 = rect5.bottom;
                SplitStageDragPolicy.this.mAnimationManager.setCurrentDragBounds(i17, i19, i21, (int) (((fFloatValue / f10) * (i22 - r2)) + rect6.bottom));
                SplitStageDragPolicy.this.mAnimationTransaction.setMatrix(SplitStageDragPolicy.this.mMotionDimLeash, f8, 0.0f, 0.0f, f8).setMatrix(SplitStageDragPolicy.this.mMotionStageLeash, f7, 0.0f, 0.0f, f7).setWindowCrop(SplitStageDragPolicy.this.mMotionStageLeash, SplitStageDragPolicy.this.mAnimationManager.getCurrentDragBounds()).setPosition(SplitStageDragPolicy.this.mMotionDimLeash, (int) ((((SplitStageDragPolicy.this.mInitialMotionStageStartCrop.width() - (SplitStageDragPolicy.this.mWidth * f8)) + (i17 - SplitStageDragPolicy.this.mInitialMotionStageStartCrop.left)) + (i21 - SplitStageDragPolicy.this.mInitialMotionStageStartCrop.right)) / 2.0f), (int) ((((SplitStageDragPolicy.this.mInitialMotionStageStartCrop.height() - (SplitStageDragPolicy.this.mHeight * f8)) + (i19 - SplitStageDragPolicy.this.mInitialMotionStageStartCrop.top)) + (r0 - SplitStageDragPolicy.this.mInitialMotionStageStartCrop.bottom)) / 2.0f));
                Rect rect7 = rect4;
                int i23 = rect7.left;
                Rect rect8 = rect3;
                int i24 = rect8.left;
                float f11 = f3;
                int i25 = (int) (((fFloatValue / f11) * (i23 - i24)) + i24);
                int i26 = rect7.top;
                int i27 = (int) (((fFloatValue / f11) * (i26 - r5)) + rect8.top);
                int i28 = rect7.right;
                int i29 = rect8.right;
                float f12 = fFloatValue / f11;
                int i30 = rect7.bottom;
                SplitStageDragPolicy.this.mAnimationManager.setCurrentTargetBounds(i25, i27, (int) ((f12 * (i28 - i29)) + i29), (int) (((fFloatValue / f11) * (i30 - r2)) + rect8.bottom));
                SplitStageDragPolicy.this.mAnimationTransaction.setWindowCrop(SplitStageDragPolicy.this.mNonMotionStageLeash, SplitStageDragPolicy.this.mAnimationManager.getCurrentTargetBounds()).setPosition(SplitStageDragPolicy.this.mNonMotionDimLeash, ((SplitStageDragPolicy.this.mAnimationManager.getCurrentTargetBounds().left + SplitStageDragPolicy.this.mAnimationManager.getCurrentTargetBounds().right) - SplitStageDragPolicy.this.mWidth) / 2, ((SplitStageDragPolicy.this.mAnimationManager.getCurrentTargetBounds().top + SplitStageDragPolicy.this.mAnimationManager.getCurrentTargetBounds().bottom) - SplitStageDragPolicy.this.mHeight) / 2);
                SplitStageDragPolicy.this.mAnimationTransaction.apply();
            }
        });
        this.mNextTransferAnimation.setDuration(i);
        this.mNextTransferAnimation.setInterpolator(new LinearInterpolator());
        this.mNextTransferAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.SplitStageDragPolicy.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Fragment$5$$ExternalSyntheticOutline0.m(i2, SplitStageDragPolicy.TAG, new StringBuilder("### transferAnimation Cancel:"));
                SplitStageDragPolicy.this.mCancleCurrentAnimation = true;
                if (i2 == 4 && SplitStageDragPolicy.this.mZoomTaskLeash != null && SplitStageDragPolicy.this.mZoomTaskLeash.isValid()) {
                    SplitStageDragPolicy.this.mAnimationTransaction.show(SplitStageDragPolicy.this.mZoomTaskLeash).apply();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                String str = SplitStageDragPolicy.TAG;
                StringBuilder sb = new StringBuilder("### animation end to:");
                sb.append(i2);
                sb.append(" currentAnimationState:");
                sb.append(SplitStageDragPolicy.this.mAnimationManager.getCurrentAnimationState());
                sb.append(" state before up:");
                sb.append(SplitStageDragPolicy.this.mAnimationManager.getBeforeUpState());
                sb.append(" cancleCurrentAnimation:");
                ChildHelper$$ExternalSyntheticOutline0.m(str, sb, SplitStageDragPolicy.this.mCancleCurrentAnimation);
                if (!SplitStageDragPolicy.this.mCancleCurrentAnimation) {
                    int i3 = i2;
                    if (i3 == 8) {
                        if (SplitStageDragPolicy.this.mAnimationManager.needHideDimLayer()) {
                            SplitStageDragPolicy.this.mAnimationTransaction.setAlpha(SplitStageDragPolicy.this.mNonMotionDimLeash, 0.0f).setAlpha(SplitStageDragPolicy.this.mMotionDimLeash, 0.0f).apply();
                        }
                        SplitStageDragPolicy.this.finishAnimationUnCheck();
                    } else {
                        if (i3 == 2 || i3 == 6) {
                            SplitStageDragPolicy.this.mAnimationTransaction.setAlpha(SplitStageDragPolicy.this.mNonMotionDimLeash, 0.0f).setAlpha(SplitStageDragPolicy.this.mMotionDimLeash, 0.0f).apply();
                        }
                        if (i2 == 4 && SplitStageDragPolicy.this.mAnimationManager.getCurrentAnimationState() == 7) {
                            SplitStageDragPolicy.this.finishAnimationUnCheck();
                        } else {
                            SplitStageDragPolicy.this.mAnimationManager.setCurrentAnimationState(i2 - 1);
                        }
                    }
                }
                SplitStageDragPolicy.this.mSplitDragHandler.notifySplitDragAnimationEnd(i2 == 4);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Log.d(SplitStageDragPolicy.TAG, "### transferAnimation Start:" + i2 + " currentDragSurfaceState:" + SplitStageDragPolicy.this.mAnimationManager.getCurrentAnimationState());
                int currentAnimationState = SplitStageDragPolicy.this.mAnimationManager.getCurrentAnimationState();
                OplusDragSplitAnimationManager unused = SplitStageDragPolicy.this.mAnimationManager;
                if (currentAnimationState == 0) {
                    onAnimationCancel(null);
                }
                if (SplitStageDragPolicy.this.mZoomTaskLeash != null && SplitStageDragPolicy.this.mZoomTaskLeash.isValid()) {
                    int i3 = i2;
                    SplitStageDragPolicy splitStageDragPolicy = SplitStageDragPolicy.this;
                    if (i3 == 4) {
                        splitStageDragPolicy.mAnimationTransaction.hide(SplitStageDragPolicy.this.mZoomTaskLeash).apply();
                    } else {
                        splitStageDragPolicy.mAnimationTransaction.show(SplitStageDragPolicy.this.mZoomTaskLeash).apply();
                    }
                }
                SplitStageDragPolicy.this.mSplitDragHandler.notifySplitDragAnimationStart(i2 == 4);
            }
        });
        startNextAnimation();
    }

    public void startDimAnimationForDragSplitToZoom() {
        ShellMainThread.getHandler().post(new Runnable() { // from class: com.android.wm.shell.splitscreen.SplitStageDragPolicy.5
            @Override // java.lang.Runnable
            public void run() {
                SplitStageDragPolicy.this.startDimAnimation();
            }
        });
    }

    @Override // com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager.DragLeashHandler
    public void vibrateWidthSpecilEffect(int i) {
        vibrateWidthSpecilEffectInner(i);
    }
}
