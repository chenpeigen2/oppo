package com.oplus.zoom.transition;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.Transitions;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.zoom.OplusZoomFeature;
import com.oplus.zoom.animation.ZoomAnimationInfo;
import com.oplus.zoom.animation.ZoomAnimationUtils;
import com.oplus.zoom.animation.ZoomWindowAnimator;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.transition.ZoomTransitionController;
import com.oplus.zoom.zoomstate.ZoomStateManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomTransitionManager {
    private static final String TAG = "ZoomAnimation";
    private final ShellExecutor mAnimExecutor;
    private final ZoomWindowAnimator mAnimator;
    private boolean mForceHideZoomWindow;
    private final ShellExecutor mMainExecutor;
    private int mSeqId;
    private final ZoomStateManager mZoomStateManager;
    private final SparseArray<ActiveTransition> mRunningTransition = new SparseArray<>();
    private volatile boolean mHasTransitionRunning = false;
    private SurfaceControl.Transaction mTransaction = new SurfaceControl.Transaction();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActiveTransition implements ZoomWindowAnimator.ZoomAnimationCallback {
        ZoomAnimationInfo animInfo;
        FinishCallback finishCallback;
        SurfaceControl.Transaction mStartT;
        SurfaceControl rootTaskSurface;
        int seqId;
        RemoteAnimationTarget[] targets;
        Rect taskBound;
        SurfaceControl taskSurface;
        Transitions.TransitionFinishCallback transitionFinishCallback;
        boolean running = false;
        boolean cancel = false;

        public ActiveTransition(int i, SurfaceControl surfaceControl, ZoomAnimationInfo zoomAnimationInfo, Rect rect) {
            this.seqId = i;
            this.rootTaskSurface = surfaceControl;
            this.animInfo = zoomAnimationInfo;
            this.taskBound = rect;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$cancel$0() {
            this.transitionFinishCallback.onTransitionFinished(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$1() {
            this.transitionFinishCallback.onTransitionFinished(null);
        }

        public void cancel() {
            int i = 1;
            this.cancel = true;
            if (this.running) {
                ZoomTransitionManager.this.mAnimator.cancelAnimation();
            }
            FinishCallback finishCallback = this.finishCallback;
            if (finishCallback != null) {
                finishCallback.onTransitionEnd();
            }
            if (this.transitionFinishCallback != null) {
                ShellExecutor shellExecutor = ZoomTransitionManager.this.mMainExecutor;
                ZoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0 zoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0 = new ZoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0(i);
                zoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.execute(zoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0);
            }
            ZoomTransitionManager.this.onTransitionEnd(this.seqId, true);
        }

        @Override // com.oplus.zoom.animation.ZoomWindowAnimator.ZoomAnimationCallback
        public void notifyReleaseDragBg() {
            LogD.d("ZoomAnimation", "notifyReleaseDragBg ");
            FinishCallback finishCallback = this.finishCallback;
            if (finishCallback != null) {
                finishCallback.notifyReleaseDragBg();
            }
        }

        @Override // com.oplus.zoom.animation.ZoomWindowAnimator.ZoomAnimationCallback
        public void onAnimationCancel(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
            LogD.d("ZoomAnimation", "onAnimationCancel, seqId: " + this.seqId);
        }

        @Override // com.oplus.zoom.animation.ZoomWindowAnimator.ZoomAnimationCallback
        public void onAnimationEnd(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
            LogD.d("ZoomAnimation", "onAnimationEnd, seqId: " + this.seqId);
            if (ZoomAnimationUtils.isOpeningTransition(this.animInfo.getType())) {
                ZoomTransitionManager.this.mZoomStateManager.setReadyForShadowsRadius(true);
            }
            if (this.cancel) {
                return;
            }
            FinishCallback finishCallback = this.finishCallback;
            if (finishCallback != null) {
                finishCallback.onTransitionEnd();
            }
            int i = 0;
            if (this.transitionFinishCallback != null) {
                ShellExecutor shellExecutor = ZoomTransitionManager.this.mMainExecutor;
                ZoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0 zoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0 = new ZoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0(i);
                zoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.execute(zoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0);
            }
            ZoomTransitionManager.this.onTransitionEnd(this.seqId, false);
        }

        @Override // com.oplus.zoom.animation.ZoomWindowAnimator.ZoomAnimationCallback
        public void onAnimationStart(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
            LogD.d("ZoomAnimation", "onAnimationStart, seqId: " + this.seqId);
            if (ZoomAnimationUtils.isOpeningTransition(this.animInfo.getType())) {
                ZoomTransitionManager.this.mZoomStateManager.showZoomDecorView(transaction);
            } else if (ZoomAnimationUtils.isClosingTransition(this.animInfo.getType())) {
                ZoomTransitionManager.this.mZoomStateManager.hideZoomDecorView(transaction);
                ZoomTransitionManager.this.mZoomStateManager.setReadyForShadowsRadius(false);
            }
            SurfaceControl surfaceControl2 = this.taskSurface;
            if (surfaceControl2 == null || !surfaceControl2.isValid()) {
                return;
            }
            transaction.setAlpha(this.taskSurface, 1.0f);
            SurfaceControl surfaceControl3 = this.rootTaskSurface;
            if (surfaceControl3 == null || !surfaceControl3.isValid()) {
                return;
            }
            transaction.reparent(this.taskSurface, this.rootTaskSurface);
        }

        public void setAnimTarget(RemoteAnimationTarget[] remoteAnimationTargetArr) {
            this.targets = remoteAnimationTargetArr;
        }

        public void setFinishCallback(FinishCallback finishCallback) {
            this.finishCallback = finishCallback;
        }

        public void setStartTransition(SurfaceControl.Transaction transaction) {
            this.mStartT = transaction;
        }

        public void setTaskLeash(SurfaceControl surfaceControl) {
            this.taskSurface = surfaceControl;
        }

        public void setTransitionFinishCallback(Transitions.TransitionFinishCallback transitionFinishCallback) {
            this.transitionFinishCallback = transitionFinishCallback;
        }

        public void start() {
            if (this.mStartT != null) {
                LogD.d("ZoomAnimation", " will merge " + this.mStartT + " to " + ZoomTransitionManager.this.mTransaction);
                ZoomTransitionManager.this.mTransaction.merge(this.mStartT);
            }
            ZoomTransitionManager.this.mAnimator.startAnimation(this.animInfo, this.taskBound, this.rootTaskSurface, ZoomTransitionManager.this.mTransaction, this);
            this.running = true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FinishCallback {
        void notifyReleaseDragBg();

        void onTransitionEnd();
    }

    public ZoomTransitionManager(Context context, ZoomStateManager zoomStateManager, ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        this.mZoomStateManager = zoomStateManager;
        this.mMainExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
        this.mAnimator = new ZoomWindowAnimator(context, this, shellExecutor2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTransitionEnd(int i, boolean z) {
        synchronized (this.mRunningTransition) {
            if (!z) {
                try {
                    if (this.mRunningTransition.contains(i)) {
                        this.mRunningTransition.remove(i);
                    }
                    startNextTransition();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void startNextTransition() {
        synchronized (this.mRunningTransition) {
            try {
                if (this.mRunningTransition.size() != 0) {
                    ActiveTransition activeTransitionValueAt = this.mRunningTransition.valueAt(0);
                    if (activeTransitionValueAt != null) {
                        activeTransitionValueAt.start();
                        LogD.d("ZoomAnimation", "startNextTransition");
                    }
                } else {
                    this.mHasTransitionRunning = false;
                    LogD.d("ZoomAnimation", "next transition is null set mHasTransitionRunning to false");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void cancelTransition() {
        synchronized (this.mRunningTransition) {
            int i = 0;
            while (true) {
                try {
                    int size = this.mRunningTransition.size();
                    SparseArray<ActiveTransition> sparseArray = this.mRunningTransition;
                    if (i < size) {
                        ActiveTransition activeTransitionValueAt = sparseArray.valueAt(i);
                        if (activeTransitionValueAt != null) {
                            activeTransitionValueAt.cancel();
                        }
                        i++;
                    } else {
                        sparseArray.clear();
                        this.mHasTransitionRunning = false;
                        LogD.d("ZoomAnimation", "cancelTransition mHasTransitionRunning = " + this.mHasTransitionRunning);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean isForceHideZoomWindow() {
        return this.mForceHideZoomWindow;
    }

    public boolean isTransitionRunning() {
        LogD.d("ZoomAnimation", "isTransitionRunning mHasTransitionRunning = " + this.mHasTransitionRunning);
        return this.mHasTransitionRunning;
    }

    public void setForceHideZoomWindow(boolean z) {
        this.mForceHideZoomWindow = z;
    }

    public boolean startRemoteTransition(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, SurfaceControl surfaceControl, Rect rect, final ZoomTransitionController.FinishCallback finishCallback) {
        ZoomAnimationInfo zoomWindowAnimInfo = this.mZoomStateManager.getZoomWindowAnimInfo();
        if (zoomWindowAnimInfo == null) {
            LogD.w("ZoomAnimation", "startRemoteTransition no need to start a animation");
            return false;
        }
        if (104 == zoomWindowAnimInfo.getType()) {
            LogD.d("ZoomAnimation", "skip transition:" + zoomWindowAnimInfo.getType());
            return true;
        }
        synchronized (this.mRunningTransition) {
            try {
                int i2 = this.mSeqId + 1;
                this.mSeqId = i2;
                ActiveTransition activeTransition = new ActiveTransition(i2, surfaceControl, zoomWindowAnimInfo, rect);
                activeTransition.setFinishCallback(new FinishCallback(this) { // from class: com.oplus.zoom.transition.ZoomTransitionManager.2
                    @Override // com.oplus.zoom.transition.ZoomTransitionManager.FinishCallback
                    public void notifyReleaseDragBg() {
                        LogD.d("ZoomAnimation", "notifyReleaseDragBg remote");
                        OplusZoomFeature.getInstance().release();
                    }

                    @Override // com.oplus.zoom.transition.ZoomTransitionManager.FinishCallback
                    public void onTransitionEnd() {
                        finishCallback.onAnimationFinish();
                    }
                });
                activeTransition.setAnimTarget(remoteAnimationTargetArr);
                if (this.mRunningTransition.size() == 0) {
                    activeTransition.start();
                    this.mRunningTransition.put(this.mSeqId, activeTransition);
                    LogD.d("ZoomAnimation", "startRemoteTransition");
                } else {
                    this.mRunningTransition.put(this.mSeqId, activeTransition);
                    LogD.d("ZoomAnimation", "RemoteTransition running, put transition in mRunningTransition : mSeqId= " + this.mSeqId);
                }
                this.mHasTransitionRunning = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public void startTransition(final ZoomAnimationInfo zoomAnimationInfo, SurfaceControl surfaceControl, Rect rect) {
        if (zoomAnimationInfo == null) {
            LogD.d("ZoomAnimation", "can not start surface animation");
            return;
        }
        if (zoomAnimationInfo.getType() < 200 && zoomAnimationInfo.getType() != 106) {
            LogD.d("ZoomAnimation", "type < TRANSIT_SCALE_AND_POSITION, go to start window Transition");
            return;
        }
        if (SplitToggleHelper.getInstance().mIsTabletDevice && zoomAnimationInfo.getType() == 106 && !"android".equals(zoomAnimationInfo.getCallPkg()) && !"com.android.systemui".equals(zoomAnimationInfo.getCallPkg())) {
            LogD.d("ZoomAnimation", "no zoom animation,pkg:" + zoomAnimationInfo.getCallPkg());
            return;
        }
        if (this.mZoomStateManager.isExiting() && !ZoomAnimationUtils.isClosingTransition(zoomAnimationInfo.getType())) {
            LogD.d("ZoomAnimation", "no zoom animation,exiting");
            return;
        }
        synchronized (this.mRunningTransition) {
            try {
                int i = this.mSeqId + 1;
                this.mSeqId = i;
                ActiveTransition activeTransition = new ActiveTransition(i, surfaceControl, zoomAnimationInfo, rect);
                activeTransition.setFinishCallback(new FinishCallback() { // from class: com.oplus.zoom.transition.ZoomTransitionManager.1
                    @Override // com.oplus.zoom.transition.ZoomTransitionManager.FinishCallback
                    public void notifyReleaseDragBg() {
                        ZoomTransitionManager.this.mZoomStateManager.onTransitionStart();
                    }

                    @Override // com.oplus.zoom.transition.ZoomTransitionManager.FinishCallback
                    public void onTransitionEnd() {
                        ZoomTransitionManager.this.mZoomStateManager.onTransitionFinish(zoomAnimationInfo);
                    }
                });
                if (this.mRunningTransition.size() == 0) {
                    ZoomUtil.zoomOrms();
                    activeTransition.start();
                    this.mRunningTransition.put(this.mSeqId, activeTransition);
                    LogD.d("ZoomAnimation", "startTransition");
                } else {
                    this.mRunningTransition.put(this.mSeqId, activeTransition);
                    LogD.d("ZoomAnimation", "transition running, put transition in mRunningTransition : mSeqId= " + this.mSeqId);
                }
                this.mHasTransitionRunning = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean startTransition(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ZoomAnimationInfo zoomWindowAnimInfo = this.mZoomStateManager.getZoomWindowAnimInfo();
        if (zoomWindowAnimInfo != null && surfaceControl2 != null) {
            synchronized (this.mRunningTransition) {
                try {
                    int i = this.mSeqId + 1;
                    this.mSeqId = i;
                    ActiveTransition activeTransition = new ActiveTransition(i, surfaceControl2, zoomWindowAnimInfo, this.mZoomStateManager.getCurrentBound());
                    activeTransition.setTaskLeash(surfaceControl);
                    activeTransition.setTransitionFinishCallback(transitionFinishCallback);
                    activeTransition.setStartTransition(transaction);
                    if (this.mRunningTransition.size() == 0) {
                        ZoomUtil.zoomOrms();
                        activeTransition.start();
                        this.mRunningTransition.put(this.mSeqId, activeTransition);
                        LogD.d("ZoomAnimation", "startTransition for rootLeash = " + surfaceControl2);
                    } else {
                        this.mRunningTransition.put(this.mSeqId, activeTransition);
                        LogD.d("ZoomAnimation", "transition running, TransitionFinishCallback, put transition in mRunningTransition : mSeqId= " + this.mSeqId);
                    }
                    this.mHasTransitionRunning = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        LogD.d("ZoomAnimation", "can not startTransition animInfo = " + zoomWindowAnimInfo);
        return false;
    }
}
