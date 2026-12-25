package com.android.systemui.unfold.progress;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Trace;
import android.util.FloatProperty;
import android.util.Log;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.progress.UnfoldFrameCallbackScheduler;
import com.android.systemui.unfold.updates.DeviceFoldStateProvider;
import com.android.systemui.unfold.updates.DeviceFoldStateProviderKt;
import com.android.systemui.unfold.updates.FoldStateProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__IndentKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PhysicsBasedUnfoldTransitionProgressProvider implements UnfoldTransitionProgressProvider, FoldStateProvider.FoldUpdatesListener, DynamicAnimation.OnAnimationEndListener {
    private ValueAnimator cannedAnimator;
    public final Interpolator emphasizedInterpolator;
    private final FoldStateProvider foldStateProvider;
    public boolean isAnimatedCancelRunning;
    public boolean isTransitionRunning;
    private final List<UnfoldTransitionProgressProvider.TransitionProgressListener> listeners;
    private final Handler progressHandler;
    private final UnfoldFrameCallbackScheduler.Factory schedulerFactory;
    private final SpringAnimation springAnimation;
    public float transitionProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.progress.PhysicsBasedUnfoldTransitionProgressProvider$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PhysicsBasedUnfoldTransitionProgressProvider this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.springAnimation.setScheduler(this.this$0.schedulerFactory.create());
            FoldStateProvider foldStateProvider = this.this$0.foldStateProvider;
            PhysicsBasedUnfoldTransitionProgressProvider physicsBasedUnfoldTransitionProgressProvider = this.this$0;
            DeviceFoldStateProvider deviceFoldStateProvider = (DeviceFoldStateProvider) foldStateProvider;
            deviceFoldStateProvider.getClass();
            deviceFoldStateProvider.addCallback((FoldStateProvider.FoldUpdatesListener) physicsBasedUnfoldTransitionProgressProvider);
            ((DeviceFoldStateProvider) this.this$0.foldStateProvider).start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CannedAnimationListener extends AnimatorListenerAdapter {
        public CannedAnimationListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PhysicsBasedUnfoldTransitionProgressProvider.this.cancelTransition(1.0f, false);
            Trace.endAsyncSection("PhysicsBasedUnfoldTransitionProgressProvider#cannedAnimatorRunning", 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Trace.beginAsyncSection("PhysicsBasedUnfoldTransitionProgressProvider#cannedAnimatorRunning", 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        PhysicsBasedUnfoldTransitionProgressProvider create(FoldStateProvider foldStateProvider, Handler handler);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.progress.PhysicsBasedUnfoldTransitionProgressProvider$addCallback$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC16961 implements Runnable {
        public /* synthetic */ UnfoldTransitionProgressProvider.TransitionProgressListener $listener;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PhysicsBasedUnfoldTransitionProgressProvider this$0;

        public /* synthetic */ RunnableC16961(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.listeners.add(this.$listener);
                    break;
                default:
                    this.this$0.listeners.remove(this.$listener);
                    break;
            }
        }
    }

    public PhysicsBasedUnfoldTransitionProgressProvider(Context context, UnfoldFrameCallbackScheduler.Factory factory, FoldStateProvider foldStateProvider, Handler handler) {
        this.schedulerFactory = factory;
        this.foldStateProvider = foldStateProvider;
        this.progressHandler = handler;
        this.emphasizedInterpolator = AnimationUtils.loadInterpolator(context, R.interpolator.fast_out_extra_slow_in);
        SpringAnimation springAnimation = new SpringAnimation(FloatPropertyCompat.createFloatPropertyCompat(AnimationProgressProperty.INSTANCE), this);
        springAnimation.addEndListener(this);
        this.springAnimation = springAnimation;
        this.listeners = new ArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTransitionProgress(float f) {
        assertInProgressThread();
        if (this.isTransitionRunning) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionProgress(f);
            }
        }
        this.transitionProgress = f;
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void addCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        Handler handler = this.progressHandler;
        RunnableC16961 runnableC16961 = new RunnableC16961(0);
        runnableC16961.this$0 = this;
        runnableC16961.$listener = transitionProgressListener;
        VarHandle.storeStoreFence();
        handler.post(runnableC16961);
    }

    public final void assertInProgressThread() {
        if (this.progressHandler.getLooper().isCurrentThread()) {
            return;
        }
        Thread thread = this.progressHandler.getLooper().getThread();
        Thread threadCurrentThread = Thread.currentThread();
        Path$$ExternalSyntheticBUOutline0.m((Object) StringsKt__IndentKt.trimMargin("should be called from the progress thread.\n                progressThread=" + thread + " tid=" + thread.getId() + "\n                Thread.currentThread()=" + threadCurrentThread + " tid=" + threadCurrentThread.getId(), "|"));
    }

    public final void cancelTransition(float f, boolean z) {
        assertInProgressThread();
        if (!this.isTransitionRunning || !z) {
            setTransitionProgress(f);
            this.isAnimatedCancelRunning = false;
            this.isTransitionRunning = false;
            this.springAnimation.cancel();
            ValueAnimator valueAnimator = this.cannedAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
            }
            ValueAnimator valueAnimator2 = this.cannedAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.cannedAnimator = null;
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionFinished();
            }
            Log.d("PhysicsBasedUnfoldTransitionProgressProvider", "onTransitionFinished");
            return;
        }
        if (f == 1.0f && !this.isAnimatedCancelRunning) {
            Iterator<T> it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it2.next()).onTransitionFinishing();
            }
        }
        this.isAnimatedCancelRunning = true;
        assertInProgressThread();
        ValueAnimator valueAnimator3 = this.cannedAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.cannedAnimator = null;
        ArrayList arrayList = this.springAnimation.mEndListeners;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
        this.springAnimation.cancel();
        this.springAnimation.addEndListener(this);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, AnimationProgressProperty.INSTANCE, this.transitionProgress, 1.0f);
        objectAnimatorOfFloat.addListener(new CannedAnimationListener());
        objectAnimatorOfFloat.setDuration((long) ((1.0f - this.transitionProgress) * 1000.0f));
        objectAnimatorOfFloat.setInterpolator(this.emphasizedInterpolator);
        objectAnimatorOfFloat.start();
        this.cannedAnimator = objectAnimatorOfFloat;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        if (this.isAnimatedCancelRunning) {
            cancelTransition(f, false);
        }
    }

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onFoldUpdate(int i) {
        assertInProgressThread();
        if (i != 1) {
            if (i == 2 || i == 3) {
                if (this.isTransitionRunning) {
                    cancelTransition(1.0f, true);
                }
            } else if (i == 4) {
                cancelTransition(0.0f, false);
            }
        } else if (!this.isTransitionRunning) {
            startTransition(1.0f);
        } else if (this.isAnimatedCancelRunning) {
            this.isAnimatedCancelRunning = false;
            this.springAnimation.animateToFinalPosition(1.0f);
            ValueAnimator valueAnimator = this.cannedAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
            }
            ValueAnimator valueAnimator2 = this.cannedAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.cannedAnimator = null;
        }
        Log.d("PhysicsBasedUnfoldTransitionProgressProvider", "onFoldUpdate = " + DeviceFoldStateProviderKt.name(i));
        Trace.setCounter("fold_update", (long) i);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014 A[PHI: r0
  0x0014: PHI (r0v5 float) = (r0v3 float), (r0v4 float) binds: [B:8:0x0012, B:11:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHingeAngleUpdate(float r3) {
        /*
            r2 = this;
            r2.assertInProgressThread()
            boolean r0 = r2.isTransitionRunning
            if (r0 == 0) goto L22
            boolean r0 = r2.isAnimatedCancelRunning
            if (r0 == 0) goto Lc
            goto L22
        Lc:
            r0 = 1126498304(0x43250000, float:165.0)
            float r3 = r3 / r0
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L16
        L14:
            r3 = r0
            goto L1d
        L16:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1d
            goto L14
        L1d:
            androidx.dynamicanimation.animation.SpringAnimation r2 = r2.springAnimation
            r2.animateToFinalPosition(r3)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.progress.PhysicsBasedUnfoldTransitionProgressProvider.onHingeAngleUpdate(float):void");
    }

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onUnfoldedScreenAvailable() {
        startTransition(0.0f);
        if (((DeviceFoldStateProvider) this.foldStateProvider).isFinishedOpening()) {
            cancelTransition(1.0f, true);
        }
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void removeCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        Handler handler = this.progressHandler;
        RunnableC16961 runnableC16961 = new RunnableC16961(1);
        runnableC16961.this$0 = this;
        runnableC16961.$listener = transitionProgressListener;
        VarHandle.storeStoreFence();
        handler.post(runnableC16961);
    }

    public final void startTransition(float f) {
        assertInProgressThread();
        if (!this.isTransitionRunning) {
            Trace.beginSection("PhysicsBasedUnfoldTransitionProgressProvider#onStartTransition");
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionStarted();
            }
            Trace.endSection();
            this.isTransitionRunning = true;
            Log.d("PhysicsBasedUnfoldTransitionProgressProvider", "onTransitionStarted");
        }
        SpringAnimation springAnimation = this.springAnimation;
        SpringForce springForce = new SpringForce();
        springForce.setFinalPosition(f);
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(600.0f);
        springAnimation.setSpring(springForce);
        springAnimation.setMinimumVisibleChange(0.001f);
        springAnimation.setStartValue(f);
        springAnimation.setMinValue(0.0f);
        springAnimation.setMaxValue(1.0f);
        this.springAnimation.start();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationProgressProperty extends FloatProperty {
        public static final AnimationProgressProperty INSTANCE = new AnimationProgressProperty("animation_progress");

        @Override // android.util.Property
        public Float get(PhysicsBasedUnfoldTransitionProgressProvider physicsBasedUnfoldTransitionProgressProvider) {
            return Float.valueOf(physicsBasedUnfoldTransitionProgressProvider.transitionProgress);
        }

        @Override // android.util.FloatProperty
        public void setValue(PhysicsBasedUnfoldTransitionProgressProvider physicsBasedUnfoldTransitionProgressProvider, float f) {
            physicsBasedUnfoldTransitionProgressProvider.setTransitionProgress(f);
        }
    }
}
