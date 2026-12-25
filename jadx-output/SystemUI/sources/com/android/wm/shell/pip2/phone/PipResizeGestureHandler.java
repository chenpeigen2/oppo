package com.android.wm.shell.pip2.phone;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.input.InputManager;
import android.os.Bundle;
import android.os.Looper;
import android.view.BatchedInputEventReceiver;
import android.view.Choreographer;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.ViewConfiguration;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.pip.util.LogUtil;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipResizeGestureHandler implements PipTransitionState.PipTransitionStateChangedListener, PipDisplayLayoutState.DisplayIdListener {
    private static final float PINCH_RESIZE_AUTO_MAX_RATIO = 0.9f;
    private static final int PINCH_RESIZE_SNAP_DURATION = 250;
    static final String RESIZE_BOUNDS_CHANGE = "resize_bounds_change";
    private static final String TAG = "PipResizeGestureHandler";
    private boolean mAllowGesture;
    private Context mContext;
    private int mCtrlType;
    private boolean mEnableDragCornerResize;
    private boolean mEnablePinchResize;
    private InputEventReceiver mInputEventReceiver;
    private final InputManager mInputManager;
    private InputMonitor mInputMonitor;
    private boolean mIsAttached;
    private boolean mIsEnabled;
    private final ShellExecutor mMainExecutor;
    private int mOhmOffset;
    private final PhonePipMenuController mPhonePipMenuController;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;
    private final PipBoundsState mPipBoundsState;
    private final PipDesktopState mPipDesktopState;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private PipDragToResizeHandler mPipDragToResizeHandler;

    @Nullable
    private PipPerfHintController.PipHighPerfSession mPipHighPerfSession;

    @Nullable
    private final PipPerfHintController mPipPerfHintController;
    private PipPinchToResizeHandler mPipPinchToResizeHandler;
    private final PipScheduler mPipScheduler;
    private final PipTouchState mPipTouchState;
    private final PipTransitionState mPipTransitionState;
    private final PipUiEventLogger mPipUiEventLogger;

    @NonNull
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    private boolean mThresholdCrossed;
    private float mTouchSlop;
    private final PointF mDownPoint = new PointF();
    private final PointF mDownSecondPoint = new PointF();
    private final PointF mLastPoint = new PointF();
    private final PointF mLastSecondPoint = new PointF();
    private final Rect mLastResizeBounds = new Rect();
    private final Rect mUserResizeBounds = new Rect();
    private final Rect mDownBounds = new Rect();
    private final Rect mStartBoundsAfterRelease = new Rect();
    private boolean mOngoingPinchToResize = false;
    private boolean mWaitingForBoundsChangeTransition = false;
    private float mAngle = 0.0f;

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

    public PipResizeGestureHandler(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipBoundsAlgorithm pipBoundsAlgorithm, PipBoundsState pipBoundsState, PipTouchState pipTouchState, PipScheduler pipScheduler, PipTransitionState pipTransitionState, PipUiEventLogger pipUiEventLogger, PhonePipMenuController phonePipMenuController, Function<Rect, Rect> function, PipDisplayLayoutState pipDisplayLayoutState, PipDesktopState pipDesktopState, ShellExecutor shellExecutor, @Nullable PipPerfHintController pipPerfHintController, PipInteractionHandler pipInteractionHandler) {
        this.mContext = context;
        this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mMainExecutor = shellExecutor;
        this.mPipPerfHintController = pipPerfHintController;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipBoundsState = pipBoundsState;
        this.mPipTouchState = pipTouchState;
        this.mPipScheduler = pipScheduler;
        this.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mPhonePipMenuController = phonePipMenuController;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(this);
        this.mPipDesktopState = pipDesktopState;
        this.mPipUiEventLogger = pipUiEventLogger;
        this.mPipDragToResizeHandler = new PipDragToResizeHandler(context, this, pipBoundsState, phonePipMenuController, pipBoundsAlgorithm, pipScheduler, function);
        this.mPipPinchToResizeHandler = new PipPinchToResizeHandler(this, pipBoundsState, phonePipMenuController, pipScheduler, pipInteractionHandler);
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPipTransitionStateChanged$1(Rect rect) {
        this.mUserResizeBounds.set(rect);
        resetState();
        cleanUpHighPerfSessionMaybe();
        this.mPipScheduler.scheduleFinishPipBoundsChange(rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateIsEnabled$0() {
        this.mInputEventReceiver = new PipResizeInputEventReceiver(this.mInputMonitor.getInputChannel(), Looper.myLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHighPerfSessionTimeout(PipPerfHintController.PipHighPerfSession pipHighPerfSession) {
    }

    private void reloadResources() {
        this.mPipDragToResizeHandler.reloadResources(this.mContext);
        this.mTouchSlop = ViewConfiguration.get(this.mContext).getScaledTouchSlop();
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

    private void scheduleBoundsChange() {
        this.mPipTransitionState.lambda$postState$0(5, MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m(RESIZE_BOUNDS_CHANGE, true));
        this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_RESIZE);
    }

    private void snapToMovementBoundsEdge(Rect rect, Rect rect2) {
        int i = rect.left;
        rect.offsetTo(Math.abs(i - rect2.left) < Math.abs(rect2.right - i) ? rect2.left : rect2.right, this.mLastResizeBounds.top);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIsEnabled() {
        int i = 0;
        boolean z = this.mIsAttached && !this.mPipBoundsState.isStashed();
        if (z == this.mIsEnabled) {
            return;
        }
        this.mIsEnabled = z;
        disposeInputChannel();
        if (this.mIsEnabled) {
            this.mInputMonitor = this.mInputManager.monitorGestureInput("pip-resize", this.mPipDisplayLayoutState.getDisplayId());
            try {
                ShellExecutor shellExecutor = this.mMainExecutor;
                PipResizeGestureHandler$$ExternalSyntheticLambda1 pipResizeGestureHandler$$ExternalSyntheticLambda1 = new PipResizeGestureHandler$$ExternalSyntheticLambda1(i);
                pipResizeGestureHandler$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(pipResizeGestureHandler$$ExternalSyntheticLambda1);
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
        OplusLockIconView$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb, this.mAllowGesture, printWriter, strM, "mIsAttached="), this.mIsAttached, printWriter, strM, "mIsEnabled="), this.mIsEnabled, printWriter, strM, "mEnablePinchResize="), this.mEnablePinchResize, printWriter, strM, "mEnableDragCornerResize="), this.mEnableDragCornerResize, printWriter, strM, "mThresholdCrossed="), this.mThresholdCrossed, printWriter, strM, "mOhmOffset="), this.mOhmOffset, printWriter);
    }

    public void finishResize() {
        if (this.mLastResizeBounds.isEmpty()) {
            resetState();
            return;
        }
        FlexibleUtils.setFrameRateIfNeed(this.mPipTransitionState.getPinnedTaskLeash(), false);
        this.mStartBoundsAfterRelease.set(this.mLastResizeBounds);
        if (!this.mOngoingPinchToResize) {
            scheduleBoundsChange();
            return;
        }
        Point minSize = this.mPipBoundsState.getMinSize();
        Point maxSize = this.mPipBoundsState.getMaxSize();
        if (this.mLastResizeBounds.width() >= maxSize.x * 0.9f || this.mLastResizeBounds.height() >= maxSize.y * 0.9f) {
            resizeRectAboutCenter(this.mLastResizeBounds, maxSize.x, maxSize.y);
        }
        if (this.mLastResizeBounds.width() < minSize.x || this.mLastResizeBounds.height() < minSize.y) {
            resizeRectAboutCenter(this.mLastResizeBounds, minSize.x, minSize.y);
        }
        Rect movementBounds = this.mPipBoundsAlgorithm.getMovementBounds(this.mLastResizeBounds);
        snapToMovementBoundsEdge(this.mLastResizeBounds, movementBounds);
        this.mPipBoundsAlgorithm.applySnapFraction(this.mLastResizeBounds, this.mPipBoundsAlgorithm.getSnapFraction(this.mLastResizeBounds, movementBounds));
        scheduleBoundsChange();
    }

    public boolean getAllowGesture() {
        return this.mAllowGesture;
    }

    public int getCtrlType() {
        return this.mCtrlType;
    }

    public Rect getLastResizeBounds() {
        return this.mLastResizeBounds;
    }

    public boolean getThresholdCrossed() {
        return this.mThresholdCrossed;
    }

    public Rect getUserResizeBounds() {
        return this.mUserResizeBounds;
    }

    public boolean hasOngoingGesture() {
        return this.mCtrlType != 0 || this.mOngoingPinchToResize;
    }

    public void init() {
        reloadResources();
        this.mEnablePinchResize = this.mContext.getResources().getBoolean(R.bool.config_pipEnablePinchResize);
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        PipResizeGestureHandler$$ExternalSyntheticLambda1 pipResizeGestureHandler$$ExternalSyntheticLambda1 = new PipResizeGestureHandler$$ExternalSyntheticLambda1(1);
        pipResizeGestureHandler$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipBoundsState.addOnStashChangedListener(pipResizeGestureHandler$$ExternalSyntheticLambda1);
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

    public void onActivityPinned() {
        this.mIsAttached = true;
        updateIsEnabled();
        this.mEnableDragCornerResize = this.mPipDesktopState.isPipInDesktopMode();
    }

    public void onActivityUnpinned() {
        this.mIsAttached = false;
        this.mUserResizeBounds.setEmpty();
        updateIsEnabled();
    }

    public void onConfigurationChanged() {
        reloadResources();
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(@NonNull Context context) {
        this.mContext = context;
        reloadResources();
    }

    public void onInputEvent(InputEvent inputEvent) {
        if (this.mEnableDragCornerResize || this.mEnablePinchResize) {
            if (!this.mPipTouchState.getAllowInputEvents()) {
                LogUtil.logD(TAG, "onInputEvent not allowed input.");
                return;
            }
            if (this.mPipBoundsState.isStashed()) {
                resetState();
                LogUtil.logD(TAG, "onInputEvent is stashed.");
                return;
            }
            if (inputEvent instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) inputEvent;
                int actionMasked = motionEvent.getActionMasked();
                Rect bounds = this.mPipBoundsState.getBounds();
                if ((actionMasked == 1 || actionMasked == 3) && !bounds.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && this.mPhonePipMenuController.isMenuVisible()) {
                    this.mPhonePipMenuController.hideMenu();
                }
                Point minSize = this.mPipBoundsState.getMinSize();
                Point maxSize = this.mPipBoundsState.getMaxSize();
                if (this.mOngoingPinchToResize) {
                    this.mPipPinchToResizeHandler.onPinchResize(motionEvent, this.mDownPoint, this.mDownSecondPoint, this.mDownBounds, this.mLastPoint, this.mLastSecondPoint, this.mLastResizeBounds, this.mTouchSlop, minSize, maxSize);
                } else if (this.mEnableDragCornerResize) {
                    this.mPipDragToResizeHandler.onDragCornerResize(motionEvent, this.mLastResizeBounds, this.mDownPoint, this.mDownBounds, minSize, maxSize, this.mTouchSlop);
                }
            }
        }
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, @Nullable Bundle bundle) {
        if (i2 == 5) {
            if (bundle.getBoolean(RESIZE_BOUNDS_CHANGE)) {
                if (this.mPipBoundsState.getBounds().equals(this.mLastResizeBounds)) {
                    double snapFraction = this.mPipBoundsAlgorithm.getSnapFraction(this.mPipBoundsState.getBounds());
                    this.mLastResizeBounds.offset(0, (snapFraction < 1.5d || snapFraction > 3.5d) ? 1 : -1);
                }
                this.mWaitingForBoundsChangeTransition = true;
                this.mPipScheduler.scheduleAnimateResizePip(this.mLastResizeBounds, true, 250);
                return;
            }
            return;
        }
        if (i2 != 6) {
            if (i2 == 7 && this.mWaitingForBoundsChangeTransition) {
                this.mWaitingForBoundsChangeTransition = false;
                if (!this.mLastResizeBounds.isEmpty()) {
                    Rect rect = new Rect(this.mLastResizeBounds);
                    this.mUserResizeBounds.set(rect);
                    this.mPipScheduler.syncPipBoundsAfterResizeAborted(rect);
                    this.mPhonePipMenuController.updateMenuBounds(rect);
                    LogUtil.logD(TAG, "sync bounds after resize aborted/skipped destination=" + rect);
                }
                resetState();
                cleanUpHighPerfSessionMaybe();
                LogUtil.logD(TAG, "reset resize state after bounds-change aborted/skipped");
                return;
            }
            return;
        }
        if (this.mWaitingForBoundsChangeTransition) {
            this.mWaitingForBoundsChangeTransition = false;
            SurfaceControl pinnedTaskLeash = this.mPipTransitionState.getPinnedTaskLeash();
            Preconditions.checkState(pinnedTaskLeash != null, "No leash cached by mPipTransitionState=" + this.mPipTransitionState);
            SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class);
            SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class);
            Rect rect2 = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
            PipResizeAnimator pipResizeAnimator = new PipResizeAnimator(this.mContext, this.mSurfaceTransactionHelper, pinnedTaskLeash, transaction, transaction2, rect2, this.mStartBoundsAfterRelease, rect2, bundle.getInt("animating_bounds_change_duration", 0), this.mAngle);
            PipResizeGestureHandler$$ExternalSyntheticLambda2 pipResizeGestureHandler$$ExternalSyntheticLambda2 = new PipResizeGestureHandler$$ExternalSyntheticLambda2();
            pipResizeGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
            pipResizeGestureHandler$$ExternalSyntheticLambda2.f$1 = rect2;
            VarHandle.storeStoreFence();
            pipResizeAnimator.setAnimationEndCallback(pipResizeGestureHandler$$ExternalSyntheticLambda2);
            pipResizeAnimator.start();
        }
    }

    public void pilferPointers() {
        this.mInputManager.pilferPointers(this.mInputEventReceiver.getToken());
    }

    public void resetOngoingGesture() {
        resetState();
    }

    public void setAllowGesture(boolean z) {
        this.mAllowGesture = z;
    }

    public void setAngle(float f) {
        this.mAngle = f;
    }

    public void setCtrlType(int i) {
        this.mCtrlType = i;
    }

    public void setOhmOffset(int i) {
        this.mOhmOffset = i;
    }

    public void setThresholdCrossed(boolean z) {
        this.mThresholdCrossed = z;
    }

    public void setUserResizeBounds(Rect rect) {
        this.mUserResizeBounds.set(rect);
    }

    public void startHighPerfSession() {
        PipPerfHintController pipPerfHintController = this.mPipPerfHintController;
        if (pipPerfHintController != null) {
            PipResizeGestureHandler$$ExternalSyntheticLambda0 pipResizeGestureHandler$$ExternalSyntheticLambda0 = new PipResizeGestureHandler$$ExternalSyntheticLambda0();
            pipResizeGestureHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mPipHighPerfSession = pipPerfHintController.startSession(pipResizeGestureHandler$$ExternalSyntheticLambda0, "onPinchResize");
        }
    }

    public void userResizeTo(Rect rect, float f) {
        Rect rect2 = new Rect(rect);
        snapToMovementBoundsEdge(rect2, this.mPipBoundsAlgorithm.getMovementBounds(rect2));
        this.mPipBoundsAlgorithm.applySnapFraction(rect2, f);
        this.mPipBoundsState.setHasUserResizedPip(true);
    }

    public boolean willStartResizeGesture(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            return this.mEnableDragCornerResize && this.mPipDragToResizeHandler.isWithinDragResizeRegion((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }
        if (actionMasked != 5 || !this.mEnablePinchResize || motionEvent.getPointerCount() != 2) {
            return false;
        }
        this.mPipPinchToResizeHandler.onPinchResize(motionEvent, this.mDownPoint, this.mDownSecondPoint, this.mDownBounds, this.mLastPoint, this.mLastSecondPoint, this.mLastResizeBounds, this.mTouchSlop, this.mPipBoundsState.getMinSize(), this.mPipBoundsState.getMaxSize());
        boolean z = this.mAllowGesture;
        this.mOngoingPinchToResize = z;
        return z;
    }
}
