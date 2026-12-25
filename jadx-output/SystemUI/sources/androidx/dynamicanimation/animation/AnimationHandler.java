package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.view.Choreographer;
import androidx.collection.SimpleArrayMap;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AnimationHandler {
    public static final ThreadLocal sAnimatorHandler = new ThreadLocal();
    public final AnimationCallbackDispatcher mCallbackDispatcher;
    public float mDurationScale;
    public FrameCallbackScheduler16 mDurationScaleChangeListener;
    public boolean mListDirty;
    public final AnimationHandler$$ExternalSyntheticLambda0 mRunnable;
    public final FrameCallbackScheduler mScheduler;
    public final SimpleArrayMap mDelayedCallbackStartTime = new SimpleArrayMap(0);
    public final ArrayList mAnimationCallbacks = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationCallbackDispatcher {
        public /* synthetic */ AnimationHandler this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FrameCallbackScheduler16 implements FrameCallbackScheduler {
        public Object mChoreographer;
        public Object mLooper;

        @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
        public boolean isCurrentThread() {
            return Thread.currentThread() == ((Looper) this.mLooper).getThread();
        }

        @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
        public void postFrameCallback(Runnable runnable) {
            Choreographer choreographer = (Choreographer) this.mChoreographer;
            AnimationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0 animationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0 = new AnimationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0();
            animationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0.f$0 = runnable;
            VarHandle.storeStoreFence();
            choreographer.postFrameCallback(animationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0);
        }
    }

    public AnimationHandler(FrameCallbackScheduler frameCallbackScheduler) {
        AnimationCallbackDispatcher animationCallbackDispatcher = new AnimationCallbackDispatcher();
        animationCallbackDispatcher.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallbackDispatcher = animationCallbackDispatcher;
        AnimationHandler$$ExternalSyntheticLambda0 animationHandler$$ExternalSyntheticLambda0 = new AnimationHandler$$ExternalSyntheticLambda0();
        animationHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRunnable = animationHandler$$ExternalSyntheticLambda0;
        this.mListDirty = false;
        this.mDurationScale = 1.0f;
        this.mScheduler = frameCallbackScheduler;
    }

    public static AnimationHandler getInstance() {
        ThreadLocal threadLocal = sAnimatorHandler;
        if (threadLocal.get() == null) {
            FrameCallbackScheduler16 frameCallbackScheduler16 = new FrameCallbackScheduler16();
            frameCallbackScheduler16.mChoreographer = Choreographer.getInstance();
            frameCallbackScheduler16.mLooper = Looper.myLooper();
            VarHandle.storeStoreFence();
            threadLocal.set(new AnimationHandler(frameCallbackScheduler16));
        }
        return (AnimationHandler) threadLocal.get();
    }

    public float getDurationScale() {
        return this.mDurationScale;
    }

    public FrameCallbackScheduler getScheduler() {
        return this.mScheduler;
    }
}
