package androidx.core.animation;

import android.view.Choreographer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimationHandler {
    public static final ThreadLocal sAnimationHandler = new ThreadLocal();
    public static AnimationHandler sTestHandler = null;
    public ArrayList mAnimationCallbacks;
    public boolean mListDirty;
    public FrameCallbackProvider16 mProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface AnimationFrameCallback {
        boolean doAnimationFrame(long j);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface AnimationFrameCallbackProvider {
        long getFrameDelay();

        void setFrameDelay(long j);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class FrameCallbackProvider16 implements AnimationFrameCallbackProvider, Choreographer.FrameCallback {
        public /* synthetic */ AnimationHandler this$0;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            AnimationHandler animationHandler = this.this$0;
            long j2 = j / 1000000;
            for (int i = 0; i < animationHandler.mAnimationCallbacks.size(); i++) {
                AnimationFrameCallback animationFrameCallback = (AnimationFrameCallback) animationHandler.mAnimationCallbacks.get(i);
                if (animationFrameCallback != null) {
                    animationFrameCallback.doAnimationFrame(j2);
                }
            }
            if (animationHandler.mListDirty) {
                for (int size = animationHandler.mAnimationCallbacks.size() - 1; size >= 0; size--) {
                    if (animationHandler.mAnimationCallbacks.get(size) == null) {
                        animationHandler.mAnimationCallbacks.remove(size);
                    }
                }
                animationHandler.mListDirty = false;
            }
            if (animationHandler.mAnimationCallbacks.size() > 0) {
                FrameCallbackProvider16 frameCallbackProvider16 = animationHandler.mProvider;
                frameCallbackProvider16.getClass();
                Choreographer.getInstance().postFrameCallback(frameCallbackProvider16);
            }
        }

        @Override // androidx.core.animation.AnimationHandler.AnimationFrameCallbackProvider
        public long getFrameDelay() {
            return android.animation.ValueAnimator.getFrameDelay();
        }

        @Override // androidx.core.animation.AnimationHandler.AnimationFrameCallbackProvider
        public void setFrameDelay(long j) {
            android.animation.ValueAnimator.setFrameDelay(j);
        }
    }

    public static int getAnimationCount() {
        AnimationHandler animationHandler = getInstance();
        if (animationHandler == null) {
            return 0;
        }
        return animationHandler.getCallbackSize();
    }

    private int getCallbackSize() {
        int i = 0;
        for (int size = this.mAnimationCallbacks.size() - 1; size >= 0; size--) {
            if (this.mAnimationCallbacks.get(size) != null) {
                i++;
            }
        }
        return i;
    }

    public static AnimationHandler getInstance() {
        AnimationHandler animationHandler = sTestHandler;
        if (animationHandler != null) {
            return animationHandler;
        }
        ThreadLocal threadLocal = sAnimationHandler;
        if (threadLocal.get() == null) {
            AnimationHandler animationHandler2 = new AnimationHandler();
            animationHandler2.mAnimationCallbacks = new ArrayList();
            animationHandler2.mListDirty = false;
            FrameCallbackProvider16 frameCallbackProvider16 = new FrameCallbackProvider16();
            frameCallbackProvider16.this$0 = animationHandler2;
            VarHandle.storeStoreFence();
            animationHandler2.mProvider = frameCallbackProvider16;
            VarHandle.storeStoreFence();
            threadLocal.set(animationHandler2);
        }
        return (AnimationHandler) threadLocal.get();
    }

    public static void setTestHandler(AnimationHandler animationHandler) {
        sTestHandler = animationHandler;
    }

    public long getFrameDelay() {
        return this.mProvider.getFrameDelay();
    }

    public void setFrameDelay(long j) {
        this.mProvider.setFrameDelay(j);
    }
}
