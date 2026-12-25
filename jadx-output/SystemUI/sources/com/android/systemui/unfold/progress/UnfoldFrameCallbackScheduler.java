package com.android.systemui.unfold.progress;

import android.os.Looper;
import android.view.Choreographer;
import androidx.dynamicanimation.animation.FrameCallbackScheduler;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnfoldFrameCallbackScheduler implements FrameCallbackScheduler {
    public final Choreographer choreographer = Choreographer.getInstance();
    private final Looper looper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        UnfoldFrameCallbackScheduler create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.progress.UnfoldFrameCallbackScheduler$postFrameCallback$1, reason: invalid class name */
    public final class AnonymousClass1 implements Choreographer.FrameCallback {
        public /* synthetic */ Runnable $frameCallback;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            this.$frameCallback.run();
        }
    }

    public UnfoldFrameCallbackScheduler() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            this.looper = looperMyLooper;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("This should be created in a thread with a looper.");
            throw null;
        }
    }

    @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
    public final boolean isCurrentThread() {
        return this.looper.isCurrentThread();
    }

    @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
    public void postFrameCallback(Runnable runnable) {
        Choreographer choreographer = this.choreographer;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$frameCallback = runnable;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallback(anonymousClass1);
    }
}
