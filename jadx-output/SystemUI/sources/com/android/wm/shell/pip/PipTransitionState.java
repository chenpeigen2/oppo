package com.android.wm.shell.pip;

import android.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipTransitionState {
    public static final int ENTERED_PIP = 4;
    public static final int ENTERING_PIP = 3;
    public static final int ENTRY_SCHEDULED = 2;
    public static final int EXITING_PIP = 5;
    public static final int TASK_APPEARED = 1;
    public static final int UNDEFINED = 0;
    private boolean mInSwipePipToHomeTransition;
    private boolean mIsExitingPip;
    private final List<OnPipTransitionStateChangedListener> mOnPipTransitionStateChangedListeners = new ArrayList();
    private int mState = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnPipTransitionStateChangedListener {
        void onPipTransitionStateChanged(int i, int i2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface TransitionState {
    }

    public static boolean hasEnteredPip(int i) {
        return i == 4;
    }

    public static boolean isEnteringPip(int i) {
        return i == 3;
    }

    public static boolean isInPip(int i) {
        return i >= 1 && i != 5;
    }

    private String stateToString() {
        int i = this.mState;
        if (i == 0) {
            return "undefined";
        }
        if (i == 1) {
            return "task-appeared";
        }
        if (i == 2) {
            return "entry-scheduled";
        }
        if (i == 3) {
            return "entering-pip";
        }
        if (i == 4) {
            return "entered-pip";
        }
        if (i == 5) {
            return "exiting-pip";
        }
        PipTransitionState$$ExternalSyntheticBUOutline0.m(this.mState, "Unknown state: ");
        return null;
    }

    public void addOnPipTransitionStateChangedListener(@NonNull OnPipTransitionStateChangedListener onPipTransitionStateChangedListener) {
        this.mOnPipTransitionStateChangedListeners.add(onPipTransitionStateChangedListener);
    }

    public boolean getExitingPipState() {
        return this.mIsExitingPip;
    }

    public boolean getInSwipePipToHomeTransition() {
        return this.mInSwipePipToHomeTransition;
    }

    public int getTransitionState() {
        return this.mState;
    }

    public void removeOnPipTransitionStateChangedListener(@NonNull OnPipTransitionStateChangedListener onPipTransitionStateChangedListener) {
        this.mOnPipTransitionStateChangedListeners.remove(onPipTransitionStateChangedListener);
    }

    public void setExitingPipState(boolean z) {
        this.mIsExitingPip = z;
    }

    public void setInSwipePipToHomeTransition(boolean z) {
        this.mInSwipePipToHomeTransition = z;
    }

    public void setTransitionState(int i) {
        if (i == 5) {
            setExitingPipState(true);
        } else {
            setExitingPipState(false);
        }
        if (this.mState != i) {
            for (int i2 = 0; i2 < this.mOnPipTransitionStateChangedListeners.size(); i2++) {
                this.mOnPipTransitionStateChangedListeners.get(i2).onPipTransitionStateChanged(this.mState, i);
            }
            this.mState = i;
        }
    }

    public boolean shouldBlockResizeRequest() {
        int i = this.mState;
        return i < 3 || i == 5;
    }

    public String toString() {
        return "PipTransitionState(mState=" + stateToString() + ", mInSwipePipToHomeTransition=" + this.mInSwipePipToHomeTransition + ")";
    }

    public boolean hasEnteredPip() {
        return hasEnteredPip(this.mState);
    }

    public boolean isEnteringPip() {
        return isEnteringPip(this.mState);
    }

    public boolean isInPip() {
        return isInPip(this.mState);
    }
}
