package com.coui.appcompat.animation.dynamicanimation;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.SimpleArrayMap;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class COUIAnimationHandler {
    public static final ThreadLocal sAnimatorHandler = new ThreadLocal();
    public final AnimationCallbackDispatcher mCallbackDispatcher;
    public long mCurrentFrameTime;
    public boolean mListDirty;
    public AnimationFrameCallbackProvider mProvider;
    public final SimpleArrayMap mDelayedCallbackStartTime = new SimpleArrayMap(0);
    public final ArrayList mAnimationCallbacks = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AnimationCallbackDispatcher {
        public /* synthetic */ COUIAnimationHandler this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class AnimationFrameCallbackProvider {
        public AnimationCallbackDispatcher mDispatcher;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class FrameCallbackProvider16 extends AnimationFrameCallbackProvider {
        public Choreographer mChoreographer;
        public AnonymousClass1 mChoreographerCallback;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.animation.dynamicanimation.COUIAnimationHandler$FrameCallbackProvider16$1, reason: invalid class name */
        public final class AnonymousClass1 implements Choreographer.FrameCallback {
            public /* synthetic */ FrameCallbackProvider16 this$0;

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                COUIAnimationHandler cOUIAnimationHandler = this.this$0.mDispatcher.this$0;
                long jUptimeMillis = SystemClock.uptimeMillis();
                cOUIAnimationHandler.mCurrentFrameTime = jUptimeMillis;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < cOUIAnimationHandler.mAnimationCallbacks.size(); i++) {
                    COUIDynamicAnimation cOUIDynamicAnimation = (COUIDynamicAnimation) cOUIAnimationHandler.mAnimationCallbacks.get(i);
                    if (cOUIDynamicAnimation != null) {
                        SimpleArrayMap simpleArrayMap = cOUIAnimationHandler.mDelayedCallbackStartTime;
                        Long l = (Long) simpleArrayMap.get(cOUIDynamicAnimation);
                        if (l == null) {
                            cOUIDynamicAnimation.doAnimationFrame(jUptimeMillis);
                        } else if (l.longValue() < jUptimeMillis2) {
                            simpleArrayMap.remove(cOUIDynamicAnimation);
                            cOUIDynamicAnimation.doAnimationFrame(jUptimeMillis);
                        }
                    }
                }
                if (cOUIAnimationHandler.mListDirty) {
                    for (int size = cOUIAnimationHandler.mAnimationCallbacks.size() - 1; size >= 0; size--) {
                        if (cOUIAnimationHandler.mAnimationCallbacks.get(size) == null) {
                            cOUIAnimationHandler.mAnimationCallbacks.remove(size);
                        }
                    }
                    cOUIAnimationHandler.mListDirty = false;
                }
                if (cOUIAnimationHandler.mAnimationCallbacks.size() > 0) {
                    FrameCallbackProvider16 frameCallbackProvider16 = (FrameCallbackProvider16) cOUIAnimationHandler.getProvider();
                    frameCallbackProvider16.mChoreographer.postFrameCallback(frameCallbackProvider16.mChoreographerCallback);
                }
            }
        }
    }

    public COUIAnimationHandler() {
        AnimationCallbackDispatcher animationCallbackDispatcher = new AnimationCallbackDispatcher();
        animationCallbackDispatcher.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallbackDispatcher = animationCallbackDispatcher;
        this.mCurrentFrameTime = 0L;
        this.mListDirty = false;
    }

    public static long getFrameTime() {
        ThreadLocal threadLocal = sAnimatorHandler;
        if (threadLocal.get() == null) {
            return 0L;
        }
        return ((COUIAnimationHandler) threadLocal.get()).mCurrentFrameTime;
    }

    public static COUIAnimationHandler getInstance() {
        ThreadLocal threadLocal = sAnimatorHandler;
        if (threadLocal.get() == null) {
            threadLocal.set(new COUIAnimationHandler());
        }
        return (COUIAnimationHandler) threadLocal.get();
    }

    public void addAnimationFrameCallback(COUIDynamicAnimation cOUIDynamicAnimation) {
        if (this.mAnimationCallbacks.size() == 0) {
            FrameCallbackProvider16 frameCallbackProvider16 = (FrameCallbackProvider16) getProvider();
            frameCallbackProvider16.mChoreographer.postFrameCallback(frameCallbackProvider16.mChoreographerCallback);
        }
        if (this.mAnimationCallbacks.contains(cOUIDynamicAnimation)) {
            return;
        }
        this.mAnimationCallbacks.add(cOUIDynamicAnimation);
    }

    public AnimationFrameCallbackProvider getProvider() {
        if (this.mProvider == null) {
            FrameCallbackProvider16 frameCallbackProvider16 = new FrameCallbackProvider16();
            frameCallbackProvider16.mDispatcher = this.mCallbackDispatcher;
            frameCallbackProvider16.mChoreographer = Choreographer.getInstance();
            FrameCallbackProvider16.AnonymousClass1 anonymousClass1 = new FrameCallbackProvider16.AnonymousClass1();
            anonymousClass1.this$0 = frameCallbackProvider16;
            VarHandle.storeStoreFence();
            frameCallbackProvider16.mChoreographerCallback = anonymousClass1;
            VarHandle.storeStoreFence();
            this.mProvider = frameCallbackProvider16;
        }
        return this.mProvider;
    }

    public void removeCallback(COUIDynamicAnimation cOUIDynamicAnimation) {
        this.mDelayedCallbackStartTime.remove(cOUIDynamicAnimation);
        int iIndexOf = this.mAnimationCallbacks.indexOf(cOUIDynamicAnimation);
        if (iIndexOf >= 0) {
            this.mAnimationCallbacks.set(iIndexOf, null);
            this.mListDirty = true;
        }
    }

    public void setProvider(AnimationFrameCallbackProvider animationFrameCallbackProvider) {
        this.mProvider = animationFrameCallbackProvider;
    }
}
