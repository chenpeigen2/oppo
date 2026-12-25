package com.android.wm.shell.pip.phone;

import android.annotation.Nullable;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.Looper;
import android.view.BatchedInputEventReceiver;
import android.view.Choreographer;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.policy.TaskResizingAlgorithm;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipPinchResizingAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.oplus.pip.util.LogUtil;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipResizeGestureHandler {
    private static final float PINCH_RESIZE_AUTO_MAX_RATIO = 0.9f;
    private static final int PINCH_RESIZE_SNAP_DURATION = 250;
    private static final String TAG = "PipResizeGestureHandler";
    private boolean mAllowGesture;
    private final Context mContext;
    private int mCtrlType;
    private int mDelta;
    private final int mDisplayId;
    private boolean mEnablePinchResize;
    private InputEventReceiver mInputEventReceiver;
    private final InputManager mInputManager;
    private InputMonitor mInputMonitor;
    private boolean mIsAttached;
    private boolean mIsEnabled;
    private boolean mIsSysUiStateValid;
    private final ShellExecutor mMainExecutor;
    private final PipMotionHelper mMotionHelper;
    private final Function<Rect, Rect> mMovementBoundsSupplier;
    private int mOhmOffset;
    private final PhonePipMenuController mPhonePipMenuController;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;
    private final PipBoundsState mPipBoundsState;
    private final PipDismissTargetHandler mPipDismissTargetHandler;

    @Nullable
    private PipPerfHintController.PipHighPerfSession mPipHighPerfSession;

    @Nullable
    private final PipPerfHintController mPipPerfHintController;
    private final PipTaskOrganizer mPipTaskOrganizer;
    private final PipTouchState mPipTouchState;
    private final PipUiEventLogger mPipUiEventLogger;
    private boolean mThresholdCrossed;
    private float mTouchSlop;
    private final Runnable mUpdateMovementBoundsRunnable;
    private final Consumer<Rect> mUpdateResizeBoundsCallback;
    private final Region mTmpRegion = new Region();
    private final PointF mDownPoint = new PointF();
    private final PointF mDownSecondPoint = new PointF();
    private final PointF mLastPoint = new PointF();
    private final PointF mLastSecondPoint = new PointF();
    private final Point mMaxSize = new Point();
    private final Point mMinSize = new Point();
    private final Rect mLastResizeBounds = new Rect();
    private final Rect mUserResizeBounds = new Rect();
    private final Rect mDownBounds = new Rect();
    private final Rect mDragCornerSize = new Rect();
    private final Rect mTmpTopLeftCorner = new Rect();
    private final Rect mTmpTopRightCorner = new Rect();
    private final Rect mTmpBottomLeftCorner = new Rect();
    private final Rect mTmpBottomRightCorner = new Rect();
    private final Rect mDisplayBounds = new Rect();
    private boolean mEnableDragCornerResize = true;
    private boolean mOngoingPinchToResize = false;
    private float mAngle = 0.0f;
    int mFirstIndex = -1;
    int mSecondIndex = -1;
    private final PipPinchResizingAlgorithm mPinchResizingAlgorithm = new PipPinchResizingAlgorithm();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class PipResizeInputEventReceiver extends BatchedInputEventReceiver {
        public PipResizeInputEventReceiver(InputChannel inputChannel, Looper looper) {
            super(inputChannel, looper, Choreographer.getInstance());
        }

        public void onInputEvent(InputEvent inputEvent) {
            PipResizeGestureHandler.this.onInputEvent(inputEvent);
            finishInputEvent(inputEvent, true);
        }
    }

    public PipResizeGestureHandler(Context context, PipBoundsAlgorithm pipBoundsAlgorithm, PipBoundsState pipBoundsState, PipMotionHelper pipMotionHelper, PipTouchState pipTouchState, PipTaskOrganizer pipTaskOrganizer, PipDismissTargetHandler pipDismissTargetHandler, Function<Rect, Rect> function, Runnable runnable, PipUiEventLogger pipUiEventLogger, PhonePipMenuController phonePipMenuController, ShellExecutor shellExecutor, @Nullable PipPerfHintController pipPerfHintController) {
        this.mContext = context;
        this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        this.mDisplayId = context.getDisplayId();
        this.mMainExecutor = shellExecutor;
        this.mPipPerfHintController = pipPerfHintController;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipBoundsState = pipBoundsState;
        this.mMotionHelper = pipMotionHelper;
        this.mPipTouchState = pipTouchState;
        this.mPipTaskOrganizer = pipTaskOrganizer;
        this.mPipDismissTargetHandler = pipDismissTargetHandler;
        this.mMovementBoundsSupplier = function;
        this.mUpdateMovementBoundsRunnable = runnable;
        this.mPhonePipMenuController = phonePipMenuController;
        this.mPipUiEventLogger = pipUiEventLogger;
        PipResizeGestureHandler$$ExternalSyntheticLambda0 pipResizeGestureHandler$$ExternalSyntheticLambda0 = new PipResizeGestureHandler$$ExternalSyntheticLambda0(0);
        pipResizeGestureHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateResizeBoundsCallback = pipResizeGestureHandler$$ExternalSyntheticLambda0;
    }

    private void cleanUpHighPerfSessionMaybe() {
        PipPerfHintController.PipHighPerfSession pipHighPerfSession = this.mPipHighPerfSession;
        if (pipHighPerfSession != null) {
            pipHighPerfSession.close();
            this.mPipHighPerfSession = null;
        }
    }

    private void disposeInputChannel() {
        InputEventReceiver inputEventReceiver = this.mInputEventReceiver;
        if (inputEventReceiver != null) {
            inputEventReceiver.dispose();
            this.mInputEventReceiver = null;
        }
        InputMonitor inputMonitor = this.mInputMonitor;
        if (inputMonitor != null) {
            inputMonitor.dispose();
            this.mInputMonitor = null;
        }
    }

    private float distanceBetween(PointF pointF, PointF pointF2) {
        return (float) Math.hypot(pointF2.x - pointF.x, pointF2.y - pointF.y);
    }

    private void finishResize() {
        if (this.mLastResizeBounds.isEmpty()) {
            resetState();
            return;
        }
        if (this.mOngoingPinchToResize) {
            Rect rect = new Rect(this.mLastResizeBounds);
            if (this.mLastResizeBounds.width() >= this.mMaxSize.x * 0.9f || this.mLastResizeBounds.height() >= this.mMaxSize.y * 0.9f) {
                Rect rect2 = this.mLastResizeBounds;
                Point point = this.mMaxSize;
                resizeRectAboutCenter(rect2, point.x, point.y);
            }
            if (this.mLastResizeBounds.width() < this.mMinSize.x || this.mLastResizeBounds.height() < this.mMinSize.y) {
                Rect rect3 = this.mLastResizeBounds;
                Point point2 = this.mMinSize;
                resizeRectAboutCenter(rect3, point2.x, point2.y);
            }
            this.mPipBoundsAlgorithm.snapToMovementBoundsEdge(this.mLastResizeBounds);
            this.mPipBoundsAlgorithm.applySnapFraction(this.mLastResizeBounds, this.mPipBoundsAlgorithm.getSnapFraction(this.mLastResizeBounds));
            this.mPipTouchState.setAllowInputEvents(false);
            PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
            Rect rect4 = this.mLastResizeBounds;
            float f = this.mAngle;
            Consumer<Rect> consumer = this.mUpdateResizeBoundsCallback;
            PipResizeGestureHandler$$ExternalSyntheticLambda2 pipResizeGestureHandler$$ExternalSyntheticLambda2 = new PipResizeGestureHandler$$ExternalSyntheticLambda2(0);
            pipResizeGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            pipTaskOrganizer.scheduleAnimateResizePip(rect, rect4, 250, f, consumer, pipResizeGestureHandler$$ExternalSyntheticLambda2);
        } else {
            this.mPipTaskOrganizer.scheduleFinishResizePip(this.mLastResizeBounds, 7, this.mUpdateResizeBoundsCallback);
        }
        this.mPipDismissTargetHandler.setMagneticFieldRadiusPercent((this.mLastResizeBounds.width() / this.mMinSize.x) / 2.0f);
        this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_RESIZE);
    }

    private boolean isInValidSysUiState() {
        return this.mIsSysUiStateValid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$finishResize$2() {
        this.mPipTouchState.setAllowInputEvents(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Rect rect) {
        this.mUserResizeBounds.set(rect);
        this.mMotionHelper.synchronizePinnedStackBounds();
        this.mUpdateMovementBoundsRunnable.run();
        resetState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateIsEnabled$1() {
        this.mInputEventReceiver = new PipResizeInputEventReceiver(this.mInputMonitor.getInputChannel(), Looper.myLooper());
    }

    private void onDragCornerResize(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY() - this.mOhmOffset;
        boolean z = false;
        if (actionMasked == 0) {
            this.mLastResizeBounds.setEmpty();
            if (isInValidSysUiState() && isWithinDragResizeRegion((int) x, (int) y)) {
                z = true;
            }
            this.mAllowGesture = z;
            if (z) {
                setCtrlType((int) x, (int) y);
                this.mDownPoint.set(x, y);
                this.mDownBounds.set(this.mPipBoundsState.getBounds());
                return;
            }
            return;
        }
        if (this.mAllowGesture) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (!this.mThresholdCrossed) {
                        PointF pointF = this.mDownPoint;
                        if (Math.hypot(x - pointF.x, y - pointF.y) > this.mTouchSlop) {
                            this.mThresholdCrossed = true;
                            this.mDownPoint.set(x, y);
                            this.mInputManager.pilferPointers(this.mInputEventReceiver.getToken());
                        }
                    }
                    if (this.mThresholdCrossed) {
                        if (this.mPhonePipMenuController.isMenuVisible()) {
                            this.mPhonePipMenuController.hideMenu(0, false);
                        }
                        Rect bounds = this.mPipBoundsState.getBounds();
                        Rect rect = this.mLastResizeBounds;
                        PointF pointF2 = this.mDownPoint;
                        float f = pointF2.x;
                        float f2 = pointF2.y;
                        int i = this.mCtrlType;
                        Point point = this.mMinSize;
                        rect.set(TaskResizingAlgorithm.resizeDrag(x, y, f, f2, bounds, i, point.x, point.y, this.mMaxSize, true, this.mDownBounds.width() > this.mDownBounds.height()));
                        this.mPipBoundsAlgorithm.transformBoundsToAspectRatio(this.mLastResizeBounds, this.mPipBoundsState.getAspectRatio(), false, true);
                        this.mPipTaskOrganizer.scheduleUserResizePip(this.mDownBounds, this.mLastResizeBounds, null);
                        this.mPipBoundsState.setHasUserResizedPip(true);
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        return;
                    }
                    this.mAllowGesture = false;
                    return;
                }
            }
            finishResize();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHighPerfSessionTimeout(PipPerfHintController.PipHighPerfSession pipHighPerfSession) {
    }

    private void reloadResources() {
        this.mDelta = this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_resize_edge_size);
        this.mTouchSlop = ViewConfiguration.get(this.mContext).getScaledTouchSlop();
    }

    private void resetDragCorners() {
        Rect rect = this.mDragCornerSize;
        int i = this.mDelta;
        rect.set(0, 0, i, i);
        this.mTmpTopLeftCorner.set(this.mDragCornerSize);
        this.mTmpTopRightCorner.set(this.mDragCornerSize);
        this.mTmpBottomLeftCorner.set(this.mDragCornerSize);
        this.mTmpBottomRightCorner.set(this.mDragCornerSize);
    }

    private void resetState() {
        this.mCtrlType = 0;
        this.mAngle = 0.0f;
        this.mOngoingPinchToResize = false;
        this.mAllowGesture = false;
        this.mThresholdCrossed = false;
    }

    private void resizeRectAboutCenter(Rect rect, int i, int i2) {
        int iCenterX = rect.centerX() - (i / 2);
        int iCenterY = rect.centerY() - (i2 / 2);
        rect.set(iCenterX, iCenterY, i + iCenterX, i2 + iCenterY);
    }

    private void setCtrlType(int i, int i2) {
        Rect bounds = this.mPipBoundsState.getBounds();
        Rect rectApply = this.mMovementBoundsSupplier.apply(bounds);
        this.mDisplayBounds.set(rectApply.left, rectApply.top, bounds.width() + rectApply.right, bounds.height() + rectApply.bottom);
        if (this.mTmpTopLeftCorner.contains(i, i2)) {
            int i3 = bounds.top;
            Rect rect = this.mDisplayBounds;
            if (i3 != rect.top && bounds.left != rect.left) {
                this.mCtrlType |= 5;
            }
        }
        if (this.mTmpTopRightCorner.contains(i, i2)) {
            int i4 = bounds.top;
            Rect rect2 = this.mDisplayBounds;
            if (i4 != rect2.top && bounds.right != rect2.right) {
                this.mCtrlType |= 6;
            }
        }
        if (this.mTmpBottomRightCorner.contains(i, i2)) {
            int i5 = bounds.bottom;
            Rect rect3 = this.mDisplayBounds;
            if (i5 != rect3.bottom && bounds.right != rect3.right) {
                this.mCtrlType |= 10;
            }
        }
        if (this.mTmpBottomLeftCorner.contains(i, i2)) {
            int i6 = bounds.bottom;
            Rect rect4 = this.mDisplayBounds;
            if (i6 == rect4.bottom || bounds.left == rect4.left) {
                return;
            }
            this.mCtrlType |= 9;
        }
    }

    private void updateIsEnabled() {
        boolean z = this.mIsAttached;
        if (z == this.mIsEnabled) {
            return;
        }
        this.mIsEnabled = z;
        disposeInputChannel();
        if (this.mIsEnabled) {
            this.mInputMonitor = this.mInputManager.monitorGestureInput("pip-resize", this.mDisplayId);
            try {
                ShellExecutor shellExecutor = this.mMainExecutor;
                PipResizeGestureHandler$$ExternalSyntheticLambda2 pipResizeGestureHandler$$ExternalSyntheticLambda2 = new PipResizeGestureHandler$$ExternalSyntheticLambda2(1);
                pipResizeGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(pipResizeGestureHandler$$ExternalSyntheticLambda2);
            } catch (InterruptedException e) {
                Status$$ExternalSyntheticBUOutline0.m("Failed to create input event receiver", e);
            }
        }
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + TAG);
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mAllowGesture=");
        StringBuilder sbM = PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb, this.mAllowGesture, printWriter, strM, "mIsAttached="), this.mIsAttached, printWriter, strM, "mIsEnabled="), this.mIsEnabled, printWriter, strM, "mEnablePinchResize="), this.mEnablePinchResize, printWriter, strM, "mThresholdCrossed="), this.mThresholdCrossed, printWriter, strM, "mOhmOffset="), this.mOhmOffset, printWriter, strM, "mMinSize=");
        sbM.append(this.mMinSize);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mMaxSize=" + this.mMaxSize);
    }

    public Rect getLastResizeBounds() {
        return this.mLastResizeBounds;
    }

    public Rect getUserResizeBounds() {
        return this.mUserResizeBounds;
    }

    public boolean hasOngoingGesture() {
        return this.mCtrlType != 0 || this.mOngoingPinchToResize;
    }

    public void init() {
        this.mContext.getDisplay().getRealSize(this.mMaxSize);
        reloadResources();
        this.mEnablePinchResize = this.mContext.getResources().getBoolean(R.bool.config_pipEnablePinchResize);
    }

    public void invalidateUserResizeBounds() {
        this.mUserResizeBounds.setEmpty();
    }

    public boolean isResizing() {
        return this.mAllowGesture;
    }

    public boolean isUsingPinchToZoom() {
        return this.mEnablePinchResize;
    }

    public boolean isWithinDragResizeRegion(int i, int i2) {
        Rect bounds;
        if (!this.mEnableDragCornerResize || (bounds = this.mPipBoundsState.getBounds()) == null) {
            return false;
        }
        resetDragCorners();
        Rect rect = this.mTmpTopLeftCorner;
        int i3 = bounds.left;
        int i4 = this.mDelta;
        rect.offset(i3 - (i4 / 2), bounds.top - (i4 / 2));
        Rect rect2 = this.mTmpTopRightCorner;
        int i5 = bounds.right;
        int i6 = this.mDelta;
        rect2.offset(i5 - (i6 / 2), bounds.top - (i6 / 2));
        Rect rect3 = this.mTmpBottomLeftCorner;
        int i7 = bounds.left;
        int i8 = this.mDelta;
        rect3.offset(i7 - (i8 / 2), bounds.bottom - (i8 / 2));
        Rect rect4 = this.mTmpBottomRightCorner;
        int i9 = bounds.right;
        int i10 = this.mDelta;
        rect4.offset(i9 - (i10 / 2), bounds.bottom - (i10 / 2));
        this.mTmpRegion.setEmpty();
        Region region = this.mTmpRegion;
        Rect rect5 = this.mTmpTopLeftCorner;
        Region.Op op = Region.Op.UNION;
        region.op(rect5, op);
        this.mTmpRegion.op(this.mTmpTopRightCorner, op);
        this.mTmpRegion.op(this.mTmpBottomLeftCorner, op);
        this.mTmpRegion.op(this.mTmpBottomRightCorner, op);
        return this.mTmpRegion.contains(i, i2);
    }

    public void onActivityPinned() {
        this.mIsAttached = true;
        updateIsEnabled();
    }

    public void onActivityUnpinned() {
        this.mIsAttached = false;
        this.mUserResizeBounds.setEmpty();
        updateIsEnabled();
    }

    public void onConfigurationChanged() {
        reloadResources();
    }

    public void onInputEvent(InputEvent inputEvent) {
        LogUtil.debugD(TAG, "onInputEvent, pinch resize or drag corner resize, mEnablePinchResize = " + this.mEnablePinchResize + ", mOngoingPinchToResize = " + this.mOngoingPinchToResize);
        if ((this.mEnableDragCornerResize || this.mEnablePinchResize) && this.mPipTouchState.getAllowInputEvents() && !this.mPipBoundsState.isStashed() && (inputEvent instanceof MotionEvent)) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            int actionMasked = motionEvent.getActionMasked();
            Rect bounds = this.mPipBoundsState.getBounds();
            if ((actionMasked == 1 || actionMasked == 3) && !bounds.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && this.mPhonePipMenuController.isMenuVisible()) {
                this.mPhonePipMenuController.hideMenu();
            }
            if (this.mEnablePinchResize && this.mOngoingPinchToResize) {
                onPinchResize(motionEvent);
            } else if (this.mEnableDragCornerResize) {
                onDragCornerResize(motionEvent);
            }
        }
    }

    public void onPinchResize(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int i2 = 1;
        if (actionMasked == 1 || actionMasked == 3) {
            this.mFirstIndex = -1;
            this.mSecondIndex = -1;
            this.mAllowGesture = false;
            finishResize();
            cleanUpHighPerfSessionMaybe();
            this.mPipTaskOrganizer.setFrameRateIfNeed(false);
        }
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        Rect bounds = this.mPipBoundsState.getBounds();
        if (actionMasked == 5 && this.mFirstIndex == -1 && this.mSecondIndex == -1 && bounds.contains((int) motionEvent.getRawX(0), (int) motionEvent.getRawY(0)) && bounds.contains((int) motionEvent.getRawX(1), (int) motionEvent.getRawY(1))) {
            this.mAllowGesture = true;
            this.mFirstIndex = 0;
            this.mSecondIndex = 1;
            this.mDownPoint.set(motionEvent.getRawX(0), motionEvent.getRawY(this.mFirstIndex));
            this.mDownSecondPoint.set(motionEvent.getRawX(this.mSecondIndex), motionEvent.getRawY(this.mSecondIndex));
            this.mDownBounds.set(bounds);
            this.mLastPoint.set(this.mDownPoint);
            PointF pointF = this.mLastSecondPoint;
            pointF.set(pointF);
            this.mLastResizeBounds.set(this.mDownBounds);
            PipPerfHintController pipPerfHintController = this.mPipPerfHintController;
            if (pipPerfHintController != null) {
                PipResizeGestureHandler$$ExternalSyntheticLambda0 pipResizeGestureHandler$$ExternalSyntheticLambda0 = new PipResizeGestureHandler$$ExternalSyntheticLambda0(i2);
                pipResizeGestureHandler$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                this.mPipHighPerfSession = pipPerfHintController.startSession(pipResizeGestureHandler$$ExternalSyntheticLambda0, "onPinchResize");
                this.mPipTaskOrganizer.setFrameRateIfNeed(true);
            }
        }
        if (actionMasked != 2 || (i = this.mFirstIndex) == -1 || this.mSecondIndex == -1) {
            return;
        }
        float rawX = motionEvent.getRawX(i);
        float rawY = motionEvent.getRawY(this.mFirstIndex);
        float rawX2 = motionEvent.getRawX(this.mSecondIndex);
        float rawY2 = motionEvent.getRawY(this.mSecondIndex);
        this.mLastPoint.set(rawX, rawY);
        this.mLastSecondPoint.set(rawX2, rawY2);
        if (!this.mThresholdCrossed && (distanceBetween(this.mDownSecondPoint, this.mLastSecondPoint) > this.mTouchSlop || distanceBetween(this.mDownPoint, this.mLastPoint) > this.mTouchSlop)) {
            pilferPointers();
            this.mThresholdCrossed = true;
            this.mDownPoint.set(this.mLastPoint);
            this.mDownSecondPoint.set(this.mLastSecondPoint);
            if (this.mPhonePipMenuController.isMenuVisible()) {
                this.mPhonePipMenuController.hideMenu();
            }
        }
        if (this.mThresholdCrossed) {
            float fCalculateBoundsAndAngle = this.mPinchResizingAlgorithm.calculateBoundsAndAngle(this.mDownPoint, this.mDownSecondPoint, this.mLastPoint, this.mLastSecondPoint, this.mMinSize, this.mMaxSize, this.mDownBounds, this.mLastResizeBounds);
            this.mAngle = fCalculateBoundsAndAngle;
            this.mPipTaskOrganizer.scheduleUserResizePip(this.mDownBounds, this.mLastResizeBounds, fCalculateBoundsAndAngle, null);
            this.mPipBoundsState.setHasUserResizedPip(true);
        }
    }

    public void onSystemUiStateChanged(boolean z) {
        this.mIsSysUiStateValid = z;
    }

    public void pilferPointers() {
        this.mInputManager.pilferPointers(this.mInputEventReceiver.getToken());
    }

    public void setOhmOffset(int i) {
        this.mOhmOffset = i;
    }

    public void setUserResizeBounds(Rect rect) {
        this.mUserResizeBounds.set(rect);
    }

    public void updateMaxSize(int i, int i2) {
        this.mMaxSize.set(i, i2);
    }

    public void updateMinSize(int i, int i2) {
        this.mMinSize.set(i, i2);
    }

    public void userResizeTo(Rect rect, float f) {
        Rect rect2 = new Rect(rect);
        this.mPipBoundsAlgorithm.snapToMovementBoundsEdge(rect);
        this.mPipBoundsAlgorithm.applySnapFraction(rect2, f);
        this.mPipTaskOrganizer.scheduleUserResizePip(this.mPipBoundsState.getBounds(), rect2, null);
        this.mPipBoundsState.setHasUserResizedPip(true);
        this.mPipTaskOrganizer.scheduleFinishResizePip(rect2, this.mUpdateResizeBoundsCallback);
    }

    public boolean willStartResizeGesture(MotionEvent motionEvent) {
        if (!isInValidSysUiState()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            return isWithinDragResizeRegion((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }
        if (actionMasked != 5) {
            return false;
        }
        LogUtil.d(TAG, "should set mOngoingPinchToResize to true first, pointer count = " + motionEvent.getPointerCount() + ", mEnablePinchResize = " + this.mEnablePinchResize);
        if (!this.mEnablePinchResize || motionEvent.getPointerCount() != 2) {
            return false;
        }
        onPinchResize(motionEvent);
        boolean z = this.mAllowGesture;
        this.mOngoingPinchToResize = z;
        return z;
    }
}
