package com.android.wm.shell.pip2.phone;

import android.app.TaskInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Message;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.Preconditions;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.oplus.pip.util.LogUtil;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipTransitionState {
    public static final int CHANGED_PIP_BOUNDS = 7;
    public static final int CHANGING_PIP_BOUNDS = 6;
    public static final int ENTERED_PIP = 4;
    public static final int ENTERING_PIP = 3;
    public static final int EXITED_PIP = 9;
    public static final int EXITING_PIP = 8;
    private static final int FIRST_CUSTOM_STATE = 1000;
    public static final int SCHEDULED_BOUNDS_CHANGE = 5;
    public static final int SCHEDULED_ENTER_PIP = 2;
    public static final int SWIPING_TO_PIP = 1;
    private static final String TAG = "PipTransitionState";
    public static final int UNDEFINED = 0;
    private boolean mInSwipePipToHomeTransition;
    private boolean mIsExitingPip;
    private boolean mIsRecentAnimating;

    @ShellMainThread
    private final Handler mMainHandler;
    private Runnable mOnIdlePipTransitionStateRunnable;
    private SurfaceControl mPinnedTaskLeash;
    private TaskInfo mPipCandidateTaskInfo;
    private final PipDesktopState mPipDesktopState;
    private TaskInfo mPipTaskInfo;
    private int mState;
    private SurfaceControl mSwipePipToHomeOverlay;
    private int mPrevCustomState = 1000;
    private final Rect mSwipePipToHomeAppBounds = new Rect();
    private boolean mInFixedRotation = false;
    private boolean mIsDisplayChangeScheduled = false;
    private final Rect mSwipePipToHomeDestinationBounds = new Rect();
    private final List<PipTransitionStateChangedListener> mCallbacks = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface PipTransitionStateChangedListener {
        void onPipTransitionStateChanged(int i, int i2, Bundle bundle);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface TransitionState {
    }

    public PipTransitionState(@ShellMainThread Handler handler, PipDesktopState pipDesktopState) {
        this.mMainHandler = handler;
        this.mPipDesktopState = pipDesktopState;
    }

    private void dispatchPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        List<PipTransitionStateChangedListener> list = this.mCallbacks;
        PipTransitionState$$ExternalSyntheticLambda0 pipTransitionState$$ExternalSyntheticLambda0 = new PipTransitionState$$ExternalSyntheticLambda0();
        pipTransitionState$$ExternalSyntheticLambda0.f$0 = i;
        pipTransitionState$$ExternalSyntheticLambda0.f$1 = i2;
        pipTransitionState$$ExternalSyntheticLambda0.f$2 = bundle;
        VarHandle.storeStoreFence();
        list.forEach(pipTransitionState$$ExternalSyntheticLambda0);
    }

    private void maybeRunOnIdlePipTransitionStateCallback() {
        if (this.mOnIdlePipTransitionStateRunnable == null || !isPipStateIdle()) {
            return;
        }
        Message messageObtainMessage = this.mMainHandler.obtainMessage(PipTransitionState.class.hashCode());
        messageObtainMessage.setCallback(this.mOnIdlePipTransitionStateRunnable);
        this.mMainHandler.sendMessage(messageObtainMessage);
        this.mOnIdlePipTransitionStateRunnable = null;
    }

    private static String stateToString(int i) {
        switch (i) {
            case 0:
                return "undefined";
            case 1:
                return "swiping_to_pip";
            case 2:
                return "scheduled_enter_pip";
            case 3:
                return "entering-pip";
            case 4:
                return "entered-pip";
            case 5:
                return "scheduled_bounds_change";
            case 6:
                return "changing-bounds";
            case 7:
                return "changed-bounds";
            case 8:
                return "exiting-pip";
            case 9:
                return "exited-pip";
            default:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(i, "custom-state(", ")");
        }
    }

    public void addPipTransitionStateChangedListener(PipTransitionStateChangedListener pipTransitionStateChangedListener) {
        if (this.mCallbacks.contains(pipTransitionStateChangedListener)) {
            return;
        }
        this.mCallbacks.add(pipTransitionStateChangedListener);
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mState=" + stateToString(this.mState));
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mInFixedRotation=");
        OplusLockIconView$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb, this.mInFixedRotation, printWriter, strM, "mIsDisplayChangeScheduled="), this.mIsDisplayChangeScheduled, printWriter);
    }

    public int getCustomState() {
        int i = this.mPrevCustomState + 1;
        this.mPrevCustomState = i;
        return i;
    }

    public boolean getExitingPipState() {
        return this.mIsExitingPip;
    }

    public Runnable getOnIdlePipTransitionStateRunnable() {
        return this.mOnIdlePipTransitionStateRunnable;
    }

    public SurfaceControl getPinnedTaskLeash() {
        return this.mPinnedTaskLeash;
    }

    public TaskInfo getPipCandidateTaskInfo() {
        return this.mPipCandidateTaskInfo;
    }

    public TaskInfo getPipTaskInfo() {
        return this.mPipTaskInfo;
    }

    public WindowContainerToken getPipTaskToken() {
        TaskInfo taskInfo = this.mPipTaskInfo;
        if (taskInfo != null) {
            return taskInfo.getToken();
        }
        return null;
    }

    public int getState() {
        return this.mState;
    }

    public Rect getSwipePipToHomeAppBounds() {
        return this.mSwipePipToHomeAppBounds;
    }

    public Rect getSwipePipToHomeDestinationBounds() {
        return this.mSwipePipToHomeDestinationBounds;
    }

    public SurfaceControl getSwipePipToHomeOverlay() {
        return this.mSwipePipToHomeOverlay;
    }

    public boolean isDisplayChangeScheduled() {
        return this.mIsDisplayChangeScheduled;
    }

    public boolean isEnterPipScheduled() {
        int i = this.mState;
        return i == 3 || i == 2;
    }

    public boolean isInFixedRotation() {
        return this.mInFixedRotation;
    }

    public boolean isInPip() {
        int i = this.mState;
        return i > 3 && i < 8;
    }

    public boolean isInSwipePipToHomeTransition() {
        return this.mInSwipePipToHomeTransition;
    }

    public boolean isPipStateIdle() {
        int i = this.mState;
        return ((i != 4 && i != 7) || isInFixedRotation() || isDisplayChangeScheduled()) ? false : true;
    }

    public boolean isRecentAnimating() {
        return this.mIsRecentAnimating;
    }

    public void postState(int i, Bundle bundle) {
        Handler handler = this.mMainHandler;
        PipTransitionState$$ExternalSyntheticLambda1 pipTransitionState$$ExternalSyntheticLambda1 = new PipTransitionState$$ExternalSyntheticLambda1();
        pipTransitionState$$ExternalSyntheticLambda1.f$0 = this;
        pipTransitionState$$ExternalSyntheticLambda1.f$1 = i;
        pipTransitionState$$ExternalSyntheticLambda1.f$2 = bundle;
        VarHandle.storeStoreFence();
        handler.post(pipTransitionState$$ExternalSyntheticLambda1);
    }

    public boolean removePipTransitionStateChangedListener(PipTransitionStateChangedListener pipTransitionStateChangedListener) {
        return this.mCallbacks.remove(pipTransitionStateChangedListener);
    }

    public void resetSwipePipToHomeState() {
        this.mInSwipePipToHomeTransition = false;
        this.mSwipePipToHomeOverlay = null;
        this.mSwipePipToHomeAppBounds.setEmpty();
        LogUtil.logD(TAG, "resetSwipePipToHomeState.");
        this.mSwipePipToHomeDestinationBounds.setEmpty();
    }

    public void setExitingPipState(boolean z) {
        this.mIsExitingPip = z;
    }

    public void setInFixedRotation(boolean z) {
        this.mInFixedRotation = z;
        if (z) {
            return;
        }
        maybeRunOnIdlePipTransitionStateCallback();
    }

    public void setIsDisplayChangeScheduled(boolean z) {
        if (this.mIsDisplayChangeScheduled != z) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3530117128314733839L, 12L, String.valueOf(TAG), Boolean.valueOf(z), String.valueOf(Debug.getCallers(4, "    ")));
            }
            this.mIsDisplayChangeScheduled = z;
        }
    }

    public void setIsRecentAnimating(boolean z) {
        this.mIsRecentAnimating = z;
    }

    public void setOnIdlePipTransitionStateRunnable(Runnable runnable) {
        this.mMainHandler.removeMessages(PipTransitionState.class.hashCode());
        this.mOnIdlePipTransitionStateRunnable = runnable;
        maybeRunOnIdlePipTransitionStateCallback();
    }

    public void setPinnedTaskLeash(SurfaceControl surfaceControl) {
        this.mPinnedTaskLeash = surfaceControl;
    }

    public void setPipCandidateTaskInfo(TaskInfo taskInfo) {
        this.mPipCandidateTaskInfo = taskInfo;
    }

    public void setPipTaskInfo(TaskInfo taskInfo) {
        this.mPipTaskInfo = taskInfo;
    }

    /* renamed from: setState, reason: merged with bridge method [inline-methods] */
    public void lambda$postState$0(int i, Bundle bundle) {
        if (i == 3 || i == 1 || i == 5 || i == 6) {
            Preconditions.checkArgument((bundle == null || bundle.isEmpty()) ? false : true, "No extra bundle for %s state.", new Object[]{stateToString(i)});
        }
        String str = TAG;
        LogUtil.logWithCaller(str, "setState from=" + stateToString(this.mState) + " to=" + stateToString(i, bundle));
        if (!shouldTransitionToState(i)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1666289151864521045L, 0L, String.valueOf(str), String.valueOf(stateToString(i, bundle)), String.valueOf(this));
                return;
            }
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4245566374450744781L, 0L, String.valueOf(str), String.valueOf(stateToString(this.mState)), String.valueOf(stateToString(i, bundle)));
        }
        if (i == 8) {
            setExitingPipState(true);
            setIsDisplayChangeScheduled(false);
        } else {
            setExitingPipState(false);
        }
        int i2 = this.mState;
        if (i2 != i) {
            this.mState = i;
            dispatchPipTransitionStateChanged(i2, i, bundle);
        }
        if (this.mInFixedRotation && this.mState == 9) {
            LogUtil.logD(str, "Clear sticky mInFixedRotation on " + stateToString(this.mState));
            setInFixedRotation(false);
        }
        maybeRunOnIdlePipTransitionStateCallback();
    }

    public void setSwipePipToHomeDestinationBounds(Rect rect) {
        this.mSwipePipToHomeDestinationBounds.set(rect);
    }

    public void setSwipePipToHomeState(SurfaceControl surfaceControl, Rect rect) {
        this.mInSwipePipToHomeTransition = true;
        if (surfaceControl != null && !rect.isEmpty()) {
            this.mSwipePipToHomeOverlay = surfaceControl;
            this.mSwipePipToHomeAppBounds.set(rect);
        }
        LogUtil.logD(TAG, "setSwipePipToHome appBounds=" + rect);
    }

    public boolean shouldTransitionToState(int i) {
        PipDesktopState pipDesktopState;
        if (i == 2) {
            return !(isInPip() || this.mState == 3) || isPipStateIdle();
        }
        if (i != 5) {
            return true;
        }
        return isPipStateIdle() && ((pipDesktopState = this.mPipDesktopState) == null || !pipDesktopState.isDragToDesktopInProgress());
    }

    public String toString() {
        String strStateToString = stateToString(this.mState);
        boolean z = this.mInSwipePipToHomeTransition;
        return KeyguardLogger$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m("PipTransitionState(mState=", strStateToString, ", mInSwipePipToHomeTransition=", z, ", mIsDisplayChangeScheduled="), this.mIsDisplayChangeScheduled, ", mInFixedRotation=", this.mInFixedRotation);
    }

    public void postState(int i) {
        postState(i, null);
    }

    private static String stateToString(int i, Bundle bundle) {
        return "state=" + stateToString(i) + " with extra=" + bundle;
    }

    public void setState(int i) {
        lambda$postState$0(i, null);
    }
}
