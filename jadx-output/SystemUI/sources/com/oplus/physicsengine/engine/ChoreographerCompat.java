package com.oplus.physicsengine.engine;

import android.util.Log;
import android.view.Choreographer;
import com.oplus.physicsengine.common.Debug;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ChoreographerCompat {
    public Choreographer mChoreographer;
    public ChoreographerCompat$$ExternalSyntheticLambda0 mChoreographerFrameCallback;
    public AnimationFrameCallback mFrameCallback;
    public boolean mFrameScheduled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface AnimationFrameCallback {
    }

    public final void scheduleNextFrame() {
        if (this.mFrameScheduled || this.mFrameCallback == null) {
            return;
        }
        this.mChoreographer.postFrameCallback(this.mChoreographerFrameCallback);
        if (Debug.sDebugFrame) {
            Log.d("PhysicsWorld-Frame", "scheduleNextFrame ----------------------- ");
        }
        this.mFrameScheduled = true;
    }

    public void setFrameCallback(AnimationFrameCallback animationFrameCallback) {
        this.mFrameCallback = animationFrameCallback;
    }
}
