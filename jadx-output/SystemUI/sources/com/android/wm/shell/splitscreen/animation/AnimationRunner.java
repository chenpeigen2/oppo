package com.android.wm.shell.splitscreen.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Process;
import android.view.SurfaceControl;
import com.android.wm.shell.WMShellBooster;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class AnimationRunner {
    private final ShellExecutor mAnimExecutor;
    private ValueAnimator mAnimator;
    private final ShellExecutor mMainExecutor;
    private final Object mLock = new Object();
    private final List<AnimationAdapter> mPendingAnimations = new ArrayList();
    private final AnimatorListenerWrapper mAnimatorListenerWrapper = new AnimatorListenerWrapper(this, 0);
    private final ArrayList<Animator.AnimatorListener> mListeners = new ArrayList<>();

    public AnimationRunner(ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        this.mAnimExecutor = shellExecutor2 == null ? shellExecutor : shellExecutor2;
        this.mMainExecutor = shellExecutor;
    }

    private void cancel() {
        ShellExecutor shellExecutor = this.mAnimExecutor;
        AnimationRunner$$ExternalSyntheticLambda0 animationRunner$$ExternalSyntheticLambda0 = new AnimationRunner$$ExternalSyntheticLambda0(0);
        animationRunner$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(animationRunner$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancel$0() {
        synchronized (this.mLock) {
            try {
                ValueAnimator valueAnimator = this.mAnimator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.mAnimator.cancel();
                }
                this.mAnimator = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$skipToEnd$1() {
        synchronized (this.mLock) {
            try {
                ValueAnimator valueAnimator = this.mAnimator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.mAnimator.end();
                }
                this.mAnimator = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$2(ValueAnimator valueAnimator) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        Iterator<AnimationAdapter> it = this.mPendingAnimations.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(transaction, valueAnimator);
        }
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$3() {
        synchronized (this.mLock) {
            this.mAnimator.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAnimationEnd() {
        synchronized (this.mLock) {
            this.mPendingAnimations.clear();
            this.mAnimator = null;
        }
    }

    public void addAnimation(AnimationAdapter animationAdapter) {
        synchronized (this.mLock) {
            try {
                if (this.mAnimator != null) {
                    return;
                }
                this.mPendingAnimations.add(animationAdapter);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addListener(Animator.AnimatorListener animatorListener) {
        synchronized (this.mLock) {
            this.mListeners.add(animatorListener);
        }
    }

    public boolean isStarted() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mAnimator != null;
        }
        return z;
    }

    public void removeListener(Animator.AnimatorListener animatorListener) {
        synchronized (this.mLock) {
            this.mListeners.remove(animatorListener);
        }
    }

    public void skipToEnd() {
        ShellExecutor shellExecutor = this.mAnimExecutor;
        AnimationRunner$$ExternalSyntheticLambda0 animationRunner$$ExternalSyntheticLambda0 = new AnimationRunner$$ExternalSyntheticLambda0(2);
        animationRunner$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(animationRunner$$ExternalSyntheticLambda0);
    }

    public void start() {
        synchronized (this.mLock) {
            try {
                this.mAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
                Iterator<AnimationAdapter> it = this.mPendingAnimations.iterator();
                long jMax = 0;
                while (it.hasNext()) {
                    jMax = Math.max(jMax, it.next().getDurationHint());
                }
                this.mAnimator.setDuration(jMax);
                ValueAnimator valueAnimator = this.mAnimator;
                AnimationRunner$$ExternalSyntheticLambda1 animationRunner$$ExternalSyntheticLambda1 = new AnimationRunner$$ExternalSyntheticLambda1();
                animationRunner$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                valueAnimator.addUpdateListener(animationRunner$$ExternalSyntheticLambda1);
                this.mAnimator.addListener(this.mAnimatorListenerWrapper);
            } catch (Throwable th) {
                throw th;
            }
        }
        ShellExecutor shellExecutor = this.mAnimExecutor;
        AnimationRunner$$ExternalSyntheticLambda0 animationRunner$$ExternalSyntheticLambda0 = new AnimationRunner$$ExternalSyntheticLambda0(1);
        animationRunner$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(animationRunner$$ExternalSyntheticLambda0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AnimatorListenerWrapper extends AnimatorListenerAdapter {
        private AnimatorListenerWrapper() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationCancel$0(Animator animator) {
            ArrayList arrayList;
            synchronized (AnimationRunner.this.mLock) {
                arrayList = (ArrayList) AnimationRunner.this.mListeners.clone();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Animator.AnimatorListener) obj).onAnimationCancel(animator);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$1(Animator animator) {
            ArrayList arrayList;
            AnimationRunner.this.onAnimationEnd();
            synchronized (AnimationRunner.this.mLock) {
                arrayList = (ArrayList) AnimationRunner.this.mListeners.clone();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Animator.AnimatorListener) obj).onAnimationEnd(animator);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationStart$2(Animator animator) {
            ArrayList arrayList;
            synchronized (AnimationRunner.this.mLock) {
                arrayList = (ArrayList) AnimationRunner.this.mListeners.clone();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Animator.AnimatorListener) obj).onAnimationStart(animator);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ShellExecutor shellExecutor = AnimationRunner.this.mMainExecutor;
            AnimationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0 animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0 = new AnimationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0(1);
            animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0.f$0 = this;
            animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0.f$1 = animator;
            VarHandle.storeStoreFence();
            shellExecutor.execute(animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            WMShellBooster.setUx(false, Process.myTid());
            ShellExecutor shellExecutor = AnimationRunner.this.mMainExecutor;
            AnimationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0 animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0 = new AnimationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0(2);
            animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0.f$0 = this;
            animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0.f$1 = animator;
            VarHandle.storeStoreFence();
            shellExecutor.execute(animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            WMShellBooster.setUx(true, Process.myTid());
            ShellExecutor shellExecutor = AnimationRunner.this.mMainExecutor;
            AnimationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0 animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0 = new AnimationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0(0);
            animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0.f$0 = this;
            animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0.f$1 = animator;
            VarHandle.storeStoreFence();
            shellExecutor.execute(animationRunner$AnimatorListenerWrapper$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ AnimatorListenerWrapper(AnimationRunner animationRunner, int i) {
            this();
        }
    }
}
