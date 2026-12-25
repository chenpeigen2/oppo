package com.android.systemui.unfold.progress;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.util.FloatProperty;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.updates.DeviceFoldStateProvider;
import com.android.systemui.unfold.updates.FoldStateProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FixedTimingTransitionProgressProvider implements UnfoldTransitionProgressProvider, FoldStateProvider.FoldUpdatesListener {
    private static final Companion Companion = new Companion();
    public final ObjectAnimator animator;
    private final AnimatorListener animatorListener;
    private final FoldStateProvider foldStateProvider;
    private final List<UnfoldTransitionProgressProvider.TransitionProgressListener> listeners;
    private final Handler mainHandler;
    public float transitionProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimatorListener implements Animator.AnimatorListener {
        public /* synthetic */ FixedTimingTransitionProgressProvider this$0;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Iterator it = this.this$0.listeners.iterator();
            while (it.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionFinished();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Iterator it = this.this$0.listeners.iterator();
            while (it.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionStarted();
            }
            Iterator it2 = this.this$0.listeners.iterator();
            while (it2.hasNext()) {
                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it2.next()).onTransitionFinishing();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.progress.FixedTimingTransitionProgressProvider$onFoldUpdate$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $update;
        public /* synthetic */ FixedTimingTransitionProgressProvider this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$update == 4) {
                this.this$0.animator.cancel();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.progress.FixedTimingTransitionProgressProvider$onUnfoldedScreenAvailable$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC16951 implements Runnable {
        public /* synthetic */ FixedTimingTransitionProgressProvider this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.animator.start();
        }
    }

    public FixedTimingTransitionProgressProvider(FoldStateProvider foldStateProvider, Handler handler) {
        this.foldStateProvider = foldStateProvider;
        this.mainHandler = handler;
        AnimatorListener animatorListener = new AnimatorListener();
        animatorListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.animatorListener = animatorListener;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, AnimationProgressProperty.INSTANCE, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.addListener(animatorListener);
        this.animator = objectAnimatorOfFloat;
        this.listeners = new ArrayList();
        DeviceFoldStateProvider deviceFoldStateProvider = (DeviceFoldStateProvider) foldStateProvider;
        deviceFoldStateProvider.getClass();
        deviceFoldStateProvider.addCallback((FoldStateProvider.FoldUpdatesListener) this);
        ((DeviceFoldStateProvider) foldStateProvider).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTransitionProgress(float f) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionProgress(f);
        }
        this.transitionProgress = f;
    }

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onFoldUpdate(int i) {
        Handler handler = this.mainHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$update = i;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onUnfoldedScreenAvailable() {
        Handler handler = this.mainHandler;
        RunnableC16951 runnableC16951 = new RunnableC16951();
        runnableC16951.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(runnableC16951);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationProgressProperty extends FloatProperty {
        public static final AnimationProgressProperty INSTANCE = new AnimationProgressProperty("animation_progress");

        @Override // android.util.Property
        public Float get(FixedTimingTransitionProgressProvider fixedTimingTransitionProgressProvider) {
            return Float.valueOf(fixedTimingTransitionProgressProvider.transitionProgress);
        }

        @Override // android.util.FloatProperty
        public void setValue(FixedTimingTransitionProgressProvider fixedTimingTransitionProgressProvider, float f) {
            fixedTimingTransitionProgressProvider.setTransitionProgress(f);
        }
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void addCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        this.listeners.add(transitionProgressListener);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void removeCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        this.listeners.remove(transitionProgressListener);
    }
}
