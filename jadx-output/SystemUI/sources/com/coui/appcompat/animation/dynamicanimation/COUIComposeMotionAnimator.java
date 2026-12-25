package com.coui.appcompat.animation.dynamicanimation;

import android.util.Log;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class COUIComposeMotionAnimator implements OnAnimationEndListener {
    public static final boolean DEBUG = Log.isLoggable("ComposeMotionAnimator", 3);
    public OnAnimationEndListener mAnimationEndListener;
    public List mAnimationLists;
    public AnimationScheduler mScheduler;
    public ArrayList mUpdateCallbacks;
    public int mViewHeight;
    public int mViewWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AnimationScheduler {
        public boolean DEBUG;
        public AtomicInteger mAnimationCalled;
        public AtomicInteger mAnimationCount;
        public List mAnimations;
        public /* synthetic */ COUITouchMotionAnimator this$0;

        public final void dump() {
            StringBuilder sb = new StringBuilder("[");
            Iterator it = this.mAnimations.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toString());
                sb.append(", ");
            }
            sb.append("], count=");
            sb.append(this.mAnimationCount.get());
            Log.i("AnimationScheduler", sb.toString());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnAnimationUpdateCallback {
        void onAnimationUpdate(COUIIComposeMotionUnit.ContributeSink contributeSink);
    }

    public final void addOnAnimationUpdateCallback(OnAnimationUpdateCallback onAnimationUpdateCallback) {
        if (onAnimationUpdateCallback == null || this.mUpdateCallbacks.contains(onAnimationUpdateCallback)) {
            return;
        }
        this.mUpdateCallbacks.add(onAnimationUpdateCallback);
    }

    public final void addUnit(COUIIComposeMotionUnit cOUIIComposeMotionUnit) {
        int i;
        if (cOUIIComposeMotionUnit != null) {
            if (!this.mAnimationLists.contains(cOUIIComposeMotionUnit)) {
                this.mAnimationLists.add(cOUIIComposeMotionUnit);
                cOUIIComposeMotionUnit.bind(this);
                cOUIIComposeMotionUnit.addEndListener(this);
            }
            int i2 = this.mViewWidth;
            if (i2 == 0 || (i = this.mViewHeight) == 0) {
                return;
            }
            cOUIIComposeMotionUnit.onSizeChanged(i2, i);
        }
    }

    public void cancel() {
        for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : this.mAnimationLists) {
            if (cOUIIComposeMotionUnit != null) {
                cOUIIComposeMotionUnit.cancel();
            }
        }
    }

    public abstract void collect();

    @Override // com.coui.appcompat.animation.touchanimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIIComposeMotionUnit cOUIIComposeMotionUnit, boolean z, float f, float f2) {
        if (this.mAnimationEndListener != null) {
            for (COUIIComposeMotionUnit cOUIIComposeMotionUnit2 : this.mAnimationLists) {
                if (cOUIIComposeMotionUnit2 != null && !cOUIIComposeMotionUnit2.isAnimationEnded()) {
                    return;
                }
            }
            if (DEBUG) {
                Log.d("ComposeMotionAnimator", "onAnimationEnd: " + ((Object) cOUIIComposeMotionUnit.getTag()));
            }
            this.mAnimationEndListener.onAnimationEnd(cOUIIComposeMotionUnit, z, f, f2);
        }
    }

    public final void onUnitUpdate(Object obj) {
        AnimationScheduler animationScheduler = this.mScheduler;
        if (obj != null) {
            if (!animationScheduler.mAnimations.contains(obj) || animationScheduler.mAnimationCalled.incrementAndGet() < animationScheduler.mAnimationCount.get()) {
                return;
            }
            animationScheduler.this$0.collect();
            animationScheduler.mAnimationCalled.set(0);
            return;
        }
        AtomicInteger atomicInteger = animationScheduler.mAnimationCount;
        COUITouchMotionAnimator cOUITouchMotionAnimator = animationScheduler.this$0;
        if (atomicInteger.get() == 0) {
            cOUITouchMotionAnimator.collect();
            animationScheduler.mAnimationCalled.set(0);
        } else if (animationScheduler.mAnimationCalled.get() >= animationScheduler.mAnimationCount.get()) {
            cOUITouchMotionAnimator.collect();
            animationScheduler.mAnimationCalled.set(0);
        }
    }

    public final void scheduleAnimation(Object obj) {
        AnimationScheduler animationScheduler = this.mScheduler;
        if (!animationScheduler.mAnimations.contains(obj)) {
            animationScheduler.mAnimations.add(obj);
            animationScheduler.mAnimationCount.incrementAndGet();
        }
        if (animationScheduler.DEBUG) {
            animationScheduler.dump();
        }
    }

    public final void unScheduleAnimation(Object obj) {
        AnimationScheduler animationScheduler = this.mScheduler;
        if (animationScheduler.mAnimations.remove(obj)) {
            animationScheduler.mAnimationCount.decrementAndGet();
        }
        if (animationScheduler.DEBUG) {
            animationScheduler.dump();
        }
    }
}
