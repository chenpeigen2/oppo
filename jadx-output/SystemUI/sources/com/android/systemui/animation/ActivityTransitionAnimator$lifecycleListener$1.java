package com.android.systemui.animation;

import android.view.SurfaceControl;
import com.android.systemui.animation.ActivityTransitionAnimator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActivityTransitionAnimator$lifecycleListener$1 implements ActivityTransitionAnimator.Listener {
    public /* synthetic */ ActivityTransitionAnimator this$0;

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
    public final void onTransitionAnimationCancelled() {
        ActivityTransitionAnimator activityTransitionAnimator = this.this$0;
        ReentrantLock reentrantLock = activityTransitionAnimator.listenersLock;
        reentrantLock.lock();
        try {
            Iterator it = new LinkedHashSet(activityTransitionAnimator.listeners).iterator();
            while (it.hasNext()) {
                ((ActivityTransitionAnimator.Listener) it.next()).onTransitionAnimationCancelled();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
    public final void onTransitionAnimationEnd(SurfaceControl.Transaction transaction) {
        ActivityTransitionAnimator activityTransitionAnimator = this.this$0;
        ReentrantLock reentrantLock = activityTransitionAnimator.listenersLock;
        reentrantLock.lock();
        try {
            Iterator it = new LinkedHashSet(activityTransitionAnimator.listeners).iterator();
            while (it.hasNext()) {
                ((ActivityTransitionAnimator.Listener) it.next()).onTransitionAnimationEnd(transaction);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
    public final void onTransitionAnimationProgress(float f) {
        ActivityTransitionAnimator activityTransitionAnimator = this.this$0;
        ReentrantLock reentrantLock = activityTransitionAnimator.listenersLock;
        reentrantLock.lock();
        try {
            Iterator it = new LinkedHashSet(activityTransitionAnimator.listeners).iterator();
            while (it.hasNext()) {
                ((ActivityTransitionAnimator.Listener) it.next()).onTransitionAnimationProgress(f);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
    public final void onTransitionAnimationStart() {
        ActivityTransitionAnimator activityTransitionAnimator = this.this$0;
        ReentrantLock reentrantLock = activityTransitionAnimator.listenersLock;
        reentrantLock.lock();
        try {
            Iterator it = new LinkedHashSet(activityTransitionAnimator.listeners).iterator();
            while (it.hasNext()) {
                ((ActivityTransitionAnimator.Listener) it.next()).onTransitionAnimationStart();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
