package com.coui.animatekit.core.handler;

import android.os.Looper;
import android.view.Choreographer;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimationHandler implements FrameSchedulerCallback {
    public static final Companion Companion = new Companion();
    private static final ThreadLocal<AnimationHandler> currentThreadInstance = new ThreadLocal<>();
    private static final Lazy rtAnimationHandler$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.animatekit.core.handler.AnimationHandler$Companion$rtAnimationHandler$2

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.animatekit.core.handler.AnimationHandler$Companion$rtAnimationHandler$2$1, reason: invalid class name */
        /* loaded from: classes7.dex */
        public final class AnonymousClass1 implements AnimationFrameScheduler {
            @Override // com.coui.animatekit.core.handler.AnimationFrameScheduler
            public void postFrameCallback(FrameSchedulerCallback frameSchedulerCallback) {
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnimationHandler invoke() {
            return new AnimationHandler(new AnonymousClass1());
        }
    });
    private Map<Object, Object> extensionMap;
    public long lastFrameTime;
    public boolean scheduled;
    private volatile AnimationFrameScheduler scheduler;
    private final List<AnimationFrameCallback> frameCallbacks = new ArrayList();
    private final List<PostFrameCallback> postFrameCallbacks = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface AnimationFrameCallback {
        boolean doAnimationFrame(long j);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface PostFrameCallback {
    }

    public AnimationHandler(AnimationFrameScheduler animationFrameScheduler) {
        this.scheduler = animationFrameScheduler;
    }

    public static final AnimationHandler getInstance() {
        return Companion.getInstance();
    }

    public final void addAnimationFrameCallback(AnimationFrameCallback animationFrameCallback) {
        if (this.frameCallbacks.contains(animationFrameCallback)) {
            return;
        }
        this.frameCallbacks.add(animationFrameCallback);
        if (this.scheduled) {
            return;
        }
        this.scheduled = true;
        this.scheduler.postFrameCallback(this);
    }

    public final void addPostFrameCallback(PostFrameCallback postFrameCallback) {
        if (this.postFrameCallbacks.contains(postFrameCallback)) {
            return;
        }
        this.postFrameCallbacks.add(postFrameCallback);
    }

    public final <T> T getExtension(Object obj) {
        Map<Object, Object> map = this.extensionMap;
        T t = map != null ? (T) map.get(obj) : null;
        if (t == null) {
            return null;
        }
        return t;
    }

    public final List<AnimationFrameCallback> getFrameCallbackList() {
        return this.frameCallbacks;
    }

    public final void onFrame(long j) {
        int i = 0;
        this.scheduled = false;
        if (j <= this.lastFrameTime) {
            if (this.frameCallbacks.isEmpty() || this.scheduled) {
                return;
            }
            this.scheduled = true;
            this.scheduler.postFrameCallback(this);
            return;
        }
        this.lastFrameTime = j;
        ArrayList arrayList = new ArrayList(this.frameCallbacks);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            AnimationFrameCallback animationFrameCallback = (AnimationFrameCallback) obj;
            if (animationFrameCallback.doAnimationFrame(j)) {
                this.frameCallbacks.remove(animationFrameCallback);
            }
        }
        Iterator it = new ArrayList(this.postFrameCallbacks).iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        if (this.frameCallbacks.isEmpty() || this.scheduled) {
            return;
        }
        this.scheduled = true;
        this.scheduler.postFrameCallback(this);
    }

    public final void removeAnimationFrameCallback(AnimationFrameCallback animationFrameCallback) {
        this.frameCallbacks.remove(animationFrameCallback);
    }

    public final void removePostFrameCallback(PostFrameCallback postFrameCallback) {
        this.postFrameCallbacks.remove(postFrameCallback);
    }

    public final void setExtension(Object obj, Object obj2) {
        Map<Object, Object> linkedHashMap = this.extensionMap;
        if (obj2 != null) {
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(obj, obj2);
            this.extensionMap = linkedHashMap;
            return;
        }
        if (linkedHashMap != null) {
            linkedHashMap.remove(obj);
        }
        Map<Object, Object> map = this.extensionMap;
        if (map == null || map.isEmpty()) {
            this.extensionMap = null;
        }
    }

    public static final AnimationHandler getInstance(AnimationFrameScheduler animationFrameScheduler) {
        return Companion.getInstance(animationFrameScheduler);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        private final AnimationHandler getRtAnimationHandler() {
            return (AnimationHandler) AnimationHandler.rtAnimationHandler$delegate.getValue();
        }

        public final AnimationHandler getInstance(AnimationFrameScheduler animationFrameScheduler) {
            if (Looper.myLooper() == null) {
                return getRtAnimationHandler();
            }
            AnimationHandler animationHandler = (AnimationHandler) AnimationHandler.currentThreadInstance.get();
            if (animationHandler != null) {
                return animationHandler;
            }
            if (animationFrameScheduler == null) {
                animationFrameScheduler = new ChoreographerFrameScheduler(Choreographer.getInstance());
            }
            AnimationHandler animationHandler2 = new AnimationHandler(animationFrameScheduler);
            AnimationHandler.currentThreadInstance.set(animationHandler2);
            return animationHandler2;
        }

        public final AnimationHandler getInstance() {
            return getInstance(null);
        }
    }
}
