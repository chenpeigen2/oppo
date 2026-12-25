package com.android.wm.shell.splitscreen;

import android.annotation.NonNull;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;
import com.android.wm.shell.transition.Transitions;
import com.oplus.splitscreen.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SplitScreenTransitionExt {
    public static final int TRANSIT_MOVE_TASKS_TO_SPLIT_STAGES = 1105;
    private static final int TRANSIT_OPLUS_SPLIT_SCREEN = 100;
    public static final int TRANSIT_SPLIT_SCREEN_OPEN_MINIMIZED_TO_NORMAL = 1101;
    public static final int TRANSIT_SPLIT_SCREEN_OPEN_TO_MINIMIZED = 1102;
    public static final int TRANSIT_SPLIT_SCREEN_OPEN_TO_MINIMIZED_BOTTMO_OR_RIGHT = 1103;
    public static final int TRANSIT_SPLIT_SCREEN_OPEN_TO_NORMAL_BY_APPLICATION = 1104;
    private final SplitScreenTransitions mSplitScreenTransitions;
    private final StageCoordinator mStageCoordinator;
    private final TransactionPool mTransactionPool;
    private final Transitions mTransitions;
    private final String TAG = "SplitScreenTransitionExt";
    private final ArrayList<SplitTransitionCallback> mExtraTransitionFinishedCallbacks = new ArrayList<>();
    private final ArrayList<SplitTransitionCallback> mEvic = new ArrayList<>();
    private DismissSessionWrapper mPendingDismissWrapper = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class DismissSessionWrapper {
        SplitScreenTransitions.DismissSession mDismissSession;
        boolean mNeedToTop;
        WindowContainerToken mToTopAppTaskToken;
        boolean mIsDirty = false;
        long mCreateTime = 0;
        public boolean mNeedCheckDirty = false;

        public DismissSessionWrapper(SplitScreenTransitionExt splitScreenTransitionExt, SplitScreenTransitions.DismissSession dismissSession) {
            this.mDismissSession = dismissSession;
        }

        public boolean isDirtySession() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LogUtil.debugD("SplitScreenTransitionExt", "isDirtySession, dismissSession=" + this.mDismissSession + ", createTime=" + this.mCreateTime + ", currentTime=" + jCurrentTimeMillis);
            if (this.mNeedCheckDirty && !this.mIsDirty) {
                this.mIsDirty = jCurrentTimeMillis - this.mCreateTime > 3000;
            }
            return this.mIsDirty;
        }

        public void setNeedCheckIsDirty(boolean z) {
            this.mNeedCheckDirty = z;
            if (z) {
                this.mCreateTime = System.currentTimeMillis();
                LogUtil.debugD("SplitScreenTransitionExt", "setNeedCheckIsDirty, dismissSession=" + this.mDismissSession + ", createTime=" + this.mCreateTime);
            }
        }

        public void setNeedToTop(boolean z) {
            this.mNeedToTop = z;
        }

        public void setToTopAppTaskToken(WindowContainerToken windowContainerToken) {
            this.mToTopAppTaskToken = windowContainerToken;
        }
    }

    public SplitScreenTransitionExt(@NonNull SplitScreenTransitions splitScreenTransitions, @NonNull TransactionPool transactionPool, @NonNull Transitions transitions, @NonNull StageCoordinator stageCoordinator) {
        this.mSplitScreenTransitions = splitScreenTransitions;
        this.mTransactionPool = transactionPool;
        this.mTransitions = transitions;
        this.mStageCoordinator = stageCoordinator;
    }

    public void addExtraTransitionFinishedCallbacks(SplitScreenTransitions.TransitionFinishedCallback transitionFinishedCallback, SplitScreenTransitions.TransitSession transitSession, boolean z) {
        this.mExtraTransitionFinishedCallbacks.add(new SplitTransitionCallback(transitionFinishedCallback, transitSession, z));
    }

    public void clearTransitSessionWrapper(SplitScreenTransitions.TransitSession transitSession) {
        if (transitSession != null && (transitSession instanceof SplitScreenTransitions.DismissSession)) {
            clearTransitSessionWrapper((SplitScreenTransitions.DismissSession) transitSession);
        }
    }

    public DismissSessionWrapper getDismissTransitionWrapper(SplitScreenTransitions.DismissSession dismissSession) {
        DismissSessionWrapper dismissSessionWrapper;
        if (dismissSession == null || (dismissSessionWrapper = this.mPendingDismissWrapper) == null || dismissSessionWrapper.mDismissSession != dismissSession) {
            return null;
        }
        return dismissSessionWrapper;
    }

    public SplitScreenTransitions.DismissSession getPendingDismiss() {
        return this.mSplitScreenTransitions.mPendingDismiss;
    }

    public boolean hasPendingDismiss() {
        return this.mSplitScreenTransitions.mPendingDismiss != null;
    }

    public boolean hasPendingEnter() {
        return this.mSplitScreenTransitions.mPendingEnter != null;
    }

    public void playDragDismissAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull WindowContainerToken windowContainerToken, @NonNull SplitDecorManager splitDecorManager, @NonNull WindowContainerToken windowContainerToken2) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            SurfaceControl leash = change.getLeash();
            int mode = change.getMode();
            if ((mode == 1 || mode == 3) && (change.getFlags() & 512) != 0) {
                transaction.setAlpha(leash, 1.0f);
            }
        }
    }

    public void transitionOnFinished(SplitScreenTransitions.TransitSession transitSession, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction, boolean z) {
        ArrayList<SplitTransitionCallback> arrayList;
        if (transitSession != null && this.mExtraTransitionFinishedCallbacks.size() != 0) {
            int i = 0;
            while (true) {
                int size = this.mExtraTransitionFinishedCallbacks.size();
                arrayList = this.mExtraTransitionFinishedCallbacks;
                if (i >= size) {
                    break;
                }
                arrayList.get(i).onFinished(transitSession, windowContainerTransaction, transaction, z);
                i++;
            }
            arrayList.removeAll(this.mEvic);
            this.mEvic.clear();
        }
        clearTransitSessionWrapper(transitSession);
    }

    public void transitionSessionOnConsumed(SplitScreenTransitions.TransitSession transitSession, boolean z) {
        transitionOnFinished(transitSession, null, null, true);
    }

    public void transitionSessionOnFinished(SplitScreenTransitions.TransitSession transitSession, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        transitionOnFinished(transitSession, windowContainerTransaction, transaction, false);
    }

    public void addExtraTransitionFinishedCallbacks(SplitScreenTransitions.TransitionFinishedCallback transitionFinishedCallback, SplitScreenTransitions.TransitSession transitSession) {
        addExtraTransitionFinishedCallbacks(transitionFinishedCallback, transitSession, false);
    }

    public void clearTransitSessionWrapper(SplitScreenTransitions.DismissSession dismissSession) {
        DismissSessionWrapper dismissSessionWrapper = this.mPendingDismissWrapper;
        if (dismissSessionWrapper == null || dismissSessionWrapper.mDismissSession != dismissSession) {
            return;
        }
        this.mPendingDismissWrapper = null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class SplitTransitionCallback {
        boolean mExecuteAnaway;
        SplitScreenTransitions.TransitionFinishedCallback mFinishedCallback;
        boolean mHasCalled;
        SplitScreenTransitions.TransitSession mSession;

        public SplitTransitionCallback(SplitScreenTransitions.TransitionFinishedCallback transitionFinishedCallback, SplitScreenTransitions.TransitSession transitSession, boolean z) {
            this.mHasCalled = false;
            this.mFinishedCallback = transitionFinishedCallback;
            this.mSession = transitSession;
            this.mExecuteAnaway = z;
        }

        public boolean onComsumed(SplitScreenTransitions.TransitSession transitSession, boolean z) {
            return false;
        }

        public boolean onFinished(SplitScreenTransitions.TransitSession transitSession, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction, boolean z) {
            if (transitSession != this.mSession) {
                return false;
            }
            if (this.mFinishedCallback == null || this.mHasCalled || (z && !this.mExecuteAnaway)) {
                SplitScreenTransitionExt.this.mEvic.add(this);
                return false;
            }
            if (this.mExecuteAnaway && z) {
                LogUtil.debugD("SplitScreenTransitionExt", "it's executing finishCallbacks in transitionSessionOnConsumed.");
            }
            this.mFinishedCallback.onFinished(windowContainerTransaction, transaction);
            this.mHasCalled = true;
            return true;
        }

        public void setFinishedCallback(SplitScreenTransitions.TransitionFinishedCallback transitionFinishedCallback) {
            this.mFinishedCallback = transitionFinishedCallback;
        }

        public SplitTransitionCallback(SplitScreenTransitionExt splitScreenTransitionExt, SplitScreenTransitions.TransitionFinishedCallback transitionFinishedCallback, SplitScreenTransitions.TransitSession transitSession) {
            this(transitionFinishedCallback, transitSession, false);
        }
    }
}
