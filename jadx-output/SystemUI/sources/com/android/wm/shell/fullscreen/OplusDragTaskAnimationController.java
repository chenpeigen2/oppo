package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.Slog;
import android.view.SurfaceControl;
import android.widget.Toast;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellBackgroundThread;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.animation.DynamicAnimation;
import com.oplus.animation.FloatValueHolder;
import com.oplus.animation.SpringAnimation;
import com.oplus.animation.SpringForce;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.view.inputmethod.OplusInputMethodManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OplusDragTaskAnimationController {
    private static final int BORDERLINE = 6;
    private static final int INVALID_STATE = -1;
    public static final String KEY_FLEXIBLE_TASK_SHOW_UNSUPPORTED_TOAST = "androidx.activity.ShowUnSupportToast";
    private static final int MSG_NO_SUPPORT_FLEXIBLE_SPLIT_TOAST = 2;
    private static final int MSG_THREE_FLEXIBLE_SPLIT_TOAST = 1;
    private static final String TAG = "DragAnimationController";
    private static final int WAIT_TO_ANIMATION = 200;
    private static OplusDragTaskAnimationController mOplusDragTaskAnimationController;
    private OplusDragTaskFullAnimation mAnimationState;
    private Context mContext;
    private int mDownX;
    private int mDownY;
    private SurfaceControl mFullTaskLeash;
    private Handler mMainHandler;
    private Runnable mScheduleTask;
    private SplitScreenController mSplitScreenController;
    private SpringAnimation mSpringAnimationX;
    private SpringAnimation mSpringAnimationY;
    private int mStatusBarHeight;
    private ActivityManager.RunningTaskInfo mTaskInfo;
    private ShellTaskOrganizer mTaskOrganizer;
    private int mUserId;
    private Point mTempPoint = new Point();
    private int mState = -1;
    private boolean mIsHandleUp = false;
    private boolean mIsAnimationXFinished = false;
    private boolean mIsAnimationYFinished = false;
    private boolean mDetermineSupportPocketStudio = false;
    private boolean mDetermineSupportZoomMode = false;
    private boolean mUnSupportPocketStudio = false;
    private boolean mUnSupportZoomMode = false;
    private final Object mScheduleTaskLock = new Object();

    private OplusDragTaskAnimationController(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, ShellTaskOrganizer shellTaskOrganizer) {
        this.mAnimationState = null;
        OplusDragTaskAnimationController$$ExternalSyntheticLambda3 oplusDragTaskAnimationController$$ExternalSyntheticLambda3 = new OplusDragTaskAnimationController$$ExternalSyntheticLambda3();
        oplusDragTaskAnimationController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mScheduleTask = oplusDragTaskAnimationController$$ExternalSyntheticLambda3;
        this.mContext = context;
        this.mMainHandler = new Handler(this.mContext.getMainLooper()) { // from class: com.android.wm.shell.fullscreen.OplusDragTaskAnimationController.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    OplusDragTaskAnimationController.this.showThreeFlexibleCanvasNotify();
                } else if (i == 2) {
                    SplitToggleHelper.getInstance().showAppNotSupportWarn(-1, (String) message.obj);
                }
                super.handleMessage(message);
            }
        };
        this.mTaskInfo = runningTaskInfo;
        this.mFullTaskLeash = surfaceControl;
        this.mSplitScreenController = SplitToggleHelper.getInstance().mDivider;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mUserId = ActivityManager.getCurrentUser();
        this.mAnimationState = new OplusDragTaskFullAnimation(this.mContext, this.mTaskInfo, this.mFullTaskLeash, this, this.mTaskOrganizer);
        this.mStatusBarHeight = SystemBarUtils.getStatusBarHeight(this.mContext);
    }

    public static OplusDragTaskAnimationController getInstance(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, ShellTaskOrganizer shellTaskOrganizer) {
        OplusDragTaskAnimationController oplusDragTaskAnimationController = mOplusDragTaskAnimationController;
        if (oplusDragTaskAnimationController == null) {
            mOplusDragTaskAnimationController = new OplusDragTaskAnimationController(context, runningTaskInfo, surfaceControl, shellTaskOrganizer);
        } else {
            oplusDragTaskAnimationController.init(context, runningTaskInfo, surfaceControl);
        }
        return mOplusDragTaskAnimationController;
    }

    private void handleMoveInAnim(int i, int i2) {
        if (this.mAnimationState == null || isForbidDragEnter()) {
            Fragment$5$$ExternalSyntheticOutline0.m(this.mState, TAG, new StringBuilder("handleMoveInAnim, not get animationState, state:"));
            return;
        }
        if (Math.abs(i - this.mDownX) < 6 && Math.abs(i2 - this.mDownY) < 6 && this.mAnimationState.getState() < 4) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("handleMoveInAnim x:", i, i2, " y:", " mDownX:");
            sbM.append(this.mDownX);
            sbM.append(" mDownY:");
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mDownY, TAG, sbM);
            return;
        }
        int state = this.mAnimationState.getState();
        if (LogUtil.DEBUG) {
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(state, TAG, FloatList$$ExternalSyntheticOutline0.m("handleMoveInAnim x:", i, i2, " y:", " state:"));
        }
        if (state >= 4 && state < 11) {
            this.mAnimationState.handleMove(i, i2);
        } else {
            this.mDownX = i;
            this.mDownY = i2;
        }
    }

    private void handleUpInAnim(int i, int i2) {
        boolean z = LogUtil.DEBUG;
        if (z) {
            Slog.d(TAG, "handleUpInAnim x:" + i + " y:" + i2);
        }
        if (!this.mIsHandleUp || !this.mIsAnimationYFinished || !this.mIsAnimationXFinished) {
            Slog.d(TAG, "handleUpInAnim return mIsHandleUp: " + this.mIsHandleUp + " mIsAnimationYFinished:" + this.mIsAnimationYFinished + " mIsAnimationXFinished:" + this.mIsAnimationXFinished);
            return;
        }
        this.mIsHandleUp = false;
        removeAllToast();
        this.mState = -1;
        if (this.mAnimationState == null || isForbidDragEnter()) {
            Log.e(TAG, "handleUpInAnim no animationState");
            return;
        }
        int state = this.mAnimationState.getState();
        if (z) {
            ExifInterface$$ExternalSyntheticOutline1.m(state, "handleUpInAnim state:", TAG);
        }
        if (state == 1) {
            if (this.mMainHandler.hasCallbacks(this.mScheduleTask)) {
                Log.d(TAG, "handleMove remove scheduleTask");
                this.mMainHandler.removeCallbacks(this.mScheduleTask);
            }
            synchronized (this.mScheduleTaskLock) {
                try {
                    if (this.mAnimationState.getState() == 1) {
                        this.mAnimationState.setState(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (this.mAnimationState.getState() != 0) {
            this.mAnimationState.handleUp(i, i2);
        }
    }

    private void init(Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        this.mContext = context;
        this.mTaskInfo = runningTaskInfo;
        this.mFullTaskLeash = surfaceControl;
        this.mUserId = ActivityManager.getCurrentUser();
        this.mDetermineSupportZoomMode = false;
        this.mDetermineSupportPocketStudio = false;
    }

    private void initSpringAnimationOnHorizontal() {
        SpringAnimation springAnimation = this.mSpringAnimationX;
        if (springAnimation != null && springAnimation.isRunning()) {
            Log.d(TAG, "spring animation on horizontal is running");
            return;
        }
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(OplusFlexibleWindowAnimationUtils.STIFFNESS_FROM_RESPONSE).setDampingRatio(OplusFlexibleWindowAnimationUtils.DAMPING_RATIO_FROM_BOUNCE);
        SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(this.mDownX));
        this.mSpringAnimationX = springAnimation2;
        springAnimation2.setSpring(springForce);
        int i = 1;
        OplusDragTaskAnimationController$$ExternalSyntheticLambda1 oplusDragTaskAnimationController$$ExternalSyntheticLambda1 = new OplusDragTaskAnimationController$$ExternalSyntheticLambda1(i);
        oplusDragTaskAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        OplusDragTaskAnimationController$$ExternalSyntheticLambda2 oplusDragTaskAnimationController$$ExternalSyntheticLambda2 = new OplusDragTaskAnimationController$$ExternalSyntheticLambda2(i);
        oplusDragTaskAnimationController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSpringAnimationX.addUpdateListener(oplusDragTaskAnimationController$$ExternalSyntheticLambda1);
        this.mSpringAnimationX.addEndListener(oplusDragTaskAnimationController$$ExternalSyntheticLambda2);
        this.mSpringAnimationX.setStartValue(this.mDownX);
        this.mSpringAnimationX.animateToFinalPosition(this.mDownX);
        this.mSpringAnimationX.start();
    }

    private void initSpringAnimationOnVertical() {
        SpringAnimation springAnimation = this.mSpringAnimationY;
        if (springAnimation != null && springAnimation.isRunning()) {
            Log.d(TAG, "spring animation on vertical is running");
            return;
        }
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(OplusFlexibleWindowAnimationUtils.STIFFNESS_FROM_RESPONSE).setDampingRatio(OplusFlexibleWindowAnimationUtils.DAMPING_RATIO_FROM_BOUNCE);
        SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(this.mDownY));
        this.mSpringAnimationY = springAnimation2;
        springAnimation2.setSpring(springForce);
        int i = 0;
        OplusDragTaskAnimationController$$ExternalSyntheticLambda1 oplusDragTaskAnimationController$$ExternalSyntheticLambda1 = new OplusDragTaskAnimationController$$ExternalSyntheticLambda1(i);
        oplusDragTaskAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        OplusDragTaskAnimationController$$ExternalSyntheticLambda2 oplusDragTaskAnimationController$$ExternalSyntheticLambda2 = new OplusDragTaskAnimationController$$ExternalSyntheticLambda2(i);
        oplusDragTaskAnimationController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSpringAnimationY.addUpdateListener(oplusDragTaskAnimationController$$ExternalSyntheticLambda1);
        this.mSpringAnimationY.addEndListener(oplusDragTaskAnimationController$$ExternalSyntheticLambda2);
        this.mSpringAnimationY.setStartValue(this.mDownY);
        this.mSpringAnimationY.animateToFinalPosition(this.mDownY);
        this.mSpringAnimationY.start();
    }

    private boolean isForbidDragEnter() {
        return (isPocketStudioMultiWindowSupported() || allowEnterZoomMode()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpringAnimationOnHorizontal$1(DynamicAnimation dynamicAnimation, float f, float f2) {
        Point point = this.mTempPoint;
        point.set((int) f, point.y);
        this.mIsAnimationXFinished = false;
        Point point2 = this.mTempPoint;
        handleMoveInAnim(point2.x, point2.y);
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
        Point point = this.mTempPoint;
        point.set(point.x, (int) f);
        this.mIsAnimationYFinished = false;
        Point point2 = this.mTempPoint;
        handleMoveInAnim(point2.x, point2.y);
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
    public /* synthetic */ void lambda$new$0() {
        synchronized (this.mScheduleTaskLock) {
            try {
                boolean z = this.mIsHandleUp;
                OplusDragTaskFullAnimation oplusDragTaskFullAnimation = this.mAnimationState;
                if (z) {
                    oplusDragTaskFullAnimation.setState(0);
                    this.mAnimationState.startFlexibleWindowDragOver(5, false);
                    return;
                }
                int state = oplusDragTaskFullAnimation.getState();
                Log.d(TAG, "scheduleTask run:" + state);
                if (state == 1) {
                    this.mAnimationState.handleState(2);
                    OplusInputMethodManager.getInstance().hideCurrentInputMethod();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showThreeFlexibleCanvasNotify$5(String str) {
        Toast.makeText(this.mContext, str, 0).show();
    }

    private void removeAllToast() {
        if (this.mMainHandler.hasMessages(1)) {
            this.mMainHandler.removeMessages(1);
        }
        if (this.mMainHandler.hasMessages(2)) {
            this.mMainHandler.removeMessages(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showThreeFlexibleCanvasNotify() {
        ShellExecutor executor = ShellBackgroundThread.getExecutor();
        String string = this.mContext.getString(R.string.no_support_three_flexible_zoom_to_split_text);
        if (executor != null) {
            OplusDragTaskAnimationController$$ExternalSyntheticLambda0 oplusDragTaskAnimationController$$ExternalSyntheticLambda0 = new OplusDragTaskAnimationController$$ExternalSyntheticLambda0();
            oplusDragTaskAnimationController$$ExternalSyntheticLambda0.f$0 = this;
            oplusDragTaskAnimationController$$ExternalSyntheticLambda0.f$1 = string;
            VarHandle.storeStoreFence();
            executor.execute(oplusDragTaskAnimationController$$ExternalSyntheticLambda0);
        }
    }

    public boolean allowEnterZoomMode() {
        if (this.mDetermineSupportZoomMode) {
            return this.mUnSupportZoomMode;
        }
        this.mUnSupportZoomMode = FlexibleUtils.isSupportFreeform(this.mTaskInfo, this.mUserId, MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m(KEY_FLEXIBLE_TASK_SHOW_UNSUPPORTED_TOAST, false));
        this.mDetermineSupportZoomMode = true;
        StringBuilder sb = new StringBuilder("isSupportZoomMode:");
        sb.append(this.mUnSupportZoomMode);
        sb.append(" userId:");
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mUserId, TAG, sb);
        return this.mUnSupportZoomMode;
    }

    public Point getDownPoint() {
        return new Point(this.mDownX, this.mDownY);
    }

    public int getStatusBarHeight() {
        return this.mStatusBarHeight;
    }

    public void handleDown(int i, int i2, boolean z) {
        OplusDragTaskAnimationController oplusDragTaskAnimationController;
        this.mIsHandleUp = false;
        if (isForbidDragEnter()) {
            Slog.d(TAG, "handleDown supports neither floating window nor split screen");
            SplitToggleHelper.getInstance().showNotSupportFlexibleTaskToast(this.mContext.getString(R.string.full_tips_not_support_split_and_zoom));
            return;
        }
        OplusDragTaskFullAnimation oplusDragTaskFullAnimation = this.mAnimationState;
        if (oplusDragTaskFullAnimation != null) {
            oplusDragTaskFullAnimation.updateTaskInfo(this.mContext, this.mTaskInfo, this.mFullTaskLeash, z);
            oplusDragTaskAnimationController = this;
        } else {
            oplusDragTaskAnimationController = this;
            OplusDragTaskFullAnimation oplusDragTaskFullAnimation2 = new OplusDragTaskFullAnimation(this.mContext, this.mTaskInfo, this.mFullTaskLeash, oplusDragTaskAnimationController, this.mTaskOrganizer);
            oplusDragTaskAnimationController.mAnimationState = oplusDragTaskFullAnimation2;
            oplusDragTaskFullAnimation2.updateTaskInfo(oplusDragTaskAnimationController.mContext, oplusDragTaskAnimationController.mTaskInfo, oplusDragTaskAnimationController.mFullTaskLeash, z);
        }
        oplusDragTaskAnimationController.mDownX = i;
        oplusDragTaskAnimationController.mDownY = i2;
        oplusDragTaskAnimationController.mTempPoint.set(i, i2);
        OplusDragTaskFullAnimation oplusDragTaskFullAnimation3 = oplusDragTaskAnimationController.mAnimationState;
        if (oplusDragTaskFullAnimation3 != null && oplusDragTaskFullAnimation3.getState() == 0) {
            if (oplusDragTaskAnimationController.mMainHandler.hasCallbacks(oplusDragTaskAnimationController.mScheduleTask)) {
                Log.d(TAG, "handleDown remove scheduleTask");
                oplusDragTaskAnimationController.mMainHandler.removeCallbacks(oplusDragTaskAnimationController.mScheduleTask);
            }
            oplusDragTaskAnimationController.mAnimationState.handleState(1);
            oplusDragTaskAnimationController.mMainHandler.post(oplusDragTaskAnimationController.mScheduleTask);
        }
        oplusDragTaskAnimationController.initSpringAnimationOnHorizontal();
        oplusDragTaskAnimationController.initSpringAnimationOnVertical();
    }

    public void handleMove(int i, int i2) {
        this.mIsHandleUp = false;
        if (isForbidDragEnter()) {
            return;
        }
        if (LogUtil.DEBUG) {
            Slog.d(TAG, "handleMove x:" + i + " y:" + i2);
        }
        this.mSpringAnimationX.animateToFinalPosition(i);
        this.mSpringAnimationY.animateToFinalPosition(i2);
    }

    public void handleUp(int i, int i2) {
        this.mIsHandleUp = true;
        if (LogUtil.DEBUG) {
            Slog.d(TAG, "handleUp x:" + i + " y:" + i2);
        }
        SpringAnimation springAnimation = this.mSpringAnimationX;
        boolean z = springAnimation != null && springAnimation.isRunning();
        SpringAnimation springAnimation2 = this.mSpringAnimationY;
        boolean z2 = springAnimation2 != null && springAnimation2.isRunning();
        if (!z && !z2) {
            handleUpInAnim(i, i2);
            return;
        }
        if (z) {
            this.mSpringAnimationX.animateToFinalPosition(i);
            this.mSpringAnimationX.skipToEnd();
        }
        if (z2) {
            this.mSpringAnimationY.animateToFinalPosition(i2);
            this.mSpringAnimationY.skipToEnd();
        }
    }

    public void interruptDrag() {
        OplusDragTaskFullAnimation oplusDragTaskFullAnimation = this.mAnimationState;
        if (oplusDragTaskFullAnimation != null) {
            oplusDragTaskFullAnimation.interruptDrag();
        }
    }

    public boolean isPocketStudioMultiWindowSupported() {
        if (this.mDetermineSupportPocketStudio) {
            return this.mUnSupportPocketStudio;
        }
        this.mDetermineSupportPocketStudio = true;
        boolean zIsPocketStudioMultiWindowSupported = FlexibleWindowManager.getInstance().isPocketStudioMultiWindowSupported(this.mTaskInfo);
        this.mUnSupportPocketStudio = zIsPocketStudioMultiWindowSupported;
        return zIsPocketStudioMultiWindowSupported;
    }

    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        OplusDragTaskFullAnimation oplusDragTaskFullAnimation;
        if (runningTaskInfo.taskId == this.mTaskInfo.taskId && (oplusDragTaskFullAnimation = this.mAnimationState) != null) {
            oplusDragTaskFullAnimation.resetAllVanish(runningTaskInfo);
        }
    }

    public void resetAnimation() {
        this.mIsHandleUp = false;
    }
}
